package jq0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.net.InetAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.C0032;
import rrdmyaixwdidvtq.C0064;
import rrdmyaixwdidvtq.C0065;
import rrdmyaixwdidvtq.C0066;
import rrdmyaixwdidvtq.C0067;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0001\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0001\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0002H\u0000\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0000\u001a%\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u000b\"\u00020\bH\u0000¢\u0006\u0002\u0010\f\u001a\u001e\u0010\r\u001a\u0002H\u000e\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u000f*\u00020\u0002H\u0080\b¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"canInstallNonMarketApps", "", "Landroid/content/Context;", "detectMockLocation", "getINetAddress", "Ljava/net/InetAddress;", "permissionGranted", "permission", "", "permissionGrantedAnyOf", "permissions", "", "(Landroid/content/Context;[Ljava/lang/String;)Z", "requireSystemService", "T", "", "(Landroid/content/Context;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextExt.kt\ncom/inmobile/sse/ext/ContextExtKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 Context.kt\nandroidx/core/content/ContextKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,102:1\n12744#2,2:103\n31#3:105\n31#3:108\n1229#4,2:106\n*S KotlinDebug\n*F\n+ 1 ContextExt.kt\ncom/inmobile/sse/ext/ContextExtKt\n*L\n19#1:103,2\n58#1:105\n99#1:108\n71#1:106,2\n*E\n"})
public final class z0 {
    public static int a = 48;
    public static int b = 0;
    public static int c = 1;
    public static int d = 2;

    public static int a() {
        return 7;
    }

    public static int b() {
        return 2;
    }

    @Nullable
    public static final InetAddress c(@NotNull Context context) throws Throwable {
        DhcpInfo dhcpInfo;
        byte[] byteArray;
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (!e(context, "android.permission.ACCESS_WIFI_STATE")) {
            return null;
        }
        try {
            Object systemService = context.getApplicationContext().getSystemService("wifi");
            WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
            int i = a;
            if (((c + i) * i) % d != b) {
                a = 67;
                b = a();
            }
            if (wifiManager != null && (dhcpInfo = wifiManager.getDhcpInfo()) != null && (byteArray = BigInteger.valueOf(dhcpInfo.ipAddress).toByteArray()) != null) {
                int i2 = a;
                if (((c + i2) * i2) % d != b) {
                    a = a();
                    b = a();
                }
                try {
                    return (InetAddress) Class.forName(C0032.m137304720472047204720472("f^t`.ogw2Ntl|Jno~r\u0002\u0003", (char) (C0066.m143204150415() ^ (-125442734)), (char) (C0064.m1426041504150415() ^ (-1960808926)))).getMethod(C0032.m137304720472047204720472("^[i6l3UTaS`_", (char) (C0067.m14330415041504150415() ^ 326586895), (char) (C0064.m1426041504150415() ^ (-1960808928))), Class.forName(C0032.m137304720472047204720472("0\u0018", (char) (C0065.m1430041504150415() ^ 1675860089), (char) (C0067.m14330415041504150415() ^ 326586957)))).invoke(null, byteArray);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    public static final boolean d(@NotNull Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (!e(context, "android.permission.REQUEST_INSTALL_PACKAGES")) {
            return Settings.Global.getInt(context.getContentResolver(), "install_non_market_apps", 0) == 1;
        }
        int i = a;
        if (((c + i) * i) % b() != b) {
            a = a();
            b = a();
            int i2 = a;
            if ((i2 * (c + i2)) % d != 0) {
                a = a();
                b = a();
            }
        }
        try {
            return ((PackageManager) Class.forName(C0032.m137304720472047204720472("LZQ`^YU Vccj\\fm(>kkrdxu", (char) (C0065.m1430041504150415() ^ 1675860199), (char) (C0066.m143204150415() ^ (-125442642)))).getMethod(C0032.m137304720472047204720472("'$2\r\u001d\u001e%\u001a\u001f\u001c\u0003\u0016\"\u0014\u0019\u0016\"", (char) (C0067.m14330415041504150415() ^ 326586913), (char) (C0067.m14330415041504150415() ^ 326586947)), null).invoke(context, null)).canRequestPackageInstalls();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static final boolean e(@NotNull Context context, @NotNull String str) throws Exception {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "permission");
        try {
            PackageManager packageManager = (PackageManager) Class.forName(C0032.m137304720472047204720472("0\u0010\u0014MZ z\f\u001b*#O\u0012\u0019\u0007a>X/Is2\u0018", (char) (C0066.m143204150415() ^ (-125442715)), (char) (C0064.m1426041504150415() ^ (-1960808920)))).getMethod(C0032.m13770472047204720472("\b\u0007\u0017s\u0006\t\u0012\t\u0010\u000fw\r\u001b\u000f\u0016\u0015#", (char) (C0065.m1430041504150415() ^ 1675860074), (char) (C0064.m1426041504150415() ^ (-1960808904)), (char) (C0067.m14330415041504150415() ^ 326586957)), null).invoke(context, null);
            Intrinsics.checkNotNullExpressionValue(packageManager, "packageManager");
            int i = a;
            if ((i * (c + i)) % d != 0) {
                a = 23;
                b = 16;
            }
            String packageName = context.getPackageName();
            int i2 = a;
            if (((c + i2) * i2) % d != b) {
                a = 79;
                b = a();
            }
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            return q1.b(packageManager, str, packageName);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }
}
