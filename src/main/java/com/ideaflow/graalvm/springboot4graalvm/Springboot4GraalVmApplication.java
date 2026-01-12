package com.ideaflow.graalvm.springboot4graalvm;

import io.micrometer.common.util.StringUtils;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

import java.io.File;
import java.net.InetAddress;
import java.net.UnknownHostException;

@SpringBootApplication
public class Springboot4GraalVmApplication {

    public static void main(String[] args) throws UnknownHostException {

        ConfigurableApplicationContext application = SpringApplication.run(Springboot4GraalVmApplication.class, args);


        Environment env = application.getEnvironment();
        String ip = InetAddress.getLocalHost().getHostAddress();
        String port = env.getProperty("server.port");
        String path = env.getProperty("server.servlet.context-path");
        path = StringUtils.isNotBlank(path) ? path : "";
        System.out.println("\n----------------------------------------------------------\n\t" +
                "blog is running! Access URLs:\n\t" +
                "Local: \t\thttp://localhost:" + port + path + "/\n\t" +
                "External: \thttp://" + ip + ":" + port + path + "/\n\t" +
                "Knife4j-ui: \thttp://" + ip + ":" + port + path + "/doc.html\n\t" +
                "----------------------------------------------------------");
    }

    /**
     * 应用启动时检查并创建logs目录
     */
//    @Bean
//    public CommandLineRunner createLogDirectory() {
//        return args -> {
//            // 匹配logback配置的日志目录路径
//            File logDir = new File("./logs");
//            if (!logDir.exists()) {
//                // 创建目录（包括父目录），并设置可写入权限
//                boolean created = logDir.mkdirs();
//                if (created) {
//                    System.out.println("日志目录 ./logs 创建成功");
//                    // 兜底设置权限（原生镜像运行时）
//                    logDir.setWritable(true, false);
//                } else {
//                    System.err.println("日志目录 ./logs 创建失败，请检查权限！");
//                }
//            } else {
//                System.out.println("日志目录 ./logs 已存在");
//            }
//
//            // 创建特定的日志文件
//            File parseShortVideoLog = new File("./logs", "parse-short-video.log");
//            File parseShortVideoErrorLog = new File("./logs", "parse-short-video-error.log");
//
//            try {
//                if (!parseShortVideoLog.exists()) {
//                    boolean created = parseShortVideoLog.createNewFile();
//                    if (created) {
//                        System.out.println("日志文件 ./logs/parse-short-video.log 创建成功");
//                    } else {
//                        System.err.println("日志文件 ./logs/parse-short-video.log 创建失败，请检查权限！");
//                    }
//                } else {
//                    System.out.println("日志文件 ./logs/parse-short-video.log 已存在");
//                }
//
//                if (!parseShortVideoErrorLog.exists()) {
//                    boolean created = parseShortVideoErrorLog.createNewFile();
//                    if (created) {
//                        System.out.println("日志文件 ./logs/parse-short-video-error.log 创建成功");
//                    } else {
//                        System.err.println("日志文件 ./logs/parse-short-video-error.log 创建失败，请检查权限！");
//                    }
//                } else {
//                    System.out.println("日志文件 ./logs/parse-short-video-error.log 已存在");
//                }
//            } catch (Exception e) {
//                System.err.println("创建日志文件时出现异常: " + e.getMessage());
//            }
//        };
//    }

}
