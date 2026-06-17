package manager;
import enums.PlayStartegyType;
import startegies.*;   

public class StartegyManager 
{
    private static StartegyManager instance = null;
    private SequentialPlayingStartegy sequentialStrategy;
    private RandomPlayingStrategy randomStrategy;
    

    private StartegyManager() 
    {
        sequentialStrategy = new SequentialPlayingStartegy();
        randomStrategy = new RandomPlayingStrategy();
    }

    public static synchronized StartegyManager getInstance() {
        if (instance == null) {
            instance = new StartegyManager();
        }
        return instance;
    }

    public PlayingStartegyInterface getStrategy(PlayStartegyType type) {
        if (type == PlayStartegyType.SEQUENTIAL) {
            return sequentialStrategy;
        } else {
            return randomStrategy;
        } 
    }
    
}
