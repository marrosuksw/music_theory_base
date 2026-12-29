package pl.marros.music_learner.scaletest;

import org.junit.jupiter.api.Test;
import pl.marros.music_learner.intervals.MusicIntervals;
import pl.marros.music_learner.notes.MusicNotes;
import pl.marros.music_learner.scale.Scale;

import static org.junit.jupiter.api.Assertions.*;

public class ScaleTest {

    @Test
    void shouldThrowUnsupportedOperationExceptionWhenMutatingGetScaleView(){
        //given (C major scale - scale choice does not matter for test result)
        Scale scale = new Scale("MAJOR", "C");
        // when / then
        //assert if UOE gets thrown if the getScaleView return product's put() method throws this exception.
        assertThrows(UnsupportedOperationException.class, () -> scale.getScaleView().put(MusicIntervals.UNISON, MusicNotes.C));
    }
}
