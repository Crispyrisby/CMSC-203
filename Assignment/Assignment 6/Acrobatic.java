package BobsCircus;

public class Acrobatic extends Person {
	private String job;
    private String imagePath;
    
    public Acrobatic(String name, int age, int yearsWorked, String job, String imagePath) {
    	   super(name, age, yearsWorked, job, imagePath);
           this.job = job;
           this.imagePath = imagePath;
        }
    public String getJob() {
        return job;
    }

    public String getImagePath() {
        return imagePath;
    }
    
    @Override
    public String toString() {
        return "Acrobatic - " + super.toString();
    }
}