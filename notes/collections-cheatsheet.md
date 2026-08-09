# 📦 Шпаргалка по коллекциям Java

## Иерархия коллекций

```
Iterable
  └── Collection
        ├── List (упорядоченный, дубликаты разрешены)
        │     ├── ArrayList
        │     └── LinkedList
        ├── Set (уникальные элементы)
        │     ├── HashSet
        │     ├── LinkedHashSet
        │     └── TreeSet
        └── Queue (FIFO)
              ├── LinkedList
              └── PriorityQueue

Map (ключ-значение)
  ├── HashMap
  ├── LinkedHashMap
  └── TreeMap
```

## List

| Реализация | Внутренняя структура | Добавление | Поиск по индексу | Удаление |
|------------|---------------------|------------|------------------|----------|
| `ArrayList` | Динамический массив | O(1)* / O(n) | O(1) | O(n) |
| `LinkedList` | Двусвязный список | O(1) | O(n) | O(1)* |

*амортизированно

```java
List<String> list = new ArrayList<>();
list.add("Java");
list.get(0);        // "Java"
list.remove(0);     // удалить по индексу
list.contains("Java"); // true/false
```

## Set

| Реализация | Упорядоченность | Внутренняя структура | Сложность операций |
|------------|----------------|---------------------|-------------------|
| `HashSet` | Нет | HashMap | O(1) |
| `LinkedHashSet` | Порядок вставки | LinkedHashMap | O(1) |
| `TreeSet` | Сортировка (natural/comparator) | Красно-чёрное дерево | O(log n) |

```java
Set<Integer> set = new HashSet<>();
set.add(1);
set.add(1);  // проигнорируется (дубликат)
set.contains(1); // true
```

## Map

| Реализация | Упорядоченность | Сложность |
|------------|----------------|-----------|
| `HashMap` | Нет | O(1) |
| `LinkedHashMap` | Порядок вставки | O(1) |
| `TreeMap` | Сортировка по ключу | O(log n) |

```java
Map<String, Integer> map = new HashMap<>();
map.put("Alice", 25);
map.get("Alice");        // 25
map.containsKey("Alice"); // true
map.keySet();            // все ключи
map.values();            // все значения
```

## Как работает HashMap

1. Вычисляется `hashCode()` ключа
2. `hashCode` преобразуется в индекс массива (бакета)
3. Если коллизия — элементы хранятся в связном списке/дереве
4. При load factor > 0.75 — происходит resize (удвоение)

## Stream API (основные операции)

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

// Фильтрация
numbers.stream()
       .filter(n -> n > 2)
       .collect(Collectors.toList());  // [3, 4, 5]

// Преобразование
numbers.stream()
       .map(n -> n * 2)
       .collect(Collectors.toList());  // [2, 4, 6, 8, 10]

// Сортировка
numbers.stream()
       .sorted(Comparator.reverseOrder())
       .collect(Collectors.toList());  // [5, 4, 3, 2, 1]

// Группировка
List<String> names = Arrays.asList("Alice", "Anna", "Bob");
Map<Character, List<String>> grouped = names.stream()
    .collect(Collectors.groupingBy(s -> s.charAt(0)));
// {A=[Alice, Anna], B=[Bob]}

// Reduce
int sum = numbers.stream()
    .reduce(0, Integer::sum);  // 15
```

## Когда что использовать

| Задача | Коллекция |
|--------|-----------|
| Простой список с доступом по индексу | `ArrayList` |
| Частые вставки/удаления в начале/середине | `LinkedList` |
| Уникальные элементы, порядок не важен | `HashSet` |
| Уникальные элементы, сохранить порядок | `LinkedHashSet` |
| Уникальные элементы, отсортированные | `TreeSet` |
| Ключ-значение, быстрый доступ | `HashMap` |
| Ключ-значение, сохранить порядок вставки | `LinkedHashMap` |
| Ключ-значение, отсортированные по ключу | `TreeMap` |
| Очередь FIFO | `LinkedList` или `ArrayDeque` |
| Очередь с приоритетом | `PriorityQueue` |
