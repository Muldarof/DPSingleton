public class EagerSingleton {
    //eager instantiation instead of lazy
    //eager helps with performance if getInstance is being hammered by your codebase
    private static EagerSingleton uniqueInstance = new EagerSingleton();

    private EagerSingleton(){}

    //in eager instantiation we don't check for null we simply return the instance we know we've created
    private static EagerSingleton getInstance(){
        return uniqueInstance;
    }
}
