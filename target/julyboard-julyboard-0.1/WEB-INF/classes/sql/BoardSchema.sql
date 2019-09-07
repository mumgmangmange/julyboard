CREATE TABLE JULYSTUDYBOARD (
  idx         INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  nickname    VARCHAR(255) NULL,
  content     VARCHAR(1000) NULL,
  password    VARCHAR(255) NOT NULL,
  createdate  TIMESTAMP NULL,
  updatedate  TIMESTAMP NULL,
  isShow      INT null,
  isDelete    INT null
);