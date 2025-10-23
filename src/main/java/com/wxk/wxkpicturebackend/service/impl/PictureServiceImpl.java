package com.wxk.wxkpicturebackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wxk.wxkpicturebackend.model.dto.picture.Picture;
import com.wxk.wxkpicturebackend.service.PictureService;
import com.wxk.wxkpicturebackend.mapper.PictureMapper;
import org.springframework.stereotype.Service;

/**
* @author ASUS
* @description 针对表【picture(图片)】的数据库操作Service实现
* @createDate 2025-10-22 19:26:18
*/
@Service
public class PictureServiceImpl extends ServiceImpl<PictureMapper, Picture>
    implements PictureService{

}




