package jl;

import android.content.Context;
import androidx.lifecycle.f0;
import androidx.lifecycle.x0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010#J'\u0010'\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Ljl/a;", "", "<init>", "()V", "Lcom/disney/wdpro/async_messaging/salesforce/repository/e;", "badgeManager", "Lcom/disney/wdpro/async_messaging/salesforce/repository/b;", "b", "(Lcom/disney/wdpro/async_messaging/salesforce/repository/e;)Lcom/disney/wdpro/async_messaging/salesforce/repository/b;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/c;", "authManager", "Lcom/disney/wdpro/async_messaging/salesforce/repository/a;", "a", "(Lcom/disney/wdpro/async_messaging/salesforce/repository/c;)Lcom/disney/wdpro/async_messaging/salesforce/repository/a;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/i;", "salesForceClient", "Lcom/disney/wdpro/async_messaging/salesforce/repository/l;", "d", "(Lcom/disney/wdpro/async_messaging/salesforce/repository/i;)Lcom/disney/wdpro/async_messaging/salesforce/repository/l;", "Lcom/disney/wdpro/async_messaging/analytics/b;", "campaign", "Lkotlinx/coroutines/l0;", "mainDispatcher", "Lcom/disney/wdpro/async_messaging/salesforce/repository/n;", "g", "(Lcom/disney/wdpro/async_messaging/salesforce/repository/b;Lcom/disney/wdpro/async_messaging/salesforce/repository/a;Lcom/disney/wdpro/async_messaging/salesforce/repository/l;Lcom/disney/wdpro/async_messaging/analytics/b;Lkotlinx/coroutines/l0;)Lcom/disney/wdpro/async_messaging/salesforce/repository/n;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/async_messaging/salesforce/k;", "e", "(Landroid/content/Context;)Lcom/disney/wdpro/async_messaging/salesforce/k;", "Lcom/disney/wdpro/async_messaging/auth/e;", "jwt", "Lcom/disney/wdpro/async_messaging/auth/d;", "c", "(Lcom/disney/wdpro/async_messaging/auth/e;)Lcom/disney/wdpro/async_messaging/auth/d;", "Lil/b;", "environment", "Lcom/disney/wdpro/async_messaging/salesforce/m;", "f", "(Landroid/content/Context;Lcom/disney/wdpro/async_messaging/auth/d;Lil/b;)Lcom/disney/wdpro/async_messaging/salesforce/m;", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final com.disney.wdpro.async_messaging.salesforce.repository.a a(@NotNull com.disney.wdpro.async_messaging.salesforce.repository.c authManager) {
        Intrinsics.checkNotNullParameter(authManager, "authManager");
        return authManager;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.async_messaging.salesforce.repository.b b(@NotNull com.disney.wdpro.async_messaging.salesforce.repository.e badgeManager) {
        Intrinsics.checkNotNullParameter(badgeManager, "badgeManager");
        return badgeManager;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.async_messaging.auth.d c(@NotNull com.disney.wdpro.async_messaging.auth.e jwt) {
        Intrinsics.checkNotNullParameter(jwt, "jwt");
        return jwt;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.async_messaging.salesforce.repository.l d(@NotNull com.disney.wdpro.async_messaging.salesforce.repository.i salesForceClient) {
        Intrinsics.checkNotNullParameter(salesForceClient, "salesForceClient");
        return salesForceClient;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.async_messaging.salesforce.k e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return new com.disney.wdpro.async_messaging.salesforce.k(context, f0.a(x0.i.a()));
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.async_messaging.salesforce.m f(@NotNull Context context, @NotNull com.disney.wdpro.async_messaging.auth.d jwt, @NotNull il.b environment) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(jwt, "jwt");
        Intrinsics.checkNotNullParameter(environment, "environment");
        return new com.disney.wdpro.async_messaging.salesforce.m(context, jwt, environment);
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.async_messaging.salesforce.repository.n g(@NotNull com.disney.wdpro.async_messaging.salesforce.repository.b badgeManager, @NotNull com.disney.wdpro.async_messaging.salesforce.repository.a authManager, @NotNull com.disney.wdpro.async_messaging.salesforce.repository.l salesForceClient, @NotNull com.disney.wdpro.async_messaging.analytics.b campaign, @Named("mainDispatcher") @NotNull l0 mainDispatcher) {
        Intrinsics.checkNotNullParameter(badgeManager, "badgeManager");
        Intrinsics.checkNotNullParameter(authManager, "authManager");
        Intrinsics.checkNotNullParameter(salesForceClient, "salesForceClient");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        return new com.disney.wdpro.async_messaging.salesforce.repository.n(badgeManager, authManager, salesForceClient, campaign, f0.a(x0.i.a()), mainDispatcher, null, 64, null);
    }
}
