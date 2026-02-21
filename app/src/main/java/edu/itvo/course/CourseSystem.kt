package edu.itvo.course
class CourseSystem(
    private val institute: Institute
) {
    private val MAX_STUDENTS = 30
    fun enrollStudent(student: Student, course: Course) {
        val currentStudents = institute.getStudentsByCourse(course)
        // Curso lleno
        if (currentStudents.size >= MAX_STUDENTS) {
            error("Course ${course.name} is full")
        }
        // Estudiante ya inscrito
        if (currentStudents.contains(student)) {
            error("Student ${student.name} already enrolled in ${course.name}")
        }
        institute.addEnrollment(
            Enrollment(
                student = student,
                course = course
            )
        )
    }
}