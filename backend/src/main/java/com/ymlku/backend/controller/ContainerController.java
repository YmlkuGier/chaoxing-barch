package com.ymlku.backend.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/containers", produces = "text/plain;charset=UTF-8")
public class ContainerController {

    @PostMapping
    public String createContainer(@RequestParam("name") String name,
                                  @RequestParam("configurationId") Long configurationId) {
        return "创建容器";
    }

    @DeleteMapping("/{identifier}")
    public String deleteContainer(@PathVariable("identifier") String identifier) {
        return "删除容器";
    }

    @PostMapping("/{identifier}/restart")
    public String restartContainer(@PathVariable("identifier") String identifier) {
        return "重启容器";
    }

    @GetMapping
    public String listContainers(@RequestParam("start") Integer start,
                                 @RequestParam("end") Integer end,
                                 @RequestParam("page") Integer page) {
        return "获取容器列表";
    }
}
