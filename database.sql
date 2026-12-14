CREATE TABLE users (
    id_user SERIAL PRIMARY KEY,
    nama_lengkap VARCHAR(100) NOT NULL,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL
);

CREATE TABLE film (
    id_film SERIAL PRIMARY KEY,
    judul VARCHAR(150) NOT NULL,
    genre VARCHAR(50) NOT NULL,
    durasi_menit INT NOT NULL,
    rating_usia VARCHAR(10) NOT NULL
);

CREATE TABLE studio (
    id_studio SERIAL PRIMARY KEY,
    nama_studio VARCHAR(50) NOT NULL,
    kapasitas INT NOT NULL,
    harga_tiket INT NOT NULL
);

CREATE TABLE jadwal (
    id_jadwal SERIAL PRIMARY KEY,
    id_film INT NOT NULL REFERENCES film(id_film) ON DELETE CASCADE,
    id_studio INT NOT NULL REFERENCES studio(id_studio) ON DELETE CASCADE,
    tanggal_tayang DATE NOT NULL,
    jam_mulai TIME NOT NULL
);

CREATE TABLE transaksi (
    id_transaksi SERIAL PRIMARY KEY,
    kode_booking VARCHAR(20) UNIQUE NOT NULL,
    id_jadwal INT NOT NULL REFERENCES jadwal(id_jadwal),
    id_user INT NOT NULL REFERENCES users(id_user),
    nama_pembeli VARCHAR(100) NOT NULL,
    total_bayar INT NOT NULL,
    metode_bayar VARCHAR(20) NOT NULL DEFAULT 'Tunai',
    uang_bayar INT NOT NULL DEFAULT 0,
    kembalian INT NOT NULL DEFAULT 0,
    waktu_transaksi TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 6. Tabel Detail Transaksi
CREATE TABLE detail_transaksi (
    id_detail SERIAL PRIMARY KEY,
    id_transaksi INT NOT NULL REFERENCES transaksi(id_transaksi) ON DELETE CASCADE,
    nomor_kursi VARCHAR(10) NOT NULL,
    harga_satuan INT NOT NULL
);

-- Data Awal (Dummy Data)
INSERT INTO users (nama_lengkap, username, password, role) VALUES 
('Budi Santoso', 'admin', 'admin123', 'Admin'),
('Siti Aminah', 'kasir1', 'kasir123', 'Kasir');

INSERT INTO film (judul, genre, durasi_menit, rating_usia) VALUES 
('Avengers: Secret Wars', 'Action / Sci-Fi', 150, '13+'),
('Agak Laen 2', 'Comedy', 118, '13+'),
('Jumbo', 'Animation / Family', 102, 'SU');

INSERT INTO studio (nama_studio, kapasitas, harga_tiket) VALUES 
('Studio 1 (Reguler)', 30, 45000),
('Studio 2 (Premiere)', 20, 85000);

INSERT INTO jadwal (id_film, id_studio, tanggal_tayang, jam_mulai) VALUES 
(1, 1, CURRENT_DATE, '14:00:00'),
(1, 2, CURRENT_DATE, '19:00:00'),
(2, 1, CURRENT_DATE, '16:30:00');