package z5;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f24733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f24734b;

    private static final class a extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileOutputStream f24735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f24736b = false;

        public a(File file) throws FileNotFoundException {
            this.f24735a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f24736b) {
                return;
            }
            this.f24736b = true;
            flush();
            try {
                this.f24735a.getFD().sync();
            } catch (IOException e7) {
                v.i("AtomicFile", "Failed to sync file descriptor:", e7);
            }
            this.f24735a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f24735a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i6) throws IOException {
            this.f24735a.write(i6);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f24735a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i6, int i7) throws IOException {
            this.f24735a.write(bArr, i6, i7);
        }
    }

    public b(File file) {
        this.f24733a = file;
        this.f24734b = new File(file.getPath() + ".bak");
    }

    private void e() {
        if (this.f24734b.exists()) {
            this.f24733a.delete();
            this.f24734b.renameTo(this.f24733a);
        }
    }

    public void a() {
        this.f24733a.delete();
        this.f24734b.delete();
    }

    public void b(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f24734b.delete();
    }

    public boolean c() {
        return this.f24733a.exists() || this.f24734b.exists();
    }

    public InputStream d() throws FileNotFoundException {
        e();
        return new FileInputStream(this.f24733a);
    }

    public OutputStream f() throws IOException {
        if (this.f24733a.exists()) {
            if (this.f24734b.exists()) {
                this.f24733a.delete();
            } else if (!this.f24733a.renameTo(this.f24734b)) {
                v.h("AtomicFile", "Couldn't rename file " + this.f24733a + " to backup file " + this.f24734b);
            }
        }
        try {
            return new a(this.f24733a);
        } catch (FileNotFoundException e7) {
            File parentFile = this.f24733a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f24733a, e7);
            }
            try {
                return new a(this.f24733a);
            } catch (FileNotFoundException e8) {
                throw new IOException("Couldn't create " + this.f24733a, e8);
            }
        }
    }
}
