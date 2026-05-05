fun main() {
    val score = 85
    // when 表达式实现成绩评级
    val level = when {
        score >= 90 -> "优秀"
        score >= 80 -> "良好"
        score >= 70 -> "中等"
        score >= 60 -> "及格"
        else -> "不及格"
    }
    println("分数：$score，等级：$level")
}