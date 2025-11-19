package desgin_patterns.prototypeAndRegistry;

public class Student implements Prototype<Student> {

    private String name;
    private int age;
    private double psp;
    private String univName;
    private String batchName;
    private long id;
    private int gradYear;
    private String phoneNo;
    private double averageBatchPsp;

    // public Student(String name, int age, double psp, String univName, String batchName, long id, int gradYear,
    //         String phoneNo) {
    //     this.name = name;
    //     this.age = age;
    //     this.psp = psp;
    //     this.univName = univName;
    //     this.batchName = batchName;
    //     this.id = id;
    //     this.gradYear = gradYear;
    //     this.phoneNo = phoneNo;
    // }

    public Student() {
    }

    protected Student(Student student) {
        this.name = student.name;
        this.age = student.age;
        this.psp = student.psp;
        this.univName = student.univName;
        this.batchName = student.batchName;
        this.id = student.id;
        this.gradYear = student.gradYear;
        this.phoneNo = student.phoneNo;
    }

    @Override
    public Student clone() {
        return new Student(this);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getPsp() {
        return psp;
    }

    public void setPsp(double psp) {
        this.psp = psp;
    }

    public String getUnivName() {
        return univName;
    }

    public void setUnivName(String univName) {
        this.univName = univName;
    }

    public String getBatchName() {
        return batchName;
    }

    public void setBatch(String batchName) {
        this.batchName = batchName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getGradYear() {
        return gradYear;
    }

    public void setGradYear(int gradYear) {
        this.gradYear = gradYear;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public void setAverageBatchPsp(double averageBatchPsp) {
        this.averageBatchPsp = averageBatchPsp;
    }

    public double getAverageBatchPsp() {
        return averageBatchPsp;
    }

}
