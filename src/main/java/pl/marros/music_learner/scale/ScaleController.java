package pl.marros.music_learner.scale;

import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.marros.music_learner.notes.MusicNotes;
import pl.marros.music_learner.scale.mode.Modes;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/scale")
public class ScaleController {

    private final ScaleSearch scaleSearch;

    public ScaleController(ScaleSearch scaleSearch) {
        this.scaleSearch = scaleSearch;
    }

    @GetMapping("/{name}-{mode}")
    public ResponseEntity<ScaleDTO> getScale(@PathVariable String name, @PathVariable String mode){
        //apply safeguarding against bad requests
        var scale = scaleSearch.findByRootAndMode(MusicNotes.findByName(name), Modes.valueOf(mode.toUpperCase()));
        return ResponseEntity.ok(new ScaleDTO(scale.getName(), scale.getMode(), scale.getScaleView()));
    }
    //'(...)find?notes=C,E,D...'
    @GetMapping("/find")
    public ResponseEntity<List<ScaleDTO>> findScales(@RequestParam List<String> notes){
        // MusicNotes list transformed from given String notes list
            var musicNotesList = MusicNotes.findAllByName(notes);
            //apply safeguarding
            return ResponseEntity.ok(ScaleDTO.fromScaleListToDTOList(
                scaleSearch.findAllScalesThatContain(musicNotesList)
            ));
    }
}
