package org.yureply.generator;

import org.mybatis.generator.api.MyBatisGenerator;
import org.mybatis.generator.config.*;
import org.mybatis.generator.config.xml.ConfigurationParser;
import org.mybatis.generator.internal.DefaultShellCallback;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Generator {

    public static void main( String[] args ) throws Exception {
        List<String> warnings = new ArrayList<>();
        // 加载配置文件
        String userDir = System.getProperty("user.dir");
        File configFile = new File(userDir + "/src/main/resources/mybatis-generator-config.xml");
        ConfigurationParser cp = new ConfigurationParser(warnings);
        Configuration config = cp.parseConfiguration(configFile);
        // 处理配置文件
        for (Context context : config.getContexts()) {
            // 处理生成实体类、mapper类、xml文件相路径
            JavaModelGeneratorConfiguration modelConfig = context.getJavaModelGeneratorConfiguration();
            JavaClientGeneratorConfiguration mapperConfig = context.getJavaClientGeneratorConfiguration();
            SqlMapGeneratorConfiguration sqlConfig = context.getSqlMapGeneratorConfiguration();
            modelConfig.setTargetProject(userDir + modelConfig.getTargetProject());
            mapperConfig.setTargetProject(userDir + mapperConfig.getTargetProject());
            sqlConfig.setTargetProject(userDir + sqlConfig.getTargetProject());
        }
        // 执行MBG
        DefaultShellCallback callback = new DefaultShellCallback(true);
        MyBatisGenerator myBatisGenerator = new MyBatisGenerator(config, callback, warnings);
        myBatisGenerator.generate(null);
        // 打印异常信息
        for (String warning : warnings) {
            System.out.println(warning);
        }
    }

}