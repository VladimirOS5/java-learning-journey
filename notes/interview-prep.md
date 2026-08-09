# 🎯 Подготовка к собеседованиям

## Частые вопросы по Java Core

### Типы данных
1. Чем отличается `int` от `Integer`?
2. Что такое автоупаковка и автораспаковка?
3. Где хранятся примитивы, а где объекты?

### ООП
4. Четыре принципа ООП — объясни на примере.
5. Чем интерфейс отличается от абстрактного класса?
6. Что такое полиморфизм? Приведи пример.
7. Зачем нужна инкапсуляция?

### Коллекции
8. Чем `ArrayList` отличается от `LinkedList`?
9. Как работает `HashMap` под капотом?
10. Чем `Set` отличается от `List`?
11. Когда использовать `HashSet`, а когда `TreeSet`?

### Исключения
12. Иерархия исключений в Java.
13. Разница между `checked` и `unchecked` исключениями.
14. Зачем нужен `finally`?

### Многопоточность (база)
15. Чем `Thread` отличается от `Runnable`?
16. Что такое `synchronized`?
17. Что такое deadlock?

### JVM
18. Что такое Garbage Collection?
19. Разница между `==` и `.equals()`?
20. Что такое `String Pool`?

## Алгоритмы (LeetCode)

### Must-know задачи
- [ ] Two Sum (Easy)
- [ ] Reverse String (Easy)
- [ ] Valid Parentheses (Easy)
- [ ] Merge Two Sorted Lists (Easy)
- [ ] Best Time to Buy and Sell Stock (Easy)
- [ ] Contains Duplicate (Easy)
- [ ] Maximum Subarray (Easy)
- [ ] Product of Array Except Self (Medium)
- [ ] 3Sum (Medium)
- [ ] Group Anagrams (Medium)

### Структуры данных
- [ ] Реализовать Stack
- [ ] Реализовать Queue
- [ ] Реализовать LinkedList
- [ ] Бинарный поиск
- [ ] Быстрая сортировка (QuickSort)
- [ ] Сортировка слиянием (MergeSort)

## SQL

### Must-know запросы
```sql
-- Выборка
SELECT * FROM users WHERE age > 18;

-- JOIN
SELECT u.name, o.total 
FROM users u 
JOIN orders o ON u.id = o.user_id;

-- Группировка
SELECT category, COUNT(*) 
FROM products 
GROUP BY category 
HAVING COUNT(*) > 5;

-- Подзапрос
SELECT * FROM employees 
WHERE salary > (SELECT AVG(salary) FROM employees);
```

### Частые вопросы
- Чем `INNER JOIN` отличается от `LEFT JOIN`?
- Что такое индекс и зачем он нужен?
- Разница между `WHERE` и `HAVING`?
- Что такое нормализация?

## Spring Boot

### Частые вопросы
- Что такое IoC (Inversion of Control)?
- Чем `@Component` отличается от `@Service` и `@Repository`?
- Что делает `@Autowired`?
- Как работает `@RestController`?
- Что такое JPA и Hibernate?
- Разница между `@OneToOne`, `@OneToMany`, `@ManyToMany`?
- Как обрабатывать исключения в Spring?
- Что такое DTO и зачем он нужен?

## Практика live-coding

### Типовые задачи на собеседовании
1. Перевернуть строку без `StringBuilder.reverse()`
2. Проверить, является ли строка палиндромом
3. Найти первый неповторяющийся символ в строке
4. Проверить, является ли число простым
5. Найти факториал числа (итеративно и рекурсивно)
6. Реализовать FizzBuzz
7. Найти пересечение двух массивов
8. Реализовать Singleton
