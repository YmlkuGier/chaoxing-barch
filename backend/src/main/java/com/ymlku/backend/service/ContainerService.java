package com.ymlku.backend.service;

import org.springframework.stereotype.Service;

@Service
public class ContainerService {

    public String createContainer(String name, Long configurationId) {
        return "创建容器";
    }

    public String deleteContainer(String identifier) {
        return "删除容器";
    }

    public String restartContainer(String identifier) {
        return "重启容器";
    }

    public String listContainers(Integer start, Integer end, Integer page) {
        return "获取容器列表";
    }
}
