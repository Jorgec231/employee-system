


    fun main() {


    }

    interface Evaluable{
        fun evaluatePerformance(){

        }
    }



    abstract class Employee(val name: String, val salary: Double){
        abstract fun work()
        abstract fun calculateAnnualBonus()

        fun details(){

        }
    }

    class Developer (name: String, salary: Double): Employee(name, salary){
        override fun calculateAnnualBonus() {
            TODO("Not yet implemented")
        }

        override fun work() {
            print("Escribe y revisa codigo")
        }
    }
    class Manager(name: String, salary: Double): Employee(name,salary){
        override fun calculateAnnualBonus() {
            TODO("Not yet implemented")
        }

        override fun work() {
            TODO("Not yet implemented")
        }
    }
    class Designer(name: String,salary: Double): Employee(name,salary){
        override fun calculateAnnualBonus() {
            TODO("Not yet implemented")
        }

        override fun work() {
            TODO("Not yet implemented")
        }

    }