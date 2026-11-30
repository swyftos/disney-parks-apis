package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Adler32;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.ASN1ApplicationSpecific;
import org.bouncycastle.asn1.ASN1InputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕόόόϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0536 implements InterfaceC0255 {

    /* JADX INFO: renamed from: Є04040404Є04040404Є, reason: contains not printable characters */
    public static int f25110404040404040404 = 2;

    /* JADX INFO: renamed from: Є0404Є040404040404Є, reason: contains not printable characters */
    public static int f25120404040404040404 = 0;

    /* JADX INFO: renamed from: ЄЄ0404Є04040404Є, reason: contains not printable characters */
    public static int f2513040404040404 = 1;

    /* JADX INFO: renamed from: ЄЄЄ040404040404Є, reason: contains not printable characters */
    public static int f2514040404040404 = 72;

    /* JADX INFO: renamed from: ю044E044Eююю044E, reason: contains not printable characters */
    private static final String f2516044E044E044E;

    /* JADX INFO: renamed from: ю044Eюююю044E, reason: contains not printable characters */
    private static final String f2519044E044E;

    /* JADX INFO: renamed from: юю044Eююю044E, reason: contains not printable characters */
    private static final String f2521044E044E;

    /* JADX INFO: renamed from: ююю044Eюю044E, reason: contains not printable characters */
    private static final String f2522044E044E;

    /* JADX INFO: renamed from: юююююю044E, reason: contains not printable characters */
    private static final String f2524044E;

    /* JADX INFO: renamed from: ю044E044Eю044Eю044E, reason: contains not printable characters */
    private final Context f2525044E044E044E044E;

    /* JADX INFO: renamed from: юю044Eю044Eю044E, reason: contains not printable characters */
    private final Logger f2526044E044E044E;

    /* JADX INFO: renamed from: ю044Eюю044Eю044E, reason: contains not printable characters */
    public static final C0537 f2518044E044E044E = new C0537(null);

    /* JADX INFO: renamed from: ю044Eю044Eюю044E, reason: contains not printable characters */
    private static final String[] f2517044E044E044E = {C0441.m1559040F040F040F("hivu\u000b\u007f|t\u0004\u0010|w\rd", (char) (C0418.m1516046D046D046D() ^ 1672317459), (char) (C0418.m1516046D046D046D() ^ 1672317494)), C0441.m1559040F040F040F("o\u001f\rsw 0g\u0018(\ni,\u0006", (char) (C0421.m1523046D046D046D046D() ^ (-2116079678)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))), C0441.m1559040F040F040F("\u001fD\u0005$B\u0014m.\u00180\u001c6\u001a~", (char) (C0420.m1522046D046D() ^ 831682833), (char) (C0418.m1516046D046D046D() ^ 1672317500))};

    /* JADX INFO: renamed from: юю044E044Eюю044E, reason: contains not printable characters */
    private static final int f2520044E044E044E = 512;

    /* JADX INFO: renamed from: ю044E044E044Eюю044E, reason: contains not printable characters */
    private static final int f2515044E044E044E044E = 32767;

    /* JADX INFO: renamed from: юююю044Eю044E, reason: contains not printable characters */
    private static final short f2523044E044E = 134;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕόόόϕ$όόόϕόόϕ, reason: contains not printable characters */
    public static final class C0537 {
        private C0537() {
        }

        public /* synthetic */ C0537(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        f2524044E = C0441.m1559040F040F040F("\u0013\u000e\u0004\u0011H\u000e~", (char) (C0418.m1516046D046D046D() ^ 1672317483), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)));
        f2519044E044E = C0441.m1557040F040F040F040F("ACE=JOHH8?", (char) (C0421.m1523046D046D046D046D() ^ (-2116079852)), (char) (C0418.m1516046D046D046D() ^ 1672317631), (char) (C0419.m1520046D046D046D() ^ 402053594));
        f2521044E044E = C0441.m1557040F040F040F040F("VXZR_d]]MT4TRFG", (char) (C0421.m1523046D046D046D046D() ^ (-2116079676)), (char) (C0419.m1520046D046D046D() ^ 402053513), (char) ((-2116079836) ^ C0421.m1523046D046D046D046D()));
        f2516044E044E044E = C0441.m1557040F040F040F040F("\u0005\u0007\t\u0001\u000e\u0013\f\f{\u0003sx\u0002u", (char) (C0419.m1520046D046D046D() ^ 402053534), (char) (C0419.m1520046D046D046D() ^ 402053575), (char) (C0419.m1520046D046D046D() ^ 402053593));
        f2522044E044E = C0441.m1557040F040F040F040F("/m\u007f9)[\u0007\u00172\u0013\u0013", (char) (C0419.m1520046D046D046D() ^ 402053399), (char) (C0420.m1522046D046D() ^ 831682827), (char) (C0418.m1516046D046D046D() ^ 1672317495));
        f2524044E = C0441.m1557040F040F040F040F("]l*#b\fF", (char) (C0421.m1523046D046D046D046D() ^ (-2116079696)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079822)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)));
        f2519044E044E = C0441.m1557040F040F040F040F("')+#05..\u001e%", (char) (C0421.m1523046D046D046D046D() ^ (-2116079872)), (char) (C0420.m1522046D046D() ^ 831682969), (char) (C0420.m1522046D046D() ^ 831682818));
        f2521044E044E = C0441.m1557040F040F040F040F("u`iH\\HH/&4z\"\u0007\u0002i", (char) (C0419.m1520046D046D046D() ^ 402053547), (char) (C0419.m1520046D046D046D() ^ 402053538), (char) (C0418.m1516046D046D046D() ^ 1672317490));
        f2516044E044E044E = C0441.m1557040F040F040F040F("y\u0011hu@\u001b)^,HnIo\u0019", (char) (C0421.m1523046D046D046D046D() ^ (-2116079818)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079728)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)));
        f2522044E044E = C0441.m1559040F040F040F("\u0018\u001d,\u0005 5}*(!4", (char) (C0421.m1523046D046D046D046D() ^ (-2116079810)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)));
    }

    public C0536(Context context) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1557040F040F040F040F("?\b/2WV\u000b", (char) (C0419.m1520046D046D046D() ^ 402053377), (char) (C0420.m1522046D046D() ^ 831682893), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        this.f2525044E044E044E044E = context;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0536.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2526044E044E044E = logger;
    }

    /* JADX INFO: renamed from: Є04040404040404040404Є, reason: contains not printable characters */
    public static int m208004040404040404040404() {
        return 0;
    }

    /* JADX INFO: renamed from: Є0404ЄЄ04040404Є, reason: contains not printable characters */
    public static int m2081040404040404() {
        return 35;
    }

    /* JADX INFO: renamed from: ЄЄ0404040404040404Є, reason: contains not printable characters */
    public static int m20820404040404040404() {
        return 2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: з0437ззззз, reason: contains not printable characters */
    private final boolean m20830437(byte[][] bArr, SharedPreferences sharedPreferences, AbstractC0513 abstractC0513) throws ApiException {
        long jM20890468046804680468 = m20890468046804680468(bArr);
        byte[] bArrMo202904370437 = null;
        String string = sharedPreferences.getString(C0441.m1559040F040F040F("),9\u0010)<\u0003-90A", (char) (C0419.m1520046D046D046D() ^ 402053603), (char) (C0420.m1522046D046D() ^ 831682816)), null);
        String string2 = sharedPreferences.getString(C0441.m1557040F040F040F040F("|fPVQII9\u0018!0", (char) (C0420.m1522046D046D() ^ 831682821), (char) (C0420.m1522046D046D() ^ 831683063), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))), null);
        if (string2 != null) {
            String string3 = sharedPreferences.getString(C0441.m1559040F040F040F("k\u001f{f>z 0YCY\f~sCe", (char) (C0419.m1520046D046D046D() ^ 402053417), (char) (C0419.m1520046D046D046D() ^ 402053598)), null);
            C0508.EnumC0509 enumC0509 = C0508.EnumC0509.f2372044E044E;
            bArrMo202904370437 = abstractC0513.mo202904370437(new C0508(string2, enumC0509, string3, enumC0509, string));
        }
        String strMo202004370437043704370437 = abstractC0513.mo202004370437043704370437(string);
        C0508 c0508M19700468046804680468 = abstractC0513.m19700468046804680468(bArr, strMo202004370437043704370437);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strM1948046804680468 = c0508M19700468046804680468.m1948046804680468(C0508.EnumC0509.f2370044E044E044E);
        int i = f2514040404040404;
        if (((f2513040404040404 + i) * i) % f25110404040404040404 != f25120404040404040404) {
            f2514040404040404 = 29;
            f25120404040404040404 = m2081040404040404();
        }
        editorEdit.putString(C0441.m1557040F040F040F040F("\u0018\"\u0010\u0010\tuzc?N?", (char) (C0418.m1516046D046D046D() ^ 1672317689), (char) (C0419.m1520046D046D046D() ^ 402053457), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))), strM1948046804680468);
        editorEdit.putString(C0441.m1559040F040F040F("Y]a[jqln`iKmmcfu", (char) (C0421.m1523046D046D046D046D() ^ (-2116079744)), (char) (C0418.m1516046D046D046D() ^ 1672317501)), c0508M19700468046804680468.m19490468(C0508.EnumC0509.f2370044E044E044E));
        editorEdit.putString(C0441.m1557040F040F040F040F("\u0015?\\C\f'}Wcb#", (char) (C0419.m1520046D046D046D() ^ 402053608), (char) (C0421.m1523046D046D046D046D() ^ (-2116079666)), (char) (C0420.m1522046D046D() ^ 831682823)), strMo202004370437043704370437);
        editorEdit.putLong(C0441.m1559040F040F040F("9=A;*QLN@I FDCLUXQ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079628)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))), jM20890468046804680468);
        if (bArrMo202904370437 != null) {
            C0508 c0508Mo2027043704370437 = abstractC0513.mo2027043704370437(bArrMo202904370437, strMo202004370437043704370437);
            Intrinsics.checkExpressionValueIsNotNull(c0508Mo2027043704370437, C0441.m1559040F040F040F("^ZJZ[U[U3QeS", (char) (C0420.m1522046D046D() ^ 831683045), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
            editorEdit.putString(C0441.m1559040F040F040F("S{\u001bK]\u001c\u000fQ\r4L", (char) (C0418.m1516046D046D046D() ^ 1672317478), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))), c0508Mo2027043704370437.m19420468046804680468());
            editorEdit.putString(C0441.m1557040F040F040F040F("\u0015GsdJ\u001fyp\u001dy\u0016#\u000630$", (char) (C0421.m1523046D046D046D046D() ^ (-2116079852)), (char) (C0420.m1522046D046D() ^ 831682831), (char) (C0420.m1522046D046D() ^ 831682821)), c0508Mo2027043704370437.m194104680468046804680468());
        }
        return editorEdit.commit();
    }

    /* JADX INFO: renamed from: Ѩ04680468Ѩ046804680468, reason: contains not printable characters */
    private final SharedPreferences m208404680468046804680468(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f2524044E, 0);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, C0441.m1559040F040F040F("@KINFXS\f<9G%A9I;1\u001c=/75A3⃩\u0010\bmh\u000b64qasn/MNB:SCDBN8J2\u0015", (char) (C0420.m1522046D046D() ^ 831683035), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        return sharedPreferences;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: Ѩ0468Ѩ0468046804680468, reason: contains not printable characters */
    private final byte[][] m208504680468046804680468(byte[] bArr) throws TypeCastException {
        ArrayList arrayList = new ArrayList();
        try {
            byte[] bArr2 = new byte[f2520044E044E044E];
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, (int) f2523044E044E);
            int length = bArrCopyOfRange.length;
            for (int i = 0; i < length; i++) {
                bArr2[i] = bArrCopyOfRange[i];
            }
            arrayList.add(bArr2);
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, f2523044E044E + 1, bArr.length);
            ASN1InputStream aSN1InputStream = new ASN1InputStream(bArrCopyOfRange2);
            while (true) {
                try {
                    ASN1ApplicationSpecific object = aSN1InputStream.readObject();
                    if (object == null || !(object instanceof ASN1ApplicationSpecific) || object.getEncoded()[0] != 97) {
                        break;
                    }
                    byte[] bArr3 = new byte[f2515044E044E044E044E];
                    FluentOutputStream fluentOutputStream = new FluentOutputStream();
                    byte[] contents = object.getContents();
                    fluentOutputStream.write((byte) 97);
                    int i2 = f2514040404040404;
                    if (((f2513040404040404 + i2) * i2) % f25110404040404040404 != m208004040404040404040404()) {
                        f2514040404040404 = 5;
                        f25120404040404040404 = m2081040404040404();
                    }
                    fluentOutputStream.writeLength(contents.length, 2);
                    fluentOutputStream.write(contents);
                    byte[] byteArray = fluentOutputStream.toByteArray();
                    int length2 = byteArray.length;
                    for (int i3 = 0; i3 < length2; i3++) {
                        bArr3[i3] = byteArray[i3];
                    }
                    arrayList.add(bArr3);
                } catch (IOException unused) {
                    Integer.valueOf(arrayList.size());
                    Integer.valueOf(bArrCopyOfRange2.length);
                }
            }
        } catch (Exception unused2) {
        }
        Object[] array = arrayList.toArray(new byte[0][]);
        if (array != null) {
            return (byte[][]) array;
        }
        throw new TypeCastException(C0441.m1557040F040F040F040F("0)Gn\"wK16TyE\u001diaHQ#\u001a[5O 'aqP\u007f<DZ04@e]t\u0012x1`@.'\\BK)?N>\u001e", (char) (C0418.m1516046D046D046D() ^ 1672317684), (char) (C0420.m1522046D046D() ^ 831683007), (char) (C0420.m1522046D046D() ^ 831682819)));
    }

    /* JADX INFO: renamed from: Ѩ0468ѨѨ046804680468, reason: contains not printable characters */
    private final boolean m20860468046804680468(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String str = f2519044E044E;
        int iM2081040404040404 = m2081040404040404();
        if ((iM2081040404040404 * (f2513040404040404 + iM2081040404040404)) % f25110404040404040404 != 0) {
            f2513040404040404 = m2081040404040404();
        }
        editorEdit.remove(str);
        editorEdit.remove(f2521044E044E);
        editorEdit.remove(f2516044E044E044E);
        return editorEdit.commit();
    }

    /* JADX INFO: renamed from: ѨѨ04680468046804680468, reason: contains not printable characters */
    private final byte[] m208704680468046804680468(SharedPreferences sharedPreferences, AbstractC0513 abstractC0513) throws Exception {
        String string = sharedPreferences.getString(f2519044E044E, null);
        int iM2081040404040404 = m2081040404040404();
        if ((iM2081040404040404 * (f2513040404040404 + iM2081040404040404)) % f25110404040404040404 != 0) {
            f2514040404040404 = m2081040404040404();
            f25120404040404040404 = 31;
        }
        String string2 = sharedPreferences.getString(f2521044E044E, null);
        byte[] bArrM20880468046804680468 = m20880468046804680468(string, abstractC0513, string2, sharedPreferences.getString(f2522044E044E, null));
        if (bArrM20880468046804680468 == null) {
            for (String str : f2517044E044E044E) {
                bArrM20880468046804680468 = m20880468046804680468(string, abstractC0513, string2, str);
                if (bArrM20880468046804680468 != null) {
                    return bArrM20880468046804680468;
                }
            }
        }
        return bArrM20880468046804680468;
    }

    /* JADX INFO: renamed from: ѨѨ04680468Ѩ04680468, reason: contains not printable characters */
    private final byte[] m20880468046804680468(String str, AbstractC0513 abstractC0513, String str2, String str3) throws Exception {
        try {
            try {
                C0508 c0508 = new C0508(str, C0508.EnumC0509.f2372044E044E, str2, C0508.EnumC0509.f2372044E044E, str3);
                int i = f2514040404040404;
                if (((f2513040404040404 + i) * i) % f25110404040404040404 != m208004040404040404040404()) {
                    f2514040404040404 = m2081040404040404();
                    f25120404040404040404 = m2081040404040404();
                }
                try {
                    return abstractC0513.mo202904370437(c0508);
                } catch (Exception e) {
                    throw e;
                }
            } catch (ApiException unused) {
                return null;
            }
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: ѨѨ0468Ѩ046804680468, reason: contains not printable characters */
    private final long m20890468046804680468(byte[][] bArr) {
        Adler32 adler32 = new Adler32();
        int i = f2514040404040404;
        if (((f2513040404040404 + i) * i) % m20820404040404040404() != f25120404040404040404) {
            f2514040404040404 = m2081040404040404();
            f25120404040404040404 = m2081040404040404();
        }
        adler32.reset();
        for (byte[] bArr2 : bArr) {
            adler32.update(bArr2, 0, bArr2.length);
        }
        return adler32.getValue();
    }

    /* JADX INFO: renamed from: ѨѨѨ0468046804680468, reason: contains not printable characters */
    private final AbstractC0513 m20900468046804680468(SharedPreferences sharedPreferences) {
        if (!(sharedPreferences.getString(C0441.m1559040F040F040F("\u0013SM\u0004sJ<u3\u0002\u0014", (char) (C0419.m1520046D046D046D() ^ 402053610), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))), null) != null)) {
            return m2092046804680468();
        }
        AbstractC0513 abstractC0513M209104680468046804680468 = m209104680468046804680468(sharedPreferences);
        int i = f2514040404040404;
        if ((i * (f2513040404040404 + i)) % f25110404040404040404 != 0) {
            f2514040404040404 = 89;
            f25120404040404040404 = 2;
        }
        return abstractC0513M209104680468046804680468;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // p000.InterfaceC0255
    /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ */
    public InterfaceC0255.EnumC0256 mo1127040A040A040A() throws Exception {
        SharedPreferences sharedPreferencesM208404680468046804680468 = m208404680468046804680468(this.f2525044E044E044E044E);
        if (sharedPreferencesM208404680468046804680468.getInt(f2516044E044E044E, 0) <= 0) {
            return InterfaceC0255.EnumC0256.f855043B043B;
        }
        AbstractC0513 abstractC0513M20900468046804680468 = m20900468046804680468(sharedPreferencesM208404680468046804680468);
        byte[] bArrM208704680468046804680468 = m208704680468046804680468(sharedPreferencesM208404680468046804680468, abstractC0513M20900468046804680468);
        if (bArrM208704680468046804680468 == null) {
            return InterfaceC0255.EnumC0256.f854043B043B043B;
        }
        byte[][] bArrM208504680468046804680468 = m208504680468046804680468(bArrM208704680468046804680468);
        if (!Arrays.equals(new byte[0][], bArrM208504680468046804680468) && m20830437(bArrM208504680468046804680468, sharedPreferencesM208404680468046804680468, abstractC0513M20900468046804680468) && m20860468046804680468(sharedPreferencesM208404680468046804680468)) {
            InterfaceC0255.EnumC0256 enumC0256 = InterfaceC0255.EnumC0256.f856043B043B;
            int i = f2514040404040404;
            if (((f2513040404040404 + i) * i) % f25110404040404040404 != f25120404040404040404) {
                f2514040404040404 = m2081040404040404();
                f25120404040404040404 = 37;
            }
            return enumC0256;
        }
        return InterfaceC0255.EnumC0256.f854043B043B043B;
    }

    /* JADX INFO: renamed from: Ѩ046804680468Ѩ04680468, reason: contains not printable characters */
    public final AbstractC0513 m209104680468046804680468(SharedPreferences sharedPreferences) {
        Intrinsics.checkParameterIsNotNull(sharedPreferences, C0441.m1559040F040F040F("X[OQQ_S]SVe", (char) (C0418.m1516046D046D046D() ^ 1672317638), (char) (C0420.m1522046D046D() ^ 831682822)));
        return new C0522(sharedPreferences);
    }

    /* JADX INFO: renamed from: ѨѨѨѨ046804680468, reason: contains not printable characters */
    public final AbstractC0513 m2092046804680468() {
        int i = f2514040404040404;
        if ((i * (f2513040404040404 + i)) % f25110404040404040404 != 0) {
            f2514040404040404 = m2081040404040404();
            f25120404040404040404 = m2081040404040404();
        }
        return new C0526(new C0529(this.f2525044E044E044E044E));
    }
}
