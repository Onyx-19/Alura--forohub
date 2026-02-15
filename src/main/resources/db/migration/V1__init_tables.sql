CREATE TABLE topicos (

    id bigint not null auto_increment,
    titulo varchar(250) not null,
    mensaje varchar(1000) not null,
    fecha_creacion timestamp not null default current_timestamp,
    status boolean default true,
    autor_id varchar (100),
    curso varchar (100),

    primary key (id)
);

CREATE TABLE usuarios (

    id bigint not null auto_increment,
    user varchar(250) not null,
    password varchar(250) not null,

    primary key (id)
);