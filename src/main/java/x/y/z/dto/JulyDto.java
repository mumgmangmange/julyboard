package x.y.z.dto;

import lombok.Data;

import java.util.List;

public class JulyDto {

    @Data
    public static class listResponse {

        List<boardlist> boardlists;

        @Data
        public static class boardlist {
            private int idx;
            private String nickname;
            private String contents;
        }
    }

    @Data
    public static class RequestDto {

        private Integer idx;
        private String nickname;
        private String contents;
        private String password;
    }
}
