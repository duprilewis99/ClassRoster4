package com.mthree.classroster.dao;

import com.mthree.classroster.dto.Student;

import java.io.*;
import java.util.*;

public class ClassRosterDaoImpl implements ClassRosterDao {
public final String ROSTER_FILE ;
public static final String  DELIMITER = "::";

public ClassRosterDaoImpl(){
    ROSTER_FILE = "roster.txt";
}

public ClassRosterDaoImpl(String rosterTextFile){
   ROSTER_FILE= rosterTextFile;
}
    private Map<String, Student> students = new HashMap<>();

    @Override
    public Student addStudent(String studdentId, Student student) throws ClassRosterPersistenceException {
        loadRoster();
        Student prevStudent =students.put(studdentId,student);
        writeRoster();
        return prevStudent;
    }

    @Override
    public List<Student> getAllStudents() throws ClassRosterPersistenceException {
        loadRoster();
        return new ArrayList<Student>(students.values());
    }

    @Override
    public Student getStudent(String studentId) throws ClassRosterPersistenceException {
        loadRoster();
        return students.get(studentId);
    }

    @Override
    public Student removeStudent(String studentId) throws ClassRosterPersistenceException {
        loadRoster();
       Student removeStudent = students.remove(studentId);
       writeRoster();
        return removeStudent;
    }


    private Student unmarshllStudent(String studentAsText){
        String[] studentTokens = studentAsText.split(DELIMITER);


        String studentId = studentTokens[0];

        Student studentFromFile = new Student(studentId);

        studentFromFile.setFirstName(studentTokens[1]);
        studentFromFile.setLastName(studentTokens[2]);
        studentFromFile.setCohort(studentTokens[3]);
        return studentFromFile;
    }


    public void loadRoster() throws ClassRosterPersistenceException {
        Scanner scanner;

        try{
            scanner = new Scanner(
                    new BufferedReader(
                            new FileReader(ROSTER_FILE)
                    ));
        }catch( FileNotFoundException e){
            throw new ClassRosterPersistenceException(
                    "-_- Could not load roster into memory",e);}

        String currentLine;
        Student currentStudent;

        while (scanner.hasNextLine()){
            currentLine = scanner.nextLine();
            currentStudent = unmarshllStudent(currentLine);

            students.put(currentStudent.getStudentId(), currentStudent);
        }
        scanner.close();
    }


    private String marshallStudent(Student aStudent){

        String studentAsText = aStudent.getStudentId() + DELIMITER;
        studentAsText += aStudent.getFirstName() + DELIMITER;
        studentAsText += aStudent.getLastName() + DELIMITER;
        studentAsText += aStudent.getCohort() ;

        return studentAsText;
    }


    private void writeRoster() throws ClassRosterPersistenceException {
        PrintWriter out;

        try {
            out = new PrintWriter( new FileWriter(ROSTER_FILE));
        } catch (IOException e){
            throw new ClassRosterPersistenceException("Could not save student data", e);
        }
        String studentAsText;
        List<Student> studentList = this.getAllStudents();
        for( Student currentStudent : studentList){
            studentAsText = marshallStudent(currentStudent);

            out.println(studentAsText);
            out.flush();
        }
        out.close();
    }
}
