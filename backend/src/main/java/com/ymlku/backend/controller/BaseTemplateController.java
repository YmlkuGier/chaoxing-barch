package com.ymlku.backend.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value = "/api/base-templates", produces = "text/plain;charset=UTF-8")
public class BaseTemplateController {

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
