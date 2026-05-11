/*==============================================================*/
/* DBMS name:      Microsoft SQL Server 2012                    */
/* Created on:     5/6/2026 4:41:45 PM                          */
/*==============================================================*/


if exists (select 1
   from sys.sysreferences r join sys.sysobjects o on (o.id = r.constid and o.type = 'F')
   where r.fkeyid = object_id('Contract') and o.name = 'FK_CONTRACT_MAKES_CONTRACT')
alter table Contract
   drop constraint FK_CONTRACT_MAKES_CONTRACT
go

if exists (select 1
   from sys.sysreferences r join sys.sysobjects o on (o.id = r.constid and o.type = 'F')
   where r.fkeyid = object_id('Contract_Items') and o.name = 'FK_CONTRACT_HAVE_CONTRACT')
alter table Contract_Items
   drop constraint FK_CONTRACT_HAVE_CONTRACT
go

if exists (select 1
   from sys.sysreferences r join sys.sysobjects o on (o.id = r.constid and o.type = 'F')
   where r.fkeyid = object_id('Contract_Items') and o.name = 'FK_CONTRACT_INCLUDES_EQUIPMEN')
alter table Contract_Items
   drop constraint FK_CONTRACT_INCLUDES_EQUIPMEN
go

if exists (select 1
   from sys.sysreferences r join sys.sysobjects o on (o.id = r.constid and o.type = 'F')
   where r.fkeyid = object_id('DO') and o.name = 'FK_DO_DO_TECHNICI')
alter table DO
   drop constraint FK_DO_DO_TECHNICI
go

if exists (select 1
   from sys.sysreferences r join sys.sysobjects o on (o.id = r.constid and o.type = 'F')
   where r.fkeyid = object_id('DO') and o.name = 'FK_DO_DO2_INSPECTI')
alter table DO
   drop constraint FK_DO_DO2_INSPECTI
go

if exists (select 1
   from sys.sysreferences r join sys.sysobjects o on (o.id = r.constid and o.type = 'F')
   where r.fkeyid = object_id('Equipment') and o.name = 'FK_EQUIPMEN_HAS_YARDS')
alter table Equipment
   drop constraint FK_EQUIPMEN_HAS_YARDS
go

if exists (select 1
   from sys.sysreferences r join sys.sysobjects o on (o.id = r.constid and o.type = 'F')
   where r.fkeyid = object_id('Inspections') and o.name = 'FK_INSPECTI_BELONG_TO_CONTRACT')
alter table Inspections
   drop constraint FK_INSPECTI_BELONG_TO_CONTRACT
go

if exists (select 1
   from sys.sysreferences r join sys.sysobjects o on (o.id = r.constid and o.type = 'F')
   where r.fkeyid = object_id('Inspections') and o.name = 'FK_INSPECTI_CHECK_EQUIPMEN')
alter table Inspections
   drop constraint FK_INSPECTI_CHECK_EQUIPMEN
go

if exists (select 1
            from  sysindexes
           where  id    = object_id('Contract')
            and   name  = 'Makes_FK'
            and   indid > 0
            and   indid < 255)
   drop index Contract.Makes_FK
go

if exists (select 1
            from  sysobjects
           where  id = object_id('Contract')
            and   type = 'U')
   drop table Contract
go

if exists (select 1
            from  sysindexes
           where  id    = object_id('Contract_Items')
            and   name  = 'Includes_FK'
            and   indid > 0
            and   indid < 255)
   drop index Contract_Items.Includes_FK
go

if exists (select 1
            from  sysindexes
           where  id    = object_id('Contract_Items')
            and   name  = 'Have_FK'
            and   indid > 0
            and   indid < 255)
   drop index Contract_Items.Have_FK
go

if exists (select 1
            from  sysobjects
           where  id = object_id('Contract_Items')
            and   type = 'U')
   drop table Contract_Items
go

if exists (select 1
            from  sysobjects
           where  id = object_id('Contractors')
            and   type = 'U')
   drop table Contractors
go

if exists (select 1
            from  sysindexes
           where  id    = object_id('DO')
            and   name  = 'DO2_FK'
            and   indid > 0
            and   indid < 255)
   drop index DO.DO2_FK
go

if exists (select 1
            from  sysindexes
           where  id    = object_id('DO')
            and   name  = 'DO_FK'
            and   indid > 0
            and   indid < 255)
   drop index DO.DO_FK
go

if exists (select 1
            from  sysobjects
           where  id = object_id('DO')
            and   type = 'U')
   drop table DO
go

if exists (select 1
            from  sysindexes
           where  id    = object_id('Equipment')
            and   name  = 'Has_FK'
            and   indid > 0
            and   indid < 255)
   drop index Equipment.Has_FK
go

if exists (select 1
            from  sysobjects
           where  id = object_id('Equipment')
            and   type = 'U')
   drop table Equipment
go

if exists (select 1
            from  sysindexes
           where  id    = object_id('Inspections')
            and   name  = 'Belong_To_FK'
            and   indid > 0
            and   indid < 255)
   drop index Inspections.Belong_To_FK
go

if exists (select 1
            from  sysindexes
           where  id    = object_id('Inspections')
            and   name  = 'Check_FK'
            and   indid > 0
            and   indid < 255)
   drop index Inspections.Check_FK
go

if exists (select 1
            from  sysobjects
           where  id = object_id('Inspections')
            and   type = 'U')
   drop table Inspections
go

if exists (select 1
            from  sysobjects
           where  id = object_id('Technicians')
            and   type = 'U')
   drop table Technicians
go

if exists (select 1
            from  sysobjects
           where  id = object_id('Yards')
            and   type = 'U')
   drop table Yards
go

/*==============================================================*/
/* Table: Contract                                              */
/*==============================================================*/
create table Contract (
   Contract_id          int                  not null,
   contractor_id        int                  not null,
   end_date             datetime             not null,
   start_date           datetime             not null,
   constraint PK_CONTRACT primary key nonclustered (Contract_id)
)
go

/*==============================================================*/
/* Index: Makes_FK                                              */
/*==============================================================*/
create index Makes_FK on Contract (
contractor_id ASC
)
go

/*==============================================================*/
/* Table: Contract_Items                                        */
/*==============================================================*/
create table Contract_Items (
   item_id              int                  not null,
   equipment_id         int                  not null,
   Contract_id          int                  not null,
   Hours_rented         money                not null,
   constraint PK_CONTRACT_ITEMS primary key nonclustered (item_id)
)
go

/*==============================================================*/
/* Index: Have_FK                                               */
/*==============================================================*/
create index Have_FK on Contract_Items (
Contract_id ASC
)
go

/*==============================================================*/
/* Index: Includes_FK                                           */
/*==============================================================*/
create index Includes_FK on Contract_Items (
equipment_id ASC
)
go

/*==============================================================*/
/* Table: Contractors                                           */
/*==============================================================*/
create table Contractors (
   contractor_id        int                  not null,
   company_name         char(20)             not null,
   credit_limit         money                not null,
   constraint PK_CONTRACTORS primary key nonclustered (contractor_id)
)
go

/*==============================================================*/
/* Table: DO                                                    */
/*==============================================================*/
create table DO (
   technician_id        int                  not null,
   inspection_id        int                  not null,
   constraint PK_DO primary key (technician_id, inspection_id)
)
go

/*==============================================================*/
/* Index: DO_FK                                                 */
/*==============================================================*/
create index DO_FK on DO (
technician_id ASC
)
go

/*==============================================================*/
/* Index: DO2_FK                                                */
/*==============================================================*/
create index DO2_FK on DO (
inspection_id ASC
)
go

/*==============================================================*/
/* Table: Equipment                                             */
/*==============================================================*/
create table Equipment (
   equipment_id         int                  not null,
   Yard_ID              int                  not null,
   Model                char(20)             not null,
   Engine_Power         int                  not null,
   Price_Per_Hour       float                not null,
   status               char(10)             not null,
   constraint PK_EQUIPMENT primary key nonclustered (equipment_id)
)
go

/*==============================================================*/
/* Index: Has_FK                                                */
/*==============================================================*/
create index Has_FK on Equipment (
Yard_ID ASC
)
go

/*==============================================================*/
/* Table: Inspections                                           */
/*==============================================================*/
create table Inspections (
   inspection_id        int                  not null,
   Contract_id          int                  not null,
   equipment_id         int                  not null,
   inspection_date      datetime             not null,
   inspection_type      char(15)             not null,
   checklist_status     char(5)              not null,
   maintenance_performed char(500)            null,
   constraint PK_INSPECTIONS primary key nonclustered (inspection_id)
)
go

/*==============================================================*/
/* Index: Check_FK                                              */
/*==============================================================*/
create index Check_FK on Inspections (
equipment_id ASC
)
go

/*==============================================================*/
/* Index: Belong_To_FK                                          */
/*==============================================================*/
create index Belong_To_FK on Inspections (
Contract_id ASC
)
go

/*==============================================================*/
/* Table: Technicians                                           */
/*==============================================================*/
create table Technicians (
   technician_id        int                  not null,
   First_Name           char(10)             not null,
   Last_Name            char(10)             not null,
   constraint PK_TECHNICIANS primary key nonclustered (technician_id)
)
go

/*==============================================================*/
/* Table: Yards                                                 */
/*==============================================================*/
create table Yards (
   Yard_ID              int                  not null,
   Capacity             int                  not null,
   constraint PK_YARDS primary key nonclustered (Yard_ID)
)
go

alter table Contract
   add constraint FK_CONTRACT_MAKES_CONTRACT foreign key (contractor_id)
      references Contractors (contractor_id)
go

alter table Contract_Items
   add constraint FK_CONTRACT_HAVE_CONTRACT foreign key (Contract_id)
      references Contract (Contract_id)
go

alter table Contract_Items
   add constraint FK_CONTRACT_INCLUDES_EQUIPMEN foreign key (equipment_id)
      references Equipment (equipment_id)
go

alter table DO
   add constraint FK_DO_DO_TECHNICI foreign key (technician_id)
      references Technicians (technician_id)
go

alter table DO
   add constraint FK_DO_DO2_INSPECTI foreign key (inspection_id)
      references Inspections (inspection_id)
go

alter table Equipment
   add constraint FK_EQUIPMEN_HAS_YARDS foreign key (Yard_ID)
      references Yards (Yard_ID)
go

alter table Inspections
   add constraint FK_INSPECTI_BELONG_TO_CONTRACT foreign key (Contract_id)
      references Contract (Contract_id)
go

alter table Inspections
   add constraint FK_INSPECTI_CHECK_EQUIPMEN foreign key (equipment_id)
      references Equipment (equipment_id)
go