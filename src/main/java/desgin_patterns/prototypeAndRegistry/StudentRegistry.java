package desgin_patterns.prototypeAndRegistry;

import java.util.HashMap;
import java.util.Map;

public class StudentRegistry {
    private static Map<String, Student> studentRegistryMap = new HashMap<>();

    public static void registerStudent(String keyString, Student value) throws Exception {
        if(!studentRegistryMap.containsKey(keyString)) {
            studentRegistryMap.put(keyString, value);
        }
        throw new Exception("Student already registered with key: " + keyString);
    }

    public static Student getStudentTemplate(String keyString) throws Exception {
        if(studentRegistryMap.containsKey(keyString)) {
            //return studentRegistryMap.get(keyString).clone();
            return studentRegistryMap.get(keyString);
        }
        throw new Exception("No student found with key: " + keyString);
    }
}
