package com.disney.wdpro.async_messaging.salesforce.repository;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.utils.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/repository/c;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/a;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/async_messaging/salesforce/m;", "salesForce", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/async_messaging/salesforce/m;)V", "", "force", "", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "()Ljava/lang/String;", "Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/async_messaging/salesforce/m;", "isUserAuthenticated", "()Z", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class c implements a {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.async_messaging.salesforce.m salesForce;

    @Inject
    public c(@NotNull Context context, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull com.disney.wdpro.async_messaging.salesforce.m mVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(mVar, "salesForce");
        this.context = context;
        this.authenticationManager = fVar;
        this.salesForce = mVar;
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.a
    @Nullable
    public Object a(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objA;
        return (this.salesForce.getIsSdkInitialized() && (objA = this.salesForce.j().a(z, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objA : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.a
    @Nullable
    public String b() {
        return x.e(this.context, "firebaseToken", (String) null);
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.a
    public boolean isUserAuthenticated() {
        return this.authenticationManager.isUserAuthenticated();
    }
}
