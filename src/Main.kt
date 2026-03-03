//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Yikyu's Item Counter 1.0")
    while (true) {
        print("Enter Item Count: ")
        val a = readln().trim()
        val count = a.toIntOrNull()
        if (count == null) {
            println("$a is not a number")
            continue
        }
        if (count < 0) {
            println("Oh cool negative items")
        }
        val s = itemCount(count)
        println(s)
    }
}

// 100 -> "1 stack, 36 items"
// 645 -> "10 stacks, 5 items"
// 128 -> "2 stacks"
// 65 -> "1 stack, 1 item"
// 34 -> "34 items"
// 27 * 64 -> "1 shulker"
// 54 * 27 * 64 -> "1 dub"
fun itemCount(items: Int): String {
    val unitList = mutableListOf<String>()
    val rest = items % 64
    val stacks = (items / 64) % 27
    val shulker = items / (27*64) % 54
    val shulkerMessage = "$shulker shulker"
    val dub = items / (54*27*64)
    val trailingItemS = if (rest == 1) "" else "s"
    val itemMessage = "$rest item$trailingItemS"
    val trailingStackS = if (stacks == 1) "" else "s"
    val trailingDubS = if (shulker == 1) "" else "s"
    val stackMessage = "$stacks stack$trailingStackS"
    val dubMessage = "$dub dub$trailingDubS"
    if (dub != 0) unitList.add(dubMessage)
    if (shulker != 0) unitList.add(shulkerMessage)
    if (stacks != 0) unitList.add(stackMessage)
    if (rest != 0) unitList.add(itemMessage)

    return unitList.joinToString()
}
