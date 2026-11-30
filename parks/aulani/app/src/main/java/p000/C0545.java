package p000;

import com.assaabloy.mobilekeys.common.tools.ArrayUtils;
import com.assaabloy.mobilekeys.common.tools.ByteUtils;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import org.bouncycastle.util.Arrays;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕϕόϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0545 {

    /* JADX INFO: renamed from: О041E041E041E041EО041E, reason: contains not printable characters */
    private static final byte[] f2554041E041E041E041E041E;

    /* JADX INFO: renamed from: О041EО041E041EО041E, reason: contains not printable characters */
    private static final short f2556041E041E041E041E = 8000;

    /* JADX INFO: renamed from: О041EООО041E041E, reason: contains not printable characters */
    private static final byte[] f2557041E041E041E;

    /* JADX INFO: renamed from: ОО041E041E041EО041E, reason: contains not printable characters */
    private static final short f2558041E041E041E041E = 32;

    /* JADX INFO: renamed from: ООООО041E041E, reason: contains not printable characters */
    private static final byte[] f2561041E041E;

    /* JADX INFO: renamed from: ј045804580458јјј, reason: contains not printable characters */
    public static int f2562045804580458 = 2;

    /* JADX INFO: renamed from: ј0458ј0458јјј, reason: contains not printable characters */
    public static int f256304580458 = 0;

    /* JADX INFO: renamed from: јј04580458јјј, reason: contains not printable characters */
    public static int f256404580458 = 1;

    /* JADX INFO: renamed from: јјј0458јјј, reason: contains not printable characters */
    public static int f25650458 = 5;

    /* JADX INFO: renamed from: ОО041EОО041E041E, reason: contains not printable characters */
    private final byte[] f2566041E041E041E;

    /* JADX INFO: renamed from: ОО041EО041EО041E, reason: contains not printable characters */
    public static final C0545 f2559041E041E041E = new C0545(HexUtils.toBytes(C0441.m1557040F040F040F040F("\ru8E\u000bk\u0012Dv:\f!qEZ/D\u0012fwK\"1\b\u0018l@R\u0016w\rMrJ\u0017AmTu7R\u001ds\u0004\\,>\u001a$\u000eMa:\u0003\u0019i\u007fO&8\u0011^pDV\u0019}\u0013dJ: A\u0004[j<\u000f(t\u000bc1V\u0019l\u0003Pb6\u000b\u001bsAi'=\u0010feG\u001d6\u0016+xEQ(|\u001c[\u0002W\u00141~SvFZ-l\u0015e1L\u00131w\\ZB\u007f\u0016z\u007f`2E\u0019nvFg6y\fq3Y#-\u0016YvA\u001d5s\u000en;Q\u0013z", (char) (C0418.m1516046D046D046D() ^ 1672317591), (char) (C0419.m1520046D046D046D() ^ 402053559), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)))));

    /* JADX INFO: renamed from: О041E041EО041EО041E, reason: contains not printable characters */
    public static final C0545 f2555041E041E041E041E = new C0545(HexUtils.toBytes(C0441.m1557040F040F040F040F("~jT)\rt\u00017L4\u0010\bZR/+\u001fqmE:\u0014\u000eeXP-&goK48\u0014\u000bwF1=\u0002{mKB\u001a\rihVB-\u0003{LI \u0014\u000bi_;+\u0007}r:F!\u0011}U?C(\n{QH'\u001b\u0010odP2\t\nZOF\"\u0019qeT8-\u0004\u0006HL$(\r\u0001uG:\u0010\nsV^6\u001e~lGQ'\u001b\u0015\\f:(\u000fxyCO\u0015\u001b_[D,1\r\u0003XR\"\u0019\u0019lW07{\rWDP\u001d!ikJ1*\u000f\u0006^B.", (char) (C0418.m1516046D046D046D() ^ 1672317561), (char) (C0418.m1516046D046D046D() ^ 1672317533), (char) (C0419.m1520046D046D046D() ^ 402053596))));

    /* JADX INFO: renamed from: ООО041E041EО041E, reason: contains not printable characters */
    public static final C0545 f2560041E041E041E = new C0545(HexUtils.toBytes(C0441.m1559040F040F040F("Zn[VETdBbPONMLKNMHGFEFCCA@??-<;*9<76%4721 /.-,+*)('&%$#\"! \u001f\u001e\u001d\u001c\u001b\u001a\u0019\u0018\u0017\u0016\u0015\u0014\u0013\u0012\u0011\u0010\u000f\u000e\r\f\u000b\n\t\b\u0007\u0006\u0005\u0004\u0003\u0002\u0001\u007f~}|{zyxwvutsrqponm", (char) (C0419.m1520046D046D046D() ^ 402053405), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839)))));

    static {
        byte[] bytes = HexUtils.toBytes(C0441.m1559040F040F040F("DTSA@?>=<?>98766442100DCBA@?", (char) (C0418.m1516046D046D046D() ^ 1672317689), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        f2554041E041E041E041E041E = bytes;
        int i = f25650458;
        if ((i * (m21250458() + i)) % f2562045804580458 != 0) {
            f25650458 = 83;
            f256304580458 = m212404580458();
        }
        f2561041E041E = Arrays.concatenate(bytes, ByteUtils.shortToByteArray(f2556041E041E041E041E), HexUtils.toBytes(C0441.m1559040F040F040F("\u0010\"\u0002$\u0014\u0015\u0016\u0017\u0018\u0019\u001e\u001f\u001c\u001d\u001e\u001f\"!##$%'\u0017()", (char) (C0421.m1523046D046D046D046D() ^ (-2116079621)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833)))));
        f2557041E041E041E = Arrays.concatenate(HexUtils.toBytes(C0441.m1559040F040F040F("|\r\fyxwvutwvqponolljihh|{zyxw", (char) (C0418.m1516046D046D046D() ^ 1672317676), (char) (C0420.m1522046D046D() ^ 831682819))), ByteUtils.shortToByteArray((short) 32));
    }

    public C0545(byte[] bArr) {
        this.f2566041E041E041E = ArrayUtils.copy(bArr);
    }

    /* JADX INFO: renamed from: ј0458јј0458јј, reason: contains not printable characters */
    public static int m212404580458() {
        return 96;
    }

    /* JADX INFO: renamed from: јјјј0458јј, reason: contains not printable characters */
    public static int m21250458() {
        return 1;
    }

    /* JADX INFO: renamed from: ѱ04710471ѱѱѱѱ, reason: contains not printable characters */
    public static C0545 m212604710471() {
        C0545 c0545 = f2560041E041E041E;
        int i = f25650458;
        if (((f256404580458 + i) * i) % f2562045804580458 != f256304580458) {
            f25650458 = 11;
            f256304580458 = 14;
        }
        return c0545;
    }

    /* JADX INFO: renamed from: ѱ0471ѱ0471ѱѱѱ, reason: contains not printable characters */
    public byte[] m212704710471() {
        byte[] bArr = this.f2566041E041E041E;
        int i = f25650458;
        if (((f256404580458 + i) * i) % f2562045804580458 != f256304580458) {
            f25650458 = m212404580458();
            f256304580458 = m212404580458();
        }
        return ArrayUtils.copy(bArr);
    }

    /* JADX INFO: renamed from: ѱѱ04710471ѱѱѱ, reason: contains not printable characters */
    public byte[] m212804710471(boolean z) {
        int iM212404580458 = m212404580458();
        if ((iM212404580458 * (m21250458() + iM212404580458)) % f2562045804580458 != 0) {
            f25650458 = 84;
            f256304580458 = m212404580458();
        }
        return z ? f2561041E041E : Arrays.concatenate(f2554041E041E041E041E041E, m212704710471());
    }

    /* JADX INFO: renamed from: ѱѱѱ0471ѱѱѱ, reason: contains not printable characters */
    public byte[] m21290471() {
        return ArrayUtils.copy(f2557041E041E041E);
    }
}
