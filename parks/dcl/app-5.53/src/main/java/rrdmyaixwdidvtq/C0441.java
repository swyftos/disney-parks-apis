package rrdmyaixwdidvtq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import android.provider.Settings;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.net.InetAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰϕϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0001\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0001\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0002H\u0000\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0000\u001a%\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u000b\"\u00020\bH\u0000¢\u0006\u0002\u0010\f\u001a\u001e\u0010\r\u001a\u0002H\u000e\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u000f*\u00020\u0002H\u0080\b¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"canInstallNonMarketApps", "", "Landroid/content/Context;", "detectMockLocation", "getINetAddress", "Ljava/net/InetAddress;", "permissionGranted", "permission", "", "permissionGrantedAnyOf", "permissions", "", "(Landroid/content/Context;[Ljava/lang/String;)Z", "requireSystemService", "T", "", "(Landroid/content/Context;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nContextExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextExt.kt\ncom/inmobile/sse/ext/ContextExtKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 Context.kt\nandroidx/core/content/ContextKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,102:1\n12744#2,2:103\n31#3:105\n31#3:108\n1229#4,2:106\n*S KotlinDebug\n*F\n+ 1 ContextExt.kt\ncom/inmobile/sse/ext/ContextExtKt\n*L\n19#1:103,2\n58#1:105\n99#1:108\n71#1:106,2\n*E\n"})
public final class C0441 {

    /* JADX INFO: renamed from: Э042D042DЭ042DЭ042D, reason: contains not printable characters */
    public static int f1812042D042D042D042D = 1;

    /* JADX INFO: renamed from: Э042DЭЭ042DЭ042D, reason: contains not printable characters */
    public static int f1813042D042D042D = 48;

    /* JADX INFO: renamed from: ЭЭ042DЭ042DЭ042D, reason: contains not printable characters */
    public static int f1814042D042D042D = 0;

    /* JADX INFO: renamed from: ЭЭЭ042D042DЭ042D, reason: contains not printable characters */
    public static int f1815042D042D042D = 2;

    /* JADX INFO: renamed from: Э042DЭ042D042DЭ042D, reason: contains not printable characters */
    public static int m3745042D042D042D042D() {
        return 7;
    }

    /* JADX INFO: renamed from: ЭЭ042D042D042DЭ042D, reason: contains not printable characters */
    public static int m3746042D042D042D042D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѿ047F047Fѿѿѿѿ, reason: contains not printable characters */
    public static final InetAddress m3747047F047F(Context context) throws Throwable {
        DhcpInfo dhcpInfo;
        byte[] byteArray;
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (!m3749047F(context, "android.permission.ACCESS_WIFI_STATE")) {
            return null;
        }
        try {
            Object systemService = context.getApplicationContext().getSystemService("wifi");
            WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
            int i = f1813042D042D042D;
            if (((f1812042D042D042D042D + i) * i) % f1815042D042D042D != f1814042D042D042D) {
                f1813042D042D042D = 67;
                f1814042D042D042D = m3745042D042D042D042D();
            }
            if (wifiManager != null && (dhcpInfo = wifiManager.getDhcpInfo()) != null && (byteArray = BigInteger.valueOf(dhcpInfo.ipAddress).toByteArray()) != null) {
                int i2 = f1813042D042D042D;
                if (((f1812042D042D042D042D + i2) * i2) % f1815042D042D042D != f1814042D042D042D) {
                    f1813042D042D042D = m3745042D042D042D042D();
                    f1814042D042D042D = m3745042D042D042D042D();
                }
                try {
                    return (InetAddress) Class.forName(C0237.m277804720472047204720472("f^t`.ogw2Ntl|Jno~r\u0002\u0003", (char) (C0327.m317104150415() ^ (-125442734)), (char) (C0325.m3165041504150415() ^ (-1960808926)))).getMethod(C0237.m277804720472047204720472("^[i6l3UTaS`_", (char) (C0328.m31720415041504150415() ^ 326586895), (char) (C0325.m3165041504150415() ^ (-1960808928))), Class.forName(C0237.m277804720472047204720472("0\u0018", (char) (C0326.m3169041504150415() ^ 1675860089), (char) (C0328.m31720415041504150415() ^ 326586957)))).invoke(null, byteArray);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ѿ047Fѿѿѿѿѿ, reason: contains not printable characters */
    public static final boolean m3748047F(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (!m3749047F(context, "android.permission.REQUEST_INSTALL_PACKAGES")) {
            return Settings.Global.getInt(context.getContentResolver(), "install_non_market_apps", 0) == 1;
        }
        int i = f1813042D042D042D;
        if (((f1812042D042D042D042D + i) * i) % m3746042D042D042D042D() != f1814042D042D042D) {
            f1813042D042D042D = m3745042D042D042D042D();
            f1814042D042D042D = m3745042D042D042D042D();
            int i2 = f1813042D042D042D;
            if ((i2 * (f1812042D042D042D042D + i2)) % f1815042D042D042D != 0) {
                f1813042D042D042D = m3745042D042D042D042D();
                f1814042D042D042D = m3745042D042D042D042D();
            }
        }
        try {
            return ((PackageManager) Class.forName(C0237.m277804720472047204720472("LZQ`^YU Vccj\\fm(>kkrdxu", (char) (C0326.m3169041504150415() ^ 1675860199), (char) (C0327.m317104150415() ^ (-125442642)))).getMethod(C0237.m277804720472047204720472("'$2\r\u001d\u001e%\u001a\u001f\u001c\u0003\u0016\"\u0014\u0019\u0016\"", (char) (C0328.m31720415041504150415() ^ 326586913), (char) (C0328.m31720415041504150415() ^ 326586947)), null).invoke(context, null)).canRequestPackageInstalls();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: ѿѿѿ047Fѿѿѿ, reason: contains not printable characters */
    public static final boolean m3749047F(Context context, String str) throws Exception {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "permission");
        try {
            PackageManager packageManager = (PackageManager) Class.forName(C0237.m277804720472047204720472("0\u0010\u0014MZ z\f\u001b*#O\u0012\u0019\u0007a>X/Is2\u0018", (char) (C0327.m317104150415() ^ (-125442715)), (char) (C0325.m3165041504150415() ^ (-1960808920)))).getMethod(C0237.m27820472047204720472("\b\u0007\u0017s\u0006\t\u0012\t\u0010\u000fw\r\u001b\u000f\u0016\u0015#", (char) (C0326.m3169041504150415() ^ 1675860074), (char) (C0325.m3165041504150415() ^ (-1960808904)), (char) (C0328.m31720415041504150415() ^ 326586957)), null).invoke(context, null);
            Intrinsics.checkNotNullExpressionValue(packageManager, "packageManager");
            int i = f1813042D042D042D;
            if ((i * (f1812042D042D042D042D + i)) % f1815042D042D042D != 0) {
                f1813042D042D042D = 23;
                f1814042D042D042D = 16;
            }
            String packageName = context.getPackageName();
            int i2 = f1813042D042D042D;
            if (((f1812042D042D042D042D + i2) * i2) % f1815042D042D042D != f1814042D042D042D) {
                f1813042D042D042D = 79;
                f1814042D042D042D = m3745042D042D042D042D();
            }
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            return C0489.m4003047F047F047F(packageManager, str, packageName);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }
}
