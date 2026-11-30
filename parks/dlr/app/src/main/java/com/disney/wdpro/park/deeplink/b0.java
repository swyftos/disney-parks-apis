package com.disney.wdpro.park.deeplink;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.io.Serializable;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\u0015B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/park/deeplink/b0;", "", "Lcom/disney/wdpro/park/deeplink/s;", "deepLinkDispatcher", "Lcom/disney/wdpro/park/util/t;", "performanceTrackingUtil", "Lcom/disney/wdpro/park/deeplink/a0;", "interceptorHandler", "Lcom/disney/wdpro/park/deeplink/v;", "dynamicDeepLinkProcessor", "<init>", "(Lcom/disney/wdpro/park/deeplink/s;Lcom/disney/wdpro/park/util/t;Lcom/disney/wdpro/park/deeplink/a0;Lcom/disney/wdpro/park/deeplink/v;)V", "Landroid/content/Intent;", "intent", "Landroid/app/Activity;", "activity", "", "b", "(Landroid/content/Intent;Landroid/app/Activity;)Z", "Landroid/net/Uri;", "deepLink", "a", "(Landroid/net/Uri;Landroid/content/Intent;)Z", "Lcom/disney/wdpro/park/deeplink/s;", "getDeepLinkDispatcher", "()Lcom/disney/wdpro/park/deeplink/s;", "Lcom/disney/wdpro/park/util/t;", "getPerformanceTrackingUtil", "()Lcom/disney/wdpro/park/util/t;", "Lcom/disney/wdpro/park/deeplink/a0;", "getInterceptorHandler", "()Lcom/disney/wdpro/park/deeplink/a0;", "Lcom/disney/wdpro/park/deeplink/v;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b0 {

    @NotNull
    public static final String IS_DEEP_LINK = "is_deep_link_flag";

    @NotNull
    public static final String PUSH_NOTIFICATION_DATA = "push_notification_data";

    @NotNull
    private final s deepLinkDispatcher;

    @NotNull
    private final v dynamicDeepLinkProcessor;

    @NotNull
    private final a0 interceptorHandler;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.t performanceTrackingUtil;
    public static final int $stable = 8;

    @Inject
    public b0(@NotNull s sVar, @NotNull com.disney.wdpro.dash.couchbase.t tVar, @NotNull a0 a0Var, @NotNull v vVar) {
        Intrinsics.checkNotNullParameter(sVar, "deepLinkDispatcher");
        Intrinsics.checkNotNullParameter(tVar, "performanceTrackingUtil");
        Intrinsics.checkNotNullParameter(a0Var, "interceptorHandler");
        Intrinsics.checkNotNullParameter(vVar, "dynamicDeepLinkProcessor");
        this.deepLinkDispatcher = sVar;
        this.performanceTrackingUtil = tVar;
        this.interceptorHandler = a0Var;
        this.dynamicDeepLinkProcessor = vVar;
    }

    public final boolean a(@Nullable Uri deepLink, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (deepLink == null) {
            return false;
        }
        Uri uriA = this.interceptorHandler.a(deepLink);
        Bundle bundle = new Bundle();
        bundle.putBoolean(IS_DEEP_LINK, true);
        Serializable serializableExtra = intent.getSerializableExtra(PUSH_NOTIFICATION_DATA);
        if (serializableExtra != null) {
            bundle.putSerializable(PUSH_NOTIFICATION_DATA, serializableExtra);
        }
        this.deepLinkDispatcher.F(new com.disney.wdpro.commons.deeplink.i(uriA, bundle));
        this.performanceTrackingUtil.r(true);
        return true;
    }

    public final boolean b(@NotNull Intent intent, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Uri data = intent.getData();
        return data != null || this.dynamicDeepLinkProcessor.b(data, activity);
    }
}
