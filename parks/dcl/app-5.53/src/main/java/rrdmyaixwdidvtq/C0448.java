package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰϕϕΰΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/utilities/OperatingSystemInfo;", "", "()V", "customRomScan", "", "appContext", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0448 {

    /* JADX INFO: renamed from: ф0444044404440444ф0444, reason: contains not printable characters */
    public static int f183804440444044404440444 = 0;

    /* JADX INFO: renamed from: ф0444ффф04440444, reason: contains not printable characters */
    public static int f1839044404440444 = 2;

    /* JADX INFO: renamed from: фф044404440444ф0444, reason: contains not printable characters */
    public static int f18400444044404440444 = 16;

    /* JADX INFO: renamed from: ффффф04440444, reason: contains not printable characters */
    public static int f184104440444 = 1;

    /* JADX INFO: renamed from: ѸѸѸ0478ѸѸ0478, reason: contains not printable characters */
    public static final C0448 f184204780478 = new C0448();

    private C0448() {
    }

    /* JADX INFO: renamed from: фф0444фф04440444, reason: contains not printable characters */
    public static int m3767044404440444() {
        return 44;
    }

    /* JADX INFO: renamed from: Ѓ04030403ЃЃ04030403, reason: contains not printable characters */
    public final String m37680403040304030403(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "appContext");
        String property = System.getProperty("os.version");
        try {
            PackageManager packageManager = (PackageManager) Class.forName(C0237.m27820472047204720472("WcXeaZT\u001dQ\\Z_OW\\\u0015)TRWGYT", (char) (C0327.m317104150415() ^ (-125442654)), (char) (C0326.m3169041504150415() ^ 1675860012), (char) (C0325.m3165041504150415() ^ (-1960808924)))).getMethod(C0237.m27820472047204720472("\u0013O\u001c.Bx@\u00061\r'F0g\u0011\u0019a", (char) (C0325.m3165041504150415() ^ (-1960808949)), (char) (C0328.m31720415041504150415() ^ 326586938), (char) (C0326.m3169041504150415() ^ 1675860049)), null).invoke(context, null);
            if (property != null && StringsKt.contains(property, "cyanogen", true)) {
                return "cyanogen";
            }
            if (property != null) {
                int i = f18400444044404440444;
                if (((f184104440444 + i) * i) % f1839044404440444 != f183804440444044404440444) {
                    f18400444044404440444 = 60;
                    f183804440444044404440444 = m3767044404440444();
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
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
