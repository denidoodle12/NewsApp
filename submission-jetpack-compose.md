# Submission: Aplikasi Jetpack Compose

---

## 📋 Daftar Konten

- [Pengantar](#pengantar)
- [Kriteria](#kriteria)
- [Kriteria Opsional](#kriteria-opsional)
- [Penilaian](#penilaian)
- [Lainnya](#lainnya)

---

## Pengantar

Selamat, akhirnya Anda telah sampai di penghujung pembelajaran. Berikut beberapa hal yang sudah Anda lewati.

- Berkenalan dengan Jetpack Compose, mengetahui alasan mempelajarinya, dan tools untuk membuatnya.
- Memahami paradigma dan konsep dasar dari Jetpack Compose, seperti declarative programming, composable function, dan recomposition.
- Belajar tentang macam-macam layout dan modifier untuk membangun UI di Compose, serta konsep **Slot based layout** yang membuat UI aplikasi bersifat reusable.
- Melihat bagaimana mengatur State pada Jetpack Compose, mengimplementasikan **State Hoisting** untuk membuat komponen Stateless, memahami berbagai macam Side Effect API, dan mengetahui macam-macam lokasi manajemen state.
- Membuat aplikasi yang lebih kompleks dengan menampilkan data list yang banyak secara dinamis dan efisien menggunakan **Lazy List**.
- Mengimplementasikan navigasi antara halaman pada Jetpack Compose.
- Memahami cara melakukan testing pada Jetpack Compose.
- Mengetahui cara menghubungkan Jetpack Compose dengan layout XML dan sebaliknya.

Untuk bisa lulus dan mendapatkan sertifikat dari akademi ini, Anda harus mengerjakan tugas, yakni membuat aplikasi dengan **tema bebas** menggunakan Compose sesuai kriteria yang tertera. Anda juga bisa meniru UI aplikasi yang sudah ada di PlayStore. Tim Reviewer akan memeriksa pekerjaan Anda dan memberikan reviu pada aplikasi yang Anda buat.

---

## Kriteria

Fitur yang harus ada pada aplikasi:

### 1. Halaman List

- Menampilkan data dalam format List dengan jumlah minimal **10 item** yang berbeda. Gunakanlah `LazyList`/`LazyGrid` untuk menyusun datanya.
- Memunculkan halaman detail ketika salah satu item ditekan.

### 2. Halaman Detail

- Menampilkan gambar dan informasi yang relevan pada halaman detail.
- Informasi yang relevan mencakup kesamaan informasi yang ditampilkan pada halaman utama dengan halaman detail:
  - Terdapat judul dan gambar yang sesuai dengan list.
  - Terdapat informasi tambahan yang tidak sama dengan list.

### 3. Halaman About

- Menampilkan foto diri, nama, dan email yang terdaftar di Dicoding.
- Dalam mengakses halaman about, pastikan terdapat tombol yang bisa digunakan untuk mengakses halamannya. Untuk cara mengaksesnya, Anda bisa mengimplementasikan:
  - Menambahkan elemen View khusus (bisa option menu, tombol, atau tab) yang mengandung `contentDescription` **"about_page"**.

---

## Kriteria Opsional

Selain kriteria utama, terdapat kriteria opsional yang dapat Anda penuhi agar mendapat nilai yang lebih tinggi.

### 1. Fitur Pencarian

- Aplikasi memiliki fitur pencarian berdasarkan kata kunci yang dimasukkan, dengan ketentuan:
  - Jika kolom pencarian tidak kosong, maka aplikasi hanya menampilkan data yang judulnya mengandung kata kunci yang dimasukkan.
  - Jika kolom pencariannya kosong, maka aplikasi menampilkan seluruh data.
- Memanfaatkan **ViewModel** dalam membangun fitur pencarian.

### 2. Fitur Menambah & Menghapus Data

- Aplikasi memiliki fitur untuk pengguna menambah dan menghapus data. Berikut beberapa skenario yang bisa diimplementasikan:
  - Menambah & menghapus data utama.
  - Menambah & menghapus data favorit.
  - Menambah & menghapus data keranjang.
  - Skenario sejenisnya.
- Teknik penyimpanan cukup menggunakan **fake List**. Jika ingin menggunakan database asli atau API pun tidak masalah.
- Jika data kosong, menampilkan informasi bahwa data kosong.

---

## Penilaian

Submission Anda akan dinilai oleh Reviewer dengan **skala bintang 1–5** berdasarkan parameter yang ada.

Anda dapat menerapkan beberapa saran di bawah ini untuk mendapatkan nilai tinggi.

### Saran untuk Nilai Tinggi

**Menerapkan tampilan aplikasi yang sesuai standar:**
- Memiliki width, height, dan padding yang sesuai.
- Komponen tidak saling bertumpuk.
- Penggunaan komponen sesuai dengan fungsinya.
- Penggunaan warna yang sesuai.

**Menuliskan kode dengan baik sesuai best-practice:**
- Tidak membuat komponen yang tidak diperlukan.
- Memecah UI menjadi komponen sekecil mungkin (sesuai tanggung jawabnya).
- Menambahkan default `Modifier` pada setiap komponen.
- Tidak menggunakan object sekaligus sebagai parameter, tetapi cukup yang dibutuhkan saja.
- Menggunakan `key` untuk `LazyList`/`LazyGrid`.
- Memanajemen state dengan tepat.

**Fitur & testing tambahan:**
- Membuat fitur pencarian.
- Membuat fitur menambahkan & menghapus data.
- Membuat **end-to-end testing** untuk memeriksa fungsional seluruh halaman, baik positive case maupun negative case.

---

## Lainnya

### Submission yang Tidak Sesuai Kriteria

Jika submission Anda tidak sesuai dengan kriteria, maka akan **ditolak** oleh reviewer. Berikut poin-poin yang harus diperhatikan:

- Aplikasi utama tidak dibuat dengan Jetpack Compose.
- Menggunakan tema pahlawan atau reward seperti di modul.
- Tidak bisa berpindah ke halaman detail ketika salah satu item ditekan.
- Gambar tidak berhasil ditampilkan.
- Informasi yang ditampilkan pada daftar ataupun detail tidak relevan.
- Tidak menampilkan foto diri, nama, dan email yang terdaftar di Dicoding pada halaman about.
- Aplikasi force closed.
- Melakukan kecurangan seperti tindakan plagiarisme.
