package com.ymlku.backend.controller;

import com.ymlku.backend.service.BaseTemplateService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping(value = "/api/base-templates", produces = "text/plain;charset=UTF-8")
public class BaseTemplateController {

    private final BaseTemplateService baseTemplateService;

    public BaseTemplateController(BaseTemplateService baseTemplateService) {
        this.baseTemplateService = baseTemplateService;
    }

    @GetMapping("/default")
    public String getDefaultBaseTemplate() throws IOException {
        return baseTemplateService.getDefaultBaseTemplate();
    }

    @GetMapping("/{id}")
    public String getBaseTemplate(@PathVariable String id) {
        return baseTemplateService.getBaseTemplate(id);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String createBaseTemplate(@RequestParam("name") String name,
                                     @RequestPart("file") MultipartFile file) {
        return baseTemplateService.createBaseTemplate(name, file);
    }

    @DeleteMapping("/{id}")
    public String deleteBaseTemplate(@PathVariable("id") Long id) {
        return baseTemplateService.deleteBaseTemplate(id);
    }

    @PatchMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String updateBaseTemplate(@PathVariable("id") Long id,
                                     @RequestParam(value = "name", required = false) String name,
                                     @RequestPart(value = "file", required = false) MultipartFile file) {
        return baseTemplateService.updateBaseTemplate(id, name, file);
    }
}
