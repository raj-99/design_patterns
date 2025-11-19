package desgin_patterns.prototypeAndRegistry;

public class IntelligentStudent extends Student {

    // private String specialisation;
    private int iq;

    protected IntelligentStudent(IntelligentStudent intelligentStudent) {
        super(intelligentStudent);
        this.iq = intelligentStudent.iq;
    }

    @Override
    public IntelligentStudent clone() {
        return new IntelligentStudent(this);
    }

}
