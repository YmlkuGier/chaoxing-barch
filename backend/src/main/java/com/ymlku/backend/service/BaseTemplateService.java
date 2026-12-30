package com.ymlku.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class BaseTemplateService {

    public String getBaseTemplate(String id) {
        return "获取配置模版";
    }

    public String createBaseTemplate(String name, MultipartFile file) {
        return "创建基础模版配置";
    }

    public String deleteBaseTemplate(Long id) {
        return "删除基础模版";
    }

    public String updateBaseTemplate(Long id, String name, MultipartFile file) {
        return "修改基础模版";
    }
}
