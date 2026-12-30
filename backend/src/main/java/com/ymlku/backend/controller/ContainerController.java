package com.ymlku.backend.controller;

import com.ymlku.backend.service.ContainerService;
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

    private final ContainerService containerService;

    public ContainerController(ContainerService containerService) {
        this.containerService = containerService;
    }

    @PostMapping
    public String createContainer(@RequestParam("name") String name,
                                  @RequestParam("configurationId") Long configurationId) {
        return containerService.createContainer(name, configurationId);
    }

    @DeleteMapping("/{identifier}")
    public String deleteContainer(@PathVariable("identifier") String identifier) {
        return containerService.deleteContainer(identifier);
    }

    @PostMapping("/{identifier}/restart")
    public String restartContainer(@PathVariable("identifier") String identifier) {
        return containerService.restartContainer(identifier);
    }

    @GetMapping
    public String listContainers(@RequestParam("start") Integer start,
                                 @RequestParam("end") Integer end,
                                 @RequestParam("page") Integer page) {
        return containerService.listContainers(start, end, page);
    }
}
