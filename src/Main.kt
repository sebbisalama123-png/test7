fun main(){
    fun Exam(marks: Int ): String {
        return when(marks) {
            in 80..100 -> "A"
            in 70..79 -> "B"
            in 60..69 -> "C"
            in 50..59 -> "D"
            in 0..49 -> "Retake"
            else -> "Invalid"
        }
    }
    println("Exams: ${Exam(12)}")
}