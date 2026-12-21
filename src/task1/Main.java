package task1;

public class Main {

    public static void main(String[] args) {

        var cats = Cat.makeCats(10);
        Printer.print(cats);

        // А сюда добавьте код, который будет сортировать коллекцию котов
        // используйте лямбда-выражения и ссылки на методы
         cats.sort(Cat.catBreed);
         Printer.print(cats);
        cats.sort(Cat.catNameAge);
        Printer.print(cats);

        cats.removeIf(cat1 -> cat1.getColor() == Cat.Color.TABBY);
        Printer.print(cats);

        cats.removeIf(cat2 -> cat2.getName().length() == 5 );
        Printer.print(cats);





    }

}
