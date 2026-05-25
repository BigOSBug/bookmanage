
-- 只保留建表 + 插入数据，删掉创建数据库！
DROP TABLE IF EXISTS book;

CREATE TABLE book (
                      id int NOT NULL AUTO_INCREMENT,
                      name varchar(32),
                      author varchar(32),
                      press varchar(32),
                      status varchar(1),
                      PRIMARY KEY (id) USING BTREE
);

INSERT INTO book (id,name,author,press,status) VALUES
                                                   (1,"楚辞","屈原","中国文联出版社","0"),
                                                   (2,"纳兰词","纳兰性德","中国文联出版社","1"),
                                                   (3,"西游记","吴承恩","中国文联出版社","2"),
                                                   (4,"RFID应用与原理","陈建军","清华大学出版社","0");


select * from book;