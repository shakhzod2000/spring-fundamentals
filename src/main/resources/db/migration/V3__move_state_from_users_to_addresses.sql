alter table store.users
    drop column state;

alter table store.addresses
    add state varchar(255) not null;

