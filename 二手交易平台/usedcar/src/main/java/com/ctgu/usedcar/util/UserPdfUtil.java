package com.ctgu.usedcar.util;

import com.ctgu.usedcar.pojo.User;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.PageSize;

import javax.servlet.http.HttpServletResponse;
import java.io.OutputStream;
import java.util.List;

public class UserPdfUtil {
    public static void exportUsers(List<User> userList, HttpServletResponse response) throws Exception {
        // 设置响应头
        PdfExportUtil.setResponseHeader(response, "用户列表");

        // 初始化文档
        Document document = new Document(PageSize.A4);
        OutputStream os = response.getOutputStream();
        PdfWriter.getInstance(document, os);
        document.open();

        // 初始化字体
        BaseFont baseFont = PdfExportUtil.getChineseFont();
        // 添加标题
        Paragraph title = new Paragraph("用户列表", PdfExportUtil.getTitleFont(baseFont));
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph("\n")); // 换行

        // 定义表头
        String[] headers = {"手机号", "昵称", "性别", "生日", "居住地", "学院", "专业", "年级", "宿舍", "余额", "信息完整度"};
        PdfPTable table = PdfExportUtil.createTable(11, headers, PdfExportUtil.getContentFont(baseFont));

        // 添加数据
        for (User user : userList) {
            table.addCell(user.getTelenum());
            table.addCell(user.getNickname() != null ? user.getNickname() : "");
            table.addCell(user.getSex() != null ? user.getSex() : "");
            table.addCell(user.getBirthday() != null ? user.getBirthday() : "");
            table.addCell(user.getDwells() != null ? user.getDwells() : "");
            table.addCell(user.getCollege() != null ? user.getCollege() : "");
            table.addCell(user.getMajor() != null ? user.getMajor() : "");
            table.addCell(user.getGrade() != null ? user.getGrade() : "");
            table.addCell(user.getDormitory() != null ? user.getDormitory() : "");
            table.addCell(user.getBalance() != null ? user.getBalance() : "0");
            table.addCell(user.getInfoIntegrity() != null ? user.getInfoIntegrity().toString() : "0");
        }

        document.add(table);
        document.close();
        os.close();
    }
}