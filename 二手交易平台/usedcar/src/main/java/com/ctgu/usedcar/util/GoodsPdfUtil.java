package com.ctgu.usedcar.util;

import com.ctgu.usedcar.pojo.Goods;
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

public class GoodsPdfUtil {
    public static void exportGoods(List<Goods> goodsList, HttpServletResponse response) throws Exception {
        // 设置响应头
        PdfExportUtil.setResponseHeader(response, "商品列表");

        // 初始化文档
        Document document = new Document(PageSize.A4);
        OutputStream os = response.getOutputStream();
        PdfWriter.getInstance(document, os);
        document.open();

        // 初始化字体
        BaseFont baseFont = PdfExportUtil.getChineseFont();
        // 添加标题
        Paragraph title = new Paragraph("商品列表", PdfExportUtil.getTitleFont(baseFont));
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph("\n")); // 换行

        // 定义表头
        String[] headers = {"商品编号", "描述", "价格", "一级分类", "二级分类", "状态", "卖家", "星级"};
        PdfPTable table = PdfExportUtil.createTable(8, headers, PdfExportUtil.getContentFont(baseFont));

        // 添加数据
        for (Goods goods : goodsList) {
            table.addCell(goods.getGoodNum() != null ? goods.getGoodNum().toString() : "");
            table.addCell(goods.getDescription() != null ? goods.getDescription() : "");
            table.addCell(goods.getPrice() != null ? goods.getPrice() : "");
            table.addCell(goods.getSummaryClassifyname() != null ? goods.getSummaryClassifyname() : "");
            table.addCell(goods.getDetailClassifyname() != null ? goods.getDetailClassifyname() : "");
            table.addCell(goods.getState() == 1 ? "上架" : (goods.getState() == 2 ? "下架" : "已售出")); // 状态转换
            table.addCell(goods.getOwner() != null ? goods.getOwner() : "");
            table.addCell(goods.getStarCount() != null ? goods.getStarCount().toString() : "");
        }

        document.add(table);
        document.close();
        os.close();
    }
}