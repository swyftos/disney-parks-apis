package p000;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόϕόόϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0528 extends C0466 {

    /* JADX INFO: renamed from: Є04040404ЄЄЄ0404, reason: contains not printable characters */
    public static int f2470040404040404 = 2;

    /* JADX INFO: renamed from: Є0404ЄЄЄЄ0404, reason: contains not printable characters */
    public static int f247104040404 = 0;

    /* JADX INFO: renamed from: ЄЄ0404ЄЄЄ0404, reason: contains not printable characters */
    public static int f247204040404 = 1;

    /* JADX INFO: renamed from: ЄЄЄЄЄЄ0404, reason: contains not printable characters */
    public static int f24730404 = 13;

    /* JADX INFO: renamed from: ююю044E044Eю044E, reason: contains not printable characters */
    private static final Logger f2474044E044E044E;

    /* JADX INFO: renamed from: ю044Eю044E044Eю044E, reason: contains not printable characters */
    private AbstractC0494 f2475044E044E044E044E;

    /* JADX INFO: renamed from: юю044E044E044Eю044E, reason: contains not printable characters */
    private boolean f2476044E044E044E044E;

    static {
        int i = f24730404;
        if (((f247204040404 + i) * i) % f2470040404040404 != m2050040404040404()) {
            f24730404 = 9;
            f247104040404 = 1;
        }
        f2474044E044E044E = LoggerFactory.getLogger((Class<?>) C0528.class);
    }

    public C0528(short s) {
        super(s);
        this.f2476044E044E044E044E = false;
    }

    /* JADX INFO: renamed from: Є0404Є0404ЄЄ0404, reason: contains not printable characters */
    public static int m2050040404040404() {
        return 0;
    }

    /* JADX INFO: renamed from: ЄЄЄ0404ЄЄ0404, reason: contains not printable characters */
    public static int m205104040404() {
        return 61;
    }

    /* JADX INFO: renamed from: з04370437зззз, reason: contains not printable characters */
    public static void m205204370437(byte[] bArr, short s, byte b) {
        int i = f24730404;
        if (((f247204040404 + i) * i) % f2470040404040404 != f247104040404) {
            f24730404 = m205104040404();
            f247104040404 = 38;
        }
        new C0528(C0372.m1355040F040F040F(bArr, (short) (bArr[s] + s + 4))).m1414040D040D(bArr, (short) (s + 1), bArr[s]);
    }

    @Override // p000.C0466, p000.InterfaceC0487
    /* JADX INFO: renamed from: з0437з0437ззз */
    public void mo176304370437(short s, short s2, short s3) {
        if (this.f2476044E044E044E044E) {
            super.mo176304370437(s, s2, s3);
            return;
        }
        byte[] bArr = new byte[s3];
        mo1775043E043E043E043E(s, s2, bArr, (short) 0, s3);
        byte[] bArrM190604710471 = this.f2475044E044E044E044E.m190604710471(bArr);
        int i = f24730404;
        if ((i * (f247204040404 + i)) % f2470040404040404 != 0) {
            f24730404 = 31;
            f247104040404 = 15;
        }
        Arrays.fill(bArr, (byte) 0);
        mo1769043E043E043E043E043E(bArrM190604710471, (short) 0, s, s2, s3);
    }

    @Override // p000.C0466, p000.InterfaceC0487
    /* JADX INFO: renamed from: зз04370437ззз */
    public void mo176404370437(short s, short s2, short s3, byte[] bArr, short s4) {
        int i = f24730404;
        if ((i * (f247204040404 + i)) % f2470040404040404 != 0) {
            f24730404 = m205104040404();
            f247104040404 = 43;
        }
        if (this.f2476044E044E044E044E) {
            super.mo176404370437(s, s2, s3, bArr, s4);
        } else {
            mo176304370437(s, s2, s3);
        }
    }

    @Override // p000.C0466, p000.InterfaceC0487
    /* JADX INFO: renamed from: зз0437зззз */
    public short mo17650437(short s, short s2, byte[] bArr, short s3, short s4) {
        if (this.f2476044E044E044E044E) {
            return super.mo17650437(s, s2, bArr, s3, s4);
        }
        byte[] bArr2 = new byte[s4];
        mo1775043E043E043E043E(s, s2, bArr2, (short) 0, s4);
        byte[] bArrM190504710471 = this.f2475044E044E044E044E.m190504710471(bArr2);
        int length = bArrM190504710471.length;
        if (((m205104040404() + f247204040404) * m205104040404()) % f2470040404040404 != f247104040404) {
            f24730404 = m205104040404();
            f247104040404 = m205104040404();
        }
        int i = 0;
        int i2 = s3;
        while (i < length) {
            bArr[i2] = bArrM190504710471[i];
            i++;
            i2++;
        }
        Arrays.fill(bArrM190504710471, (byte) 0);
        return (short) (s3 + s4);
    }

    /* JADX INFO: renamed from: ззз0437ззз, reason: contains not printable characters */
    public void m20530437(C0516 c0516, AbstractC0494 abstractC0494) {
        try {
            Class.forName(C0441.m1559040F040F040F("͏͕͙͆͆͗͐͒ͮͅ͏͕ͩ͑͘L̴̮̭͇̱̈́ͅ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079797)), (char) (C0418.m1516046D046D046D() ^ 1672317492))).getMethod(C0441.m1557040F040F040F040F("ԗԘFKHNJOLRԡԢԣ", (char) (C0418.m1516046D046D046D() ^ 1672317591), (char) (C0420.m1522046D046D() ^ 831682927), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), new Class[0]).invoke(null, new Object[0]);
            this.f2475044E044E044E044E = abstractC0494;
            if (c0516.m1991046804680468()) {
                byte[][] bArrM199204680468 = c0516.m199204680468();
                byte[] bArr = bArrM199204680468[0];
                m1777043E043E043E(bArr, (short) 0, (short) 0, (short) 0, (short) bArr.length);
                for (int i = 1; i < bArrM199204680468.length; i++) {
                    byte[] bArr2 = bArrM199204680468[i];
                    short sMo1746040E040E040E = mo1746040E040E040E();
                    short length = (short) bArrM199204680468[i].length;
                    int i2 = f24730404;
                    if (((f247204040404 + i2) * i2) % f2470040404040404 != f247104040404) {
                        f24730404 = m205104040404();
                        f247104040404 = m205104040404();
                    }
                    m1777043E043E043E(bArr2, (short) 0, sMo1746040E040E040E, (short) 0, length);
                    mo1768043E043E043E043E((short) 0, mo1746040E040E040E());
                }
            }
            if (c0516.m19890468046804680468()) {
                mo1760040E040E(c0516.m1990046804680468(), (short) 0);
                this.f2476044E044E044E044E = true;
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
