package J5;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class e implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f4234g = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RandomAccessFile f4235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f4238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f4239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f4240f = new byte[16];

    /* JADX INFO: compiled from: QueueFile.java */
    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f4241a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StringBuilder f4242b;

        a(StringBuilder sb2) {
            this.f4242b = sb2;
        }

        @Override // J5.e.d
        public void a(InputStream inputStream, int i10) throws IOException {
            if (this.f4241a) {
                this.f4241a = false;
            } else {
                this.f4242b.append(", ");
            }
            this.f4242b.append(i10);
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final b f4244c = new b(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f4245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f4246b;

        b(int i10, int i11) {
            this.f4245a = i10;
            this.f4246b = i11;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f4245a + ", length = " + this.f4246b + "]";
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    private final class c extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4248b;

        /* synthetic */ c(e eVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            e.T(bArr, "buffer");
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i12 = this.f4248b;
            if (i12 <= 0) {
                return -1;
            }
            if (i11 > i12) {
                i11 = i12;
            }
            e.this.t0(this.f4247a, bArr, i10, i11);
            this.f4247a = e.this.L0(this.f4247a + i11);
            this.f4248b -= i11;
            return i11;
        }

        private c(b bVar) {
            this.f4247a = e.this.L0(bVar.f4245a + 4);
            this.f4248b = bVar.f4246b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f4248b == 0) {
                return -1;
            }
            e.this.f4235a.seek(this.f4247a);
            int i10 = e.this.f4235a.read();
            this.f4247a = e.this.L0(this.f4247a + 1);
            this.f4248b--;
            return i10;
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    public interface d {
        void a(InputStream inputStream, int i10) throws IOException;
    }

    public e(File file) throws IOException {
        if (!file.exists()) {
            R(file);
        }
        this.f4235a = U(file);
        X();
    }

    private void G0(int i10) throws IOException {
        this.f4235a.setLength(i10);
        this.f4235a.getChannel().force(true);
    }

    private void I(int i10) throws IOException {
        int i11 = i10 + 4;
        int iC0 = c0();
        if (iC0 >= i11) {
            return;
        }
        int i12 = this.f4236b;
        do {
            iC0 += i12;
            i12 <<= 1;
        } while (iC0 < i11);
        G0(i12);
        b bVar = this.f4239e;
        int iL0 = L0(bVar.f4245a + 4 + bVar.f4246b);
        if (iL0 < this.f4238d.f4245a) {
            FileChannel channel = this.f4235a.getChannel();
            channel.position(this.f4236b);
            long j10 = iL0 - 4;
            if (channel.transferTo(16L, j10, channel) != j10) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i13 = this.f4239e.f4245a;
        int i14 = this.f4238d.f4245a;
        if (i13 < i14) {
            int i15 = (this.f4236b + i13) - 16;
            M0(i12, this.f4237c, i14, i15);
            this.f4239e = new b(i15, this.f4239e.f4246b);
        } else {
            M0(i12, this.f4237c, i14, i13);
        }
        this.f4236b = i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int L0(int i10) {
        int i11 = this.f4236b;
        return i10 < i11 ? i10 : (i10 + 16) - i11;
    }

    private void M0(int i10, int i11, int i12, int i13) throws IOException {
        V0(this.f4240f, i10, i11, i12, i13);
        this.f4235a.seek(0L);
        this.f4235a.write(this.f4240f);
    }

    private static void N0(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    private static void R(File file) throws IOException {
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
    public static <T> T T(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    private static RandomAccessFile U(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    private static void V0(byte[] bArr, int... iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            N0(bArr, i10, i11);
            i10 += 4;
        }
    }

    private b W(int i10) throws IOException {
        if (i10 == 0) {
            return b.f4244c;
        }
        this.f4235a.seek(i10);
        return new b(i10, this.f4235a.readInt());
    }

    private void X() throws IOException {
        this.f4235a.seek(0L);
        this.f4235a.readFully(this.f4240f);
        int iB0 = b0(this.f4240f, 0);
        this.f4236b = iB0;
        if (iB0 <= this.f4235a.length()) {
            this.f4237c = b0(this.f4240f, 4);
            int iB1 = b0(this.f4240f, 8);
            int iB2 = b0(this.f4240f, 12);
            this.f4238d = W(iB1);
            this.f4239e = W(iB2);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f4236b + ", Actual length: " + this.f4235a.length());
    }

    private static int b0(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    private int c0() {
        return this.f4236b - H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(int i10, byte[] bArr, int i11, int i12) throws IOException {
        int iL0 = L0(i10);
        int i13 = iL0 + i12;
        int i14 = this.f4236b;
        if (i13 <= i14) {
            this.f4235a.seek(iL0);
            this.f4235a.readFully(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iL0;
        this.f4235a.seek(iL0);
        this.f4235a.readFully(bArr, i11, i15);
        this.f4235a.seek(16L);
        this.f4235a.readFully(bArr, i11 + i15, i12 - i15);
    }

    private void y0(int i10, byte[] bArr, int i11, int i12) throws IOException {
        int iL0 = L0(i10);
        int i13 = iL0 + i12;
        int i14 = this.f4236b;
        if (i13 <= i14) {
            this.f4235a.seek(iL0);
            this.f4235a.write(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iL0;
        this.f4235a.seek(iL0);
        this.f4235a.write(bArr, i11, i15);
        this.f4235a.seek(16L);
        this.f4235a.write(bArr, i11 + i15, i12 - i15);
    }

    public synchronized void D(byte[] bArr, int i10, int i11) throws IOException {
        int iL0;
        try {
            T(bArr, "buffer");
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new IndexOutOfBoundsException();
            }
            I(i11);
            boolean zS = S();
            if (zS) {
                iL0 = 16;
            } else {
                b bVar = this.f4239e;
                iL0 = L0(bVar.f4245a + 4 + bVar.f4246b);
            }
            b bVar2 = new b(iL0, i11);
            N0(this.f4240f, 0, i11);
            y0(bVar2.f4245a, this.f4240f, 0, 4);
            y0(bVar2.f4245a + 4, bArr, i10, i11);
            M0(this.f4236b, this.f4237c + 1, zS ? bVar2.f4245a : this.f4238d.f4245a, bVar2.f4245a);
            this.f4239e = bVar2;
            this.f4237c++;
            if (zS) {
                this.f4238d = bVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void H() throws IOException {
        try {
            M0(4096, 0, 0, 0);
            this.f4237c = 0;
            b bVar = b.f4244c;
            this.f4238d = bVar;
            this.f4239e = bVar;
            if (this.f4236b > 4096) {
                G0(4096);
            }
            this.f4236b = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    public int H0() {
        if (this.f4237c == 0) {
            return 16;
        }
        b bVar = this.f4239e;
        int i10 = bVar.f4245a;
        int i11 = this.f4238d.f4245a;
        return i10 >= i11 ? (i10 - i11) + 4 + bVar.f4246b + 16 : (((i10 + 4) + bVar.f4246b) + this.f4236b) - i11;
    }

    public synchronized void K(d dVar) throws IOException {
        int iL0 = this.f4238d.f4245a;
        for (int i10 = 0; i10 < this.f4237c; i10++) {
            b bVarW = W(iL0);
            dVar.a(new c(this, bVarW, null), bVarW.f4246b);
            iL0 = L0(bVarW.f4245a + 4 + bVarW.f4246b);
        }
    }

    public synchronized boolean S() {
        return this.f4237c == 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f4235a.close();
    }

    public void k(byte[] bArr) throws IOException {
        D(bArr, 0, bArr.length);
    }

    public synchronized void m0() throws IOException {
        try {
            if (S()) {
                throw new NoSuchElementException();
            }
            if (this.f4237c == 1) {
                H();
            } else {
                b bVar = this.f4238d;
                int iL0 = L0(bVar.f4245a + 4 + bVar.f4246b);
                t0(iL0, this.f4240f, 0, 4);
                int iB0 = b0(this.f4240f, 0);
                M0(this.f4236b, this.f4237c - 1, iL0, this.f4239e.f4245a);
                this.f4237c--;
                this.f4238d = new b(iL0, iB0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        sb2.append("fileLength=");
        sb2.append(this.f4236b);
        sb2.append(", size=");
        sb2.append(this.f4237c);
        sb2.append(", first=");
        sb2.append(this.f4238d);
        sb2.append(", last=");
        sb2.append(this.f4239e);
        sb2.append(", element lengths=[");
        try {
            K(new a(sb2));
        } catch (IOException e10) {
            f4234g.log(Level.WARNING, "read error", (Throwable) e10);
        }
        sb2.append("]]");
        return sb2.toString();
    }
}
