public class Bird extends Animal {
    @Override
    void sayVoice() {
        super.sayVoice();
        System.out.println("chik - chirik");
    }

    @Override
    public void draw() {
        System.out.println("\uD83D\uDC26");
    }
}
