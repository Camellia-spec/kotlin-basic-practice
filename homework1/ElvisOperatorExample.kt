fun main() {
    // 可空类型变量
    val username: String? = null
    // ?: 规则：左边为null，返回右边值
    val result = username ?: "匿名用户"
    println("欢迎你：$result")
}