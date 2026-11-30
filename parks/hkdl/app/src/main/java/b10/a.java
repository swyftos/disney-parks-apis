package b10;

import android.app.Application;
import android.os.Build;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import y20.t;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013¨\u0006\u0016"}, d2 = {"Lb10/a;", "Lkw/a;", "Landroid/app/Application;", "application", "", "parkName", "versionName", "Ly20/t;", "environment", "<init>", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ly20/t;)V", "", "initialize", "()V", "getTrafficProtectionHeaderData", "()Ljava/lang/String;", "getUserAgentHeaderData", "Landroid/app/Application;", "Ljava/lang/String;", "Ly20/t;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a implements kw.a {
    private final Application application;
    private final t environment;
    private final String parkName;
    private final String versionName;
    public static final int $stable = 8;

    @Inject
    public a(Application application, String str, String str2, t tVar) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "versionName");
        Intrinsics.checkNotNullParameter(tVar, "environment");
        this.application = application;
        this.parkName = str;
        this.versionName = str2;
        this.environment = tVar;
    }

    public String getTrafficProtectionHeaderData() {
        String strA = ke.a.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getSensorData(...)");
        return strA;
    }

    public String getUserAgentHeaderData() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.parkName);
        sb.append("/");
        sb.append(this.versionName);
        sb.append("(");
        sb.append("Android" + Build.VERSION.RELEASE + "; " + Build.MODEL + " Build/" + Build.ID);
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public void initialize() {
        String strM = this.environment.m();
        StringBuilder sb = new StringBuilder();
        sb.append("Initializing Akamai SDK with base URL: ");
        sb.append(strM);
        ke.a.b(this.application, this.environment.m());
    }
}
