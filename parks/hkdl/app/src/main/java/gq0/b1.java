package gq0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import rrdmyaixwdidvtq.C0119;
import rrdmyaixwdidvtq.C0151;
import rrdmyaixwdidvtq.C0152;
import rrdmyaixwdidvtq.C0153;
import rrdmyaixwdidvtq.C0154;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/inmobile/sse/utilities/OperatingSystemInfo;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "", "customRomScan", "(Landroid/content/Context;)Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b1 {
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

    public final String a(Context appContext) throws Throwable {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String property = System.getProperty("os.version");
        try {
            PackageManager packageManager = (PackageManager) Class.forName(C0119.m17740472047204720472("WcXeaZT\u001dQ\\Z_OW\\\u0015)TRWGYT", (char) (C0153.m182904150415() ^ (-125442654)), (char) (C0152.m1827041504150415() ^ 1675860012), (char) (C0151.m1823041504150415() ^ (-1960808924)))).getMethod(C0119.m17740472047204720472("\u0013O\u001c.Bx@\u00061\r'F0g\u0011\u0019a", (char) (C0151.m1823041504150415() ^ (-1960808949)), (char) (C0154.m18300415041504150415() ^ 326586938), (char) (C0152.m1827041504150415() ^ 1675860049)), null).invoke(appContext, null);
            if (property != null && StringsKt.contains((CharSequence) property, (CharSequence) "cyanogen", true)) {
                return "cyanogen";
            }
            if (property != null) {
                int i = b;
                if (((d + i) * i) % e != c) {
                    b = 60;
                    c = b();
                }
                if (StringsKt.contains$default((CharSequence) property, (CharSequence) "-CM-", false, 2, (Object) null)) {
                    return "cyanogen";
                }
            }
            if (property != null && StringsKt.contains$default((CharSequence) property, (CharSequence) "purity", false, 2, (Object) null)) {
                return "purity";
            }
            String DISPLAY = Build.DISPLAY;
            Intrinsics.checkNotNullExpressionValue(DISPLAY, "DISPLAY");
            if (true != StringsKt.contains((CharSequence) DISPLAY, (CharSequence) "lineage", true)) {
                String USER = Build.USER;
                Intrinsics.checkNotNullExpressionValue(USER, "USER");
                if (true != StringsKt.contains((CharSequence) USER, (CharSequence) "lineage", true)) {
                    Intrinsics.checkNotNullExpressionValue(USER, "USER");
                    if (true == StringsKt.contains((CharSequence) USER, (CharSequence) "paranoid", true)) {
                        return "paranoid";
                    }
                    String PRODUCT = Build.PRODUCT;
                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                    if (true != StringsKt.contains((CharSequence) PRODUCT, (CharSequence) "cm_", true)) {
                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                        if (true == StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "omni", false, 2, (Object) null)) {
                            return "omni";
                        }
                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                        if (true == StringsKt.contains$default((CharSequence) PRODUCT, (CharSequence) "du_", false, 2, (Object) null)) {
                            return "dirty unicorn";
                        }
                        String HOST = Build.HOST;
                        Intrinsics.checkNotNullExpressionValue(HOST, "HOST");
                        if (true == StringsKt.contains((CharSequence) HOST, (CharSequence) "nychitman", true)) {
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
