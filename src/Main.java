//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Horse horse = new Horse();
//        horse.draw();
//        horse.sayVoice();

        Bird bird = new Bird();
//        bird.draw();
//        bird.sayVoice();

        Drawable[] drawables = {horse, bird, new Dog(), new Lion(), new Snakes()};
        for (int i = 0; i < drawables.length; i++) {
            if (drawables[i] instanceof Animal) {
                ((Animal) drawables[i]).sayVoice();
            } else System.out.println("error");
        }

//        Drawable[] drawables = {horse, new Dog(), new Rockets()};
//        for (int i = 0; i < drawables.length; i++) {
//            if (drawables[i] instanceof Animal) {
//                ((Animal) drawables[i]).sayVoice();
//            }
//        }

    }
}