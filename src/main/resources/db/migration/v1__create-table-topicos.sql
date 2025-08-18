create table Topicos(
    id bigint not null auto_increment,
    titulo varchar (100) not null,
    mensaje varchar (max) not null,
    fecha_de_creacion varchar(30) not null,
    statustopico varchar(max) not null,
    autor varchar(100) not null,
    curso varchar(100) not null,

    primary key(id)
);