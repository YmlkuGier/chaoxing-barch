package com.ymlku.backend.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value = "/api/base-templates", produces = "text/plain;charset=UTF-8")
public class BaseTemplateController {

    @GetMapping("/{id}")
    public String getBaseTemplate(@PathVariable String id) {
        return "获取配置模版";
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String createBaseTemplate(@RequestParam("name") String name,
                                     @RequestPart("file") MultipartFile file) {
        return "创建基础模版配置";
    }

    @DeleteMapping("/{id}")
    public String deleteBaseTemplate(@PathVariable("id") Long id) {
        return "删除基础模版";
    }

    @PatchMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String updateBaseTemplate(@PathVariable("id") Long id,
                                     @RequestParam(value = "name", required = false) String name,
                                     @RequestPart(value = "file", required = false) MultipartFile file) {
        return "修改基础模版";
    }
}
