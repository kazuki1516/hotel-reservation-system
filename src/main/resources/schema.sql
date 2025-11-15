create table
    users (
        user_id integer auto_increment primary key,
        email varchar(255) not null,
        password varchar(60)
    );

CREATE TABLE
    prefectures (
        prefecture_id INTEGER PRIMARY KEY,
        prefecture_name VARCHAR(50) NOT NULL
    );

create table
    hotels (
        hotel_id integer auto_increment primary key,
        hotel_name varchar(255),
        prefecture_id INTEGER not null,
        access VARCHAR(225),
        image_pass VARCHAR(225),
        foreign key (prefecture_id) references prefectures (prefecture_id)
    );

create table
    plans (
        plan_id integer auto_increment primary key,
        hotel_id integer,
        plan_name varchar(255),
        room_type VARCHAR(255),
        price integer,
        capacity integer,
        bed_type VARCHAR(255),
        meal_type VARCHAR(255),
        foreign key (hotel_id) references hotels (hotel_id)
    );

create table
    reservations (
        reservation_id INTEGER AUTO_INCREMENT PRIMARY KEY,
        user_id INTEGER,
        plan_id INTEGER NOT NULL,
        guests INTEGER,
        check_in_date DATE NOT NULL,
        check_out_date DATE NOT NULL,
        total_price INTEGER,
        last_name VARCHAR(50),
        first_name VARCHAR(50),
        last_kana VARCHAR(50),
        first_kana VARCHAR(50),
        phone VARCHAR(20),
        zip_first3 VARCHAR(3),
        zip_last4 VARCHAR(4),
        address VARCHAR(300),
        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
        canceled BOOLEAN NOT NULL,
        FOREIGN KEY (user_id) REFERENCES users (user_id),
        FOREIGN KEY (plan_id) REFERENCES plans (plan_id)
    );

create table
    favorites(
        user_id INTEGER,
        plan_id INTEGER,
        PRIMARY KEY (user_id, plan_id),
        FOREIGN KEY (user_id) REFERENCES users (user_id) ON DELETE CASCADE,
        FOREIGN KEY (plan_id) REFERENCES plans (plan_id) ON DELETE CASCADE
    );