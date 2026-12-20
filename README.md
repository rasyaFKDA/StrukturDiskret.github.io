# StrukturDiskret.github.io

Program Java sederhana untuk memvalidasi sebuah kata sandi dari pengguna.

## Cara Pemakaian

1. Kompilasi program:
   ```bash
   javac StrukdisPassCheck.java
   ```
2. Jalankan program:
   ```bash
   java StrukdisPassCheck
   ```
3. Masukkan kata sandi saat muncul prompt `Masukkan Kata Sandi: `, lalu tekan **Enter**.

## Input & Output

- **Input:** Satu baris string kata sandi (contoh: `Abc1!`).
- **Output:**
  - **Jejak Transisi State:** Menampilkan perubahan state per karakter dalam format `karakter -> (b1,b2,b3,b4)` yang merepresentasikan keberadaan huruf kapital, huruf kecil, angka, dan simbol.
  - **Status Validasi:** `ACCEPTED` jika keempat kelas karakter terpenuhi `(1,1,1,1)`, atau `REJECTED` jika belum.
  - **Metrik Kombinatorika** *(ditampilkan jika input tidak kosong)*:
    - `R` (ukuran pool karakter) dan `L` (panjang kata sandi).
    - **Ruang kemungkinan:** $R^L$.
    - **Entropi:** nilai dalam satuan bit beserta kategori tingkat kekuatan (`sangat lemah`, `lemah`, `sedang`, `kuat`, atau `sangat kuat`).
    - **Waktu rata-rata:** estimasi waktu tebak rata-rata dalam detik dengan asumsi kecepatan 10 pangkat 10 percobaan per detik. 
