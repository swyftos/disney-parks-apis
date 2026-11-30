package v10;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.io.Serializable;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\u0015B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 ¨\u0006\""}, d2 = {"Lv10/b0;", "", "Lv10/s;", "deepLinkDispatcher", "Lb30/v;", "performanceTrackingUtil", "Lv10/a0;", "interceptorHandler", "Lv10/v;", "dynamicDeepLinkProcessor", "<init>", "(Lv10/s;Lb30/v;Lv10/a0;Lv10/v;)V", "Landroid/content/Intent;", "intent", "Landroid/app/Activity;", "activity", "", "b", "(Landroid/content/Intent;Landroid/app/Activity;)Z", "Landroid/net/Uri;", "deepLink", "a", "(Landroid/net/Uri;Landroid/content/Intent;)Z", "Lv10/s;", "getDeepLinkDispatcher", "()Lv10/s;", "Lb30/v;", "getPerformanceTrackingUtil", "()Lb30/v;", "Lv10/a0;", "getInterceptorHandler", "()Lv10/a0;", "Lv10/v;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class b0 {
    private final s deepLinkDispatcher;
    private final v dynamicDeepLinkProcessor;
    private final a0 interceptorHandler;
    private final ep.v performanceTrackingUtil;
    public static final int $stable = 8;

    @Inject
    public b0(s sVar, ep.v vVar, a0 a0Var, v vVar2) {
        Intrinsics.checkNotNullParameter(sVar, "deepLinkDispatcher");
        Intrinsics.checkNotNullParameter(vVar, "performanceTrackingUtil");
        Intrinsics.checkNotNullParameter(a0Var, "interceptorHandler");
        Intrinsics.checkNotNullParameter(vVar2, "dynamicDeepLinkProcessor");
        this.deepLinkDispatcher = sVar;
        this.performanceTrackingUtil = vVar;
        this.interceptorHandler = a0Var;
        this.dynamicDeepLinkProcessor = vVar2;
    }

    public final boolean a(Uri deepLink, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (deepLink == null) {
            return false;
        }
        Uri uriA = this.interceptorHandler.a(deepLink);
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_deep_link_flag", true);
        Serializable serializableExtra = intent.getSerializableExtra("push_notification_data");
        if (serializableExtra != null) {
            bundle.putSerializable("push_notification_data", serializableExtra);
        }
        this.deepLinkDispatcher.F(new com.disney.wdpro.commons.deeplink.i(uriA, bundle));
        this.performanceTrackingUtil.r(true);
        return true;
    }

    public final boolean b(Intent intent, Activity activity) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Uri data = intent.getData();
        return data != null || this.dynamicDeepLinkProcessor.b(data, activity);
    }
}
