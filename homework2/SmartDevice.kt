// 父类：智能设备（被继承的基类，必须用 open 修饰才能被继承）
open class SmartDevice(val name: String, val category: String) {
    var deviceStatus = "online"

    open fun turnOn() {
        deviceStatus = "on"
        println("$name 已开启，当前状态：$deviceStatus")
    }

    open fun turnOff() {
        deviceStatus = "off"
        println("$name 已关闭，当前状态：$deviceStatus")
    }
}

// 子类：智能灯泡（继承 SmartDevice）
class SmartLight(deviceName: String, deviceCategory: String) : 
    SmartDevice(name = deviceName, category = deviceCategory) {

    // 子类独有属性：亮度
    var brightness = 50
        set(value) {
            if (value in 0..100) {
                field = value
                println("亮度已调整为 $value%")
            } else {
                println("亮度设置无效，需在 0-100 之间")
            }
        }

    // 重写父类的 turnOn 方法
    override fun turnOn() {
        super.turnOn() // 调用父类的实现
        brightness = 100 // 开启时默认亮度拉满
    }

    fun adjustBrightness(level: Int) {
        brightness = level
    }
}

// 子类：智能音箱（继承 SmartDevice）
class SmartSpeaker(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {

    // 子类独有属性：音量
    var volume = 30
        set(value) {
            if (value in 0..100) {
                field = value
                println("音量已调整为 $value%")
            } else {
                println("音量设置无效，需在 0-100 之间")
            }
        }

    // 重写父类的 turnOff 方法
    override fun turnOff() {
        volume = 0 // 关闭时音量归零
        super.turnOff()
    }

    fun adjustVolume(level: Int) {
        volume = level
    }
}

// 主函数：运行测试
fun main() {
    // 创建子类对象
    val bedroomLight = SmartLight("卧室智能灯泡", "照明设备")
    val livingRoomSpeaker = SmartSpeaker("客厅智能音箱", "音频设备")

    // 调用父类和子类方法
    bedroomLight.turnOn()
    bedroomLight.adjustBrightness(70)
    bedroomLight.turnOff()

    println("------------------------")

    livingRoomSpeaker.turnOn()
    livingRoomSpeaker.adjustVolume(50)
    livingRoomSpeaker.turnOff()
}