package com.ymlku.backend.controller;

import com.ymlku.backend.service.ConfigurationService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/configurations", produces = "text/plain;charset=UTF-8")
public class ConfigurationController {

    private final ConfigurationService configurationService;

    public ConfigurationController(ConfigurationService configurationService) {
        this.configurationService = configurationService;
    }

    @PostMapping
    public String createConfiguration(@RequestParam("name") String name,
                                      @RequestParam("templateId") Long templateId,
                                      @RequestParam("account") String account,
                                      @RequestParam("password") String password,
                                      @RequestParam(value = "remark", required = false) String remark) {
        return configurationService.createConfiguration(name, templateId, account, password, remark);
    }

    @DeleteMapping("/{id}")
    public String deleteConfiguration(@PathVariable("id") Long id) {
        return configurationService.deleteConfiguration(id);
    }

    @PatchMapping("/{id}")
    public String updateConfiguration(@PathVariable("id") Long id,
                                      @RequestParam(value = "name", required = false) String name,
                                      @RequestParam(value = "remark", required = false) String remark,
                                      @RequestParam(value = "templateId", required = false) Long templateId,
                                      @RequestParam(value = "account", required = false) String account,
                                      @RequestParam(value = "password", required = false) String password) {
        return configurationService.updateConfiguration(id, name, remark, templateId, account, password);
    }

    @GetMapping
    public String listConfigurations(@RequestParam("start") Integer start,
                                     @RequestParam("end") Integer end,
                                     @RequestParam("page") Integer page) {
        return configurationService.listConfigurations(start, end, page);
    }

    @GetMapping("/search")
    public String searchConfigurations(@RequestParam(value = "name", required = false) String name,
                                       @RequestParam(value = "account", required = false) String account,
                                       @RequestParam(value = "templateId", required = false) Long templateId) {
        return configurationService.searchConfigurations(name, account, templateId);
    }
}
