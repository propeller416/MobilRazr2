package com.example.mobilrazr2;
/** Класс, представляющий сущность "Сотрудник".
 * Содержит основные данные о сотруднике: идентификатор, имя, должность и зарплату.
 * Реализует геттеры для доступа к данным и сеттер для изменения зарплаты.
 */
public class Employee {
    // Уникальный идентификатор сотрудника (не может быть изменен после создания)
    private int id;
    // Имя сотрудника (не может быть изменено после создания)
    private String name;
    // Должность сотрудника (не может быть изменена после создания)
    private String position;
    // Зарплата сотрудника (может быть изменена через setter)
    private double salary;
    /** Конструктор для создания нового объекта сотрудника.
     * @param id уникальный идентификатор сотрудника
     * @param name полное имя сотрудника
     * @param position должность сотрудника в организации
     * @param salary размер заработной платы сотрудника
     */
    public Employee(int id, String name, String position, double salary) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
    }
    /** Возвращает уникальный идентификатор сотрудника.
     * @return числовой идентификатор сотрудника
     */
    public int getId() { return id; }
    /** Возвращает имя сотрудника.
     * @return строка с именем сотрудника
     */
    public String getName() { return name; }
    /** Возвращает должность сотрудника.
     * @return строка с названием должности
     */
    public String getPosition() { return position; }
    /** Возвращает размер заработной платы сотрудника.
     * @return числовое значение зарплаты
     */
    public double getSalary() { return salary; }
    /** Устанавливает новый размер заработной платы сотрудника.
     * Единственный сеттер в классе, так как остальные поля неизменяемы.
     * @param salary новое значение зарплаты
     */
    public void setSalary(double salary) { this.salary = salary; }
    /** Возвращает строковое представление объекта сотрудника.
     * Формат: "ID: [id], Имя: [name], Должность: [position], Зарплата: [salary] руб."
     * @return отформатированная строка с данными сотрудника
     */
    @Override
    public String toString() {
        return "ID: " + id +
                ", Имя: " + name +
                ", Должность: " + position +
                ", Зарплата: " + salary + " руб.";
    }
}