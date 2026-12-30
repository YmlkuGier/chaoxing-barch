package com.ymlku.backend.service;

import org.springframework.stereotype.Service;

@Service
public class ConfigurationService {

    public String createConfiguration(String name, Long templateId, String account,
                                      String password, String remark) {
        return "创建配置";
    }

    public String deleteConfiguration(Long id) {
        return "删除配置";
    }

    public String updateConfiguration(Long id, String name, String remark,
                                      Long templateId, String account, String password) {
        return "修改配置";
    }

    public String listConfigurations(Integer start, Integer end, Integer page) {
        return "获取配置列表";
    }

    public String searchConfigurations(String name, String account, Long templateId) {
        return "搜索配置";
    }
}
