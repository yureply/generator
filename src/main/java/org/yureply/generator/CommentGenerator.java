package org.yureply.generator;

import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.Parameter;
import org.mybatis.generator.api.dom.java.TopLevelClass;
import org.mybatis.generator.api.dom.xml.XmlElement;
import org.mybatis.generator.internal.DefaultCommentGenerator;

import java.text.SimpleDateFormat;
import java.util.Properties;

public class CommentGenerator extends DefaultCommentGenerator {

    private static final String GENERATE_STR = "由MyBatis Generator自动生成";

    private final Properties properties;

    public CommentGenerator() {
        properties = new Properties();
    }

    @Override
    public void addConfigurationProperties(Properties properties) {
        // 获取自定义的 properties
        this.properties.putAll(properties);
    }

    @Override
    public void addModelClassComment(TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        String author = properties.getProperty("author");
        String dateFormat = properties.getProperty("dateFormat", "yyyy/MM/dd");
        SimpleDateFormat dateFormatter = new SimpleDateFormat(dateFormat);

        // 获取表注释
        String remarks = introspectedTable.getRemarks();

        topLevelClass.addJavaDocLine("/**");
        topLevelClass.addJavaDocLine(" * " + remarks + "实体");
//        topLevelClass.addJavaDocLine(" * @author " + author);
//        topLevelClass.addJavaDocLine(" * @date " + dateFormatter.format(new Date()));
        topLevelClass.addJavaDocLine(" */");
    }

    @Override
    public void addFieldComment(
            Field field, IntrospectedTable introspectedTable, IntrospectedColumn introspectedColumn) {
        // 获取列注释
        String remarks = introspectedColumn.getRemarks();
        field.addJavaDocLine("/**");
//        field.addJavaDocLine(" * " + GENERATE_STR + "<br/>");
        field.addJavaDocLine(" * " + remarks);
        field.addJavaDocLine(" */");
    }

    @Override
    public void addGetterComment(
            Method method, IntrospectedTable introspectedTable, IntrospectedColumn introspectedColumn) {
        String table = introspectedTable.getFullyQualifiedTable().getIntrospectedTableName();
        String column = introspectedColumn.getActualColumnName();
        method.addJavaDocLine("/**");
//        method.addJavaDocLine(" * " + GENERATE_STR + "<br/>");
        method.addJavaDocLine(" * 获取表" + table + "字段值" + column + "对应的实体属性值");
        if (method.getReturnType().isPresent()) {
            method.addJavaDocLine(" * @return " + method.getReturnType().get().getFullyQualifiedName());
        }
        method.addJavaDocLine(" */");
    }

    @Override
    public void addSetterComment(
            Method method, IntrospectedTable introspectedTable, IntrospectedColumn introspectedColumn) {
        String table = introspectedTable.getFullyQualifiedTable().getIntrospectedTableName();
        String column = introspectedColumn.getActualColumnName();
        method.addJavaDocLine("/**");
//        method.addJavaDocLine(" * " + GENERATE_STR + "<br/>");
        method.addJavaDocLine(" * 设置表" + table + "字段值" + column + "对应的实体属性值");
        for (Parameter param : method.getParameters()) {
            method.addJavaDocLine(" * @param " + param.getName() + " " + introspectedColumn.getRemarks());
        }
        method.addJavaDocLine(" */");
    }

    @Override
    public void addGeneralMethodComment(Method method, IntrospectedTable introspectedTable) {
        String table = introspectedTable.getFullyQualifiedTable().getIntrospectedTableName();
        method.addJavaDocLine("/**");
//        method.addJavaDocLine(" * " + GENERATE_STR + "<br/>");
//        method.addJavaDocLine(" * 该方法用于操作表" + table);
        for (Parameter param : method.getParameters()) {
            method.addJavaDocLine(" * @param " + param.getName() + " " + param.getName());
        }
        if (method.getReturnType().isPresent()) {
            method.addJavaDocLine(" * @return " + method.getReturnType().get().getFullyQualifiedName());
        }
        method.addJavaDocLine(" */");
    }

    @Override
    public void addComment(XmlElement xmlElement) {
//        String dateFormat = properties.getProperty("dateFormat", "yyyy-MM-dd");
//        SimpleDateFormat dateFormatter = new SimpleDateFormat(dateFormat);
//        xmlElement.addElement(new TextElement(
//                "<!-- " + GENERATE_STR + " " + dateFormatter.format(new Date()) + " -->"));
    }
}