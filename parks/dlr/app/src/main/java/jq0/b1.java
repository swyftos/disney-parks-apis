package jq0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import rrdmyaixwdidvtq.C0032;
import rrdmyaixwdidvtq.C0064;
import rrdmyaixwdidvtq.C0065;
import rrdmyaixwdidvtq.C0066;
import rrdmyaixwdidvtq.C0067;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/inmobile/sse/utilities/OperatingSystemInfo;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "", "customRomScan", "(Landroid/content/Context;)Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b1 {

    @NotNull
    public static final b1 a = new b1();
    public static int b = 16;
    public static int c = 0;
    public static int d = 1;
    public static int e = 2;

    private b1() {
    }

    public static int b() {
        return 44;
    }

    @NotNull
    public final String a(@NotNull Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "appContext");
        String property = System.getProperty("os.version");
        try {
            PackageManager packageManager = (PackageManager) Class.forName(C0032.m13770472047204720472("WcXeaZT\u001dQ\\Z_OW\\\u0015)TRWGYT", (char) (C0066.m143204150415() ^ (-125442654)), (char) (C0065.m1430041504150415() ^ 1675860012), (char) (C0064.m1426041504150415() ^ (-1960808924)))).getMethod(C0032.m13770472047204720472("\u0013O\u001c.Bx@\u00061\r'F0g\u0011\u0019a", (char) (C0064.m1426041504150415() ^ (-1960808949)), (char) (C0067.m14330415041504150415() ^ 326586938), (char) (C0065.m1430041504150415() ^ 1675860049)), null).invoke(context, null);
            if (property != null && StringsKt.contains(property, "cyanogen", true)) {
                return "cyanogen";
            }
            if (property != null) {
                int i = b;
                if (((d + i) * i) % e != c) {
                    b = 60;
                    c = b();
                }
                if (StringsKt.contains$default(property, "-CM-", false, 2, (Object) null)) {
                    return "cyanogen";
                }
            }
            if (property != null && StringsKt.contains$default(property, "purity", false, 2, (Object) null)) {
                return "purity";
            }
            String str = Build.DISPLAY;
            Intrinsics.checkNotNullExpressionValue(str, "DISPLAY");
            if (true != StringsKt.contains(str, "lineage", true)) {
                String str2 = Build.USER;
                Intrinsics.checkNotNullExpressionValue(str2, "USER");
                if (true != StringsKt.contains(str2, "lineage", true)) {
                    Intrinsics.checkNotNullExpressionValue(str2, "USER");
                    if (true == StringsKt.contains(str2, "paranoid", true)) {
                        return "paranoid";
                    }
                    String str3 = Build.PRODUCT;
                    Intrinsics.checkNotNullExpressionValue(str3, "PRODUCT");
                    if (true != StringsKt.contains(str3, "cm_", true)) {
                        Intrinsics.checkNotNullExpressionValue(str3, "PRODUCT");
                        if (true == StringsKt.contains$default(str3, "omni", false, 2, (Object) null)) {
                            return "omni";
                        }
                        Intrinsics.checkNotNullExpressionValue(str3, "PRODUCT");
                        if (true == StringsKt.contains$default(str3, "du_", false, 2, (Object) null)) {
                            return "dirty unicorn";
                        }
                        String str4 = Build.HOST;
                        Intrinsics.checkNotNullExpressionValue(str4, "HOST");
                        if (true == StringsKt.contains(str4, "nychitman", true)) {
                            return "dirty unicorn";
                        }
                        if (true != packageManager.hasSystemFeature("com.cyanogenmod.android")) {
                            return true == packageManager.hasSystemFeature("com.carbon.android") ? "carbon" : "stock";
                        }
                    }
                    return "cyanogen";
                }
            }
            return "lineage";
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }
}
