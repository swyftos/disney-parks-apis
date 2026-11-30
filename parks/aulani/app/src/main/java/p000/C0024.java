package p000;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάράρρά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0024 extends RandomAccessFile {

    /* JADX INFO: renamed from: Ч0427Ч042704270427Ч, reason: contains not printable characters */
    public static int f1610427042704270427 = 7;

    /* JADX INFO: renamed from: ЧЧ0427042704270427Ч, reason: contains not printable characters */
    public static int f1620427042704270427 = 0;

    /* JADX INFO: renamed from: ЧЧ0427ЧЧЧ0427, reason: contains not printable characters */
    public static int f16304270427 = 1;

    /* JADX INFO: renamed from: ЧЧЧЧЧЧ0427, reason: contains not printable characters */
    public static int f1640427 = 2;

    /* JADX INFO: renamed from: ѪѪ046A046A046AѪ046A, reason: contains not printable characters */
    private static final int f165046A046A046A046A = 8192;

    /* JADX INFO: renamed from: Ѫ046A046A046A046AѪ046A, reason: contains not printable characters */
    private byte[] f166046A046A046A046A046A;

    /* JADX INFO: renamed from: Ѫ046A046AѪѪ046A046A, reason: contains not printable characters */
    private int f167046A046A046A046A;

    /* JADX INFO: renamed from: Ѫ046AѪѪѪ046A046A, reason: contains not printable characters */
    private long f168046A046A046A;

    /* JADX INFO: renamed from: ѪѪ046AѪѪ046A046A, reason: contains not printable characters */
    private long f169046A046A046A;

    /* JADX INFO: renamed from: ѪѪѪѪѪ046A046A, reason: contains not printable characters */
    private long f170046A046A;

    public C0024(File file) throws FileNotFoundException {
        this(file, f165046A046A046A046A);
    }

    public C0024(File file, int i) throws FileNotFoundException {
        super(file, C0441.m1559040F040F040F("$", (char) (C0419.m1520046D046D046D() ^ 402053483), (char) (C0420.m1522046D046D() ^ 831682817)));
        this.f167046A046A046A046A = -1;
        if (i <= 0) {
            throw new IllegalArgumentException(C0441.m1557040F040F040F040F("P.E\u000e3\t\\x\u0015P\u007fdEp\u0018R", (char) (C0419.m1520046D046D046D() ^ 402053546), (char) (C0419.m1520046D046D046D() ^ 402053484), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        }
        this.f166046A046A046A046A046A = new byte[i];
    }

    /* JADX INFO: renamed from: Ч04270427042704270427Ч, reason: contains not printable characters */
    public static int m26904270427042704270427() {
        return 1;
    }

    /* JADX INFO: renamed from: Ч04270427ЧЧЧ0427, reason: contains not printable characters */
    public static int m270042704270427() {
        return 2;
    }

    /* JADX INFO: renamed from: Ч0427ЧЧЧЧ0427, reason: contains not printable characters */
    public static int m27104270427() {
        return 86;
    }

    /* JADX INFO: renamed from: ЧЧЧ0427ЧЧ0427, reason: contains not printable characters */
    public static int m27204270427() {
        return 0;
    }

    /* JADX INFO: renamed from: ѽ047Dѽ047Dѽ047Dѽ, reason: contains not printable characters */
    private void m273047D047D047D() throws IOException {
        seek(this.f170046A046A);
        byte[] bArr = this.f166046A046A046A046A046A;
        this.f167046A046A046A046A = super.read(bArr, 0, bArr.length);
        if (((f1610427042704270427 + m26904270427042704270427()) * f1610427042704270427) % f1640427 != f1620427042704270427) {
            f1610427042704270427 = m27104270427();
            f1620427042704270427 = m27104270427();
            int i = f1610427042704270427;
            if ((i * (m26904270427042704270427() + i)) % f1640427 != 0) {
                f1610427042704270427 = m27104270427();
                f1620427042704270427 = 63;
            }
        }
        this.f168046A046A046A = this.f170046A046A;
        this.f169046A046A046A = 0L;
    }

    @Override // java.io.RandomAccessFile, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i = f1610427042704270427;
        if ((i * (f16304270427 + i)) % f1640427 != 0) {
            f1610427042704270427 = m27104270427();
            f1620427042704270427 = 58;
        }
        super.close();
        int i2 = f1610427042704270427;
        if (((f16304270427 + i2) * i2) % f1640427 != f1620427042704270427) {
            f1610427042704270427 = m27104270427();
            f1620427042704270427 = m27104270427();
        }
        this.f166046A046A046A046A046A = null;
    }

    @Override // java.io.RandomAccessFile
    public long getFilePointer() throws IOException {
        int i = f1610427042704270427;
        int i2 = f16304270427;
        int i3 = f1640427;
        if (((i + i2) * i) % i3 != f1620427042704270427) {
            if ((i * (i2 + i)) % i3 != 0) {
                f1610427042704270427 = 19;
                f1620427042704270427 = m27104270427();
            }
            f1610427042704270427 = m27104270427();
            f1620427042704270427 = 12;
        }
        return this.f170046A046A;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    @Override // java.io.RandomAccessFile
    public int read() throws IOException {
        if (!m274047D047D047D()) {
            int i = f1610427042704270427;
            if ((i * (f16304270427 + i)) % f1640427 != 0) {
                int iM27104270427 = m27104270427();
                f1610427042704270427 = iM27104270427;
                if ((iM27104270427 * (f16304270427 + iM27104270427)) % f1640427 != 0) {
                    f1610427042704270427 = m27104270427();
                    f1620427042704270427 = m27104270427();
                }
                f1620427042704270427 = m27104270427();
            }
            throw new IOException(C0441.m1559040F040F040F("&4@5?<\u000f0/0=<\u000e02*c,5`#+-0!\u001f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079696)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        }
        long j = this.f169046A046A046A;
        if (j >= 0) {
            int i2 = this.f167046A046A046A046A;
            if (j < i2) {
                long j2 = this.f170046A046A;
                long j3 = this.f168046A046A046A;
                if (j2 < j3 || j2 >= j3 + ((long) i2)) {
                    m273047D047D047D();
                }
            } else {
                m273047D047D047D();
            }
        } else {
            m273047D047D047D();
        }
        if (this.f167046A046A046A046A <= 0) {
            return -1;
        }
        byte[] bArr = this.f166046A046A046A046A046A;
        long j4 = this.f169046A046A046A;
        int i3 = bArr[(int) j4] & 255;
        this.f170046A046A++;
        this.f169046A046A046A = j4 + 1;
        return i3;
    }

    @Override // java.io.RandomAccessFile
    public int read(byte[] bArr) throws IOException {
        int i = f1610427042704270427;
        int i2 = f16304270427;
        if ((i * (i + i2)) % f1640427 != 0) {
            f1610427042704270427 = 74;
            f1620427042704270427 = 11;
        }
        int i3 = f1610427042704270427;
        if ((i3 * (i2 + i3)) % m270042704270427() != 0) {
            f1610427042704270427 = m27104270427();
            f1620427042704270427 = m27104270427();
        }
        return read(bArr, 0, bArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    @Override // java.io.RandomAccessFile
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (!m274047D047D047D()) {
            throw new IOException(C0441.m1557040F040F040F040F("'7E<HG\u001c?@CRS'KOI\u0005OZ\bLVZ_RR", (char) (C0419.m1520046D046D046D() ^ 402053501), (char) (C0421.m1523046D046D046D046D() ^ (-2116079753)), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        }
        if (this.f167046A046A046A046A == -1) {
            m273047D047D047D();
        }
        int i3 = this.f167046A046A046A046A;
        if (i2 > i3) {
            seek(this.f170046A046A);
            int i4 = super.read(bArr, i, i2);
            this.f170046A046A += (long) i4;
            return i4;
        }
        long j = this.f169046A046A046A;
        if (j >= 0) {
            long j2 = i2;
            if ((j + j2) - 1 < i3) {
                long j3 = this.f170046A046A;
                if (j3 >= this.f168046A046A046A) {
                    int i5 = f1610427042704270427;
                    if ((i5 * (f16304270427 + i5)) % f1640427 != 0) {
                        f1610427042704270427 = m27104270427();
                        f1620427042704270427 = m27104270427();
                    }
                    if ((j3 + j2) - 1 >= this.f168046A046A046A + ((long) this.f167046A046A046A046A)) {
                        m273047D047D047D();
                    }
                } else {
                    m273047D047D047D();
                }
            } else {
                m273047D047D047D();
            }
        } else {
            m273047D047D047D();
        }
        if (this.f167046A046A046A046A <= 0) {
            return -1;
        }
        System.arraycopy(this.f166046A046A046A046A046A, (int) this.f169046A046A046A, bArr, i, i2);
        long j4 = i2;
        this.f170046A046A += j4;
        this.f169046A046A046A += j4;
        int i6 = f1610427042704270427;
        if (((f16304270427 + i6) * i6) % f1640427 != m27204270427()) {
            f1610427042704270427 = 20;
            f1620427042704270427 = m27104270427();
        }
        return i2;
    }

    @Override // java.io.RandomAccessFile
    public void seek(long j) throws IOException {
        int i = f1610427042704270427;
        if (((f16304270427 + i) * i) % f1640427 != f1620427042704270427) {
            f1610427042704270427 = 17;
            f1620427042704270427 = 47;
        }
        super.seek(j);
        int i2 = f1610427042704270427;
        if ((i2 * (f16304270427 + i2)) % f1640427 != 0) {
            f1610427042704270427 = m27104270427();
            f1620427042704270427 = m27104270427();
        }
        this.f170046A046A = j;
        this.f169046A046A046A = j - this.f168046A046A046A;
    }

    /* JADX INFO: renamed from: ѽѽ047D047Dѽ047Dѽ, reason: contains not printable characters */
    public boolean m274047D047D047D() {
        byte[] bArr = this.f166046A046A046A046A046A;
        if (((m27104270427() + f16304270427) * m27104270427()) % f1640427 != f1620427042704270427) {
            f1610427042704270427 = 11;
            f1620427042704270427 = m27104270427();
        }
        if (bArr != null) {
            return true;
        }
        int i = f1610427042704270427;
        if ((i * (f16304270427 + i)) % f1640427 != 0) {
            f1610427042704270427 = 73;
            f1620427042704270427 = m27104270427();
        }
        return false;
    }
}
