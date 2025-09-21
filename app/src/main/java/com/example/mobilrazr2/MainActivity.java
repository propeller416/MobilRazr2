package com.example.mobilrazr2;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
/** Основная активность приложения для управления сотрудниками.
 * Предоставляет пользовательский интерфейс для выполнения CRUD операций
 * с сотрудниками через репозиторий EmployeeRepository.
 */
public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity"; // Тег для логирования
    private EmployeeRepository repository; // Репозиторий для работы с данными сотрудников
    private TextView textViewOutput; // Текстовое поле для вывода информации
    private EditText editTextId, editTextName, editTextPosition, editTextSalary; // Поля для добавления сотрудника
    private EditText editTextFindId, editTextUpdateId, editTextNewSalary, editTextDeleteId; // Поля для других операций
    /** Метод вызывается при создании активности.
     * Инициализирует компоненты UI и настраивает обработчики событий.
     * @param savedInstanceState сохраненное состояние активности (если есть)
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Установка макета из XML
        repository = new EmployeeRepository(); // Инициализация репозитория
        Log.i(TAG, "Activity created. Repository initialized."); // Логирование инициализации
        textViewOutput = findViewById(R.id.textViewOutput); // Связывание с элементом UI
        initializeEditTexts(); // Инициализация всех текстовых полей
        setupButtons(); // Настройка обработчиков кнопок
    }
    /** Инициализирует все EditText поля, связывая их с элементами UI.
     */
    private void initializeEditTexts() {
        editTextId = findViewById(R.id.editTextId);
        editTextName = findViewById(R.id.editTextName);
        editTextPosition = findViewById(R.id.editTextPosition);
        editTextSalary = findViewById(R.id.editTextSalary);
        editTextFindId = findViewById(R.id.editTextFindId);
        editTextUpdateId = findViewById(R.id.editTextUpdateId);
        editTextNewSalary = findViewById(R.id.editTextNewSalary);
        editTextDeleteId = findViewById(R.id.editTextDeleteId);
    }
    /** Настраивает обработчики событий для всех кнопок в интерфейсе.
     * Каждая кнопка связывается с соответствующим методом обработки.
     */
    private void setupButtons() {
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnFind = findViewById(R.id.btnFind);
        Button btnShowAll = findViewById(R.id.btnShowAll);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnDelete = findViewById(R.id.btnDelete);
        // Обработчик для кнопки добавления сотрудника
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addEmployee();
            }
        });
        // Обработчик для кнопки поиска сотрудника
        btnFind.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                findEmployee();
            }
        });
        // Обработчик для кнопки показа всех сотрудников
        btnShowAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAllEmployees();
            }
        });
        // Обработчик для кнопки обновления зарплаты
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateEmployeeSalary();
            }
        });
        // Обработчик для кнопки удаления сотрудника
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteEmployee();
            }
        });
    }
    /** Добавляет нового сотрудника на основе данных из полей ввода.
     * Выполняет валидацию данных и проверку на существование сотрудника с таким ID.
     */
    private void addEmployee() {
        try {
            // Парсинг введенных данных
            int id = Integer.parseInt(editTextId.getText().toString());
            String name = editTextName.getText().toString();
            String position = editTextPosition.getText().toString();
            double salary = Double.parseDouble(editTextSalary.getText().toString());
            // Проверка на пустые текстовые поля
            if (name.isEmpty() || position.isEmpty()) {
                Toast.makeText(this, "Заполните все поля!", Toast.LENGTH_SHORT).show();
                return;
            }
            // Проверка на существование сотрудника с таким ID
            if (repository.getEmployeeById(id) != null) {
                Toast.makeText(this, "Сотрудник с ID " + id + " уже существует!", Toast.LENGTH_SHORT).show();
                return;
            }
            // Создание и добавление нового сотрудника
            Employee newEmployee = new Employee(id, name, position, salary);
            repository.addEmployee(newEmployee);
            Toast.makeText(this, "Сотрудник добавлен!", Toast.LENGTH_SHORT).show();
            clearAddFields(); // Очистка полей после успешного добавления
        } catch (NumberFormatException e) {
            // Обработка ошибок преобразования числовых значений
            Toast.makeText(this, "Проверьте правильность ввода чисел!", Toast.LENGTH_SHORT).show();
        }
    }
    /** Поиск сотрудника по ID и вывод информации о нем.
     */
    private void findEmployee() {
        try {
            int id = Integer.parseInt(editTextFindId.getText().toString());
            Employee employee = repository.getEmployeeById(id);
            if (employee != null) {
                // Вывод найденного сотрудника
                textViewOutput.setText("Найден сотрудник:\n" + employee.toString());
                Toast.makeText(this, "Сотрудник найден!", Toast.LENGTH_SHORT).show();
            } else {
                // Сообщение если сотрудник не найден
                textViewOutput.setText("Сотрудник с ID " + id + " не найден");
                Toast.makeText(this, "Сотрудник не найден!", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Введите корректный ID!", Toast.LENGTH_SHORT).show();
        }
    }
    /** Отображает список всех сотрудников в текстовом поле.
     */
    private void showAllEmployees() {
        List<Employee> allEmployees = repository.getAllEmployees();
        StringBuilder sb = new StringBuilder();
        if (allEmployees.isEmpty()) {
            sb.append("Список сотрудников пуст");
        } else {
            // Форматирование вывода с количеством сотрудников
            sb.append("Все сотрудники (").append(allEmployees.size()).append("):\n\n");
            for (Employee employee : allEmployees) {
                sb.append(employee.toString()).append("\n\n");
            }
        }
        textViewOutput.setText(sb.toString());
    }
    /** Обновляет зарплату сотрудника по указанному ID.
     */
    private void updateEmployeeSalary() {
        try {
            int id = Integer.parseInt(editTextUpdateId.getText().toString());
            double newSalary = Double.parseDouble(editTextNewSalary.getText().toString());
            boolean success = repository.updateEmployeeSalary(id, newSalary);
            if (success) {
                Toast.makeText(this, "Зарплата обновлена!", Toast.LENGTH_SHORT).show();
                textViewOutput.setText("Зарплата сотрудника ID " + id + " обновлена на: " + newSalary + " руб.");
            } else {
                Toast.makeText(this, "Сотрудник не найден!", Toast.LENGTH_SHORT).show();
                textViewOutput.setText("Сотрудник с ID " + id + " не найден");
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Проверьте правильность ввода!", Toast.LENGTH_SHORT).show();
        }
    }
    /** Удаляет сотрудника по указанному ID.
     */
    private void deleteEmployee() {
        try {
            int id = Integer.parseInt(editTextDeleteId.getText().toString());
            boolean success = repository.deleteEmployee(id);
            if (success) {
                Toast.makeText(this, "Сотрудник удален!", Toast.LENGTH_SHORT).show();
                textViewOutput.setText("Сотрудник с ID " + id + " удален");
            } else {
                Toast.makeText(this, "Сотрудник не найден!", Toast.LENGTH_SHORT).show();
                textViewOutput.setText("Сотрудник с ID " + id + " не найден");
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Введите корректный ID!", Toast.LENGTH_SHORT).show();
        }
    }
    /** Очищает поля ввода для добавления нового сотрудника.
     */
    private void clearAddFields() {
        editTextId.setText("");
        editTextName.setText("");
        editTextPosition.setText("");
        editTextSalary.setText("");
    }
}