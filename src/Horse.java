public class Horse extends Animal implements Drawable {

    @Override
    public void draw() {
        System.out.println("\uD83D\uDC0E");
    }

    @Override
    void sayVoice() {
        super.sayVoice();
        System.out.println("igo - go");
    }
}
