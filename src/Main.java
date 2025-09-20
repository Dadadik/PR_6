import practicum.figures.*;
import practicum.animal.*;
import practicum.texla.ModelQ;

public class Main {

    public static void main(String[] args) {
        Task1();
        Task2();
        Task3();
    }

    private static void Task1() {
        System.out.println("Задание 1");
        var circle = new Circle();
        var square = new Square();
        var rectangle = new Rectangle();
        var ellipse = new Ellipse();

        circle.drawCircle();
        square.drawSquare();
        rectangle.drawRectangle();
        ellipse.drawCircle();
        ellipse.circleToEllipse();
        System.out.println();
        System.out.println("Задание 2");
    }
    private static void Task2() {
        ModelQ testCar = new ModelQ();

        System.out.println("Характеристики модели:");
        System.out.println("Ускорение: " + testCar.getAcceleration() + " км/(ч*с)");
        System.out.println("Максимальная скорость: " + testCar.getMaxSpeed() + " км/ч");
        // Символ \n позволяет оставлять пустую строку в консоли
        System.out.println("\nНачало теста!");
        System.out.println("Количество колёс: " + testCar.getWheelsNumber());

        testCar.turnTo("Север");
        System.out.println("Направление: " + testCar.getDirection());
        System.out.println("Едем на автопилоте:");
        for (int second = 0; second < 5; second++) {
            testCar.accelerateByAutopilot();
        }
        System.out.println("Скорость Q спустя 5с на автопилоте: " + testCar.getSpeed() + " км/ч");
        for (int second = 0; second < 5; second++) {
            testCar.accelerateByAutopilot();
        }
        System.out.println("Скорость Q спустя ещё 5с на автопилоте: " + testCar.getSpeed() + " км/ч");

        System.out.println("Переходим в ручной режим:");
        for (int second = 0; second < 2; second++) {
            testCar.accelerate();
        }
        System.out.println("Скорость Q спустя 2с в ручном режиме: " + testCar.getSpeed() + " км/ч");
        System.out.println("Проверяем торможение:");
        int brakingTime = 0;
        while (testCar.getSpeed() > 0) {
            testCar.brake();
            brakingTime++;
        }
        System.out.println("Время торможения до полной остановки: " + brakingTime + "c");
        System.out.println();
        System.out.println("Задание 3");
    }

    private static void Task3() {
        Dog dog = new Dog();
        Cat cat = new Cat();
        Bird bird = new Bird();
        Mouse mouse = new Mouse();
        Cow cow = new Cow();
        Frog frog = new Frog();
        Elephant elephant = new Elephant();
        Duck duck = new Duck();
        Fish fish = new Fish();
        Seal seal = new Seal();

        System.out.println("Dog goes " + dog.say());
        System.out.println("Cat goes " + cat.say());
        System.out.println("Bird goes " + bird.say());
        System.out.println("And mouse goes " + mouse.say());
        System.out.println("Cow goes " + cow.say());
        System.out.println("Frog goes " + frog.say());
        System.out.println("Elephant goes " + elephant.say());
        System.out.println("Duck goes " + duck.say());
        System.out.println("Fish goes " + fish.say());
        System.out.println("And seal goes " + seal.say());
    }
}