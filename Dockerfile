# 1. 基础镜像：我们要在一个已经装好 Java 21 的 Linux 系统上盖房子
FROM openjdk:21-jdk-slim

# 2. 作者信息 (可选)
LABEL maintainer="gemini-student"

# 3. 创建一个工作目录，相当于进入 Linux 的 /app 文件夹
WORKDIR /app

# 4. 把我们刚才打包好的 jar 包，复制进这个容器里，并改名为 app.jar
# 注意：target/*.jar 意思是把 target 目录下生成的 jar 包复制过去
COPY target/*.jar app.jar

# 5. 暴露端口：告诉外面，这个容器的 8080 端口是有服务的
EXPOSE 8080

# 6. 启动命令：容器启动时，自动执行这行命令
ENTRYPOINT ["java", "-jar", "app.jar"]