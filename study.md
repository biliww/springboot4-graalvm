
1.
./mvnw spring-boot:build-image -Pnative


注意 artifactId 既镜像名称要全部小写
2.
$ docker run --rm -p 7861:7860 springboot4-graalvm:0.0.1-SNAPSHOT
$ docker run --rm -d -p 7861:7860 springboot4-graalvm:0.0.1-SNAPSHOT




