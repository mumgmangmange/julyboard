package x.y.z.dto;

import lombok.Data;

import java.util.List;

public class JulyDto {

    @Data
    public static class ListResponse {

        List<Listdata> boardlist;

        @Data
        public static class Listdata {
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
