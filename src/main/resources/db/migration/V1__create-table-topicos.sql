create table topicos(
    id bigint not null auto_increment,
    titulo varchar(255) not null,
    mensaje text not null,
    fecha_de_creacion datetime not null,
    autor text not null,
    status varchar(10) not null default 'ACEPTADO',
    curso text not null,
    primary key(id)
);