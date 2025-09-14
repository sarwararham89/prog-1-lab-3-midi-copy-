
/**
 * Write a description of class TuneCreator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TuneCreator
{
    // instance variables - replace the example below with your own
    private int x;
    private MidiPlayer player;

    /**
     * Constructor for objects of class TuneCreator
     */
    public TuneCreator()
    {
        // initialise instance variables
        x = 0; 
        player = new MidiPlayer();
    }

    /** 
     * Create a tune, add notes to it, and play it.  
     */
    public void CreateAndPlay()
    {
        SimpleTune tune = new SimpleTune();
        tune.addNote("C",12);
        tune.addNote("D",14);
        tune.addNote("A",17);
        player.playTune(tune); 
    }
}