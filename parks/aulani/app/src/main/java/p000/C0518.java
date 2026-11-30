package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.internal.util.HexUtils;
import java.io.IOException;
import java.security.GeneralSecurityException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.util.encoders.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόόόόϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0518 implements InterfaceC0255 {

    /* JADX INFO: renamed from: Є04040404ЄЄ0404Є, reason: contains not printable characters */
    public static int f2424040404040404 = 0;

    /* JADX INFO: renamed from: Є0404Є0404Є0404Є, reason: contains not printable characters */
    public static int f2425040404040404 = 2;

    /* JADX INFO: renamed from: ЄЄ0404ЄЄ0404Є, reason: contains not printable characters */
    public static int f242604040404 = 12;

    /* JADX INFO: renamed from: ЄЄЄ0404Є0404Є, reason: contains not printable characters */
    public static int f242704040404 = 1;

    /* JADX INFO: renamed from: ю044E044E044E044E044Eю, reason: contains not printable characters */
    private final InterfaceC0305 f2428044E044E044E044E044E;

    /* JADX INFO: renamed from: ю044Eю044E044E044Eю, reason: contains not printable characters */
    private final Logger f2429044E044E044E044E;

    /* JADX INFO: renamed from: юю044E044E044E044Eю, reason: contains not printable characters */
    private final Context f2430044E044E044E044E;

    public C0518(Context context, InterfaceC0305 interfaceC0305) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("@MMTFZW", (char) (C0420.m1522046D046D() ^ 831682862), (char) (C0420.m1522046D046D() ^ 831682822)));
        Intrinsics.checkParameterIsNotNull(interfaceC0305, C0441.m1559040F040F040F("`rblsMbpdkjx", (char) (C0418.m1516046D046D046D() ^ 1672317576), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        this.f2430044E044E044E044E = context;
        this.f2428044E044E044E044E044E = interfaceC0305;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0518.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2429044E044E044E044E = logger;
    }

    /* JADX INFO: renamed from: Є040404040404Є0404Є, reason: contains not printable characters */
    public static int m19930404040404040404() {
        return 1;
    }

    /* JADX INFO: renamed from: ЄЄ04040404Є0404Є, reason: contains not printable characters */
    public static int m1994040404040404() {
        return 0;
    }

    /* JADX INFO: renamed from: ЄЄЄЄ04040404Є, reason: contains not printable characters */
    public static int m199504040404() {
        return 85;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: Ѩ0468046804680468Ѩ0468, reason: contains not printable characters */
    private final void m199604680468046804680468(AbstractC0513 abstractC0513, SharedPreferences sharedPreferences) throws ApiException {
        abstractC0513.mo2026043704370437();
        sharedPreferences.edit().clear().commit();
        C0571.m22010445044504450445(this.f2430044E044E044E044E, C0441.m1559040F040F040F("`]Ud\u0016]P", (char) (C0420.m1522046D046D() ^ 831682835), (char) (C0420.m1522046D046D() ^ 831682816)), this.f2429044E044E044E044E);
    }

    /* JADX INFO: renamed from: Ѩ04680468ѨѨ04680468, reason: contains not printable characters */
    private final SharedPreferences m19970468046804680468(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(C0441.m1557040F040F040F040F("m?sUWa!", (char) (C0419.m1520046D046D046D() ^ 402053470), (char) (C0421.m1523046D046D046D046D() ^ (-2116079728)), (char) (C0419.m1520046D046D046D() ^ 402053597)), 0);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, C0441.m1559040F040F040F("NYW\\L^Y\u0012JGU3G?OA?*K==;G9Ṽ%\u0016{n\u0011<:?/A<t\u0013\u0014\b\b!\u0011\u0012\b\u0014}\u0010\u007fb", (char) (C0420.m1522046D046D() ^ 831682950), (char) (C0420.m1522046D046D() ^ 831682820)));
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: Ѩ0468Ѩ0468Ѩ04680468, reason: contains not printable characters */
    private final boolean m19980468046804680468(SharedPreferences sharedPreferences) {
        int iM1520046D046D046D = C0419.m1520046D046D046D();
        int i = f242604040404;
        if (((f242704040404 + i) * i) % f2425040404040404 != f2424040404040404) {
            f242604040404 = 54;
            f2424040404040404 = 81;
        }
        return sharedPreferences.getString(C0441.m1557040F040F040F040F("\u0007\t\u000b\u0003\u0010\u0015\u000e\u000e}\u0005\n", (char) (iM1520046D046D046D ^ 402053411), (char) (C0420.m1522046D046D() ^ 831682969), (char) (C0418.m1516046D046D046D() ^ 1672317493)), null) != null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: ѨѨѨ0468Ѩ04680468, reason: contains not printable characters */
    private final boolean m1999046804680468(AbstractC0513 abstractC0513, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) throws Exception {
        abstractC0513.getClass().getSimpleName();
        try {
            String string = sharedPreferences.getString(C0441.m1557040F040F040F040F(".\u0014C4\r\u001b}\t\u001au\u0015", (char) (C0419.m1520046D046D046D() ^ 402053392), (char) (C0419.m1520046D046D046D() ^ 402053609), (char) (C0419.m1520046D046D046D() ^ 402053592)), null);
            byte[][] bArrM1971046804680468 = abstractC0513.m1971046804680468(new C0508(sharedPreferences.getString(C0441.m1557040F040F040F040F("]ae_nuprdmt", (char) (C0418.m1516046D046D046D() ^ 1672317468), (char) (C0419.m1520046D046D046D() ^ 402053483), (char) (C0418.m1516046D046D046D() ^ 1672317488)), null), C0508.EnumC0509.f2370044E044E044E, sharedPreferences.getString(C0441.m1559040F040F040F("9;=5BG@@07\u001775)*7", (char) (C0418.m1516046D046D046D() ^ 1672317538), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), null), C0508.EnumC0509.f2370044E044E044E, string));
            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
            editorEdit.putString(C0441.m1559040F040F040F("NPRJW\\UUU\\a2ZN", (char) (C0418.m1516046D046D046D() ^ 1672317523), (char) (C0420.m1522046D046D() ^ 831682817)), C0083.m626042A042A042A042A(bArrM1971046804680468));
            String strM1557040F040F040F040F = C0441.m1557040F040F040F040F("9=A;*QLN@I FDCLUXQ*TJ", (char) (C0420.m1522046D046D() ^ 831682863), (char) (C0418.m1516046D046D046D() ^ 1672317679), (char) (C0420.m1522046D046D() ^ 831682820));
            Iterable<byte[]> iterableAsIterable = ArraysKt.asIterable(bArrM1971046804680468);
            SHA256Digest sHA256Digest = new SHA256Digest();
            for (byte[] bArr : iterableAsIterable) {
                sHA256Digest.update(bArr, 0, bArr.length);
            }
            if (((f242604040404 + m19930404040404040404()) * f242604040404) % f2425040404040404 != m1994040404040404()) {
                f242604040404 = 8;
                f2424040404040404 = m199504040404();
            }
            byte[] bArr2 = new byte[sHA256Digest.getDigestSize()];
            sHA256Digest.doFinal(bArr2, 0);
            String base64String = Base64.toBase64String(bArr2);
            Intrinsics.checkExpressionValueIsNotNull(base64String, C0441.m1559040F040F040F("\u000b+>1\u0003\u0002|D@\u00144G:\f\u000b+MLDJD\u0006GATJ\f", (char) (C0418.m1516046D046D046D() ^ 1672317564), (char) (C0420.m1522046D046D() ^ 831682818)));
            editorEdit.putString(strM1557040F040F040F040F, base64String);
            String string2 = sharedPreferences.getString(C0441.m1559040F040F040F("ws_olfhbC^o", (char) (C0419.m1520046D046D046D() ^ 402053413), (char) (C0419.m1520046D046D046D() ^ 402053594)), null);
            if (string2 != null) {
                byte[] bArrM1972046804680468 = abstractC0513.m1972046804680468(new C0508(string2, C0508.EnumC0509.f2372044E044E, sharedPreferences.getString(C0441.m1559040F040F040F("gcScd^d^C^sIkkad", (char) (C0418.m1516046D046D046D() ^ 1672317507), (char) (C0420.m1522046D046D() ^ 831682822)), null), C0508.EnumC0509.f2372044E044E, string));
                editorEdit.putString(C0441.m1557040F040F040F040F("?PHnzg:<'>\u000f3`\t", (char) (C0421.m1523046D046D046D046D() ^ (-2116079774)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079716)), (char) (C0420.m1522046D046D() ^ 831682819)), HexUtils.toHex(bArrM1972046804680468));
            }
            boolean zCommit = editorEdit.commit();
            if (zCommit) {
                m199604680468046804680468(abstractC0513, sharedPreferences);
            }
            return zCommit;
        } catch (Exception e) {
            if (!(e instanceof ApiException)) {
                throw e;
            }
            m199604680468046804680468(abstractC0513, sharedPreferences);
            throw e;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.InterfaceC0255
    /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ */
    public InterfaceC0255.EnumC0256 mo1127040A040A040A() throws ApiException {
        SharedPreferences sharedPreferencesM19970468046804680468 = m19970468046804680468(this.f2430044E044E044E044E);
        if (!m19980468046804680468(sharedPreferencesM19970468046804680468)) {
            return InterfaceC0255.EnumC0256.f855043B043B;
        }
        try {
            return m1999046804680468(m200204680468(sharedPreferencesM19970468046804680468), sharedPreferencesM19970468046804680468, m2001046804680468(this.f2430044E044E044E044E)) ? InterfaceC0255.EnumC0256.f856043B043B : InterfaceC0255.EnumC0256.f854043B043B043B;
        } catch (Exception e) {
            if ((e instanceof GeneralSecurityException) || (e instanceof IOException)) {
                InterfaceC0305 interfaceC0305 = this.f2428044E044E044E044E044E;
                C0313 c0313 = new C0313(e, C0313.EnumC0315.f1001043B043B043B043B);
                int i = f242604040404;
                if (((f242704040404 + i) * i) % f2425040404040404 != f2424040404040404) {
                    f242604040404 = m199504040404();
                    f2424040404040404 = m199504040404();
                }
                interfaceC0305.mo1160047104710471(c0313);
            }
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e);
        }
    }

    /* JADX INFO: renamed from: Ѩ0468ѨѨѨ04680468, reason: contains not printable characters */
    public final AbstractC0513 m2000046804680468() {
        C0526 c0526 = new C0526(new C0529(this.f2430044E044E044E044E));
        int i = f242604040404;
        if (((f242704040404 + i) * i) % f2425040404040404 != f2424040404040404) {
            f242604040404 = 76;
            f2424040404040404 = 46;
        }
        return c0526;
    }

    /* JADX INFO: renamed from: ѨѨ0468ѨѨ04680468, reason: contains not printable characters */
    public final SharedPreferences m2001046804680468(Context context) throws GeneralSecurityException, IOException {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1557040F040F040F040F("\u0011\u001e\u001e%\u0017+(", (char) (C0421.m1523046D046D046D046D() ^ (-2116079639)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079621)), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        SharedPreferences sharedPreferencesM21980445044504450445 = C0571.m21980445044504450445(context, C0441.m1559040F040F040F("AK=MYQRD8(:4J>:'>200B6<2)8\r(A\n20]p", (char) (C0420.m1522046D046D() ^ 831683034), (char) (C0419.m1520046D046D046D() ^ 402053594)), C0441.m1557040F040F040F040F("hcYf\u001ecT\u001bRZN", (char) (C0421.m1523046D046D046D046D() ^ (-2116079822)), (char) (C0419.m1520046D046D046D() ^ 402053544), (char) (C0420.m1522046D046D() ^ 831682818)));
        char cM1523046D046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079663));
        int iM1516046D046D046D = C0418.m1516046D046D046D() ^ 1672317660;
        int i = f242604040404;
        if (((f242704040404 + i) * i) % f2425040404040404 != f2424040404040404) {
            f242604040404 = 39;
            f2424040404040404 = m199504040404();
        }
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferencesM21980445044504450445, C0441.m1557040F040F040F040F("M{r\u0002\u007fzvWy\f\u007fz}a\u007f\b\r\u0003\u0011M\r\u0011\u0004\b⁊\u000bv\u001a\u000e\u0010\u0010\u001e\u0012\u001c\u0012\u0015$_\u0006\u0003z\n\u0016\u000b}\u0019\u007f\n\u007ff", cM1523046D046D046D046D, (char) iM1516046D046D046D, (char) (C0419.m1520046D046D046D() ^ 402053599)));
        return sharedPreferencesM21980445044504450445;
    }

    /* JADX INFO: renamed from: ѨѨѨѨѨ04680468, reason: contains not printable characters */
    public final AbstractC0513 m200204680468(SharedPreferences sharedPreferences) {
        Intrinsics.checkParameterIsNotNull(sharedPreferences, C0441.m1559040F040F040F("\u000eDc\u0013\u007f7L{)\u0012\u0018", (char) (C0421.m1523046D046D046D046D() ^ (-2116079816)), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        C0522 c0522 = new C0522(sharedPreferences);
        int i = f242604040404;
        if (((f242704040404 + i) * i) % f2425040404040404 != f2424040404040404) {
            f242604040404 = 57;
            f2424040404040404 = m199504040404();
        }
        return c0522;
    }
}
