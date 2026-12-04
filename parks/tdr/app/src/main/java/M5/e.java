package M5;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: QueueFile.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class e implements Closeable {
    private static final Logger g = Logger.getLogger(e.class.getName());
    private final RandomAccessFile a;
    int b;
    private int c;
    private b d;
    private b e;
    private final byte[] f = new byte[16];

    /* JADX INFO: compiled from: QueueFile.java */
    class a implements d {
        boolean a = true;
        final /* synthetic */ StringBuilder b;

        a(StringBuilder sb) {
            this.b = sb;
        }

        @Override // M5.e.d
        public void a(InputStream inputStream, int i) throws IOException {
            if (this.a) {
                this.a = false;
            } else {
                this.b.append(", ");
            }
            this.b.append(i);
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    static class b {
        static final b c = new b(0, 0);
        final int a;
        final int b;

        b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.a + ", length = " + this.b + "]";
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    private final class c extends InputStream {
        private int a;
        private int b;

        /* synthetic */ c(e eVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            e.T(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.b;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            e.this.w0(this.a, bArr, i, i2);
            this.a = e.this.L0(this.a + i2);
            this.b -= i2;
            return i2;
        }

        private c(b bVar) {
            this.a = e.this.L0(bVar.a + 4);
            this.b = bVar.b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.b == 0) {
                return -1;
            }
            e.this.a.seek(this.a);
            int i = e.this.a.read();
            this.a = e.this.L0(this.a + 1);
            this.b--;
            return i;
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    public interface d {
        void a(InputStream inputStream, int i) throws IOException;
    }

    public e(File file) throws IOException {
        if (!file.exists()) {
            Q(file);
        }
        this.a = U(file);
        Z();
    }

    private void E0(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iL0 = L0(i);
        int i4 = iL0 + i3;
        int i9 = this.b;
        if (i4 <= i9) {
            this.a.seek(iL0);
            this.a.write(bArr, i2, i3);
            return;
        }
        int i10 = i9 - iL0;
        this.a.seek(iL0);
        this.a.write(bArr, i2, i10);
        this.a.seek(16L);
        this.a.write(bArr, i2 + i10, i3 - i10);
    }

    private void F0(int i) throws IOException {
        this.a.setLength(i);
        this.a.getChannel().force(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int L0(int i) {
        int i2 = this.b;
        return i < i2 ? i : (i + 16) - i2;
    }

    private void N0(int i, int i2, int i3, int i4) throws IOException {
        V0(this.f, i, i2, i3, i4);
        this.a.seek(0L);
        this.a.write(this.f);
    }

    private void O(int i) throws IOException {
        int i2 = i + 4;
        int iJ0 = j0();
        if (iJ0 >= i2) {
            return;
        }
        int i3 = this.b;
        do {
            iJ0 += i3;
            i3 <<= 1;
        } while (iJ0 < i2);
        F0(i3);
        b bVar = this.e;
        int iL0 = L0(bVar.a + 4 + bVar.b);
        if (iL0 < this.d.a) {
            FileChannel channel = this.a.getChannel();
            channel.position(this.b);
            long j = iL0 - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i4 = this.e.a;
        int i9 = this.d.a;
        if (i4 < i9) {
            int i10 = (this.b + i4) - 16;
            N0(i3, this.c, i9, i10);
            this.e = new b(i10, this.e.b);
        } else {
            N0(i3, this.c, i9, i4);
        }
        this.b = i3;
    }

    private static void Q(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileU = U(file2);
        try {
            randomAccessFileU.setLength(4096L);
            randomAccessFileU.seek(0L);
            byte[] bArr = new byte[16];
            V0(bArr, 4096, 0, 0, 0);
            randomAccessFileU.write(bArr);
            randomAccessFileU.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileU.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T T(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    private static RandomAccessFile U(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    private static void U0(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    private static void V0(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            U0(bArr, i, i2);
            i += 4;
        }
    }

    private b Y(int i) throws IOException {
        if (i == 0) {
            return b.c;
        }
        this.a.seek(i);
        return new b(i, this.a.readInt());
    }

    private void Z() throws IOException {
        this.a.seek(0L);
        this.a.readFully(this.f);
        int iB0 = b0(this.f, 0);
        this.b = iB0;
        if (iB0 <= this.a.length()) {
            this.c = b0(this.f, 4);
            int iB1 = b0(this.f, 8);
            int iB2 = b0(this.f, 12);
            this.d = Y(iB1);
            this.e = Y(iB2);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.b + ", Actual length: " + this.a.length());
    }

    private static int b0(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    private int j0() {
        return this.b - K0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iL0 = L0(i);
        int i4 = iL0 + i3;
        int i9 = this.b;
        if (i4 <= i9) {
            this.a.seek(iL0);
            this.a.readFully(bArr, i2, i3);
            return;
        }
        int i10 = i9 - iL0;
        this.a.seek(iL0);
        this.a.readFully(bArr, i2, i10);
        this.a.seek(16L);
        this.a.readFully(bArr, i2 + i10, i3 - i10);
    }

    public synchronized void E(byte[] bArr, int i, int i2) throws IOException {
        int iL0;
        try {
            T(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            O(i2);
            boolean zR = R();
            if (zR) {
                iL0 = 16;
            } else {
                b bVar = this.e;
                iL0 = L0(bVar.a + 4 + bVar.b);
            }
            b bVar2 = new b(iL0, i2);
            U0(this.f, 0, i2);
            E0(bVar2.a, this.f, 0, 4);
            E0(bVar2.a + 4, bArr, i, i2);
            N0(this.b, this.c + 1, zR ? bVar2.a : this.d.a, bVar2.a);
            this.e = bVar2;
            this.c++;
            if (zR) {
                this.d = bVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void G() throws IOException {
        try {
            N0(4096, 0, 0, 0);
            this.c = 0;
            b bVar = b.c;
            this.d = bVar;
            this.e = bVar;
            if (this.b > 4096) {
                F0(4096);
            }
            this.b = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    public int K0() {
        if (this.c == 0) {
            return 16;
        }
        b bVar = this.e;
        int i = bVar.a;
        int i2 = this.d.a;
        return i >= i2 ? (i - i2) + 4 + bVar.b + 16 : (((i + 4) + bVar.b) + this.b) - i2;
    }

    public synchronized void P(d dVar) throws IOException {
        int iL0 = this.d.a;
        for (int i = 0; i < this.c; i++) {
            b bVarY = Y(iL0);
            dVar.a(new c(this, bVarY, null), bVarY.b);
            iL0 = L0(bVarY.a + 4 + bVarY.b);
        }
    }

    public synchronized boolean R() {
        return this.c == 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.a.close();
    }

    public void k(byte[] bArr) throws IOException {
        E(bArr, 0, bArr.length);
    }

    public synchronized void q0() throws IOException {
        try {
            if (R()) {
                throw new NoSuchElementException();
            }
            if (this.c == 1) {
                G();
            } else {
                b bVar = this.d;
                int iL0 = L0(bVar.a + 4 + bVar.b);
                w0(iL0, this.f, 0, 4);
                int iB0 = b0(this.f, 0);
                N0(this.b, this.c - 1, iL0, this.e.a);
                this.c--;
                this.d = new b(iL0, iB0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", first=");
        sb.append(this.d);
        sb.append(", last=");
        sb.append(this.e);
        sb.append(", element lengths=[");
        try {
            P(new a(sb));
        } catch (IOException e) {
            g.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }
}
