package mk.ukim.finki.wp.kol2025g2.web;

import mk.ukim.finki.wp.kol2025g2.model.SkiSlope;
import mk.ukim.finki.wp.kol2025g2.model.SlopeDifficulty;
import mk.ukim.finki.wp.kol2025g2.service.SkiResortService;
import mk.ukim.finki.wp.kol2025g2.service.SkiSlopeService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SkiSlopeController {

    private final SkiSlopeService skiSlopeService;
    private final SkiResortService skiResortService;

    public SkiSlopeController(SkiSlopeService skiSlopeService, SkiResortService skiResortService) {
        this.skiSlopeService = skiSlopeService;
        this.skiResortService = skiResortService;
    }

    @GetMapping({"/", "/ski-slopes"})
    public String listAll(@RequestParam(required = false) String name,
                          @RequestParam(required = false) Integer length,
                          @RequestParam(required = false) SlopeDifficulty difficulty,
                          @RequestParam(required = false) Long skiResort,
                          @RequestParam(required = false) Integer pageNum,
                          @RequestParam(required = false) Integer pageSize,
                          Model model) {

        int size = pageSize == null ? 20 : pageSize;
        int page = pageNum == null ? 1 : pageNum;

        Page<SkiSlope> slopes = skiSlopeService.findPage(name, length, difficulty, skiResort, page - 1, size);

        model.addAttribute("slopes", slopes.getContent());
        model.addAttribute("difficulties", SlopeDifficulty.values());
        model.addAttribute("skiResorts", skiResortService.listAll());

        model.addAttribute("name", name);
        model.addAttribute("length", length);
        model.addAttribute("difficulty", difficulty);
        model.addAttribute("skiResortId", skiResort);
        model.addAttribute("pageNum", page);
        model.addAttribute("pageSize", size);

        return "list";
    }

    @GetMapping("/ski-slopes/add")
    public String showAdd(Model model) {
        model.addAttribute("skiResorts", skiResortService.listAll());
        model.addAttribute("difficulties", SlopeDifficulty.values());
        return "form";
    }

    @GetMapping("/ski-slopes/edit/{id}")
    public String showEdit(@PathVariable Long id, Model model) {
        model.addAttribute("skiSlope", skiSlopeService.findById(id));
        model.addAttribute("skiResorts", skiResortService.listAll());
        model.addAttribute("difficulties", SlopeDifficulty.values());
        return "form";
    }

    @PostMapping("/ski-slopes")
    public String create(@RequestParam String name,
                         @RequestParam Integer length,
                         @RequestParam SlopeDifficulty difficulty,
                         @RequestParam Long skiResort) {
        skiSlopeService.create(name, length, difficulty, skiResort);
        return "redirect:/ski-slopes";
    }

    @PostMapping("/ski-slopes/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String name,
                         @RequestParam Integer length,
                         @RequestParam SlopeDifficulty difficulty,
                         @RequestParam Long skiResort) {
        skiSlopeService.update(id, name, length, difficulty, skiResort);
        return "redirect:/ski-slopes";
    }

    @PostMapping("/ski-slopes/delete/{id}")
    public String delete(@PathVariable Long id) {
        skiSlopeService.delete(id);
        return "redirect:/ski-slopes";
    }

    @PostMapping("/ski-slopes/close/{id}")
    public String close(@PathVariable Long id) {
        skiSlopeService.close(id);
        return "redirect:/ski-slopes";
    }

}