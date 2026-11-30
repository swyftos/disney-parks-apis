package gc;

import ae.m;
import com.adobe.marketing.mobile.Analytics;
import com.adobe.marketing.mobile.MobileCore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lgc/f;", "", "<init>", "()V", "", "mobileCoreVersion", "analyticsVersion", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "versionString", "c", "(Ljava/lang/String;)Ljava/lang/String;", "coreExtensionVersion", "analyticsExtensionVersion", "a", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsVersionProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsVersionProvider.kt\ncom/adobe/marketing/mobile/analytics/internal/AnalyticsVersionProvider\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,83:1\n37#2,2:84\n37#2,2:86\n*S KotlinDebug\n*F\n+ 1 AnalyticsVersionProvider.kt\ncom/adobe/marketing/mobile/analytics/internal/AnalyticsVersionProvider\n*L\n52#1:84,2\n73#1:86,2\n*E\n"})
public final class f {

    @NotNull
    public static final f a = new f();

    private f() {
    }

    public static /* synthetic */ String b(f fVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = MobileCore.f();
            Intrinsics.checkNotNullExpressionValue(str, "extensionVersion()");
        }
        if ((i & 2) != 0) {
            str2 = Analytics.a();
            Intrinsics.checkNotNullExpressionValue(str2, "extensionVersion()");
        }
        return fVar.a(str, str2);
    }

    private final String c(String versionString) {
        String str;
        String str2;
        String str3;
        String[] strArr = (String[]) StringsKt.split$default(versionString, new String[]{"."}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length != 3) {
            return "000000";
        }
        if (strArr[0].length() == 1) {
            str = '0' + strArr[0];
        } else {
            str = strArr[0];
        }
        if (strArr[1].length() == 1) {
            str2 = '0' + strArr[1];
        } else {
            str2 = strArr[1];
        }
        if (strArr[2].length() == 1) {
            str3 = '0' + strArr[2];
        } else {
            str3 = strArr[2];
        }
        return str + str2 + str3;
    }

    private final String d(String mobileCoreVersion, String analyticsVersion) {
        String str;
        String str2;
        String[] strArr = (String[]) StringsKt.split$default(mobileCoreVersion, new String[]{"-"}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length == 2) {
            String str3 = strArr[0];
            str = strArr[1];
            str2 = str3;
        } else {
            str = "N";
            str2 = mobileCoreVersion;
        }
        String strC = c(str2);
        return "AND" + str + c(analyticsVersion) + strC;
    }

    @NotNull
    public final String a(@NotNull String coreExtensionVersion, @NotNull String analyticsExtensionVersion) {
        Intrinsics.checkNotNullParameter(coreExtensionVersion, "coreExtensionVersion");
        Intrinsics.checkNotNullParameter(analyticsExtensionVersion, "analyticsExtensionVersion");
        String strD = d(coreExtensionVersion, analyticsExtensionVersion);
        return !m.a(strD) ? strD : "unknown";
    }
}
