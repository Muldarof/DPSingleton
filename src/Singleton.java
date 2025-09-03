public class Singleton {
    //variable is static so that it's always available
    private static Singleton uniqueInstance;

    //Constructor is private so that nothing outside can instantiate this class
    private Singleton(){}
    //added synchronized for multithreaded use, each thread will have to wait it's turn
    //before entering this method.
    public static synchronized Singleton getInstance(){
        //Lazy instantiation, if the instance hasn't been created then we create it,
        //otherwise we pass through and return the instance.
        //This is how we ensure that there is only one instance created.
        if (uniqueInstance == null){
            uniqueInstance = new Singleton();
        }
        return uniqueInstance;
    }

}
