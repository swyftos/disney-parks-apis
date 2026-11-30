package com.disney.wdpro.async_messaging.salesforce;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.utils.x;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/k;", "Lml/a;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/p0;)V", "", "a", "()V", "", "token", "c", "(Ljava/lang/String;)V", "Landroid/content/Context;", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/async_messaging/salesforce/n;", "salesForcePushRegistration", "Lcom/disney/wdpro/async_messaging/salesforce/n;", "i", "()Lcom/disney/wdpro/async_messaging/salesforce/n;", "setSalesForcePushRegistration", "(Lcom/disney/wdpro/async_messaging/salesforce/n;)V", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class k extends ml.a {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public n salesForcePushRegistration;

    @NotNull
    private final p0 scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull Context context, @NotNull p0 p0Var) {
        super(context, p0Var);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.context = context;
        this.scope = p0Var;
    }

    @Override // ml.c
    public void a() {
        Object applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.async_messaging.di.LiveChatComponentProvider");
        ((jl.k) applicationContext).d().a(this);
        Intent intent = new Intent(this.context, (Class<?>) SalesForceActivity.class);
        intent.setFlags(268468224);
        PendingIntent activity = PendingIntent.getActivity(this.context, 0, intent, com.disney.wdpro.commons.utils.o.Companion.a());
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        h(activity);
        Objects.toString(f());
    }

    @Override // ml.c
    public void c(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        x.t(this.context, "firebaseToken", token);
        i().a();
    }

    @NotNull
    public final n i() {
        n nVar = this.salesForcePushRegistration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("salesForcePushRegistration");
        return null;
    }
}
