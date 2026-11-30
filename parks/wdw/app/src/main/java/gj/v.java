package gj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0007J!\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010\u0011\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lgj/v;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "appId", "e", "(Ljava/lang/String;)Ljava/lang/String;", "endpoint", "a", "buildType", "b", "f", ResidentOffersDataFactory.EMPTY_STRING, "isQA", "c", "(Ljava/lang/String;Z)Ljava/lang/String;", "Ljava/lang/String;", "getProjectConfigUrl", "()Ljava/lang/String;", "setProjectConfigUrl", "(Ljava/lang/String;)V", "getProjectConfigUrl$annotations", "projectConfigUrl", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class v {

    @NotNull
    public static final v a = new v();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static String projectConfigUrl = "https://mobile-production.content-square.net/android/config/v2/";

    private v() {
    }

    @JvmStatic
    @NotNull
    public static final String a(String endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        return endpoint + "/mobile/v2/events";
    }

    @JvmStatic
    @NotNull
    public static final String b(String buildType) {
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        return !Intrinsics.areEqual(buildType, "release") ? "https://dc-monitor-staging-eu-west-1.csq.io/log/android" : "https://l.contentsquare.net/log/android";
    }

    public static /* synthetic */ String d(v vVar, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "release";
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return vVar.c(str, z);
    }

    @JvmStatic
    @NotNull
    public static final String e(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return projectConfigUrl + appId + ".json";
    }

    @NotNull
    public final String c(String buildType, boolean isQA) {
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        if (isQA) {
            return "https://qa-mock-server.contentsquare.net/log/sdkmetric";
        }
        return !Intrinsics.areEqual(buildType, "release") ? "https://dc-monitor-staging-eu-west-1.csq.io/log/sdkmetric" : "https://l.contentsquare.net/log/sdkmetric";
    }

    @NotNull
    public final String f(String endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        return endpoint + "/snapshots/v2/snapshot";
    }
}
