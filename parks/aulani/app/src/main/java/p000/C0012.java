package p000;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάάρράρ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0012 {

    /* JADX INFO: renamed from: ШШШ042804280428Ш, reason: contains not printable characters */
    public static final int f85042804280428 = 3;

    /* JADX INFO: renamed from: Ѣ0462046204620462Ѣ0462, reason: contains not printable characters */
    public static int f8604620462046204620462 = 0;

    /* JADX INFO: renamed from: ѢѢ0462Ѣ0462Ѣ0462, reason: contains not printable characters */
    public static int f87046204620462 = 25;

    /* JADX INFO: renamed from: ѢѢѢ04620462Ѣ0462, reason: contains not printable characters */
    public static int f88046204620462 = 1;

    /* JADX INFO: renamed from: ѢѢѢѢѢ04620462, reason: contains not printable characters */
    public static int f8904620462 = 2;

    /* JADX INFO: renamed from: Ш04280428042804280428Ш, reason: contains not printable characters */
    private boolean f9004280428042804280428;

    /* JADX INFO: renamed from: Ш0428Ш042804280428Ш, reason: contains not printable characters */
    private RandomAccessFile f910428042804280428;

    /* JADX INFO: renamed from: ШШ0428042804280428Ш, reason: contains not printable characters */
    private boolean f920428042804280428;

    /* JADX INFO: renamed from: Д0414041404140414Д0414, reason: contains not printable characters */
    private byte[] m12304140414041404140414(int i) throws IOException {
        byte[] bArr = new byte[i];
        this.f910428042804280428.read(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: Д04140414Д0414Д0414, reason: contains not printable characters */
    private long m1240414041404140414(long j) {
        long jM128041404140414 = ((long) m128041404140414((int) j)) << 32;
        int i = (int) (j >>> 32);
        if (((f87046204620462 + m134046204620462()) * f87046204620462) % f8904620462 != m1320462046204620462()) {
            f87046204620462 = m1350462046204620462();
            f8604620462046204620462 = m1350462046204620462();
        }
        long jM128041404140415 = m128041404140414(i);
        int i2 = f87046204620462;
        if ((i2 * (f88046204620462 + i2)) % f8904620462 != 0) {
            f87046204620462 = m1350462046204620462();
            f8604620462046204620462 = m1350462046204620462();
        }
        return jM128041404140415 | jM128041404140414;
    }

    /* JADX INFO: renamed from: Д04140414ДД04140414, reason: contains not printable characters */
    private long m1250414041404140414() throws IOException {
        if (this.f920428042804280428) {
            int i = f87046204620462;
            if (((f88046204620462 + i) * i) % f8904620462 != m1320462046204620462()) {
                f87046204620462 = m1350462046204620462();
                f8604620462046204620462 = m1350462046204620462();
            }
            return m127041404140414();
        }
        int i2 = f87046204620462;
        if (((f88046204620462 + i2) * i2) % f8904620462 != f8604620462046204620462) {
            f87046204620462 = 38;
            f8604620462046204620462 = m1350462046204620462();
        }
        return m13104140414();
    }

    /* JADX INFO: renamed from: Д0414Д04140414Д0414, reason: contains not printable characters */
    private boolean m1260414041404140414() throws IOException {
        int i = f87046204620462;
        int i2 = f88046204620462;
        int i3 = f8904620462;
        int i4 = ((i + i2) * i) % i3;
        if ((i * (i2 + i)) % i3 != 0) {
            f87046204620462 = m1350462046204620462();
            f8604620462046204620462 = m1350462046204620462();
        }
        if (i4 != f8604620462046204620462) {
            f87046204620462 = 43;
            f8604620462046204620462 = m1350462046204620462();
        }
        byte[] bArr = new byte[4];
        return this.f910428042804280428.read(bArr) == 4 && bArr[0] == 127 && bArr[1] == 69 && bArr[2] == 76 && bArr[3] == 70;
    }

    /* JADX INFO: renamed from: Д0414ДДД04140414, reason: contains not printable characters */
    private long m127041404140414() throws IOException {
        long jM1240414041404140414 = this.f910428042804280428.readLong();
        boolean z = this.f9004280428042804280428;
        int i = f87046204620462;
        if ((i * (f88046204620462 + i)) % f8904620462 != 0) {
            f87046204620462 = m1350462046204620462();
            f8604620462046204620462 = 60;
        }
        if (!z) {
            jM1240414041404140414 = m1240414041404140414(jM1240414041404140414);
            int i2 = f87046204620462;
            if ((i2 * (f88046204620462 + i2)) % f8904620462 != 0) {
                f87046204620462 = m1350462046204620462();
                f8604620462046204620462 = 19;
            }
        }
        return jM1240414041404140414;
    }

    /* JADX INFO: renamed from: ДД0414Д0414Д0414, reason: contains not printable characters */
    private int m128041404140414(int i) {
        short sM130041404140414 = m130041404140414((short) i);
        int i2 = f87046204620462;
        if (((f88046204620462 + i2) * i2) % f8904620462 != f8604620462046204620462) {
            f87046204620462 = 20;
            f8604620462046204620462 = m1350462046204620462();
            int i3 = f87046204620462;
            if ((i3 * (m134046204620462() + i3)) % m1330462046204620462() != 0) {
                f87046204620462 = m1350462046204620462();
                f8604620462046204620462 = 61;
            }
        }
        return (m130041404140414((short) (i >>> 16)) & 65535) | (sM130041404140414 << 16);
    }

    /* JADX INFO: renamed from: ДД0414ДД04140414, reason: contains not printable characters */
    private short m129041404140414() throws IOException {
        short s = this.f910428042804280428.readShort();
        return !this.f9004280428042804280428 ? m130041404140414(s) : s;
    }

    /* JADX INFO: renamed from: ДДД04140414Д0414, reason: contains not printable characters */
    private short m130041404140414(short s) {
        int i = s << 8;
        int iM1350462046204620462 = m1350462046204620462();
        int i2 = f88046204620462;
        int i3 = f87046204620462;
        if (((i3 + i2) * i3) % f8904620462 != f8604620462046204620462) {
            f87046204620462 = 68;
            f8604620462046204620462 = 31;
        }
        if ((iM1350462046204620462 * (i2 + iM1350462046204620462)) % m1330462046204620462() != 0) {
            f87046204620462 = m1350462046204620462();
            f8604620462046204620462 = m1350462046204620462();
        }
        return (short) (i | ((s >>> 8) & 255));
    }

    /* JADX INFO: renamed from: ДДДДД04140414, reason: contains not printable characters */
    private int m13104140414() throws IOException {
        int iM128041404140414 = this.f910428042804280428.readInt();
        if (!this.f9004280428042804280428) {
            iM128041404140414 = m128041404140414(iM128041404140414);
        }
        if (((f87046204620462 + m134046204620462()) * f87046204620462) % f8904620462 != f8604620462046204620462) {
            f87046204620462 = 70;
            int iM1350462046204620462 = m1350462046204620462();
            f8604620462046204620462 = iM1350462046204620462;
            int i = f87046204620462;
            if (((f88046204620462 + i) * i) % f8904620462 != iM1350462046204620462) {
                f87046204620462 = 96;
                f8604620462046204620462 = m1350462046204620462();
            }
        }
        return iM128041404140414;
    }

    /* JADX INFO: renamed from: Ѣ04620462Ѣ0462Ѣ0462, reason: contains not printable characters */
    public static int m1320462046204620462() {
        return 0;
    }

    /* JADX INFO: renamed from: Ѣ0462Ѣ04620462Ѣ0462, reason: contains not printable characters */
    public static int m1330462046204620462() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѣ0462ѢѢѢ04620462, reason: contains not printable characters */
    public static int m134046204620462() {
        return 1;
    }

    /* JADX INFO: renamed from: ѢѢ046204620462Ѣ0462, reason: contains not printable characters */
    public static int m1350462046204620462() {
        return 20;
    }

    /* JADX INFO: renamed from: ДД041404140414Д0414, reason: contains not printable characters */
    public int m1360414041404140414(File file, C0045[] c0045Arr) {
        try {
            C0024 c0024 = new C0024(file);
            try {
                this.f910428042804280428 = c0024;
                if (!m1260414041404140414()) {
                    c0024.close();
                    this.f910428042804280428 = null;
                    return -1;
                }
                int i = f87046204620462;
                if ((i * (f88046204620462 + i)) % f8904620462 != 0) {
                    f87046204620462 = m1350462046204620462();
                    f8604620462046204620462 = 30;
                }
                this.f920428042804280428 = this.f910428042804280428.read() == 2;
                this.f9004280428042804280428 = this.f910428042804280428.read() == 2;
                if (this.f910428042804280428.read() != 1) {
                    c0024.close();
                    this.f910428042804280428 = null;
                    return -1;
                }
                this.f910428042804280428.read();
                m12304140414041404140414(8);
                m129041404140414();
                m129041404140414();
                m12304140414041404140414(4);
                m1250414041404140414();
                m1250414041404140414();
                long jM1250414041404140414 = m1250414041404140414();
                m13104140414();
                m129041404140414();
                m129041404140414();
                m129041404140414();
                m129041404140414();
                short sM129041404140414 = m129041404140414();
                short sM129041404140415 = m129041404140414();
                this.f910428042804280428.seek(jM1250414041404140414);
                TreeMap treeMap = new TreeMap();
                for (int i2 = 0; i2 < sM129041404140414; i2++) {
                    m13104140414();
                    int iM13104140414 = m13104140414();
                    m1250414041404140414();
                    m1250414041404140414();
                    long jM1250414041404140415 = m1250414041404140414();
                    long jM1250414041404140416 = m1250414041404140414();
                    m13104140414();
                    m13104140414();
                    m1250414041404140414();
                    m1250414041404140414();
                    if (iM13104140414 == 3 && i2 != sM129041404140415) {
                        treeMap.put(Long.valueOf(jM1250414041404140415), Long.valueOf(jM1250414041404140416));
                    }
                }
                int[][] iArrM362047D047D047D047D = C0038.m362047D047D047D047D(c0045Arr);
                for (Map.Entry entry : treeMap.entrySet()) {
                    long filePointer = this.f910428042804280428.getFilePointer();
                    this.f910428042804280428.seek(((Long) entry.getKey()).longValue());
                    int iM363047D047D047D = C0038.m363047D047D047D(this.f910428042804280428, c0045Arr, iArrM362047D047D047D047D, ((Long) entry.getValue()).longValue());
                    if (iM363047D047D047D != -1) {
                        c0024.close();
                        this.f910428042804280428 = null;
                        return iM363047D047D047D;
                    }
                    this.f910428042804280428.seek(filePointer);
                }
                c0024.close();
                this.f910428042804280428 = null;
                return -1;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        c0024.close();
                        int i3 = f87046204620462;
                        if (((f88046204620462 + i3) * i3) % m1330462046204620462() != f8604620462046204620462) {
                            f87046204620462 = m1350462046204620462();
                            f8604620462046204620462 = 6;
                        }
                    } catch (Throwable th3) {
                        if (((f87046204620462 + f88046204620462) * f87046204620462) % m1330462046204620462() != m1320462046204620462()) {
                            f87046204620462 = m1350462046204620462();
                            f88046204620462 = m1350462046204620462();
                        }
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
        this.f910428042804280428 = null;
        return -1;
    }
}
