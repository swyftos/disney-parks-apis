package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.inmobile.MMEConstants;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰϕϕΰΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/utilities/OperatingSystemInfo;", "", "()V", "customRomScan", "", "appContext", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0681 {

    /* JADX INFO: renamed from: ф0444044404440444ф0444, reason: contains not printable characters */
    public static int f450104440444044404440444 = 0;

    /* JADX INFO: renamed from: ф0444ффф04440444, reason: contains not printable characters */
    public static int f4502044404440444 = 2;

    /* JADX INFO: renamed from: фф044404440444ф0444, reason: contains not printable characters */
    public static int f45030444044404440444 = 16;

    /* JADX INFO: renamed from: ффффф04440444, reason: contains not printable characters */
    public static int f450404440444 = 1;

    /* JADX INFO: renamed from: ѸѸѸ0478ѸѸ0478, reason: contains not printable characters */
    public static final C0681 f450504780478 = new C0681();

    private C0681() {
    }

    /* JADX INFO: renamed from: фф0444фф04440444, reason: contains not printable characters */
    public static int m11097044404440444() {
        return 44;
    }

    /* JADX INFO: renamed from: Ѓ04030403ЃЃ04030403, reason: contains not printable characters */
    public final String m110980403040304030403(Context appContext) throws Throwable {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String property = System.getProperty("os.version");
        try {
            PackageManager packageManager = (PackageManager) Class.forName(C0470.m101120472047204720472("WcXeaZT\u001dQ\\Z_OW\\\u0015)TRWGYT", (char) (C0560.m1050104150415() ^ (-125442654)), (char) (C0559.m10499041504150415() ^ 1675860012), (char) (C0558.m10495041504150415() ^ (-1960808924)))).getMethod(C0470.m101120472047204720472("\u0013O\u001c.Bx@\u00061\r'F0g\u0011\u0019a", (char) (C0558.m10495041504150415() ^ (-1960808949)), (char) (C0561.m105020415041504150415() ^ 326586938), (char) (C0559.m10499041504150415() ^ 1675860049)), null).invoke(appContext, null);
            if (property != null && StringsKt.contains((CharSequence) property, (CharSequence) "cyanogen", true)) {
                return "cyanogen";
            }
            if (property != null) {
                int i = f45030444044404440444;
                if (((f450404440444 + i) * i) % f4502044404440444 != f450104440444044404440444) {
                    f45030444044404440444 = 60;
                    f450104440444044404440444 = m11097044404440444();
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
                            return true == packageManager.hasSystemFeature("com.carbon.android") ? "carbon" : MMEConstants.STOCK;
                        }
                    }
                    return "cyanogen";
                }
            }
            return "lineage";
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
