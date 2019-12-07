package x.y.z.dto;

import lombok.Data;

import java.util.List;

public class CrudDto {

    @Data
    public static class ListResponse {

        List<Listdata> boardlist;

        @Data
        public static class Listdata {
            private Long idx;
            private String nickname;
            private String contents;
        }
    }

    @Data
    public static class RequestDto {

        private Long idx;
        private String nickname;
        private String contents;
        private String password;
    }
}
