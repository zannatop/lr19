// Определяем перечисление Size для размеров одежды
enum Size {
    XXS(32) { // Специальный размер XXS с описанием
        public String getDescription() {
            return "Детский размер"; // Описание для размера XXS
        }
    },
    XS(34), // Размер XS без специального описания
    S(36),  // Размер S без специального описания
    M(38),  // Размер M без специального описания
    L(40);  // Размер L без специального описания

    private final int euroSize; // Хранит размер в европейской системе

    // Конструктор для инициализации euroSize
    Size(int euroSize) {
        this.euroSize = euroSize;
    }

    // Метод для получения значения euroSize
    public int geteuroSize() {
        return euroSize;
    }

    // Метод для получения описания размера (по умолчанию)
    public String getDescription() {
        return "Взрослый размер"; // Описание по умолчанию для всех размеров, кроме XXS
    }
}

// Интерфейс для мужской одежды
interface Mens {
    void dressMan(); // Метод для одевания мужчин
}

// Интерфейс для женской одежды
interface Womens {
    void dressWoman(); // Метод для одевания женщин
}

// Абстрактный класс Clothing, представляющий общие характеристики одежды
abstract class Clothing {
    protected Size size; // Размер одежды
    protected double price; // Цена одежды
    protected String color; // Цвет одежды

    // Конструктор для инициализации свойств одежды
    public Clothing(Size size, double price, String color) {
        this.size = size;
        this.price = price;
        this.color = color;
    }

    // Геттеры для доступа к свойствам
    public Size getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }

    public String getColor() {
        return color;
    }
}

// Класс TShirt, представляющий футболку, реализует интерфейсы Mens и Womens
class TShirt extends Clothing implements Mens, Womens {

    public TShirt(Size size, double price, String color) {
        super(size, price, color); // Вызываем конструктор родительского класса
    }

    @Override
    public void dressMan() {
        // Реализация метода для одевания мужчины в футболку
        System.out.println("Одеваем мужчину в футболку: " + size + ", цена: " + price + ", цвет: " + color);
    }

    @Override
    public void dressWoman() {
        // Реализация метода для одевания женщины в футболку
        System.out.println("Одеваем женщину в футболку: " + size + ", цена: " + price + ", цвет: " + color);
    }
}

// Класс Pants, представляющий штаны, реализует интерфейсы Mens и Womens
class Pants extends Clothing implements Mens, Womens {

    public Pants(Size size, double price, String color) {
        super(size, price, color); // Вызываем конструктор родительского класса
    }

    @Override
    public void dressMan() {
        // Реализация метода для одевания мужчины в штаны
        System.out.println("Одеваем мужчину в штаны: " + size + ", цена: " + price + ", цвет: " + color);
    }

    @Override
    public void dressWoman() {
        // Реализация метода для одевания женщины в штаны
        System.out.println("Одеваем женщину в штаны: " + size + ", цена: " + price + ", цвет: " + color);
    }
}

// Класс Skirt, представляющий юбку, реализует только интерфейс Womens
class Skirt extends Clothing implements Womens {

    public Skirt(Size size, double price, String color) {
        super(size, price, color); // Вызываем конструктор родительского класса
    }

    @Override
    public void dressWoman() {
        // Реализация метода для одевания женщины в юбку
        System.out.println("Одеваем женщину в юбку: " + size + ", цена: " + price + ", цвет: " + color);
    }
}

// Класс Tie, представляющий галстук, реализует только интерфейс Mens
class Tie extends Clothing implements Mens {

    public Tie(Size size, double price, String color) {
        super(size, price, color); // Вызываем конструктор родительского класса
    }

    @Override
    public void dressMan() {
        // Реализация метода для одевания мужчины в галстук
        System.out.println("Одеваем мужчину в галстук: " + size + ", цена: " + price + ", цвет: " + color);
    }
}

// Класс Atelier, представляющий ателье для одевания людей
class Atelier {

    // Метод для одевания женщин из массива одежды
    public void dressWomen(Clothing[] clothes) {
        for (Clothing clothing : clothes) { // Проходим по всем предметам одежды
            if (clothing instanceof Womens) { // Проверяем, является ли одежда женской
                ((Womens) clothing).dressWoman(); // Вызываем метод одевания женщины
            }
        }
    }

    // Метод для одевания мужчин из массива одежды
    public void dressMen(Clothing[] clothes) {
        for (Clothing clothing : clothes) { // Проходим по всем предметам одежды
            if (clothing instanceof Mens) { // Проверяем, является ли одежда мужской
                ((Mens) clothing).dressMan(); // Вызываем метод одевания мужчины
            }
        }
    }
}

// Главный класс для запуска программы
public class Main {

    public static void main(String[] args) {

        // Создаем массив одежды с различными предметами одежды и их характеристиками
        Clothing[] clothes = new Clothing[]{
                new TShirt(Size.M, 3500, "Синий"), // Футболка размера M
                new Pants(Size.L, 5500, "Черные"), // Штаны размера L
                new Skirt(Size.S, 2300, "Красная"), // Юбка размера S
                new Tie(Size.M, 1500, "Серый")     // Галстук размера M
        };

        Atelier atelier = new Atelier(); // Создаем объект ателье

        System.out.println("Одеть женщин:");
        atelier.dressWomen(clothes); // Одеваем женщин

        System.out.println("Одеть мужчин:");
        atelier.dressMen(clothes); // Одеваем мужчин
    }
}