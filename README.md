# MatrixMoreVIew

Библиотека для работы с двумерной таблицей произвольных типов (`Matrix<T>`), её срезами и «живыми» представлениями (
`Row`, `Col`, `Cell`, `Table`), которые делегируют все операции исходной матрице. Никаких копий данных между матрицей и
её view-объектами: изменение через `Row`/`Col`/`Cell`/`Table` сразу отражается в `Matrix`.

## Методы

| Функция                 | Аргументы                                                          | Что делает                                                                                       | Класс         |
|-------------------------|--------------------------------------------------------------------|--------------------------------------------------------------------------------------------------|---------------|
| `Matrix`                | `int row, int col`                                                 | Конструктор: создаёт пустую матрицу `row × col`                                                  | Matrix        |
| `Matrix`                | `Matrix<T> other`                                                  | Конструктор копирования (глубокая копия структуры, shallow-копия элементов)                      | Matrix        |
| `getRow`                | —                                                                  | Возвращает число строк                                                                           | Matrix        |
| `getCol`                | —                                                                  | Возвращает число столбцов                                                                        | Matrix        |
| `setRow`                | `int newRow`                                                       | Меняет число строк с сохранением старых данных                                                   | Matrix        |
| `setCol`                | `int newCol`                                                       | Меняет число столбцов с сохранением старых данных                                                | Matrix        |
| `getMatrix`             | —                                                                  | Возвращает внутренний массив `T[][]` (protected)                                                 | Matrix        |
| `isOutOfBounds`         | `int r, int c`                                                     | Проверяет выход индекса за границы (private)                                                     | Matrix        |
| `getValue`              | `int r, int c`                                                     | Значение ячейки или `null` при выходе за границы                                                 | Matrix        |
| `setValue`              | `int r, int c, T value`                                            | Записывает значение; бросает `IndexOutOfBoundsException`                                         | Matrix        |
| `getRow`                | `int idx`                                                          | Возвращает живое представление `Row<T>` строки                                                   | Matrix        |
| `getColumn`             | `int idx`                                                          | Возвращает живое представление `Col<T>` столбца                                                  | Matrix        |
| `getCell`               | `int r, int c`                                                     | Возвращает живое представление `Cell<T>` ячейки                                                  | Matrix        |
| `rowValues`             | `int r`                                                            | Возвращает `List<T>` — копию значений строки                                                     | Matrix        |
| `colValues`             | `int c`                                                            | Возвращает `List<T>` — копию значений столбца                                                    | Matrix        |
| `getRows`               | `int fromInclusive, int toExclusive`                               | Подматрица из строк `[from, to)`                                                                 | Matrix        |
| `getColumns`            | `int fromInclusive, int toExclusive`                               | Подматрица из столбцов `[from, to)`                                                              | Matrix        |
| `subMatrix`             | `int rowFrom, int rowTo, int colFrom, int colTo`                   | Возвращает независимую подматрицу-копию (полуинтервалы)                                          | Matrix        |
| `findRowsByColumnValue` | `int c, T value`                                                   | Индексы строк, где в столбце `c` стоит `value` (через `Objects.equals`)                          | Matrix        |
| `findColumnsByRowValue` | `int r, T value`                                                   | Индексы столбцов, где в строке `r` стоит `value`                                                 | Matrix        |
| `sortByColumn`          | `int c, Comparator<? super T> cmp`                                 | Сортирует строки целиком по значению в столбце `c` с заданным компаратором                       | Matrix        |
| `sortByColumn`          | `int c, boolean ascending`                                         | То же с `compareValues` и направлением                                                           | Matrix        |
| `sortByRow`             | `int r, Comparator<? super T> cmp`                                 | Сортирует столбцы целиком по значению в строке `r` с заданным компаратором                       | Matrix        |
| `sortByRow`             | `int r, boolean ascending`                                         | То же с `compareValues` и направлением                                                           | Matrix        |
| `compareValues`         | `Object a, Object b`                                               | Универсальное сравнение (static): Number / String / Comparable / fallback по классу и `toString` | Matrix        |
| `groupRowsByColumn`     | `int c`                                                            | `Map<T, List<Integer>>` — группы строк по значению в столбце `c`                                 | Matrix        |
| `groupColumnsByRow`     | `int r`                                                            | `Map<T, List<Integer>>` — группы столбцов по значению в строке `r`                               | Matrix        |
| `getTable`              | `int torow, int tocol, int fromrow, int fromcol`                   | Возвращает `Table<T>` — живое представление прямоугольного участка                               | Matrix        |
| `toString`              | —                                                                  | Форматированная таблица через `MatrixPrinter`                                                    | Matrix        |
| `Row`                   | `Matrix<T> matrix, int row`                                        | Конструктор: живое представление строки                                                          | Row           |
| `size`                  | —                                                                  | Длина строки (= число столбцов матрицы)                                                          | Row           |
| `getValue`              | `int idx`                                                          | Значение по индексу                                                                              | Row           |
| `setValue`              | `int idx, T v`                                                     | Записывает значение в матрицу                                                                    | Row           |
| `getCell`               | `int i`                                                            | Возвращает `Cell<T>` для ячейки строки                                                           | Row           |
| `toList`                | —                                                                  | Возвращает `List<T>` — копию строки                                                              | Row           |
| `check`                 | `int idx`                                                          | Проверка границ (private)                                                                        | Row           |
| `move`                  | `int idx, boolean left_or_right`                                   | Свап столбца `idx` с соседом (влево/вправо) во всей матрице; на краю — no-op                     | Row           |
| `sort`                  | —                                                                  | Сортирует матрицу по этой строке по возрастанию (`compareValues`)                                | Row           |
| `sort`                  | `Comparator<? super T> cmp`                                        | Сортирует матрицу по этой строке с компаратором                                                  | Row           |
| `swapCols`              | `int c1, int c2`                                                   | Свап двух столбцов целиком (private)                                                             | Row           |
| `toString`              | —                                                                  | Строковое представление `[a, b, c]`                                                              | Row           |
| `Col`                   | `Matrix<T> matrix, int col`                                        | Конструктор: живое представление столбца                                                         | Col           |
| `size`                  | —                                                                  | Длина столбца (= число строк матрицы)                                                            | Col           |
| `getValue`              | `int idx`                                                          | Значение по индексу                                                                              | Col           |
| `setValue`              | `int idx, T v`                                                     | Записывает значение в матрицу                                                                    | Col           |
| `getCell`               | `int i`                                                            | Возвращает `Cell<T>` для ячейки столбца                                                          | Col           |
| `toList`                | —                                                                  | Возвращает `List<T>` — копию столбца                                                             | Col           |
| `check`                 | `int idx`                                                          | Проверка границ (private)                                                                        | Col           |
| `move`                  | `int idx, boolean up_or_down`                                      | Свап строки `idx` с соседом (вверх/вниз) во всей матрице; на краю — no-op                        | Col           |
| `sort`                  | —                                                                  | Сортирует матрицу по этому столбцу по возрастанию                                                | Col           |
| `sort`                  | `Comparator<? super T> cmp`                                        | Сортирует матрицу по этому столбцу с компаратором                                                | Col           |
| `swapRows`              | `int r1, int r2`                                                   | Свап двух строк целиком (private)                                                                | Col           |
| `toString`              | —                                                                  | Строковое представление `[a, b, c]`                                                              | Col           |
| `Cell`                  | `Matrix<T> matrix, int row, int col`                               | Конструктор: живое представление ячейки                                                          | Cell          |
| `checkRow`              | `int r`                                                            | Проверка границ строки (private)                                                                 | Cell          |
| `checkCol`              | `int c`                                                            | Проверка границ столбца (private)                                                                | Cell          |
| `getValue`              | —                                                                  | Значение ячейки                                                                                  | Cell          |
| `setValue`              | `T value`                                                          | Записывает значение                                                                              | Cell          |
| `getRow`                | —                                                                  | Текущая строка «курсора»                                                                         | Cell          |
| `getCol`                | —                                                                  | Текущий столбец «курсора»                                                                        | Cell          |
| `setRow`                | `int newRow`                                                       | Перемещает курсор на новую строку (данные не трогает)                                            | Cell          |
| `setCol`                | `int newCol`                                                       | Перемещает курсор на новый столбец (данные не трогает)                                           | Cell          |
| `move`                  | `int newRow, int newCol`                                           | Свап значений двух ячеек; `Cell` следует за своим содержимым                                     | Cell          |
| `moveRow`               | `boolean up`                                                       | Свап с соседом по вертикали; на краю — no-op                                                     | Cell          |
| `moveCol`               | `boolean left`                                                     | Свап с соседом по горизонтали; на краю — no-op                                                   | Cell          |
| `toString`              | —                                                                  | `Cell(r,c)=value`                                                                                | Cell          |
| `MatrixTable`           | `Matrix<T> matrix, int torow, int tocol, int fromrow, int fromcol` | Конструктор: живое представление участка `[torow..fromrow] × [tocol..fromcol]`                   | MatrixTable   |
| `getHeight`             | —                                                                  | Высота участка                                                                                   | MatrixTable   |
| `getWidth`              | —                                                                  | Ширина участка                                                                                   | MatrixTable   |
| `getRow`                | —                                                                  | Верхняя граница участка                                                                          | MatrixTable   |
| `getCol`                | —                                                                  | Левая граница участка                                                                            | MatrixTable   |
| `getStartRow`           | —                                                                  | Верхняя граница участка                                                                          | MatrixTable   |
| `getStartCol`           | —                                                                  | Левая граница участка                                                                            | MatrixTable   |
| `getEndRow`             | —                                                                  | Нижняя граница участка                                                                           | MatrixTable   |
| `getEndCol`             | —                                                                  | Правая граница участка                                                                           | MatrixTable   |
| `setRow`                | `int newStartRow`                                                  | Сдвигает окно просмотра по строкам с сохранением высоты (данные не трогает)                      | MatrixTable   |
| `setCol`                | `int newStartCol`                                                  | Сдвигает окно просмотра по столбцам с сохранением ширины                                         | MatrixTable   |
| `getValue`              | `int localRow, int localCol`                                       | Значение по локальным координатам (0-indexed)                                                    | MatrixTable   |
| `setValue`              | `int localRow, int localCol, T value`                              | Записывает значение по локальным координатам                                                     | MatrixTable   |
| `checkLocal`            | `int r, int c`                                                     | Проверка границ локальных координат (private)                                                    | MatrixTable   |
| `move`                  | `int posrow, int poscol`                                           | Свап содержимого участка с таким же по размеру в `(posrow, poscol)`; окно следует за содержимым  | MatrixTable   |
| `getMatrix`             | —                                                                  | Возвращает ссылку на родительскую `Matrix<T>`                                                    | MatrixTable   |
| `toMatrix`              | —                                                                  | Возвращает независимую копию участка (через `Matrix.subMatrix`)                                  | MatrixTable   |
| `toString`              | —                                                                  | Форматированный вывод участка (шапка + строки)                                                   | MatrixTable   |
| `buildTable`            | `Matrix<?> matrix`                                                 | Формирует строку с шапкой, индексами строк/столбцов и разделителями                              | MatrixPrinter |

**Интерфейсы `AbstractCell<T>`, `AbstractRow<T>`, `AbstractCol<T>`, `Table<T>`** содержат объявления методов, полностью
реализованных в соответствующих классах — повторно не перечислены, чтобы не дублировать таблицу. `MatrixTable<T>`
реализует `Table<T>`; `Row<T>` / `Col<T>` — `AbstractRow<T>` / `AbstractCol<T>`; `Cell<T>` — `AbstractCell<T>`.

## Краткое описание

`MatrixMoreVIew` — учебная библиотека табличных данных на дженериках. Базовая сущность — `Matrix<T>`: массив `T[][]` с
типобезопасным доступом, изменяемыми размерами (`setRow` / `setCol`), выборкой (`subMatrix`, `rowValues`, `colValues`),
поиском (`findRowsByColumnValue`, `findColumnsByRowValue`), сортировкой и группировкой — по любой оси, по любому
столбцу / строке.

Поверх матрицы — четыре **view-класса**, которые не копируют данные, а ссылаются на `Matrix<T>` и её координаты:

- **`Row<T>` / `Col<T>`** — строка или столбец как «живой» список. `move(idx, dir)` свапает **целые** строки/столбцы во
  всей матрице, поэтому соседние столбцы не «отрываются» от данных. `sort()` сортирует матрицу по этой линии.
- **`Cell<T>`** — одна ячейка-курсор. `setRow` / `setCol` двигают «где я смотрю» без изменения данных;
  `move(newRow, newCol)` — атомарный свап двух ячеек, курсор следует за содержимым.
- **`Table<T>`** — прямоугольный участок. `move(posrow, poscol)` меняет местами содержимое участка и такого же по
  размеру региона с левым верхним углом в `(posrow, poscol)`; `setRow` / `setCol` сдвигают только окно просмотра, не
  данные; `toMatrix()` отдаёт независимую копию.

Тип `T` может быть любым (`Matrix<Object>` для смешанных таблиц, `Matrix<Integer>` для чисел, `Matrix<String>` для
строк). Для `Matrix<Object>` методы сортировки с булевым флагом используют `compareValues`, который корректно
обрабатывает `Number`, `String`, `Comparable`, `null` и смешанные типы. Для `Matrix<Integer>` предпочтительнее
перегрузки с `Comparator<? super T>` — типобезопасно и без runtime-проверок.

## Основные функции

- **Дженерики повсюду** — `Matrix<T>`, `Row<T>`, `Col<T>`, `Cell<T>`, `Table<T>`; компилятор ловит несовпадение типов (
  `Matrix<Integer>.setValue(0, 0, "abc")` не скомпилируется).
- **Живые представления** — `Row` / `Col` / `Cell` / `Table` ссылаются на `Matrix<T>`, а не копируют её; изменения сразу
  видны в исходной матрице.
- **Согласованная сортировка** — `sortByColumn` / `sortByRow` двигают **целые** строки/столбцы, поэтому таблица остаётся
  осмысленной; перегрузки с `Comparator` и с булевым флагом.
- **Универсальное сравнение** — `compareValues` понимает числа, строки, `Comparable` и fallback; поддерживает `null` (в
  конец при `ascending`).
- **Поиск и группировка** — `find*` возвращает `List<Integer>`, `group*` — `LinkedHashMap` (порядок первого появления),
  обе корректны с `null`.
- **Срезы и копии** — `subMatrix`, `getRows`, `getColumns`, `toMatrix` возвращают независимые матрицы; `rowValues`,
  `colValues`, `toList` — независимые `List<T>`.
- **Свап-перемещения** — `Row.move` / `Col.move` (целые линии), `Cell.move` (одна ячейка), `Table.move` (прямоугольник);
  на краях — no-op, при перекрытии регионов `Table.move` бросает `IllegalStateException`.
- **Красивый вывод** — `MatrixPrinter` строит таблицу с шапкой индексов столбцов, индексами строк слева, выравниванием
  чисел вправо, строк влево; `Matrix.toString()` делегирует принтеру.
- **Консольный интерфейс** — `Main` реализует меню с командами 0–14 (просмотр, ввод/вывод ячеек, сортировки,
  группировки, поиск, подматрица, `Table.move`, изменение размеров, сброс демо-данных).