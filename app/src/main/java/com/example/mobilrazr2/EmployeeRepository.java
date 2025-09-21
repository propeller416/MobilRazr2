package com.example.mobilrazr2;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
/** Репозиторий для управления сотрудниками.
 * Обеспечивает хранение, добавление, удаление, обновление и поиск сотрудников.
 * Включает логирование всех операций для отслеживания изменений.
 */
public class EmployeeRepository {
    /** Проверяет существование сотрудника с указанным ID.
     * @param id идентификатор сотрудника для проверки
     * @return true если сотрудник существует, false в противном случае
     */
    public boolean employeeExists(int id) {
        return getEmployeeById(id) != null; // Использует существующий метод поиска
    }
    /** Генерирует следующий доступный идентификатор для нового сотрудника.
     * Алгоритм находит максимальный существующий ID и инкрементирует его.
     * @return следующий доступный уникальный идентификатор
     */
    public int getNextAvailableId() {
        // Если список пуст, возвращаем 1 как начальный ID
        if (employeeList.isEmpty()) {
            return 1;
        }
        // Линейный поиск максимального ID в списке
        int maxId = 0;
        for (Employee employee : employeeList) {
            if (employee.getId() > maxId) {
                maxId = employee.getId(); // Обновляем максимальный ID при находке большего значения
            }
        }
        // Возвращаем следующий за максимальным ID (гарантирует уникальность)
        return maxId + 1;
    }
    // Константа для тега логирования (используется во всех методах класса)
    private static final String TAG = "EmployeeRepo";
    // Основное хранилище данных - список сотрудников
    // Используется ArrayList для эффективного доступа по индексу и перебора
    private List<Employee> employeeList;
    /** Конструктор репозитория.
     * Инициализирует пустой список сотрудников и логирует создание экземпляра.
     */
    public EmployeeRepository() {
        employeeList = new ArrayList<>(); // Инициализация пустого списка
        Log.i(TAG, "Репозиторий инициализирован"); // Информационное сообщение о создании
    }
    /** Добавляет нового сотрудника в репозиторий.
     * @param employee объект сотрудника для добавления
     */
    public void addEmployee(Employee employee) {
        employeeList.add(employee); // Добавление в конец списка
        // Логирование успешного добавления с именем и ID сотрудника
        Log.i(TAG, "Сотрудник добавлен: " + employee.getName() + " (ID: " + employee.getId() + ")");
    }
    /** Находит сотрудника по его идентификатору.
     * @param id идентификатор искомого сотрудника
     * @return объект Employee если найден, null если не найден
     */
    public Employee getEmployeeById(int id) {
        // Линейный поиск по списку (сложность O(n))
        for (Employee employee : employeeList) {
            if (employee.getId() == id) {
                Log.d(TAG, "Сотрудник найден по ID: " + id); // Отладочное сообщение
                return employee; // Возврат найденного сотрудника
            }
        }
        // Логирование предупреждения если сотрудник не найден
        Log.w(TAG, "Сотрудник с ID " + id + " не найден");
        return null; // Возврат null при отсутствии сотрудника
    }
    /** Возвращает копию списка всех сотрудников.
     * Возвращается копия для обеспечения инкапсуляции - внешний код не может
     * изменять внутренний список репозитория напрямую.
     * @return копия списка сотрудников
     */
    public List<Employee> getAllEmployees() {
        // Логирование количества сотрудников при запросе
        Log.d(TAG, "Запрошен список всех сотрудников. Количество: " + employeeList.size());
        // Возврат копии списка для защиты внутренних данных
        return new ArrayList<>(employeeList);
    }
    /** Обновляет зарплату сотрудника с указанным ID.
     * @param id идентификатор сотрудника
     * @param newSalary новая зарплата
     * @return true если обновление прошло успешно, false если сотрудник не найден
     */
    public boolean updateEmployeeSalary(int id, double newSalary) {
        Employee employee = getEmployeeById(id); // Поиск сотрудника
        if (employee != null) {
            employee.setSalary(newSalary); // Установка новой зарплаты
            // Логирование успешного обновления
            Log.i(TAG, "Зарплата сотрудника ID " + id + " обновлена на: " + newSalary + " руб.");
            return true; // Возврат успешного статуса
        }
        // Логирование ошибки если сотрудник не найден
        Log.e(TAG, "Ошибка обновления: сотрудник с ID " + id + " не существует");
        return false; // Возврат статуса неудачи
    }
    /**
     * Удаляет сотрудника с указанным ID из репозитория.
     * @param id идентификатор сотрудника для удаления
     * @return true если удаление прошло успешно, false если сотрудник не найден
     */
    public boolean deleteEmployee(int id) {
        // Поиск сотрудника по ID с использованием индекса
        for (int i = 0; i < employeeList.size(); i++) {
            if (employeeList.get(i).getId() == id) {
                Employee removed = employeeList.remove(i); // Удаление из списка
                // Логирование успешного удаления с именем сотрудника
                Log.i(TAG, "Сотрудник удален: " + removed.getName() + " (ID: " + id + ")");
                return true; // Возврат успешного статуса
            }
        }
        // Логирование ошибки если сотрудник не найден
        Log.e(TAG, "Ошибка удаления: сотрудник с ID " + id + " не существует");
        return false; // Возврат статуса неудачи
    }
}