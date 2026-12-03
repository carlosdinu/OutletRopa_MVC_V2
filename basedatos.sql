CREATE DATABASE IF NOT EXISTS mibase;
--
USE mibase;
--
CREATE TABLE IF NOT EXISTS camisetas (
idcamiseta int auto_increment primary key,
nombre varchar(50) not null,
talla varchar(20) not null,
descuento int,
fechaentrada date);
--
CREATE TABLE IF NOT EXISTS pantalones (
idpantalon int auto_increment primary key,
nombre varchar(50) not null,
talla varchar(20) not null,
descuento int,
tipopantalones varchar(50));
--
CREATE TABLE IF NOT EXISTS zapatos (
idzapato int auto_increment primary key,
nombre varchar(50) not null,
talla varchar(20) not null,
descuento int);
--
delimiter ||
create function existeNombreCamiseta(f_name varchar(50))
returns bit
begin
   declare i int;
   set i=0;
   while (i<(select max(idcamiseta) from camisetas)) do
   if ((select nombre from camisetas
        where idcamiseta = (i+1)) like f_name)
   then return 1;
   end if;
   set i=i+1;
   end while;
   return 0;
end; ||
delimiter ;
--
delimiter ||
create function existeNombrePantalon(f_name varchar(50))
returns bit
begin
   declare i int;
   set i=0;
   while (i<(select max(idpantalon) from pantalones)) do
   if ((select nombre from pantalones
        where idpantalon = (i+1)) like f_name)
   then return 1;
   end if;
   set i=i+1;
   end while;
   return 0;
end; ||
delimiter ;
--
delimiter ||
create function existeNombreZapato(f_name varchar(50))
returns bit
begin
   declare i int;
   set i=0;
   while (i<(select max(idzapato) from zapatos)) do
   if ((select nombre from zapatos
        where idzapato = (i+1)) like f_name)
   then return 1;
   end if;
   set i=i+1;
   end while;
   return 0;
end; ||
delimiter ;