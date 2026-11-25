package pl.marros.music_learner.scale;


import pl.marros.music_learner.intervals.MusicIntervals;
import pl.marros.music_learner.notes.MusicNotes;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public record ScaleDTO(
        String name,
        String mode,
        Map<MusicIntervals, MusicNotes> notesMap
) {
    public static List<ScaleDTO> fromScaleListToDTOList(List<Scale> scaleList){
        if(scaleList == null) throw new IllegalArgumentException("Scale List is empty!");
        List<ScaleDTO> scaleDtoList = new ArrayList<>();
        for(var scales : scaleList) {
            scaleDtoList.add(new ScaleDTO(scales.getMode(), scales.getName(), scales.getScaleView()));
        }
        return scaleDtoList;
    }
}
