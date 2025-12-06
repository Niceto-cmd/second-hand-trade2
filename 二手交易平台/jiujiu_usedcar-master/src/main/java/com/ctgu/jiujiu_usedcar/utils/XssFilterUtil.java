package com.ctgu.jiujiu_usedcar.utils;

import org.springframework.web.util.HtmlUtils;

/**
 * XSS攻击防护工具类
 * 用于对用户输入进行HTML转义，防止跨站脚本攻击
 */
public class XssFilterUtil {
    /**
     * 过滤HTML特殊字符
     * @param input 用户输入的字符串
     * @return 转义后的安全字符串
     */
    public static String filter(String input) {
        if (input == null) return null;
        return HtmlUtils.htmlEscape(input); // 使用Spring自带的转义工具
    }
    
    /**
     * 批量过滤多个字符串
     * @param inputs 字符串数组
     * @return 转义后的安全字符串数组
     */
    public static String[] filter(String[] inputs) {
        if (inputs == null) return null;
        String[] results = new String[inputs.length];
        for (int i = 0; i < inputs.length; i++) {
            results[i] = filter(inputs[i]);
        }
        return results;
    }
}