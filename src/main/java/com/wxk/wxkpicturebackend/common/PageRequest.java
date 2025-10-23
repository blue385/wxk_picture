package com.wxk.wxkpicturebackend.common;

import lombok.Data;

/**
 * 分页请求
 *
 * @author <a href="https://github.com/blue385">小王的世界</a>
 *
 */
@Data
public class PageRequest {

    /**
     * 当前页号
     */
    private int current = 1;

    /**
     * 页面大小
     */
    private int pageSize = 10;

    /**
     * 排序字段
     */
    private String sortField;

    /**
     * 排序顺序（默认升序）
     */
    private String sortOrder = "descend";
}
