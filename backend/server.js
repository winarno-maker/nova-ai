const express = require("express");
const cors = require("cors");

const app = express();

app.use(cors());
app.use(express.json());

app.get("/", (req, res) => {
  res.json({
    name: "NOVA AI",
    status: "Backend aktif"
  });
});

app.post("/chat", async (req, res) => {
  try {
    const { messages } = req.body;

    if (!Array.isArray(messages)) {
      return res.status(400).json({
        error: "Format pesan tidak valid"
      });
    }

    res.json({
      reply: "Server NOVA AI menerima pesan. Koneksi model AI akan ditambahkan setelah konfigurasi layanan selesai."
    });

  } catch (error) {
    res.status(500).json({
      error: "Terjadi kesalahan pada server"
    });
  }
});

const PORT = process.env.PORT || 3000;

app.listen(PORT, () => {
  console.log(`NOVA AI berjalan pada port ${PORT}`);
});
