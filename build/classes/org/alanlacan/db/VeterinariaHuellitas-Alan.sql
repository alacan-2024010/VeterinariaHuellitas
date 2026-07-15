drop database if exists DB_Veterinaria2025;
create database  DB_Veterinaria2025;
use  DB_Veterinaria2025;

create table Clientes(
	codigoCliente int not null auto_increment,
    nombreCliente varchar(50) not null,
    apellidoCliente varchar(50) not null,
    telefonoCliente varchar(8) not null,
    direccionCliente varchar(255) not null,
    correoCliente varchar(80) not null,
    fechaRegistro date not null,
    primary key PK_codigoCliente(codigoCliente)
);

create table Veterinarios(
	codigoVeterinario int not null auto_increment,
    nombreVeterinario varchar(50) not null,
    apellidoVeterinario varchar(50) not null,
    especialidadVeterinario varchar(100) not null,
    telefonoVeterinario varchar(8) not null,
    correoVeterinario varchar(100) not null,
    fechaIngreso date not null ,
    estado enum('Activo', 'Inactivo'),
    primary key PK_codigoVeterinario(codigoVeterinario)
);

create table Proveedores(
	codigoProveedor int not null auto_increment,
    nombreProveedor varchar(150) not null,
    direccionProveedor varchar(255) not null,
    telefonoProveedor varchar(8) not null,
    correoProveedor varchar(100) not null,
    primary key PK_codigoProveedor(codigoProveedor)
);

create table Vacunas(
	codigoVacuna int not null auto_increment,
    nombreVacuna varchar(100) not null,
    descripcion varchar(255),
    dosis varchar(100),
    frecuenciaMes int,
    primary key PK_codigoVacuna(codigoVacuna)
);

create table Empleados(
	codigoEmpleado int not null auto_increment,
    nombreEmpleado varchar(75) not null,
    apellidoEmpleado varchar(75) not null,
    cargo varchar(50) not null,
    telefonoEmpleado varchar(8) not null,
    correoEmpleado varchar(100),
    primary key PK_codigoEmpleado(codigoEmpleado)
);

create table Mascotas(
	codigoMascota int not null auto_increment,
    nombreMascota varchar(50) not null,
    especie varchar(30) not null,
    raza varchar(50) not null,
    sexo enum('Macho', 'Hembra'),
    fechaNacimiento date not null,
    color varchar(50),
    pesoActualKg decimal(5,2),
    codigoCliente int not null,
    primary key PK_codigoMascota (codigoMascota),
    constraint FK_Mascotas_Clientes foreign key (codigoCliente)
		references Clientes(codigoCliente) ON DELETE CASCADE
);

create table Consultas(
	codigoConsulta int not null auto_increment,
    fechaConsulta datetime not null,
    motivo varchar(255) not null,
    diagnostico varchar(255) not null,
    observaciones varchar(255),
	codigoMascota int not null,
    codigoVeterinario int not null,
    primary key PK_codigoConsulta (codigoConsulta),
    constraint FK_Consultas_Mascotas foreign key (codigoMascota)
		references Mascotas(codigoMascota)ON DELETE CASCADE,
	constraint FK_Consultas_Veterinarios foreign key (codigoVeterinario)
		references Veterinarios(codigoVeterinario)ON DELETE CASCADE
);

create table Tratamientos(
	codigoTratamiento int not null auto_increment,
    descripcion varchar(255) not null,
    fechaInicio date not null,
    fechaFin date not null,
    medicamentosIndicados varchar(250),
    codigoConsulta int not null,
    primary key PK_codigoTratamiento (codigoTratamiento),
    constraint FK_Tratamientos_Consultas foreign key (codigoConsulta)
		references Consultas(codigoConsulta)ON DELETE CASCADE
);

create table Citas(
	codigoCita int not null auto_increment,
    fechaCita date not null,
    horaCita time not null,
    motivo varchar(250) not null,
    estado enum('Pendiente','Completado','Cancelado'),
    codigoMascota int not null,
    codigoVeterinario int not null,
    primary key PK_codigoCita(codigoCita),
    constraint FK_Citas_Mascotas foreign key(codigoMascota)
		references Mascotas(codigoMascota)ON DELETE CASCADE,
    constraint FK_Citas_Veterinarios foreign key(codigoVeterinario)
		references Veterinarios(codigoVeterinario)ON DELETE CASCADE
);

create table Vacunaciones(
	codigoVacunacion int not null auto_increment,
    fechaAplicacion date not null,
    observaciones varchar(250),
    codigoMascota int not null,
    codigoVacuna int not null,
    codigoVeterinario int not null,
    primary key PK_codigoVacunacion(codigoVacunacion),
    constraint FK_Vacunaciones_Mascotas foreign key(codigoMascota)
		references Mascotas(codigoMascota)ON DELETE CASCADE,
    constraint FK_Vacunaciones_Vacunas foreign key(codigoVacuna)
		references Vacunas(codigoVacuna)ON DELETE CASCADE,
	constraint FK_Vacunaciones_Veterinarios foreign key(codigoVeterinario)
		references Veterinarios(codigoVeterinario)ON DELETE CASCADE
);

create table Medicamentos(
	codigoMedicamento int not null auto_increment,
    nombreMedicamento varchar(100) not null,
    descripcion varchar(250) not null ,
    stock int not null,
    precioUnitario decimal(10,2) not null,
    fechaVencimiento date,
    codigoProveedor int not null,
    primary key PK_codigoMedicamento(codigoMedicamento),
    constraint FK_Medicamentos_Proveedores foreign key(codigoProveedor)
		references Proveedores(codigoProveedor)ON DELETE CASCADE
);

create table Recetas(
	codigoReceta int not null auto_increment,
    dosis varchar(100) not null,
    frecuencia varchar(100) not null,
    duracionDia int not null,
    indicaciones varchar(250),
    codigoConsulta int not null,
    codigoMedicamento int not null,
    primary key PK_codigoReceta(codigoReceta),
    constraint FK_Recetas_Consultas foreign key (codigoConsulta)
		references Consultas(codigoConsulta)ON DELETE CASCADE,
	constraint FK_Recetas_Medicamentos foreign key (codigoMedicamento)
		references Medicamentos(codigoMedicamento)ON DELETE CASCADE
);

create table Facturas(
	codigoFactura int not null auto_increment,
    fechaEmision date not null ,
    total decimal (10,2) default 0.00,
    metodoPago enum('Efectivo','Tarjeta', 'Transferencia'),
    codigoCliente int not null,
    codigoEmpleado int not null,
    primary key PK_codigoFactura(codigoFactura),
    constraint FK_Facturas_Clientes foreign key(codigoCliente)
		references Clientes(codigoCliente)ON DELETE CASCADE,
	constraint FK_Facturas_Empleados foreign key(codigoEmpleado)
		references Empleados(codigoEmpleado)ON DELETE CASCADE
);

create table Compras(
	codigoCompra int not null auto_increment,
    fechaCompra date not null,
    total decimal(10,2) not null,
    detalle varchar(255) not null,
	codigoProveedor int not null,
    primary key PK_codigoCompra(codigoCompra),
    constraint FK_Compras_Proveedores foreign key (codigoProveedor)
		references Proveedores(codigoProveedor)ON DELETE CASCADE
);


-- PROCEDIMIENTOS ALMACENADOS -- 
-- CLIENTES
-- Agregar Clientes
Delimiter $$
	create procedure sp_AgregarClientes(
		in nombreCliente varchar(50),
        in apellidoCliente varchar(50),
        in telefonoCliente varchar(8), 
        in direccionCliente varchar(255) ,
        in correoCliente  varchar(80) ,
        in fechaRegistro  date)
	begin	
		insert into Clientes(nombreCliente, apellidoCliente, telefonoCliente, direccionCliente, correoCliente, fechaRegistro)
			values(nombreCliente, apellidoCliente, telefonoCliente, direccionCliente, correoCliente, fechaRegistro);
	end $$
Delimiter ;
call sp_AgregarClientes('Alan', 'Lacán', '58319705', 'Zona 1, Ciudad de Guatemala', 'alan@gmail.com', '2023-12-07');
call sp_AgregarClientes('Andrea', 'López', '55678901', 'Colonia Molino de Las Flores, Mixco', 'andrea@hotmail.com', '2024-08-03');
call sp_AgregarClientes('Fernando', 'Castillo', '44781290', 'Zona 16, Cayalá', 'fernando@gmail.com', '2024-08-08');
call sp_AgregarClientes('Patricia', 'Reyes', '46789012', 'Villa Nueva', 'patricia@hotmail.com', '2024-10-10');
call sp_AgregarClientes('Jorge', 'Chacón', '42345678', 'San Miguel Petapa', 'jorge@gmail.com', '2024-04-10');
call sp_AgregarClientes('Daniela', 'Pérez', '43901234', 'Mixco, Zona 4, Colonia Primero de Julio', 'daniela@gmail.com', '2024-02-01');
call sp_AgregarClientes('Ricardo', 'Flores', '45781234', 'Amatitlán', 'ricardo@hotmail.com', '2025-01-12');
call sp_AgregarClientes('Karla', 'Belteton', '46890123', 'Zona 5, Ciudad de Guatemala', 'karla@hotmail.com', '2025-02-13');
call sp_AgregarClientes('Gabriel', 'Ortiz', '42908765', 'Zona 13, Aurora II', 'gabriel@hotmail.com', '2025-02-17');
call sp_AgregarClientes('Claudia', 'Navarro', '47890123', 'Villa Canales, Guatemala', 'claudia@gmail.com', '2025-01-30');
call sp_AgregarClientes('Brenda', 'Flores', '56357794', 'Zona 1, Ciudad de Guatemala', 'brenda@gmail.com', '2023-08-12');
call sp_AgregarClientes('Gladys', 'Belteton', '22883505', 'Zona 6, Ciudad de Guatemala', 'gladys@hotmail.com', '2023-12-24');
call sp_AgregarClientes('Astrid', 'Lacán', '59880531', 'Zona 1, Ciudad de Guatemala', 'astrid@hotmail.com', '2023-09-27');
call sp_AgregarClientes('Francisco', 'Lacán', '42116602', 'Amatitlán', 'francisco@gmail.com', '2024-01-07');
call sp_AgregarClientes('Julio', 'Flores', '54078932', 'Villa Nueva', 'julio@gmail.com', '2023-11-10');

-- Listar Clientes
Delimiter $$
	create procedure sp_ListarClientes()
		begin
			select codigoCliente,nombreCliente, apellidoCliente, telefonoCliente, direccionCliente, correoCliente, fechaRegistro from Clientes;
		end $$
Delimiter ;
call sp_ListarClientes();

-- Eliminar Clientes
Delimiter $$
	create procedure sp_EliminarClientes(
		in codigoC int)
	begin
		delete from Clientes C 
			where C.codigoCliente = codigoC;
	end $$
Delimiter ;
-- call sp_EliminarClientes(1);

-- Buscar Clientes
Delimiter $$
	create procedure sp_BuscarClientes(
		in codigoC int)
	begin
		select codigoCliente,nombreCliente, apellidoCliente, telefonoCliente, direccionCliente, correoCliente, fechaRegistro from Clientes 
			where codigoCliente = codigoC;
	end $$
Delimiter ;
call sp_BuscarClientes(2);

-- Editar Clientes
Delimiter $$
	create procedure sp_EditarClientes(
		in codigoC int,
		in nombreC varchar(50),
        in apellidoC varchar(50),
        in telefonoC varchar(8), 
        in direccionC varchar(255) ,
        in correoC  varchar(80) ,
        in fechaR  date)
	begin
		update Clientes C
			set  C.nombreCliente = nombreC, 
				 C.apellidoCliente= apellidoC,
				 C.telefonoCliente = telefonoC,
                 C.direccionCliente = direccionC,
                 C.correoCliente = correoC,
                 C.fechaRegistro =  fechaR
			where C.codigoCliente = codigoC;
	end $$
Delimiter ;
call sp_EditarClientes(3, 'Juan', 'Lacán', '52789540', 'Zona 14', 'juan@gmail.com', '2025-02-12');

-- VETERINARIOS
-- Agregar Veterinarios
Delimiter $$
	create procedure sp_AgregarVeterinarios(
		in nombreVeterinario varchar(50),
        in apellidoVeterinario varchar(50),
        in especialidadVeterinario varchar(100),
		in telefonoVeterinario varchar(8),
		in correoVeterinario varchar(100),
        in fechaIngreso date,
        in estado  enum('Activo', 'Inactivo'))
	begin	
		insert into Veterinarios(nombreVeterinario, apellidoVeterinario, especialidadVeterinario, telefonoVeterinario, correoVeterinario, fechaIngreso, estado)
			values(nombreVeterinario, apellidoVeterinario, especialidadVeterinario, telefonoVeterinario, correoVeterinario, fechaIngreso, estado);
	end $$
Delimiter ;
call sp_AgregarVeterinarios('Lucas', 'Mendez', 'Cirugía', '58317584', 'lucas@gmail.com', '2022-02-24', 'Activo');
call sp_AgregarVeterinarios('Julio', 'Realiquez', 'Medicina Interna', '22075684', 'julio@gmail.com', '2023-11-25', 'Activo');
call sp_AgregarVeterinarios('Ari', 'Agustin', 'Medicina Preventiva', '56987431', 'ari@gmail.com', '2023-03-26', 'Inactivo');
call sp_AgregarVeterinarios('Cristopher', 'Martinez', 'Odontología', '42115698', 'cristopher@hotmail.com', '2022-05-17', 'Inactivo');
call sp_AgregarVeterinarios('Adrian', 'Marín', 'Peluqueria', '44759832', 'adrian@gmail.com', '2025-02-12', 'Activo');
call sp_AgregarVeterinarios('Francisco', 'Noj', 'Oftalmología', '52103458', 'francisco@hotmail.com', '2024-10-02', 'Inactivo');
call sp_AgregarVeterinarios('Brayan', 'Lopez', 'Neurología', '53698745', 'brayan@gmail.com', '2023-08-25', 'Activo');
call sp_AgregarVeterinarios('Susy', 'Lopez', 'Dermatología', '56359482', 'susy@hotmail.com', '2021-03-05', 'Activo');
call sp_AgregarVeterinarios('Maribel', 'Saquic', 'Urgencias veterinarias', '50287594', 'maribel@gmail.com', '2025-01-14', 'Inactivo');
call sp_AgregarVeterinarios('Juan', 'Martinez', 'Oncología', '57463210', 'juan@hotmail.com', '2023-08-30', 'Activo');
call sp_AgregarVeterinarios('Luis', 'Belteton', 'Cardiología', '42105636', 'luis@hotmail.com', '2022-10-17', 'Activo');
call sp_AgregarVeterinarios('Cristian', 'Portillo', 'Fisioterapia', '56748932', 'cristian@gmail.com', '2023-04-12', 'Activo');
call sp_AgregarVeterinarios('René', 'Soto', 'Peluquería', '58374520', 'rené@hotmail.com', '2025-03-04', 'Activo');
call sp_AgregarVeterinarios('Diego', 'Alfaro', 'Nutrición animal', '50170096', 'diego@gmail.com', '2024-07-20', 'Inactivo');
call sp_AgregarVeterinarios('Jimena', 'Alfaro', 'Peluquería', '52417890', 'jimena@hotmail.com', '2022-02-01', 'Inactivo');


-- Listar Veterinarios
Delimiter $$
	create procedure sp_ListarVeterinarios()
		begin
			select codigoVeterinario,nombreVeterinario, apellidoVeterinario, especialidadVeterinario, telefonoVeterinario, correoVeterinario, fechaIngreso, estado from Veterinarios;
		end $$
Delimiter ;
call sp_ListarVeterinarios();

-- Eliminar Veterinarios
Delimiter $$
	create procedure sp_EliminarVeterinarios(
		in codigoV int)
	begin
		delete from Veterinarios V
			where V.codigoVeterinario = codigoV;
	end $$
Delimiter ;
-- call sp_EliminarVeterinarios(1);

-- Buscar Veterinarios
Delimiter $$
	create procedure sp_BuscarVeterinarios(
		in codigoV int)
	begin
		select codigoVeterinario,nombreVeterinario, apellidoVeterinario, especialidadVeterinario, telefonoVeterinario, correoVeterinario, fechaIngreso, estado from Veterinarios 
			where codigoVeterinario = codigoV;
	end $$
Delimiter ;
call sp_BuscarVeterinarios(2);

-- Editar Veterinarios
Delimiter $$
	create procedure sp_EditarVeterinarios(
		in codigoV int,
		in nombreV varchar(50),
        in apellidoV varchar(50),
        in especialidadV varchar(100), 
        in telefonoV varchar(8),
		in correoV varchar(100),
        in fechaI date,
        in estadoV  enum('Activo', 'Inactivo'))
	begin
		update Veterinarios V
			set  V.nombreVeterinario = nombreV, 
				 V.apellidoVeterinario= apellidoV,
				 V.especialidadVeterinario = especialidadV,
                 V.telefonoVeterinario = telefonoV,
                 V.correoVeterinario = correoV,
                 V.fechaIngreso =  fechaI,
                 V.estado = estadoV
			where V.codigoVeterinario = codigoV;
	end $$
Delimiter ;
call sp_EditarVeterinarios(13,'René', 'Soto', 'Peluquería', '58374520', 'rené@hotmail.com', '2025-03-10', 'Inactivo');

-- PROVEEDORES
-- Agregar Proveedores
Delimiter $$
	create procedure sp_AgregarProveedores(
		in nombreProveedor varchar(150),
		in direccionProveedor varchar(255),
		in telefonoProveedor varchar(8),
		in correoProveedor varchar(100))
	begin	
		insert into Proveedores(nombreProveedor, direccionProveedor, telefonoProveedor, correoProveedor)
			values(nombreProveedor, direccionProveedor, telefonoProveedor, correoProveedor);
	end $$
Delimiter ;
call sp_AgregarProveedores('Distribuidora Veterinaria San Martín', 'Zona 7, Ciudad de Guatemala', '45678901', 'vetmartin@gmail.com');
call sp_AgregarProveedores('Laboratorios El Gallo', 'Zona 11, Ciudad de Guatemala', '56897420', 'elgallo@gmail.com.gt');
call sp_AgregarProveedores('Agroveterinaria La Esperanza', 'Zona 18, Ciudad de Guatemala', '58742012', 'laesperanza@gmail.gt');
call sp_AgregarProveedores('Farmavet Guatemala', 'Zona 10, Ciudad de Guatemala', '48903456', 'farmavet@gmail.com.gt');
call sp_AgregarProveedores('Proveedora Animal S.A.', 'Zona 13, Ciudad de Guatemala', '75423105', 'proveedoraanimal@gmail.com');
call sp_AgregarProveedores('Distribuciones VetGlobal', 'Zona 12,, Ciudad de Guatemala', '48905678', 'vetglobal@gmail.com.gt');
call sp_AgregarProveedores('Grupo VetSalud', 'Zona 9, Ciudad de Guatemala', '53689742', 'vetsalud@gmail.com');
call sp_AgregarProveedores('Nutrición Animal Maya', 'Zona 1, Ciudad de Guatemala', '52741035', 'nutricionmaya@gmail.com.gt');
call sp_AgregarProveedores('VetDistribuciones del Norte', 'Zona 2, Ciudad de Guatemala', '74201369', 'vetnorte@gmail.com.gt');
call sp_AgregarProveedores('Suministros Veterinarios Central', 'Zona 6, Ciudad de Guatemala', '52689742', 'suvetcentral@gmail.gt');
call sp_AgregarProveedores('Animal Pharma S.A.', 'Zona 3, Ciudad de Guatemala', '45609876', 'animalpharma@gmail.gt');
call sp_AgregarProveedores('Distribuidora El Ganadero', 'Zona 8, Ciudad de Guatemala', '58764012', 'ganadero@gmail.gt');
call sp_AgregarProveedores('Grupo ProVet Guatemala', 'Zona 15, Ciudad de Guatemala', '78964520', 'provet@gmail.com.gt');
call sp_AgregarProveedores('Laboratorio Veterinario Quetzal', 'Zona 5,  Ciudad de Guatemala', '46789023', 'vetquetzal@hotmail.gt');
call sp_AgregarProveedores('Alimentos y Salud Animal S.A.', 'Zona 14,  Ciudad de Guatemala', '47892134', 'alimentosvet@hotmail.com.gt');

-- Listar Proveedores
Delimiter $$
	create procedure sp_ListarProveedores()
		begin
			select codigoProveedor,nombreProveedor, direccionProveedor, telefonoProveedor, correoProveedor from Proveedores;
		end $$
Delimiter ;
call sp_ListarProveedores();

-- Eliminar Proveedores
Delimiter $$
	create procedure sp_EliminarProveedores(
		in codigoP int)
	begin
		delete from Proveedores P
			where P.codigoProveedor = codigoP;
	end $$
Delimiter ;
-- call sp_EliminarProveedores(1);

-- Buscar Proveedores
Delimiter $$
	create procedure sp_BuscarProveedores(
		in codigoP int)
	begin
		select codigoProveedor,nombreProveedor, direccionProveedor, telefonoProveedor, correoProveedor from Proveedores 
			where codigoProveedor = codigoP;
	end $$
Delimiter ;
call sp_BuscarProveedores(2);

-- Editar Proveedores
Delimiter $$
	create procedure sp_EditarProveedores(
		in codigoP int,
		in nombreP varchar(50),
        in direccionP varchar(50),
        in telefonoP varchar(8),
		in correoP varchar(100))
	begin
		update 	Proveedores P
			set  P.nombreProveedor = nombreP,
				 P.direccionProveedor = direccionP,
                 P.telefonoProveedor = telefonoP,
                 P.correoProveedor  = correoP
			where P.codigoProveedor = codigoP;
	end $$
Delimiter ;
call sp_EditarProveedores(15,'Alimentos y Felicidad ', 'Amatitlán,  Ciudad de Guatemala', '56987420', 'alimentosfel@gmail.com.gt');

-- VACUNAS
-- Agregar Vacunas
Delimiter $$
	create procedure sp_AgregarVacunas(
		in nombreVacuna varchar(100),
		in descripcion varchar(255),
		in dosis varchar(100),
		in frecuenciaMes int)
	begin	
    insert into Vacunas(nombreVacuna, descripcion, dosis, frecuenciaMes)
		values(nombreVacuna, descripcion, dosis, frecuenciaMes);
	end $$
Delimiter ;
call sp_AgregarVacunas('Rabia', 'Prevención contra el virus de la rabia', '1 ml', 12);
call sp_AgregarVacunas('Parvovirus Canino', 'Protección contra el parvovirus en perros', '1 ml', 12);
call sp_AgregarVacunas('Moquillo Canino', 'Previene el moquillo en perros', '1 ml', 12);
call sp_AgregarVacunas('Hepatitis Infecciosa Canina', 'Protección hepática en perros', '1 ml', 12);
call sp_AgregarVacunas('Leptospirosis', 'Prevención de enfermedades bacterianas transmitidas por orina', '1 ml', 12);
call sp_AgregarVacunas('Tos de las Perreras (Bordetella)', 'Previene la traqueobronquitis infecciosa canina', '1 ml', 6);
call sp_AgregarVacunas('Vacuna Quíntuple (DHPP)', 'Combinación contra moquillo, hepatitis, parvovirus y parainfluenza', '1 ml', 12);
call sp_AgregarVacunas('Vacuna Séxtuple', 'Incluye DHPP más leptospirosis y coronavirus', '1 ml', 12);
call sp_AgregarVacunas('Coronavirus Canino', 'Prevención de enfermedades gastrointestinales', '1 ml', 12);
call sp_AgregarVacunas('Panleucopenia Felina', 'Protección contra virus felino mortal', '1 ml', 12);
call sp_AgregarVacunas('Calicivirus Felino', 'Prevención de enfermedades respiratorias en gatos', '1 ml', 12);
call sp_AgregarVacunas('Rinotraqueítis Felina', 'Evita infecciones respiratorias en gatos', '1 ml', 12);
call sp_AgregarVacunas('Leucemia Felina (FeLV)', 'Previene el virus de la leucemia felina', '1 ml', 12);
call sp_AgregarVacunas('Vacuna Triple Felina', 'Incluye panleucopenia, calicivirus y rinotraqueítis', '1 ml', 12);
call sp_AgregarVacunas('Vacuna Antiparasitaria General', 'Ayuda a prevenir infecciones por parásitos comunes', '2 ml', 6);

-- Listar Vacunas
Delimiter $$
	create procedure sp_ListarVacunas()
		begin
			select codigoVacuna,nombreVacuna, descripcion, dosis, frecuenciaMes from Vacunas;
		end $$
Delimiter ;
call sp_ListarVacunas();

-- Eliminar Vacunas
Delimiter $$
	create procedure sp_EliminarVacunas(
		in codigoVa int)
	begin
		delete from Vacunas V
			where V.codigoVacuna = codigoVa;
	end $$
Delimiter ;
-- call sp_EliminarVacunas(1);

-- Buscar Vacunas
Delimiter $$
	create procedure sp_BuscarVacunas(
		in codigoVa int)
	begin
		select codigoVacuna,nombreVacuna, descripcion, dosis, frecuenciaMes from Vacunas 
			where codigoVacuna = codigoVa;
	end $$
Delimiter ;
call sp_BuscarVacunas(2);

-- Editar Vacunas
Delimiter $$
	create procedure sp_EditarVacunas(
		in codigoVa int,
		in nombreVa varchar(100),
		in descripVa varchar(255),
		in dosisVa varchar(100),
		in frecuenciaMe int)
	begin
		update 	Vacunas V
			set  V.nombreVacuna = nombreVa,
				 V.descripcion = descripVa,
                 V.dosis = dosisVa,
                 V.frecuenciaMes  = frecuenciaMe
			where V.codigoVacuna = codigoVa;
	end $$
Delimiter ;
call sp_EditarVacunas(14,'Vacuna Quíntuple', 'Incluye protección contra moquillo, hepatitis, adenovirus tipo 2, parainfluenza y parvovirus', '1 ml', 13);

-- EMPLEADOS
-- Agregar Empleados
Delimiter $$
	create procedure sp_AgregarEmpleados(
		in nombreEmpleado varchar(75) ,
		in apellidoEmpleado varchar(75) ,
		in cargo varchar(50),
		in telefonoEmpleado varchar(8) ,
		in correoEmpleado varchar(100))
	begin	
    insert into Empleados(nombreEmpleado, apellidoEmpleado, cargo, telefonoEmpleado, correoEmpleado)
		values(nombreEmpleado, apellidoEmpleado, cargo, telefonoEmpleado, correoEmpleado);
	end $$
Delimiter ;
call sp_AgregarEmpleados('Mauricio', 'Folgard', 'Recepcionista', '58742010', 'mauricio@gmail.com');
call sp_AgregarEmpleados('Carlos', 'Pérez', 'Veterinario', '55983421', 'carlos@gmail.com');
call sp_AgregarEmpleados('Ana', 'Gutiérrez', 'Asistente Veterinario', '56783124', 'ana@gmail.com');
call sp_AgregarEmpleados('Laura', 'Martínez', 'Auxiliar de Limpieza', '55213476', 'laura@gmail.com');
call sp_AgregarEmpleados('Carlos', 'Lopez', 'Encargado de Farmacia', '56984723', 'carlos@gmail.com');
call sp_AgregarEmpleados('Jorge', 'Ramírez', 'Cajero', '58473219', 'jorge@gmail.com');
call sp_AgregarEmpleados('Verónica', 'Salazar', 'Técnico Veterinario', '55983672', 'veronica@gmail.com');
call sp_AgregarEmpleados('Ricardo', 'González', 'Encargado de Inventario', '56892341', 'ricardo@gmail.com');
call sp_AgregarEmpleados('María', 'Sánchez', 'Encargado de Atención al Cliente', '52243567', 'maria@gmail.com');
call sp_AgregarEmpleados('Patricia', 'Flores', 'Secretaria', '55910234', 'patricia@gmail.com');
call sp_AgregarEmpleados('José', 'Alvarado', 'Encargado de Baño y Peluquería', '57432108', 'jose@gmail.com');
call sp_AgregarEmpleados('Eduardo', 'Martínez', 'Encargado de Admisión', '58776432', 'eduardo@gmail.com');
call sp_AgregarEmpleados('Lina', 'Torres', 'Mensajero', '56891345', 'lina@gmail.com');
call sp_AgregarEmpleados('Ricardo', 'Vargas', 'Encargado de Ventas', '57321109', 'ricardo@gmail.com');
call sp_AgregarEmpleados('Marcela', 'López', 'Gerente de Clínica', '55247890', 'marcela@gmail.com');

-- Listar Empleados
Delimiter $$
	create procedure sp_ListarEmpleados()
		begin
			select codigoEmpleado,nombreEmpleado, apellidoEmpleado, cargo, telefonoEmpleado, correoEmpleado from Empleados;
		end $$
Delimiter ;
call sp_ListarEmpleados();

-- Eliminar Empleados
Delimiter $$
	create procedure sp_EliminarEmpleados(
		in codigoE int)
	begin
		delete from Empleados E
			where E.codigoEmpleado = codigoE;
	end $$
Delimiter ;
-- call sp_EliminarEmpleados(1);

-- Buscar Empleados
Delimiter $$
	create procedure sp_BuscarEmpleados(
		in codigoE int)
	begin
		select codigoEmpleado,nombreEmpleado, apellidoEmpleado, cargo, telefonoEmpleado, correoEmpleado from Empleados 
			where codigoEmpleado = codigoE;
	end $$
Delimiter ;
call sp_BuscarEmpleados(2);

-- Editar Empleados
Delimiter $$
	create procedure sp_EditarEmpleados(
		in codigoE int,
		in nombreE varchar(75) ,
		in apellidoE varchar(75) ,
		in cargoE varchar(50),
		in telefonoE varchar(8) ,
		in correoE varchar(100))
	begin
		update 	Empleados E
			set  E.nombreEmpleado = nombreE,
				 E.apellidoEmpleado = apellidoE,
                 E.cargo = cargoE,
                 E.telefonoEmpleado = telefonoE,
                 E.correoEmpleado = correoE
			where E.codigoEmpleado = codigoE;
	end $$
Delimiter ;
call sp_EditarEmpleados(3,'Ana', 'Gutiérrez', 'Asistente Veterinario', '56783124', 'ana@gmail.com');

-- MASCOTAS
-- Agregar Mascotas
Delimiter $$
	create procedure sp_AgregarMascotas(
		in nombreMascota varchar(50) ,
		in especie varchar(30) ,
		in raza varchar(50) ,
		in sexo enum('Macho', 'Hembra'),
		in fechaNacimiento date ,
		in color varchar(50),
		in pesoActualKg decimal(5,2),
		in codigoCliente int )
	begin	
		insert into Mascotas(nombreMascota, especie, raza, sexo, fechaNacimiento, color, pesoActualKg, codigoCliente)
			values(nombreMascota, especie, raza, sexo, fechaNacimiento, color, pesoActualKg, codigoCliente);
	end $$
Delimiter ;
call sp_AgregarMascotas('Luna', 'Perro', 'Pomerania', 'Hembra', '2022-08-20', 'Blanco', 3.2, 1);
call sp_AgregarMascotas('Kiwi', 'Ave', 'Cacatúa', 'Hembra', '2022-08-18', 'Amarillo y blanco', 0.3, 2);
call sp_AgregarMascotas('Milo', 'Gato', 'Persa', 'Macho', '2022-04-15', 'Crema', 4.5, 3);
call sp_AgregarMascotas('Toby', 'Conejo', 'Mini Rex', 'Macho', '2021-06-15', 'Gris claro', 1.5, 4);
call sp_AgregarMascotas('Rocky', 'Perro', 'Bulldog Francés', 'Macho', '2020-03-18', 'Gris', 11.0, 5);
call sp_AgregarMascotas('Misha', 'Gato', 'Bengala', 'Hembra', '2023-02-02', 'Manchado dorado', 5.0, 6);
call sp_AgregarMascotas('Rex', 'Reptil', 'Iguana Verde', 'Macho', '2020-07-22', 'Verde brillante', 4.0, 7);
call sp_AgregarMascotas('Bella', 'Perro', 'Chihuahua', 'Hembra', '2023-01-25', 'Beige', 2.8, 8);
call sp_AgregarMascotas('Leo', 'Gato', 'Maine Coon', 'Macho', '2020-10-11', 'Naranja', 6.8, 9);
call sp_AgregarMascotas('Copito', 'Conejo', 'Cabeza de León', 'Macho', '2021-04-05', 'Blanco', 1.8, 10);
call sp_AgregarMascotas('Simba', 'Perro', 'Husky Siberiano', 'Macho', '2021-12-03', 'Blanco y gris', 25.7, 11);
call sp_AgregarMascotas('Cleo', 'Gato', 'Esfinge', 'Hembra', '2022-09-17', 'Rosado', 4.0, 12);
call sp_AgregarMascotas('Sky', 'Ave', 'Periquito', 'Hembra', '2023-03-01', 'Azul y blanco', 0.1, 13);
call sp_AgregarMascotas('Max', 'Perro', 'Golden Retriever', 'Macho', '2021-05-10', 'Dorado', 30.5, 14);
call sp_AgregarMascotas('Nala', 'Gato', 'Siamés', 'Hembra', '2021-07-22', 'Blanco y marrón', 3.9, 15);


-- Listar Mascotas
Delimiter $$
	create procedure sp_ListarMascotas()
		begin
			select codigoMascota,nombreMascota, especie, raza, sexo, fechaNacimiento, color, pesoActualKg, codigoCliente from Mascotas;
		end $$
Delimiter ;
call sp_ListarMascotas();

-- Eliminar Mascotas
Delimiter $$
	create procedure sp_EliminarMascotas(
		in codigoM int)
	begin
		delete from Mascotas M
			where M.codigoMascota = codigoM;
	end $$
Delimiter ;
-- call sp_EliminarMascotas(1);

-- Buscar Mascotas
Delimiter $$
	create procedure sp_BuscarMascotas(
		in codigoM int)
	begin
		select codigoMascota,nombreMascota, especie, raza, sexo, fechaNacimiento, color, pesoActualKg, codigoCliente from Mascotas 
			where codigoMascota = codigoM;
	end $$
Delimiter ;
call sp_BuscarMascotas(2);

-- Editar Mascotas
Delimiter $$
	create procedure sp_EditarMascotas(
		in codigoM int,
		in nombreM varchar(50) ,
		in especieM varchar(30) ,
		in razaM varchar(50) ,
		in sexoM enum("Macho", "Hembra"),
		in fechaNa date ,
		in colorM varchar(50),
		in pesoActu decimal(5,2),
		in codigoC int)
	begin
		update 	Mascotas M
			set  M.nombreMascota = nombreM,
				 M.especie = especieM,
                 M.raza = razaM,
                 M.sexo = sexoM,
                 M.fechaNacimiento = fechaNa,
                 M.color = colorM,
                 M.pesoActualKg = pesoActu,
                 M.codigoCliente = codigoC
			where M.codigoMascota = codigoM;
	end $$
Delimiter ;
call sp_EditarMascotas(3, 'Milo', 'Gato', 'Siamés', 'Macho', '2022-04-15', 'Blanco y Gris', 4.8, 3);

-- CONSULTAS
-- Agregar Consultas
Delimiter $$
	create procedure sp_AgregarConsultas(
		in fechaConsulta datetime,
		in motivo varchar(255),
		in diagnostico varchar(255),
		in observaciones varchar(255),
		in codigoMascota int,
		in codigoVeterinario int)
	begin	
		insert into Consultas(fechaConsulta, motivo, diagnostico, observaciones, codigoMascota, codigoVeterinario)
			values(fechaConsulta, motivo, diagnostico, observaciones, codigoMascota, codigoVeterinario);
	end $$
Delimiter ;
-- Consultas mezcladas con fechas de 2025

call sp_AgregarConsultas('2025-01-12 10:00:00', 'Chequeo general', 'Revisión general de pelaje', 'Limpieza general y corte de uñas', 1, 5);
call sp_AgregarConsultas('2025-02-14 14:00:00', 'Emergencia médica', 'Infección urinaria', 'Se aplicó antibiótico y análisis de orina', 2, 12);
call sp_AgregarConsultas('2025-03-03 12:30:00', 'Chequeo veterinario', 'Revisión de dentadura', 'Leveza de sarro, se recomienda limpieza dental', 3, 8);
call sp_AgregarConsultas('2025-03-05 16:15:00', 'Consulta dermatológica', 'Baño y corte de pelo', 'Tratamiento para piel sensible y alergia', 4, 2);
call sp_AgregarConsultas('2025-04-05 09:30:00', 'Chequeo cardíaco', 'Revisión de corazón', 'Sin irregularidades, pulsaciones normales', 5, 10);
call sp_AgregarConsultas('2025-04-07 11:45:00', 'Revisión de oídos', 'Corte de uñas y limpieza de orejas', 'Corte de uñas y tratamiento antimicótico', 6, 7);
call sp_AgregarConsultas('2025-04-12 13:00:00', 'Diagnóstico digestivo', 'Problemas gástricos', 'Se recomendó dieta blanda por 3 días', 7, 15);
call sp_AgregarConsultas('2025-04-11 14:00:00', 'Problemas dermatológicos', 'Revisión de pelo y piel', 'Tratamiento hidratante para el pelaje', 8, 4);
call sp_AgregarConsultas('2025-03-07 10:30:00', 'Chequeo de ojos', 'Revisión ocular', 'No se encontraron problemas, vista en buen estado', 9, 3);
call sp_AgregarConsultas('2025-02-01 11:15:00', 'Emergencia médica', 'Corte en la pata', 'Se trató la herida y se aplicó vendaje', 10, 9);
call sp_AgregarConsultas('2025-01-18 12:30:00', 'Revisión dental', 'Corte de pelo y limpieza dental', 'Corte de pelo y limpieza de dientes', 11, 6);
call sp_AgregarConsultas('2025-01-20 13:45:00', 'Chequeo veterinario', 'Revisión de riñones', 'Recomendación de análisis de sangre para revisión', 12, 1);
call sp_AgregarConsultas('2024-12-30 10:00:00', 'Consulta preventiva', 'Corte de uñas y limpieza dental', 'Corte de uñas y limpieza de dientes', 13, 13);
call sp_AgregarConsultas('2025-02-09 11:00:00', 'Emergencia médica', 'Enfermedad respiratoria', 'Se administraron antibióticos y expectorantes', 14, 14);
call sp_AgregarConsultas('2025-01-14 12:30:00', 'Control de salud', 'Corte de pelo y limpieza dental', 'Corte de pelo y limpieza dental', 15, 11);




-- Listar Consultas
Delimiter $$
	create procedure sp_ListarConsultas()
		begin
			select codigoConsulta,fechaConsulta, motivo, diagnostico, observaciones, codigoMascota, codigoVeterinario from Consultas;
		end $$
Delimiter ;
call sp_ListarConsultas();

-- Eliminar Consultas
Delimiter $$
	create procedure sp_EliminarConsultas(
		in codigoCon int)
	begin
		delete from Consultas C
			where C.codigoConsulta = codigoCon;
	end $$
Delimiter ;
-- call sp_EliminarConsultas(1);

-- Buscar Consultas
Delimiter $$
	create procedure sp_BuscarConsultas(
		in codigoCon int)
	begin
		select codigoConsulta,fechaConsulta, motivo, diagnostico, observaciones, codigoMascota, codigoVeterinario from Consultas 
			where codigoConsulta = codigoCon;
	end $$
Delimiter ;
call sp_BuscarConsultas(2);

-- Editar Consultas
Delimiter $$
	create procedure sp_EditarConsultas(
		in codigoCon int,
		in fechaCo datetime,
		in motivoCo varchar(255),
		in diagnosticoCo varchar(255),
		in observacionesCo varchar(255),
		in codigoMa int,
		in codigoVe int)
	begin
		update 	Consultas C
			set  C.fechaConsulta = fechaCo,
				 C.motivo = motivoCo,
                 C.diagnostico = diagnosticoCo,
                 C.observaciones = observacionesCo,
                 C.codigoMascota = codigoMa,
                 C.codigoVeterinario = codigoVe
			where C.codigoConsulta = codigoCon;
	end $$
Delimiter ;
call sp_EditarConsultas(5, '2025-05-01 10:00:00', 'Control postoperatorio', 'Revisión de sutura y signos vitales', 'Todo dentro de lo normal, sin signos de infección', 5, 10);

-- TRATAMIENTOS
-- Agregar Tratamientos
Delimiter $$
	create procedure sp_AgregarTratamientos(
		in descripcion varchar(255),
		in fechaInicio date,
		in fechaFin date,
		in medicamentosIndicados varchar(250),
		in codigoConsulta int)
	begin	
		insert into Tratamientos(descripcion, fechaInicio, fechaFin, medicamentosIndicados, codigoConsulta)
			values(descripcion, fechaInicio, fechaFin, medicamentosIndicados, codigoConsulta);
	end $$
Delimiter ;
call sp_AgregarTratamientos('Tratamiento de piel para pelaje opaco', '2025-01-12', '2025-01-19', 'Omega 3, Shampoo hipoalergénico', 1);
call sp_AgregarTratamientos('Antibióticos para infección urinaria', '2025-02-14', '2025-02-21', 'Amoxicilina, Cranberry Vet', 2);
call sp_AgregarTratamientos('Limpieza bucal', '2025-03-03', '2025-03-05', 'Enjuague oral VetClean', 3);
call sp_AgregarTratamientos('Antialérgico por dermatitis', '2025-03-05', '2025-03-10', 'CorticoVet, crema tópica', 4);
call sp_AgregarTratamientos('Control cardíaco preventivo', '2025-04-05', '2025-04-12', 'Suplemento cardíaco CardioPet', 5);
call sp_AgregarTratamientos('Limpieza de oídos con antimicótico', '2025-04-07', '2025-04-10', 'Oticlean, crema antifúngica', 6);
call sp_AgregarTratamientos('Tratamiento digestivo leve', '2025-04-12', '2025-04-15', 'Dieta blanda, Omeprazol Vet', 7);
call sp_AgregarTratamientos('Hidratación de piel', '2025-04-11', '2025-04-18', 'Shampoo hidratante, crema DermoPet', 8);
call sp_AgregarTratamientos('Lágrimas artificiales', '2025-03-07', '2025-03-14', 'LubriVet', 9);
call sp_AgregarTratamientos('Tratamiento para herida en pata', '2025-02-01', '2025-02-07', 'Yodo povidona, Vendaje VetFix', 10);
call sp_AgregarTratamientos('Limpieza dental completa', '2025-01-18', '2025-01-19', 'Cepillo dental, pasta enzimática', 11);
call sp_AgregarTratamientos('Análisis renal con dieta', '2025-01-20', '2025-01-30', 'Suplemento renal RenalCare', 12);
call sp_AgregarTratamientos('Tratamiento preventivo', '2024-12-30', '2025-01-03', 'Vitaminas, antiparasitario', 13);
call sp_AgregarTratamientos('Antibióticos y expectorantes', '2025-02-09', '2025-02-16', 'Clavulox, ExpectoranPet', 14);
call sp_AgregarTratamientos('Cuidado dental y pelaje', '2025-01-14', '2025-01-18', 'Crema dental y shampoo nutritivo', 15);

-- Listar Tratamientos
Delimiter $$
	create procedure sp_ListarTratamientos()
		begin
			select codigoTratamiento,descripcion, fechaInicio, fechaFin, medicamentosIndicados, codigoConsulta from Tratamientos;
		end $$
Delimiter ;
call sp_ListarTratamientos();

-- Eliminar Tratamientos
Delimiter $$
	create procedure sp_EliminarTratamientos(
		in codigoT int)
	begin
		delete from Tratamientos T
			where T.codigoTratamiento = codigoT;
	end $$
Delimiter ;
-- call sp_EliminarTratamientos(1);

-- Buscar Tratamientos
Delimiter $$
	create procedure sp_BuscarTratamientos(
		in codigoT int)
	begin
		select codigoTratamiento,descripcion, fechaInicio, fechaFin, medicamentosIndicados, codigoConsulta from Tratamientos 
			where codigoTratamiento = codigoT;
	end $$
Delimiter ;
call sp_BuscarTratamientos(2);

-- Editar Tratamientos
Delimiter $$
	create procedure sp_EditarTratamientos(
		in codigoT int,
		in descrip varchar(255),
		in fechaI date,
		in fechaF date,
		in medicamentosIn varchar(250),
		in codigoCon int)
	begin
		update 	Tratamientos T
			set  T.descripcion = descrip,
				 T.fechaInicio = fechaI,
                 T.fechaFin = fechaF,
                 T.medicamentosIndicados = medicamentosIn,
                 T.codigoConsulta = codigoCon
			where T.codigoTratamiento = codigoT;
	end $$
Delimiter ;
call sp_EditarTratamientos(3, 'Tratamiento bucal intensivo', '2025-03-04', '2025-03-10', 'Enjuague bucal  y dieta  especial', 3);

-- CITAS
-- Agregar Citas
Delimiter $$
	create procedure sp_AgregarCitas(
		in fechaCita date,
		in horaCita time,
		in motivo varchar(250) ,
		in estado enum('Pendiente','Completado','Cancelado'),
		in codigoMascota int,
		in codigoVeterinario int )
	begin	
		insert into Citas(fechaCita, horaCita, motivo, estado, codigoMascota, codigoVeterinario)
			values(fechaCita, horaCita, motivo, estado, codigoMascota, codigoVeterinario);
	end $$
Delimiter ;
call sp_AgregarCitas('2025-01-05', '09:30:00', 'Aplicación de vacuna contra la Rabia', 'Pendiente', 1, 7);
call sp_AgregarCitas('2025-01-12', '11:00:00', 'Consulta por vómito', 'Completado', 2, 12);
call sp_AgregarCitas('2025-01-18', '15:00:00', 'Servicio de grooming completo', 'Pendiente', 3, 5);
call sp_AgregarCitas('2025-01-22', '10:45:00', 'Chequeo post-operatorio', 'Completado', 4, 9);
call sp_AgregarCitas('2025-02-01', '08:30:00', 'Vacuna Quíntuple', 'Cancelado', 5, 2);
call sp_AgregarCitas('2025-02-10', '14:00:00', 'Corte de uñas y baño medicado', 'Pendiente', 6, 11);
call sp_AgregarCitas('2025-02-15', '16:30:00', 'Vacuna contra Parvovirus Canino', 'Completado', 7, 8);
call sp_AgregarCitas('2025-02-20', '12:00:00', 'Limpieza dental y grooming', 'Pendiente', 8, 3);
call sp_AgregarCitas('2025-03-02', '13:15:00', 'Vacuna contra Moquillo Canino', 'Completado', 9, 6);
call sp_AgregarCitas('2025-03-08', '10:00:00', 'Corte de pelo y limpieza de oídos', 'Pendiente', 10, 14);
call sp_AgregarCitas('2025-03-14', '09:00:00', 'Aplicación de vacuna contra Leptospirosis', 'Cancelado', 11, 13);
call sp_AgregarCitas('2025-03-20', '11:45:00', 'Consulta por diarrea', 'Completado', 12, 1);
call sp_AgregarCitas('2025-04-01', '17:00:00', 'Vacuna contra Coronavirus Canino', 'Pendiente', 13, 4);
call sp_AgregarCitas('2025-04-10', '15:30:00', 'Baño antipulgas y corte de uñas', 'Completado', 14, 15);
call sp_AgregarCitas('2025-04-14', '08:00:00', 'Aplicación de Vacuna Triple Felina', 'Pendiente', 15, 10);


-- Listar Citas
Delimiter $$
	create procedure sp_ListarCitas()
		begin
			select codigoCita,fechaCita, horaCita, motivo, estado, codigoMascota, codigoVeterinario from Citas;
		end $$
Delimiter ;
call sp_ListarCitas();

-- Eliminar Citas
Delimiter $$
	create procedure sp_EliminarCitas(
		in codigoCi int)
	begin
		delete from Citas Ci
			where Ci.codigoCita = codigoCi;
	end $$
Delimiter ;
-- call sp_EliminarCitas(1);

-- Buscar Citas
Delimiter $$
	create procedure sp_BuscarCitas(
		in codigoCi int)
	begin
		select codigoCita,fechaCita, horaCita, motivo, estado, codigoMascota, codigoVeterinario from Citas 
			where codigoCita = codigoCi;
	end $$
Delimiter ;
call sp_BuscarCitas(2);

-- Editar Citas
Delimiter $$
	create procedure sp_EditarCitas(
		in codigoCi int,
		in fechaCi date,
		in horaCi time,
		in motivoCi varchar(250) ,
		in estadoCi enum('Pendiente','Completado','Cancelado'),
		in codigoMa int,
		in codigoVe int )
	begin
		update 	Citas Ci
			set  Ci.fechaCita = fechaCi,
				 Ci.horaCita = horaCi,
                 Ci.motivo = motivoCi,
                 Ci.estado = estadoCi,
                 Ci.codigoMascota = codigoMa,
                 Ci.codigoVeterinario = codigoVe
			where Ci.codigoCita = codigoCi;
	end $$
Delimiter ;
call sp_EditarCitas(5, '2025-04-20', '10:30:00', 'Vacuna contra Leucemia Felina (FeLV)', 'Completado', 5, 2);

-- VACUNACIONES
-- Agregar Vacunaciones
Delimiter $$
	create procedure sp_AgregarVacunaciones(
		in fechaAplicacion date,
		in observaciones varchar(250),
		in codigoMascota int ,
		in codigoVacuna int,
		in codigoVeterinario int)	
	begin	
		insert into Vacunaciones(fechaAplicacion, observaciones, codigoMascota, codigoVacuna, codigoVeterinario)
			values(fechaAplicacion, observaciones, codigoMascota, codigoVacuna, codigoVeterinario);
	end $$
Delimiter ;
call sp_AgregarVacunaciones('2025-01-07', 'Prevención contra el virus de la rabia', 1, 1, 7);
call sp_AgregarVacunaciones('2025-01-10', 'Protección contra el parvovirus en perros', 2, 2, 12);
call sp_AgregarVacunaciones('2025-01-15', 'Previene el moquillo en perros', 3, 3, 5);
call sp_AgregarVacunaciones('2025-01-20', 'Protección hepática en perros', 4, 4, 9);
call sp_AgregarVacunaciones('2025-01-25', 'Prevención de enfermedades bacterianas transmitidas por orina', 5, 5, 2);
call sp_AgregarVacunaciones('2025-02-02', 'Previene la traqueobronquitis infecciosa canina', 6, 6, 11);
call sp_AgregarVacunaciones('2025-02-10', 'Combinación contra moquillo, hepatitis, parvovirus y parainfluenza', 7, 7, 8);
call sp_AgregarVacunaciones('2025-02-15', 'Incluye DHPP más leptospirosis y coronavirus', 8, 8, 3);
call sp_AgregarVacunaciones('2025-02-20', 'Prevención de enfermedades gastrointestinales', 9, 9, 6);
call sp_AgregarVacunaciones('2025-02-25', 'Protección contra virus felino mortal', 10, 10, 14);
call sp_AgregarVacunaciones('2025-03-01', 'Prevención de enfermedades respiratorias en gatos', 11, 11, 13);
call sp_AgregarVacunaciones('2025-03-05', 'Evita infecciones respiratorias en gatos', 12, 12, 1);
call sp_AgregarVacunaciones('2025-03-12', 'Previene el virus de la leucemia felina', 13, 13, 4);
call sp_AgregarVacunaciones('2025-03-18', 'Incluye panleucopenia, calicivirus y rinotraqueítis', 14, 14, 15);
call sp_AgregarVacunaciones('2025-03-22', 'Ayuda a prevenir infecciones por parásitos comunes', 15, 15, 10);



-- Listar Vacunaciones
Delimiter $$
	create procedure sp_ListarVacunaciones()
		begin
			select codigoVacunacion,fechaAplicacion, observaciones, codigoMascota, codigoVacuna, codigoVeterinario from Vacunaciones;
		end $$
Delimiter ;
call sp_ListarVacunaciones();

-- Eliminar Vacunaciones
Delimiter $$
	create procedure sp_EliminarVacunaciones(
		in codigoVa int)
	begin
		delete from Vacunaciones V
			where V.codigoVacunacion = codigoVa;
	end $$
Delimiter ;
-- call sp_EliminarVacunaciones(1);

-- Buscar Vacunaciones
Delimiter $$
	create procedure sp_BuscarVacunaciones(
		in codigoVa int)
	begin
		select codigoVacunacion,fechaAplicacion, observaciones, codigoMascota, codigoVacuna, codigoVeterinario from Vacunaciones 
			where codigoVacunacion = codigoVa;
	end $$
Delimiter ;
call sp_BuscarVacunaciones(2);

-- Editar Vacunaciones
Delimiter $$
	create procedure sp_EditarVacunaciones(
		in codigoVacuna int,
		in fechaAp date,
		in observa varchar(250),
		in codigoMa int ,
		in codigoVa int,
		in codigoVe int )
	begin
		update 	Vacunaciones V
			set  V.fechaAplicacion = fechaAp,
				 V.observaciones = observa,
                 V.codigoMascota = codigoMa,
                 V.codigoVacuna = codigoVa,
                 V.codigoVeterinario = codigoVe
			where V.codigoVacunacion = codigoVacuna;
	end $$
Delimiter ;
call sp_EditarVacunaciones(1, '2025-04-01', 'Vacuna aplicada correctamente, no presenta reacciones adversas', 1, 1, 7);

-- MEDICAMENTOS
-- Agregar Medicamentos
Delimiter $$
	create procedure sp_AgregarMedicamentos(
		in nombreMedicamento varchar(100),
		in  descripcion varchar(250),
		in stock int ,
		in precioUnitario decimal(10,2),
		in fechaVencimiento date,
		in codigoProveedor int)	
	begin	
		insert into Medicamentos(nombreMedicamento, descripcion, stock, precioUnitario, fechaVencimiento, codigoProveedor)
			values(nombreMedicamento, descripcion, stock, precioUnitario, fechaVencimiento, codigoProveedor);
	end $$
Delimiter ;
-- MEDICAMENTOS
call sp_AgregarMedicamentos('Ivermectina 1%', 'Antiparasitos', 120, 25.50, '2026-01-15', 1);
call sp_AgregarMedicamentos('Enrofloxacina 10%', 'Antibiótico para infecciones bacterianas', 80, 32.00, '2025-10-10', 2);
call sp_AgregarMedicamentos('Vitamax Plus', 'Multivitamínico para ganado y mascotas', 150, 15.75, '2026-06-20', 3);
call sp_AgregarMedicamentos('Ketoprofeno 10%', 'Antiinflamatorio no esteroideo', 60, 40.90, '2025-12-05', 4);
call sp_AgregarMedicamentos('Amoxicilina 500mg', 'Antibiótico', 200, 0.85, '2026-03-01', 5);
call sp_AgregarMedicamentos('Florfenicol 30%', 'Antibiótico para uso veterinario en aves y ganado', 50, 55.00, '2026-08-12', 6);
call sp_AgregarMedicamentos('Vitaminas ADE', 'Vitaminas liposolubles inyectables', 90, 18.30, '2026-04-18', 7);
call sp_AgregarMedicamentos('Desparasitante Triple Acción', 'Control de parásitos internos y externos', 110, 22.10, '2025-09-30', 8);
call sp_AgregarMedicamentos('Doxiciclina 100mg', 'Antibiótico para infecciones respiratorias y urinarias', 130, 1.20, '2026-05-10', 9);
call sp_AgregarMedicamentos('Electrolitos Plus', 'Rehidratante oral para animales en recuperación', 140, 5.90, '2026-07-25', 10);
call sp_AgregarMedicamentos('Tylosina 20%', 'Antibiótico para uso veterinario en aves', 70, 29.60, '2025-11-30', 11);
call sp_AgregarMedicamentos('Sulfametoxazol + Trimetoprim', 'Antibacteriano combinado', 95, 3.45, '2026-01-05', 12);
call sp_AgregarMedicamentos('Meloxicam 2%', 'Antiinflamatorio y analgésico para mascotas', 100, 36.20, '2026-02-28', 13);
call sp_AgregarMedicamentos('Suero Glucosado 5%', 'Solución intravenosa rehidratante', 160, 12.80, '2026-09-15', 14);
call sp_AgregarMedicamentos('Albendazol 10%', 'Desparasitante', 115, 26.75, '2026-03-30', 15);


-- Listar Medicamentos
Delimiter $$
	create procedure sp_ListarMedicamentos()
		begin
			select codigoMedicamento,nombreMedicamento, descripcion, stock, precioUnitario, fechaVencimiento, codigoProveedor from Medicamentos;
		end $$
Delimiter ;
call sp_ListarMedicamentos();

-- Eliminar Medicamentos
Delimiter $$
	create procedure sp_EliminarMedicamentos(
		in codigoMe int)
	begin
		delete from Medicamentos M
			where M.codigoMedicamento = codigoMe;
	end $$
Delimiter ;
-- call sp_EliminarMedicamentos(1);

-- Buscar Medicamentos
Delimiter $$
	create procedure sp_BuscarMedicamentos(
		in codigoMe int)
	begin
		select codigoMedicamento,nombreMedicamento, descripcion, stock, precioUnitario, fechaVencimiento, codigoProveedor from Medicamentos 
			where codigoMedicamento = codigoMe;
	end $$
Delimiter ;
call sp_BuscarMedicamentos(2);

-- Editar Medicamentos
Delimiter $$
	create procedure sp_EditarMedicamentos(
		in codigoMe int,	
		in nombreMe varchar(100),
		in  descripcionMe varchar(250),
		in stockMe int ,
		in precioUni decimal(10,2),
		in fechaVenci date,
		in codigoP int )
	begin
		update 	Medicamentos Me
			set  Me.nombreMedicamento = nombreMe,
				 Me.descripcion = descripcionMe,
                 Me.stock = stockMe,
				 Me.precioUnitario = precioUni,
                 Me.fechaVencimiento = fechaVenci,
                 Me.codigoProveedor = codigoP
			where Me.codigoMedicamento = codigoMe;
	end $$
Delimiter ;
call sp_EditarMedicamentos(15,'Albendazol 10%', 'Desparasitante', 115, 26.75, '2025-08-30', 15);

-- RECETAS
-- Agregar Recetas
Delimiter $$
	create procedure sp_AgregarRecetas(
		in dosis varchar(100) ,
		in frecuencia varchar(100),
		in duracionDia int,
		in indicaciones varchar(250),
		in codigoConsulta int,
		in codigoMedicamento int)	
	begin	
		insert into Recetas(dosis, frecuencia, duracionDia, indicaciones, codigoConsulta, codigoMedicamento)
			values(dosis, frecuencia, duracionDia, indicaciones, codigoConsulta, codigoMedicamento);
	end $$
Delimiter ;
-- RECETAS
call sp_AgregarRecetas('1 mL por cada 10 kg de peso', 'Cada 24 horas', 5, 'Administrar con comida', 7, 3);
call sp_AgregarRecetas('500 mg', 'Cada 12 horas', 7, 'Asegurar que el animal beba suficiente agua', 12, 5);
call sp_AgregarRecetas('2 mL por cada 20 kg', 'Cada 24 horas', 3, 'Aplicar vía intramuscular', 1, 14);
call sp_AgregarRecetas('1 tableta', 'Cada 8 horas', 10, 'No suspender el tratamiento antes de tiempo', 4, 2);
call sp_AgregarRecetas('3 gotas por ojo', 'Cada 6 horas', 4, 'Evitar que el animal se rasque', 10, 6);
call sp_AgregarRecetas('5 mL', 'Cada 12 horas', 6, 'Agitar bien antes de usar', 14, 1);
call sp_AgregarRecetas('1 comprimido por cada 10 kg', 'Cada 24 horas', 5, 'No administrar en ayunas', 3, 10);
call sp_AgregarRecetas('1 mL', 'Cada 48 horas', 2, 'Mantener refrigerado', 9, 15);
call sp_AgregarRecetas('100 mg/kg', 'Cada 12 horas', 7, 'Usar jeringa dosificadora', 2, 9);
call sp_AgregarRecetas('10 mL', 'Cada 8 horas', 3, 'Suspender si hay vómito', 6, 4);
call sp_AgregarRecetas('1 g', 'Cada 24 horas', 3, 'Inyectar lentamente', 13, 8);
call sp_AgregarRecetas('0.5 mL por kg', 'Cada 24 horas', 4, 'Observar reacciones adversas', 11, 11);
call sp_AgregarRecetas('15 gotas', 'Cada 6 horas', 5, 'Diluir en agua', 5, 13);
call sp_AgregarRecetas('2 cápsulas', 'Cada 12 horas', 6, 'No usar en hembras preñadas', 8, 12);
call sp_AgregarRecetas('1 dosis única', 'Una sola vez', 1, 'Administrar antes de vacunar', 15, 7);

-- Listar Recetas
Delimiter $$
	create procedure sp_ListarRecetas()
		begin
			select codigoReceta,dosis, frecuencia, duracionDia, indicaciones, codigoConsulta, codigoMedicamento from Recetas;
		end $$
Delimiter ;
call sp_ListarRecetas();

-- Eliminar Recetas
Delimiter $$
	create procedure sp_EliminarRecetas(
		in codigoRe int)
	begin
		delete from Recetas R
			where R.codigoReceta = codigoRe;
	end $$
Delimiter ;
-- call sp_EliminarRecetas(1);

-- Buscar Recetas
Delimiter $$
	create procedure sp_BuscarRecetas(
		in codigoRe int)
	begin
		select codigoReceta,dosis, frecuencia, duracionDia, indicaciones, codigoConsulta, codigoMedicamento from Recetas 
			where codigoReceta = codigoRe;
	end $$
Delimiter ;
call sp_BuscarRecetas(2);

-- Editar Recetas
Delimiter $$
	create procedure sp_EditarRecetas(
		in codigoRe int,
		in dosisR varchar(100) ,
		in frecuenciaR varchar(100),
		in duracionD int,
		in indicacionesR varchar(250),
		in codigoCon int,
		in codigoMe int)
	begin
		update 	Recetas R
			set  R.dosis = dosisR,
				 R.frecuencia = frecuenciaR,
                 R.duracionDia = duracionD,
				 R.indicaciones = indicacionesR,
                 R.codigoConsulta = codigoCon,
                 R.codigoMedicamento = codigoMe
			where R.codigoReceta = codigoRe;
	end $$
Delimiter ;
call sp_EditarRecetas(1,'2 mL por cada 15 kg de peso', 'Cada 12 horas', 7, 'Aplicar después de alimentarlo', 7, 3);

-- FACTURAS
-- Agregar Facturas
Delimiter $$
	create procedure sp_AgregarFacturas(
		in fechaEmision date ,
		in total decimal (10,2),
		in metodoPago enum('Efectivo','Tarjeta', 'Transferencia'),
		in codigoCliente int,
		in codigoEmpleado int)	
	begin	
		insert into Facturas(fechaEmision, total, metodoPago, codigoCliente, codigoEmpleado)
			values(fechaEmision, total, metodoPago, codigoCliente, codigoEmpleado);
	end $$
Delimiter ;
-- FACTURAS
call sp_AgregarFacturas('2025-04-01', 250.00, 'Efectivo', 5, 12);
call sp_AgregarFacturas('2025-04-02', 785.50, 'Tarjeta', 13, 3);
call sp_AgregarFacturas('2025-04-03', 130.75, 'Transferencia', 2, 9);
call sp_AgregarFacturas('2025-04-04', 452.30, 'Efectivo', 8, 1);
call sp_AgregarFacturas('2025-04-05', 999.99, 'Tarjeta', 11, 6);
call sp_AgregarFacturas('2025-04-06', 75.00, 'Transferencia', 3, 10);
call sp_AgregarFacturas('2025-04-07', 210.20, 'Efectivo', 7, 4);
call sp_AgregarFacturas('2025-04-08', 600.00, 'Tarjeta', 10, 2);
call sp_AgregarFacturas('2025-04-09', 355.90, 'Efectivo', 15, 5);
call sp_AgregarFacturas('2025-04-10', 180.40, 'Transferencia', 1, 14);
call sp_AgregarFacturas('2025-04-11', 425.00, 'Tarjeta', 4, 13);
call sp_AgregarFacturas('2025-04-12', 500.00, 'Efectivo', 12, 7);
call sp_AgregarFacturas('2025-04-13', 220.10, 'Transferencia', 9, 11);
call sp_AgregarFacturas('2025-04-14', 799.99, 'Tarjeta', 6, 8);
call sp_AgregarFacturas('2025-04-15', 150.00, 'Efectivo', 14, 15);

-- Listar Facturas
Delimiter $$
	create procedure sp_ListarFacturas()
		begin
			select codigoFactura,fechaEmision, total, metodoPago, codigoCliente, codigoEmpleado from Facturas;
		end $$
Delimiter ;
call sp_ListarFacturas();

-- Eliminar Facturas
Delimiter $$
	create procedure sp_EliminarFacturas(
		in codigoF int)
	begin
		delete from Facturas F
			where F.codigoFactura = codigoF;
	end $$
Delimiter ;
-- call sp_EliminarFacturas(1);

-- Buscar Facturas
Delimiter $$
	create procedure sp_BuscarFacturas(
		in codigoF int)
	begin
		select codigoFactura,fechaEmision, total, metodoPago, codigoCliente, codigoEmpleado from Facturas 
			where codigoFactura = codigoF;
	end $$
Delimiter ;
call sp_BuscarFacturas(2);

-- Editar Facturas
Delimiter $$
	create procedure sp_EditarFacturas(
		in codigoF int,
		in fechaE date ,
		in totalF decimal (10,2),
		in metodoPa enum('Efectivo','Tarjeta', 'Transferencia'),
		in codigoC int,
		in codigoE int)
	begin
		update 	Facturas F
			set  F.fechaEmision = fechaE,
				 F.total = totalF,
                 F.metodoPago = metodoPa,
				 F.codigoCliente = codigoC,
                 F.codigoEmpleado = codigoE
			where F.codigoFactura = codigoF;
	end $$
Delimiter ;
call sp_EditarFacturas(15,'2025-03-15', 150.00, 'Transferencia', 14, 15 );

-- COMPRAS
-- Agregar Compras
Delimiter $$
	create procedure sp_AgregarCompras(
		in fechaCompra date,
		in total decimal(10,2) ,
		in detalle varchar(255),
		in codigoProveedor int )	
	begin	
		insert into Compras(fechaCompra, total, detalle, codigoProveedor)
			values(fechaCompra, total, detalle, codigoProveedor);
	end $$
Delimiter ;
call sp_AgregarCompras('2025-04-01', 500.00, 'Vacunas para perros', 3);
call sp_AgregarCompras('2025-04-02', 250.00, 'Medicamentos para gatos', 7);
call sp_AgregarCompras('2025-04-03', 300.00, 'Vitaminas para mascotas', 1);
call sp_AgregarCompras('2025-04-04', 450.00, 'Alimento para perros', 5);
call sp_AgregarCompras('2025-04-05', 600.00, 'Alimento para gatos', 9);
call sp_AgregarCompras('2025-04-06', 550.00, 'Desparasitantes', 2);
call sp_AgregarCompras('2025-04-07', 700.00, 'Shampoo para perros', 12); 
call sp_AgregarCompras('2025-04-08', 320.00, 'Pomadas para heridas', 4);
call sp_AgregarCompras('2025-04-09', 410.00, 'Vitaminas líquidas', 11);
call sp_AgregarCompras('2025-04-10', 300.00, 'Antibióticos básicos', 6);
call sp_AgregarCompras('2025-04-11', 290.00, 'Collares antipulgas', 10);
call sp_AgregarCompras('2025-04-12', 450.00, 'Cepillos para pelaje', 8); 
call sp_AgregarCompras('2025-04-13', 360.00, 'Spray para pulgas', 15);
call sp_AgregarCompras('2025-04-14', 200.00, 'Algodón y alcohol', 13);
call sp_AgregarCompras('2025-04-15', 520.00, 'Jeringas y agujas', 14);


-- Listar Compras
Delimiter $$
	create procedure sp_ListarCompras()
		begin
			select codigoCompra,fechaCompra, total, detalle, codigoProveedor from Compras;
		end $$
Delimiter ;
call sp_ListarCompras();

-- Eliminar Compras
Delimiter $$
	create procedure sp_EliminarCompras(
		in codigoCom int)
	begin
		delete from Compras Co
			where Co.codigoCompra = codigoCom;
	end $$
Delimiter ;
-- call sp_EliminarCompras(1);

-- Buscar Compras
Delimiter $$
	create procedure sp_BuscarCompras(
		in codigoCom int)
	begin
		select codigoCompra,fechaCompra, total, detalle, codigoProveedor from Compras Co
			where Co.codigoCompra = codigoCom ;
	end $$
Delimiter ;
call sp_BuscarCompras(2);

-- Editar Compras
Delimiter $$
	create procedure sp_EditarCompras(
		in codigoCo int,
		in fechaCom date,
		in totalCom decimal(10,2),
		in detalleCom varchar(255),
		in codigoPro int)
	begin
		update 	Compras Co
			set  Co.fechaCompra = fechaCom,
				 Co.total = totalCom,
                 Co.detalle = detalleCom,
				 Co.codigoProveedor = codigoPro
			where Co.codigoCompra = codigoCo;
	end $$
Delimiter ;
call sp_EditarCompras(15,'2025-04-15', 820.00, 'Jeringas y agujas', 14);


-- Reporte de clientes a imprimir
Delimiter $$
	create procedure sp_ListarClientesImprimir()
		begin
			select codigoCliente as 'Codigo',concat(nombreCliente, ' ' ,apellidoCliente) as 'Nombre Completo', telefonoCliente as 'Telefono', direccionCliente as 'Dirección', fechaRegistro as 'Fecha Registro'
				from Clientes;
		end $$
Delimiter ;
call sp_ListarClientesImprimir();

-- Primer reporte a imprimir
Delimiter $$
	create procedure sp_PrimerReporteImprimir()
		begin
			select Me.nombreMedicamento 'Nombre Medicamento' , R.dosis as 'Dosis', R.duracionDia as 'Duracion en días', M.nombreMascota as 'Nombre Mascota'
				from Recetas R 
                inner join Medicamentos Me
					on R.codigoMedicamento = Me.codigoMedicamento
				inner join Consultas Co 
					on R.codigoConsulta = Co.codigoConsulta
				inner join Mascotas M
					on Co.codigoMascota = M.codigoMascota;
		end $$
Delimiter ;
call sp_PrimerReporteImprimir();

-- Segundo reporte a imprimir
Delimiter $$
	create procedure sp_SegundoReporteImprimir()
		begin
			select V.nombreVacuna as 'Vacuna', Va.fechaAplicacion as 'Fecha de Vacunación',Vet.nombreVeterinario as 'Veterinario', M.nombreMascota as 'Mascota', C.nombreCliente as 'Cliente'
				from Vacunaciones Va 
                inner join  Vacunas V 
					on Va.codigoVacuna = V.codigoVacuna
				inner join Veterinarios Vet
					on Va.codigoVeterinario = Vet.codigoVeterinario
				inner join Mascotas M 
					on Va.codigoMascota = M.codigoMascota
				inner join Clientes C 
					on M.codigoCliente = C.codigoCliente;
		end $$
Delimiter ;
call sp_SegundoReporteImprimir();

-- Tercer reporte a imprimir
Delimiter $$
	create procedure sp_TercerReporteImprimir(in codigoF int)
		begin
			select F.fechaEmision as 'Fecha de Emisión', F.total as 'Total', F.metodoPago as 'Método de Pago', E.nombreEmpleado as 'Empleado', C.nombreCliente 'Cliente',  M.nombreMascota AS 'Mascota'
				from Facturas F 
                inner join Empleados E 
					on F.codigoEmpleado = E.codigoEmpleado
				inner join Clientes C 
					on F.codigoCliente = C.codigoCliente
				left join Mascotas M 
					on M.codigoCliente = C.codigoCliente
				where F.codigoFactura = codigoF;
		end $$
Delimiter ;
call sp_TercerReporteImprimir(1);
