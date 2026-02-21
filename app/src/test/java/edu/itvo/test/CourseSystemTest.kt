import edu.itvo.course.*
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class CourseSystemTest {
    private lateinit var institute: Institute
    private lateinit var system: CourseSystem

    private lateinit var professor: Professor
    private lateinit var course: Course
    private lateinit var student: Student
    @Before
    fun setup() {
        institute = Institute()
        system = CourseSystem(institute)

        professor = Professor("Dr. García", "Mathematics")
        course = Course("Algebra", "MAT101", professor)
        student = Student(1, "Carlos")

        institute.addProfessor(professor)
        institute.addCourse(course)
        institute.addStudent(student)
    }

    @Test
    fun `student can enroll in course`() {
        system.enrollStudent(student, course)

        val students = institute.getStudentsByCourse(course)

        assertEquals(1, students.size)
        assertTrue(student in students)
    }

    @Test
    fun `student cannot enroll twice in same course`() {
        system.enrollStudent(student, course)

        val exception = assertThrows(IllegalStateException::class.java) {
            system.enrollStudent(student, course)
        }

        assertTrue(exception.message!!.contains("already enrolled"))
    }

    @Test
    fun `course cannot exceed 30 students`() {
        for (i in 1..30) {
            val s = Student(i, "Student $i")
            institute.addStudent(s)
            system.enrollStudent(s, course)
        }

        val extraStudent = Student(31, "Extra")
        institute.addStudent(extraStudent)

        val exception = assertThrows(IllegalStateException::class.java) {
            system.enrollStudent(extraStudent, course)
        }

        assertTrue(exception.message!!.contains("full"))
    }

    @Test
    fun `show courses by student`() {
        system.enrollStudent(student, course)

        val courses = institute.getCoursesByStudent(student)

        assertEquals(1, courses.size)
        assertTrue(course in courses)
    }

    @Test
    fun `show students by course`() {
        system.enrollStudent(student, course)

        val students = institute.getStudentsByCourse(course)

        assertEquals(1, students.size)
        assertEquals(student, students.first())
    }
}