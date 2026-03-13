package com.hao.yunpicturebackend.model.vo;


import lombok.Data;

import java.util.List;

/**
 * 图片标签和分类视图
 */
@Data
public class PictureTagCategory {

    /**
     * 标签列表
     */
    private List<String> tagsList;

    /**
     * 分类列表
     */
    private List<String> categoryList;
}
