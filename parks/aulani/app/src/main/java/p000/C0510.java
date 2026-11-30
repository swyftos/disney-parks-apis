package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.internal.util.HexUtils;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.GeneralSecurityException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕόϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0510 implements InterfaceC0255 {

    /* JADX INFO: renamed from: ј0458ј045804580458ј, reason: contains not printable characters */
    public static int f23730458045804580458 = 1;

    /* JADX INFO: renamed from: јј0458ј04580458ј, reason: contains not printable characters */
    public static int f2374045804580458 = 81;

    /* JADX INFO: renamed from: јјј045804580458ј, reason: contains not printable characters */
    public static int f2375045804580458 = 2;

    /* JADX INFO: renamed from: О041E041EО041E041E041E, reason: contains not printable characters */
    private final InterfaceC0305 f2376041E041E041E041E041E;

    /* JADX INFO: renamed from: О041EОО041E041E041E, reason: contains not printable characters */
    private final String f2377041E041E041E041E;

    /* JADX INFO: renamed from: ОО041EО041E041E041E, reason: contains not printable characters */
    private final Context f2378041E041E041E041E;

    /* JADX INFO: renamed from: ОООО041E041E041E, reason: contains not printable characters */
    private final Logger f2379041E041E041E;

    public C0510(Context context, InterfaceC0305 interfaceC0305) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("{Bq\u0016\rrH", (char) (C0418.m1516046D046D046D() ^ 1672317484), (char) (C0420.m1522046D046D() ^ 831682821)));
        Intrinsics.checkParameterIsNotNull(interfaceC0305, C0441.m1559040F040F040F("btdnmG\\jV]\\j", (char) (C0418.m1516046D046D046D() ^ 1672317495), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        this.f2378041E041E041E041E = context;
        this.f2376041E041E041E041E041E = interfaceC0305;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0510.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2379041E041E041E = logger;
        this.f2377041E041E041E041E = C0441.m1557040F040F040F040F(".\u0003$\fN\u0004[\r3*p", (char) (C0420.m1522046D046D() ^ 831682997), (char) (C0420.m1522046D046D() ^ 831682874), (char) (C0418.m1516046D046D046D() ^ 1672317491));
    }

    /* JADX INFO: renamed from: ј04580458ј04580458ј, reason: contains not printable characters */
    public static int m19570458045804580458() {
        return 1;
    }

    /* JADX INFO: renamed from: јј0458045804580458ј, reason: contains not printable characters */
    public static int m19580458045804580458() {
        return 77;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX WARN: Code duplicated, block: B:39:0x0164  */
    /* JADX WARN: Code duplicated, block: B:41:0x0167  */
    /* JADX WARN: Code duplicated, block: B:43:0x0176  */
    /* JADX WARN: Code duplicated, block: B:47:0x0184  */
    @Override // p000.InterfaceC0255
    /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ */
    public InterfaceC0255.EnumC0256 mo1127040A040A040A() throws Throwable {
        boolean z;
        int i;
        try {
            try {
                FileInputStream fileInputStream = (FileInputStream) Class.forName(C0441.m1559040F040F040F("y\b~\u000e\f\u0007\u0003M\u0004\u0011\u0011\u0018\n\u0014\u001bUk\u0019\u0019 \u0012&#", (char) (C0420.m1522046D046D() ^ 831682824), (char) (C0418.m1516046D046D046D() ^ 1672317501))).getMethod(C0441.m1559040F040F040F("\u001b\u001b\u000f\u0017m\u0010\u0012\nl\u0011\u0012\u0016\u0014", (char) (C0421.m1523046D046D046D046D() ^ (-2116079815)), (char) (C0420.m1522046D046D() ^ 831682820)), Class.forName(C0441.m1559040F040F040F("\nNgxWj1!\\Eb(tob\u0004", (char) (C0419.m1520046D046D046D() ^ 402053492), (char) (C0418.m1516046D046D046D() ^ 1672317500)))).invoke(this.f2378041E041E041E041E, this.f2377041E041E041E041E);
                try {
                    byte[] bArr = new byte[16];
                    if (fileInputStream.read(bArr) != 16) {
                        throw new ApiException(InternalErrorCode.INTERNAL_ERROR, C0441.m1559040F040F040F("-IRVPP\rb^\u0010cWTX\u0015miYijdjd\u001ejez\"ivfmtmw~+r\u007f}|0w{\u007fy", (char) (C0418.m1516046D046D046D() ^ 1672317649), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
                    }
                    if (!m1959047104710471(this.f2378041E041E041E041E).edit().putString(C0441.m1559040F040F040F("|vdrqime|g`sx^`bZsX`T", (char) (C0419.m1520046D046D046D() ^ 402053505), (char) (C0420.m1522046D046D() ^ 831682823)), HexUtils.toHex(bArr)).commit()) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        return InterfaceC0255.EnumC0256.f854043B043B043B;
                    }
                    try {
                        ((Boolean) Class.forName(C0441.m1559040F040F040F("\\h]jnga*Va_d\\di\".YW\\Tfa", (char) (C0419.m1520046D046D046D() ^ 402053471), (char) (C0420.m1522046D046D() ^ 831682816))).getMethod(C0441.m1557040F040F040F040F("\\\\bZhX8Z\\T", (char) (C0420.m1522046D046D() ^ 831682923), (char) (C0419.m1520046D046D046D() ^ 402053433), (char) (C0419.m1520046D046D046D() ^ 402053594)), Class.forName(C0441.m1557040F040F040F040F("v@\u001d_{\u001ev_\u000e<[r\u001dN_n", (char) (C0418.m1516046D046D046D() ^ 1672317496), (char) (C0420.m1522046D046D() ^ 831683063), (char) (C0420.m1522046D046D() ^ 831682819)))).invoke(this.f2378041E041E041E041E, this.f2377041E041E041E041E)).booleanValue();
                        InterfaceC0255.EnumC0256 enumC0256 = InterfaceC0255.EnumC0256.f856043B043B;
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        return enumC0256;
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (Exception e3) {
            if (e3 instanceof FileNotFoundException) {
                return InterfaceC0255.EnumC0256.f855043B043B;
            }
            z = e3 instanceof GeneralSecurityException;
            i = f2374045804580458;
            if ((i * (m19570458045804580458() + i)) % f2375045804580458 != 0) {
                f2374045804580458 = 31;
                f2375045804580458 = 43;
            }
            if (z) {
                this.f2376041E041E041E041E041E.mo1160047104710471(new C0313(e3, C0313.EnumC0315.f1006043B));
            } else {
                this.f2376041E041E041E041E041E.mo1160047104710471(new C0313(e3, C0313.EnumC0315.f1006043B));
            }
            throw new ApiException(InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED, e3);
        }
        if (e3 instanceof FileNotFoundException) {
            return InterfaceC0255.EnumC0256.f855043B043B;
        }
        z = e3 instanceof GeneralSecurityException;
        i = f2374045804580458;
        if ((i * (m19570458045804580458() + i)) % f2375045804580458 != 0) {
            f2374045804580458 = 31;
            f2375045804580458 = 43;
        }
        if (z || (e3 instanceof IOException)) {
            this.f2376041E041E041E041E041E.mo1160047104710471(new C0313(e3, C0313.EnumC0315.f1006043B));
        }
        throw new ApiException(InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED, e3);
    }

    /* JADX INFO: renamed from: ѱ04710471ѱ0471ѱѱ, reason: contains not printable characters */
    public final SharedPreferences m1959047104710471(Context context) throws GeneralSecurityException, IOException {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("\u0017$$+\u001d1.", (char) (C0418.m1516046D046D046D() ^ 1672317447), (char) (C0420.m1522046D046D() ^ 831682818)));
        SharedPreferences sharedPreferencesM21980445044504450445 = C0571.m21980445044504450445(context, C0441.m1559040F040F040F("S[O]cY\\LJ8LDTFD/PBB@L>F:;H\u001f8K\u0012<8/@", (char) (C0421.m1523046D046D046D046D() ^ (-2116079692)), (char) (C0420.m1522046D046D() ^ 831682823)), C0441.m1557040F040F040F040F("!\u001e\u0012\u0019N\u0016%e\u001b%\u0017", (char) (C0420.m1522046D046D() ^ 831682861), (char) (C0420.m1522046D046D() ^ 831682819), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferencesM21980445044504450445, C0441.m1559040F040F040F("5aVcg`Z9aqc\\eGciTHT\u000fTVGI‒P:[UUS_9A56K\u0005)$\"/9,%>#+\u0007k", (char) (C0419.m1520046D046D046D() ^ 402053591), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        return sharedPreferencesM21980445044504450445;
    }
}
