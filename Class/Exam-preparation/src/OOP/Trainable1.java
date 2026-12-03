package OOP;

interface Trainable1 {
    int MAX_TRAINING_HOURS = 40;
    int TRAINING_DURATION = 5;
    void train();

    default void showTrainingInfo(){
        System.out.println("Training is available");
    }

    static int getTrainingDuration(){
        return TRAINING_DURATION;
    }
}