package p000;

import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import java.lang.reflect.InvocationTargetException;
import java.util.zip.Adler32;
import java.util.zip.Checksum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕϕϕόϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0515 implements InterfaceC0503 {

    /* JADX INFO: renamed from: Љ0409ЉЉЉ0409Љ, reason: contains not printable characters */
    public static int f240404090409 = 1;

    /* JADX INFO: renamed from: ЉЉ0409ЉЉ0409Љ, reason: contains not printable characters */
    public static int f240504090409 = 2;

    /* JADX INFO: renamed from: ЉЉЉ0409Љ0409Љ, reason: contains not printable characters */
    public static int f240604090409 = 0;

    /* JADX INFO: renamed from: ЉЉЉЉЉ0409Љ, reason: contains not printable characters */
    public static int f24070409 = 57;

    /* JADX INFO: renamed from: О041E041EОООО, reason: contains not printable characters */
    private static final Checksum f2408041E041E;

    /* JADX INFO: renamed from: ОО041EОООО, reason: contains not printable characters */
    private static final Logger f2409041E;

    /* JADX INFO: renamed from: О041E041E041EООО, reason: contains not printable characters */
    private long f2410041E041E041E = 0;

    /* JADX INFO: renamed from: О041EО041EООО, reason: contains not printable characters */
    private final InterfaceC0305 f2411041E041E;

    /* JADX INFO: renamed from: ОО041E041EООО, reason: contains not printable characters */
    private final AbstractC0513 f2412041E041E;

    /* JADX INFO: renamed from: ООО041EООО, reason: contains not printable characters */
    private final SharedPreferences f2413041E;

    static {
        int i = f24070409;
        if ((i * (f240404090409 + i)) % f240504090409 != 0) {
            f24070409 = 82;
            f240604090409 = m1981040904090409();
        }
        f2409041E = LoggerFactory.getLogger((Class<?>) C0515.class);
        f2408041E041E = new Adler32();
    }

    public C0515(AbstractC0513 abstractC0513, SharedPreferences sharedPreferences, InterfaceC0305 interfaceC0305) {
        this.f2412041E041E = abstractC0513;
        this.f2413041E = sharedPreferences;
        this.f2411041E041E = interfaceC0305;
    }

    /* JADX INFO: renamed from: Љ04090409ЉЉ0409Љ, reason: contains not printable characters */
    public static int m1981040904090409() {
        return 6;
    }

    /* JADX INFO: renamed from: Љ0409Љ0409Љ0409Љ, reason: contains not printable characters */
    public static int m1982040904090409() {
        return 2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: з04370437ззз0437, reason: contains not printable characters */
    public static boolean m1983043704370437(byte[][] bArr, long j, SharedPreferences sharedPreferences, AbstractC0513 abstractC0513, InterfaceC0305 interfaceC0305) throws Throwable {
        byte[] bArrMo202904370437;
        String string = sharedPreferences.getString(C0441.m1557040F040F040F040F("^4\u0014?#\t$!i3\u0017", (char) (C0419.m1520046D046D046D() ^ 402053543), (char) (C0419.m1520046D046D046D() ^ 402053482), (char) (C0418.m1516046D046D046D() ^ 1672317491)), null);
        try {
            long jLongValue = ((Long) Class.forName(C0441.m1559040F040F040F("P\\Q^ZSM\u0016VY\u00137\\UUEL!IK>E", (char) (C0420.m1522046D046D() ^ 831682991), (char) (C0418.m1516046D046D046D() ^ 1672317488))).getMethod(C0441.m1559040F040F040F("x4Y\u0007 d5yQcj\u0017X,\"", (char) (C0420.m1522046D046D() ^ 831682835), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))), new Class[0]).invoke(null, new Object[0])).longValue();
            String string2 = sharedPreferences.getString(C0441.m1559040F040F040F("]YIYZTZT9Ti", (char) (C0418.m1516046D046D046D() ^ 1672317695), (char) (C0418.m1516046D046D046D() ^ 1672317501)), null);
            if (string2 != null) {
                String string3 = sharedPreferences.getString(C0441.m1557040F040F040F040F("d`P`a[a[@[pFhh^a", (char) (C0419.m1520046D046D046D() ^ 402053618), (char) (C0419.m1520046D046D046D() ^ 402053607), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))), null);
                C0508.EnumC0509 enumC0509 = C0508.EnumC0509.f2372044E044E;
                bArrMo202904370437 = abstractC0513.mo202904370437(new C0508(string2, enumC0509, string3, enumC0509, string));
            } else {
                bArrMo202904370437 = null;
            }
            String strMo202004370437043704370437 = abstractC0513.mo202004370437043704370437(string);
            C0508 c0508M19700468046804680468 = abstractC0513.m19700468046804680468(bArr, strMo202004370437043704370437);
            try {
                long jLongValue2 = ((Long) Class.forName(C0441.m1559040F040F040F(" .%42-)s6;v\u001dD?A3<\u0013=A6?", (char) (C0421.m1523046D046D046D046D() ^ (-2116079814)), (char) (C0419.m1520046D046D046D() ^ 402053597))).getMethod(C0441.m1559040F040F040F("IOCQSDB/A<FMAD;", (char) (C0419.m1520046D046D046D() ^ 402053509), (char) ((-2116079839) ^ C0421.m1523046D046D046D046D())), new Class[0]).invoke(null, new Object[0])).longValue();
                int i = (int) (jLongValue2 - jLongValue);
                Integer.valueOf(i);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(C0441.m1559040F040F040F("\\^d\\ejggcjs", (char) (C0421.m1523046D046D046D046D() ^ (-2116079825)), (char) (C0418.m1516046D046D046D() ^ 1672317492)), c0508M19700468046804680468.m1948046804680468(C0508.EnumC0509.f2370044E044E044E));
                editorEdit.putString(C0441.m1557040F040F040F040F("M{*;jRSwLme\"\b\u007fb'", (char) (C0418.m1516046D046D046D() ^ 1672317649), (char) (C0420.m1522046D046D() ^ 831682935), (char) (C0420.m1522046D046D() ^ 831682819)), c0508M19700468046804680468.m19490468(C0508.EnumC0509.f2370044E044E044E));
                editorEdit.putString(C0441.m1559040F040F040F("x}\re\u0001\u0016^\u000b\t\u0002\u0015", (char) (C0418.m1516046D046D046D() ^ 1672317475), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))), strMo202004370437043704370437);
                editorEdit.putLong(C0441.m1559040F040F040F("mquo^\u0006\u0001\u0003dmDjhgpy\r\u0006", (char) (C0420.m1522046D046D() ^ 831683063), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), j);
                if (bArrMo202904370437 != null) {
                    try {
                        C0508 c0508Mo2027043704370437 = abstractC0513.mo2027043704370437(bArrMo202904370437, strMo202004370437043704370437);
                        editorEdit.putString(C0441.m1557040F040F040F040F("`ZHVUMQI,EX", (char) (C0420.m1522046D046D() ^ 831682853), (char) (C0419.m1520046D046D046D() ^ 402053462), (char) (C0418.m1516046D046D046D() ^ 1672317493)), c0508Mo2027043704370437.m19420468046804680468());
                        editorEdit.putString(C0441.m1557040F040F040F040F("dWV5E\u0016+sg[\u007f$U,1\u0003", (char) (C0418.m1516046D046D046D() ^ 1672317528), (char) (C0419.m1520046D046D046D() ^ 402053460), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))), c0508Mo2027043704370437.m194104680468046804680468());
                        int i2 = f24070409;
                        if ((i2 * (f240404090409 + i2)) % f240504090409 != 0) {
                            f24070409 = 84;
                            f240404090409 = m1981040904090409();
                        }
                    } catch (ApiException e) {
                        throw new RuntimeException(C0441.m1557040F040F040F040F("X12U,R]M-\u0005I|NL\u000eqT*h\u001c\u0005b.Fu!\u0019E!\u0011Fm\u0014:M ", (char) (C0419.m1520046D046D046D() ^ 402053455), (char) (C0421.m1523046D046D046D046D() ^ (-2116079759)), (char) ((-2116079838) ^ C0421.m1523046D046D046D046D())) + string + C0441.m1557040F040F040F040F("_3-\\", (char) (C0421.m1523046D046D046D046D() ^ (-2116079869)), (char) (C0418.m1516046D046D046D() ^ 1672317486), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))) + strMo202004370437043704370437, e);
                    }
                }
                boolean zCommit = editorEdit.commit();
                try {
                    int iLongValue = (int) (((Long) Class.forName(C0441.m1557040F040F040F040F("1=2?;4.v7:s\u0018=66&-\u0002*,\u001f&", (char) (C0420.m1522046D046D() ^ 831682841), (char) (C0418.m1516046D046D046D() ^ 1672317532), (char) (C0420.m1522046D046D() ^ 831682817))).getMethod(C0441.m1559040F040F040F(":B8HL??.B?KTJOH", (char) (C0420.m1522046D046D() ^ 831683027), (char) (C0419.m1520046D046D046D() ^ 402053593)), new Class[0]).invoke(null, new Object[0])).longValue() - jLongValue2);
                    interfaceC0305.mo1160047104710471(new C0303(i, iLongValue));
                    Integer.valueOf(iLongValue);
                    return zCommit;
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        } catch (InvocationTargetException e4) {
            throw e4.getCause();
        }
    }

    /* JADX INFO: renamed from: зз0437ззз0437, reason: contains not printable characters */
    public static long m198404370437(byte[]... bArr) {
        f2408041E041E.reset();
        int length = bArr.length;
        int i = 0;
        while (true) {
            int i2 = f24070409;
            if ((i2 * (f240404090409 + i2)) % m1982040904090409() != 0) {
                f24070409 = 47;
                f240604090409 = 80;
            }
            if (i >= length) {
                return f2408041E041E.getValue();
            }
            byte[] bArr2 = bArr[i];
            f2408041E041E.update(bArr2, 0, bArr2.length);
            i++;
        }
    }

    /* JADX INFO: renamed from: ззз0437зз0437, reason: contains not printable characters */
    private boolean m198504370437(SharedPreferences sharedPreferences) {
        int iM1522046D046D = C0420.m1522046D046D();
        int i = f24070409;
        if (((f240404090409 + i) * i) % f240504090409 != f240604090409) {
            f24070409 = 69;
            f240604090409 = 59;
        }
        return sharedPreferences.getString(C0441.m1557040F040F040F040F("a\t\u001e=e\u007f\u001c3>l\u0003", (char) (iM1522046D046D ^ 831682938), (char) (C0418.m1516046D046D046D() ^ 1672317521), (char) (C0420.m1522046D046D() ^ 831682823)), null) != null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.InterfaceC0503
    /* JADX INFO: renamed from: Ѩ0468Ѩ0468ѨѨ0468 */
    public C0516 mo1917046804680468() throws Throwable {
        byte[] bArrM1972046804680468 = null;
        try {
            Class.forName(C0441.m1559040F040F040F("̌̅˿̝̀̌̇̆̅̆˸̔˶˼˹n̞̟̜̋̌̈̅", (char) (C0418.m1516046D046D046D() ^ 1672317573), (char) (C0419.m1520046D046D046D() ^ 402053595))).getMethod(C0441.m1557040F040F040F040F("Ӝӝ\u000b\u0010\r\u0013\u000f\u0014\u0011\u0017ӦӧӨ", (char) (C0418.m1516046D046D046D() ^ 1672317520), (char) (C0420.m1522046D046D() ^ 831682931), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), new Class[0]).invoke(null, new Object[0]);
            if (!m198504370437(this.f2413041E)) {
                return new C0516(null, null);
            }
            try {
                long jLongValue = ((Long) Class.forName(C0441.m1559040F040F040F("m{r\u0002wrn9sx4Zytvh\n`\u000b\u000f{\u0005", (char) (C0420.m1522046D046D() ^ 831682931), (char) (C0418.m1516046D046D046D() ^ 1672317492))).getMethod(C0441.m1557040F040F040F040F("\u000f\u0015\t\u0017\u0019\n\bt\u0007\u0002\f\u0013\u0007\n\u0001", (char) (C0420.m1522046D046D() ^ 831682863), (char) (C0421.m1523046D046D046D046D() ^ (-2116079630)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))), new Class[0]).invoke(null, new Object[0])).longValue();
                String string = this.f2413041E.getString(C0441.m1559040F040F040F("),9\u0010)<\u0003-) 1", (char) (C0421.m1523046D046D046D046D() ^ (-2116079719)), (char) (C0418.m1516046D046D046D() ^ 1672317488)), null);
                this.f2410041E041E041E = this.f2413041E.getLong(C0441.m1559040F040F040F("ace]JohhX_4XTQX_`W", (char) (C0421.m1523046D046D046D046D() ^ (-2116079840)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))), 0L);
                byte[][] bArrM1971046804680468 = this.f2412041E041E.m1971046804680468(new C0508(this.f2413041E.getString(C0441.m1557040F040F040F040F("#%'\u001f,1**\u001a!&", (char) (C0421.m1523046D046D046D046D() ^ (-2116079728)), (char) (C0418.m1516046D046D046D() ^ 1672317637), (char) (C0419.m1520046D046D046D() ^ 402053594)), null), C0508.EnumC0509.f2370044E044E044E, this.f2413041E.getString(C0441.m1559040F040F040F("FHJBOTMM=D$DB67D", (char) (C0420.m1522046D046D() ^ 831682959), (char) (C0418.m1516046D046D046D() ^ 1672317495)), null), C0508.EnumC0509.f2370044E044E044E, string));
                int i = f24070409;
                if (((f240404090409 + i) * i) % m1982040904090409() != f240604090409) {
                    f24070409 = 26;
                    f240604090409 = m1981040904090409();
                }
                try {
                    this.f2411041E041E.mo1160047104710471(new C0241((int) (((Long) Class.forName(C0441.m1559040F040F040F("\u001c*\u001d,.)!k\"'^\u00050+)\u001b\u0018n\u0015\u0019\u0012\u001b", (char) (C0419.m1520046D046D046D() ^ 402053601), (char) (C0419.m1520046D046D046D() ^ 402053594))).getMethod(C0441.m1559040F040F040F("v~t\u0005\t{{j~{\b\u0011\u0007\f\u0005", (char) (C0419.m1520046D046D046D() ^ 402053404), (char) (C0419.m1520046D046D046D() ^ 402053597)), new Class[0]).invoke(null, new Object[0])).longValue() - jLongValue)));
                    String string2 = this.f2413041E.getString(C0441.m1557040F040F040F040F("JF6FGAGA&AV", (char) (C0421.m1523046D046D046D046D() ^ (-2116079804)), (char) (C0419.m1520046D046D046D() ^ 402053547), (char) ((-2116079835) ^ C0421.m1523046D046D046D046D())), null);
                    String string3 = this.f2413041E.getString(C0441.m1559040F040F040F("\u001d\u0017\t\u0017\u0012\n\u0012\nx\u0012)|\u0019\u0017\u000f\u0010", (char) (C0418.m1516046D046D046D() ^ 1672317457), (char) (C0419.m1520046D046D046D() ^ 402053594)), null);
                    if (string2 != null) {
                        AbstractC0513 abstractC0513 = this.f2412041E041E;
                        C0508.EnumC0509 enumC0509 = C0508.EnumC0509.f2372044E044E;
                        bArrM1972046804680468 = abstractC0513.m1972046804680468(new C0508(string2, enumC0509, string3, enumC0509, string));
                    }
                    return new C0516(bArrM1971046804680468, bArrM1972046804680468);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    @Override // p000.InterfaceC0503
    /* JADX INFO: renamed from: ѨѨ04680468ѨѨ0468 */
    public boolean mo1918046804680468(byte[][] bArr) throws Throwable {
        try {
            Class.forName(C0441.m1557040F040F040F040F("ӋӄӂӃӓӎӑӐӕӬӋӧӍӓӔMӊӋӡӢӣӏӐ", (char) (C0420.m1522046D046D() ^ 831682964), (char) (C0418.m1516046D046D046D() ^ 1672317518), (char) (C0419.m1520046D046D046D() ^ 402053595))).getMethod(C0441.m1559040F040F040F("̞̝EHCGAD?C̔̓̒", (char) (C0418.m1516046D046D046D() ^ 1672317651), (char) (C0420.m1522046D046D() ^ 831682823)), new Class[0]).invoke(null, new Object[0]);
            long jM198404370437 = m198404370437(bArr);
            if (((m1981040904090409() + f240404090409) * m1981040904090409()) % f240504090409 != f240604090409) {
                f24070409 = 77;
                f240604090409 = 48;
            }
            if (this.f2410041E041E041E == jM198404370437) {
                return false;
            }
            m1983043704370437(bArr, jM198404370437, this.f2413041E, this.f2412041E041E, this.f2411041E041E);
            this.f2410041E041E041E = jM198404370437;
            return true;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.InterfaceC0503
    /* JADX INFO: renamed from: ѨѨ0468ѨѨѨ0468 */
    public void mo191904680468() throws ApiException {
        this.f2413041E.edit().clear().commit();
        AbstractC0513 abstractC0513 = this.f2412041E041E;
        int i = f24070409;
        if ((i * (f240404090409 + i)) % f240504090409 != 0) {
            f24070409 = 67;
            f240604090409 = 56;
        }
        abstractC0513.mo2026043704370437();
    }
}
