Nama : Aurelia Salsabilla Y.P
NIM : 235150201111075

■ Penjelasan singkat implementasi state di aplikasi.

jawab :
Pada dasarnya, seluruh interaktivitas di aplikasi ini digerakkan oleh state, yang bisa dianggap sebagai "memori" kecil untuk setiap komponen. 
Implementasinya sangat sederhana: setiap bagian aplikasi yang perlu berubah diberi memorinya sendiri menggunakan remember { mutableStateOf(...) }. 
Pada Counter, memorinya adalah sebuah angka (count) yang diubah oleh tombol tambah dan kurang. 
Pada Kotak Warna, memorinya adalah sebuah status true atau false yang berfungsi seperti saklar untuk menentukan warna merah atau hijau.
Sementara itu, di Profil Interaktif, memori isFollowed yang juga true atau false menjadi pusat kendali. 
Hebatnya, satu memori ini langsung mengontrol dua hal sekaligus: teks pada tombol dan tulisan indikator di bawahnya.

■ Analisis singkat: mengapa UI Compose lebih sederhana dibandingkan XML tradisional untuk kasus ini.
jawab : 
Jetpack Compose terasa lebih sederhana dibanding XML tradisional karena cara berinteraksi dengan UI berbeda.
Dengan XML, ada dua langkah terpisah. Pertama, desain tampilan di file XML. 
Kedua, di file Kotlin/Java harus mencari setiap komponen dengan findViewById lalu memberi perintah spesifik untuk mengubahnya, misalnya tombol.setText("Unfollow") atau tulisan.setText("Anda mengikuti akun ini"). 
Ini disebut pendekatan imperatif, karena setiap detail perubahan harus diperintahkan satu per satu. 
Prosesnya butuh banyak kode tambahan dan mudah menimbulkan error kalau ada komponen yang lupa diperbarui.
Sedangkan di Jetpack Compose dipakai pendekatan deklaratif. Tidak perlu memberi perintah detail. 
Cukup mendeskripsikan tampilan berdasarkan state. Misalnya, “Teks tombol ini adalah ‘Unfollow’ jika state-nya diikuti.” 
Hanya hasil akhirnya yang dijelaskan. Saat state berubah, Compose otomatis mencari tahu bagian mana yang harus diperbarui. 
Akhirnya, kode jadi lebih ringkas, mudah dibaca karena logika dan tampilan menyatu, dan tidak perlu lagi repot dengan findViewById.
