package com.test.gateway.service;

import java.io.IOException;
import com.test.common.core.exception.CaptchaException;
import com.test.common.core.web.domain.AjaxResult;

/**
 * 验证码处理
 *
 * @author test
 */
public interface ValidateCodeService
{
    /**
     * 生成验证码
     */
    public AjaxResult createCaptcha() throws IOException, CaptchaException;

    /**
     * 校验验证码
     */
    public void checkCaptcha(String key, String value) throws CaptchaException;
}
