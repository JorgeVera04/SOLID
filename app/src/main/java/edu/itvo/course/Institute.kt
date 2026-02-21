package edu.itvo.course
class Institute {
    private val courses = mutableListOf<Course>()
    private val professors = mutableListOf<Professor>()
    private val students = mutableListOf<Student>()
    private val enrollments = mutableListOf<Enrollment>()
    fun addCourse(course: Course) = courses.add(course)
    fun addProfessor(professor: Professor) = professors.add(professor)
    fun addStudent(student: Student) = students.add(student)
    fun addEnrollment(enrollment: Enrollment) = enrollments.add(enrollment)
    fun getCourses(): List<Course> = courses.toList()
    fun getStudents(): List<Student> = students.toList()
    fun getEnrollments(): List<Enrollment> = enrollments.toList()
    fun getStudentsByCourse(course: Course): List<Student> =
        enrollments.filter { it.course == course }
            .map { it.student }
    fun getCoursesByStudent(student: Student): List<Course> =
        enrollments.filter { it.student == student }
            .map { it.course } }