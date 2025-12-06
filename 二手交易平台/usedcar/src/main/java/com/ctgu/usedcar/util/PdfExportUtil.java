package com.ctgu.usedcar.util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import javax.servlet.http.HttpServletResponse;
import java.io.OutputStream;
import java.net.URLEncoder;

public class PdfExportUtil {

    // 初始化中文字体
    public static BaseFont getChineseFont() throws Exception {
        return BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);
    }

    // 创建标题样式
    public static Font getTitleFont(BaseFont baseFont) {
        return new Font(baseFont, 16, Font.BOLD, BaseColor.BLACK);
    }

    // 创建内容样式
    public static Font getContentFont(BaseFont baseFont) {
        return new Font(baseFont, 12, Font.NORMAL, BaseColor.BLACK);
    }

    // 设置响应头
    public static void setResponseHeader(HttpServletResponse response, String fileName) throws Exception {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition",
            "attachment;filename=" + URLEncoder.encode(fileName, "UTF-8") + ".pdf");
    }

    // 创建表格并添加表头
    public static PdfPTable createTable(int columnCount, String[] headers, Font contentFont) {
        PdfPTable table = new PdfPTable(columnCount);
        table.setWidthPercentage(100); // 宽度占满页面
        for (String header : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(header, contentFont));
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
            table.addCell(cell);
        }
        return table;
    }
}