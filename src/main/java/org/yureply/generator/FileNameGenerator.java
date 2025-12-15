package org.yureply.generator;

import org.mybatis.generator.codegen.mybatis3.IntrospectedTableMyBatis3Impl;

public class FileNameGenerator extends IntrospectedTableMyBatis3Impl {

    @Override
    public void initialize() {
        super.initialize();
        this.setBaseRecordType(this.getBaseRecordType() + "Entity");
        String dao = this.getMyBatis3JavaMapperType();
        this.setMyBatis3JavaMapperType(dao.substring(0, dao.lastIndexOf("Mapper")) + "DAO");
        String xml = this.getMyBatis3XmlMapperFileName();
        this.setMyBatis3XmlMapperFileName(xml.substring(0, xml.lastIndexOf("Mapper.xml")) + "DAO.xml");
    }
}
