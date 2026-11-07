package pl.marros.music_learner.scale;

import org.springframework.stereotype.Service;
import pl.marros.music_learner.notes.MusicNotes;
import pl.marros.music_learner.scale.mode.Modes;

import java.util.ArrayList;
import java.util.List;

/*
* Scale lookup functionality:
*   Frontend sends user-given notes to the server
*   Backend reads the data; calculates all possible scales that contain the given notes
*   (the algorithm has to be optimized based on already calculated diatonic scales)
*   Then backend posts the found scales+notes to the API
*
*   Calculation ideas:
*   1. Calculate every possible scale (49 calculation operations = 49 for loops for scale fill => 49 x 8 operations in loop (not many);
*   2. Figure out how to visualize diatonic relationships between scales and minimize the cost of the operation
*   Maximum cost:
*       looking up 7 notes (max) => make a List of the given notes => create 49 possible scales (392 additions in loop O(1))
*       => comparison: does any of the 49 computed lists contain the notes from the note List? (something like List.contains or something for each of the computed scales;
*       n_max in any O(n) loop scenario is 49 x O(7) max. Very, very short. It's just simple map additions after all, the complexity is basically O(1)
* */
@Service
public class ScaleSearch {

    private final ScaleEngine scaleEngine;
    private final List<Scale> scaleCatalog;

    public ScaleSearch(ScaleEngine scaleEngine){
        this.scaleEngine = scaleEngine;
        this.scaleCatalog = initScaleCatalog();
    }
    //Calculates all scales
    private List<Scale> initScaleCatalog(){
        List<Scale> scaleList = new ArrayList<>();
        for(var mode : Modes.values()){
            for(var note : MusicNotes.values()){
                scaleList.add(scaleEngine.buildScale(note, mode));
                System.out.println("Scales have been calculated for the n-th time");
            }
        }
        return scaleList;
    }
    //buildScale() wrapper
    public Scale findByRootAndMode(MusicNotes root, Modes mode){
        return scaleEngine.buildScale(root, mode);
    }
    //returns a list of scales that contain user-given notes
    public List<Scale> findAllScalesThatContain(List<MusicNotes> userNotesList){
        List<Scale> foundScales = new ArrayList<>();
        for(Scale scale : scaleCatalog){
            if(scale.containsAll(userNotesList)){
                foundScales.add(scale);
            }
        }
        return foundScales;
    }
}
