package desgin_patterns.prototypeAndRegistry;

public class Client {

    public static void main(String[] args) {
        Student ogStudentNov = new Student();
        ogStudentNov.setBatch("Nov2025");
        ogStudentNov.setAverageBatchPsp(10.55);

        // Student copyStudentNov =  ogStudentNov.clone();
        try {
            StudentRegistry.registerStudent("Nov2025", ogStudentNov);

            for(int i=0;i<5;i++){
               Student studentClone =  StudentRegistry
                    .getStudentTemplate("Student_Nov_2025").clone();
                  // Student studentClone = ogStudent.clone();
               studentClone.setAge(10);
               studentClone.setName("Input fromName");
               
               Database.setDatabase(studentClone);
            }
        } catch (Exception ex) {
            System.out.println("Exception registering student: " + ex.getMessage());
        }

    }
}
