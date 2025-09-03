public class DoubleLockedSingleton {
    //volatile keyword ensure multiple threads handle the instance correctly.
    private volatile static DoubleLockedSingleton uniqueInstance;

    private DoubleLockedSingleton(){}

    //for using lazy instantiation, we only instantiate once requested
    //however we still want it to be thread-safe so we synchronize only after we've determined
    //uniqueInstance to be null, so that multiple threads don't instantiate more than one instance
    //synchronized means that only one thread can execute the code at a time
    public static DoubleLockedSingleton getInstance(){
        if (uniqueInstance == null){
            synchronized (DoubleLockedSingleton.class){
                if (uniqueInstance == null){
                    uniqueInstance = new DoubleLockedSingleton();
                }
            }
        }
        return uniqueInstance;
    }
}
