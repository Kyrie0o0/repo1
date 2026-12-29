package com.lagou.controller;

import com.github.pagehelper.PageInfo;
import com.lagou.domain.PromotionAd;
import com.lagou.domain.PromotionAdVO;
import com.lagou.domain.ResponseResult;
import com.lagou.service.PromotionAdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/PromotionAd")
public class PromotionAdController {

    @Autowired
    private PromotionAdService promotionAdService;

    @RequestMapping("/findAllPromotionAdByPage")
    public ResponseResult findAllPromotionAdByPage(PromotionAdVO promotionAdVO) {

        PageInfo<PromotionAd> pageInfo = promotionAdService.findAllPromotionAdByPage(promotionAdVO);

        ResponseResult result = new ResponseResult(true, 200, "广告查询成功", pageInfo);
        return result;
    }

    @RequestMapping("/PromotionAdUpload")
    public ResponseResult fileUpload(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws IOException {

        if (file.isEmpty()) {
            throw new RuntimeException();
        }

        String realPath = request.getServletContext().getRealPath("/");
        String sb = realPath.substring(0, realPath.indexOf("ssm-web"));

        String originalFilename = file.getOriginalFilename();
        String newFileName = System.currentTimeMillis() + originalFilename.substring(originalFilename.indexOf("."));

        String uploadPath = sb + "upload\\";
        File filePath = new File(uploadPath, newFileName);

        if (!filePath.getParentFile().exists()) {
            filePath.getParentFile().mkdirs();
        }

        file.transferTo(filePath);

        Map<String, String> map = new HashMap<>();
        map.put("fileName", newFileName);
        map.put("filePath", "http://localhost:8080/upload/" + newFileName);

        ResponseResult result = new ResponseResult(true, 200, "图片上传成功", map);
        return result;
    }

    @RequestMapping("saveOrUpdatePromotionAd")
    public ResponseResult saveOrUpdatePromotionAd(@RequestBody PromotionAd promotionAd) {

        ResponseResult result;

        if (promotionAd.getId() == null) {
            promotionAdService.savePromotionAd(promotionAd);
            result = new ResponseResult(true, 200, "新增广告成功", null);

        } else {
            promotionAdService.updatePromotionAd(promotionAd);
            result = new ResponseResult(true, 200, "修改广告成功", null);
        }

        return result;
    }

    @RequestMapping("/findPromotionAdById")
    private ResponseResult findPromotionAdById(Integer id) {

        PromotionAd promotionAd = promotionAdService.findPromotionAdById(id);

        return new ResponseResult(true, 200, "回显广告信息成功", promotionAd);
    }

    @RequestMapping("/updatePromotionAdStatus")
    public ResponseResult updatePromotionAdStatus(Integer id, Integer status) {

        promotionAdService.updatePromotionAdStatus(id, status);
        Map<String, Object> map = new HashMap<>();
        map.put("status", status);

        return new ResponseResult(true, 200, "修改广告状态成功", map);
    }
}
