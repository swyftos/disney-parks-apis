import { defineConfig } from "vite";

// base relatif : fonctionne en racine ou sous /disney-parks-apis/ (GitHub Pages projet).
export default defineConfig({
  base: "./",
  build: {
    chunkSizeWarningLimit: 2000,
  },
});
