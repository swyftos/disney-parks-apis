package com.disney.wdpro.async_messaging.auth;

import android.accounts.AuthenticatorException;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.p;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/async_messaging/auth/b;", "Lcom/disney/wdpro/async_messaging/auth/a;", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/f;)V", "Ljava/util/concurrent/Future;", "", "b", "()Ljava/util/concurrent/Future;", "a", "Lcom/disney/wdpro/httpclient/authentication/f;", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class b implements a {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @Inject
    public b(@NotNull com.disney.wdpro.httpclient.authentication.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.authenticationManager = fVar;
    }

    @Override // com.disney.wdpro.async_messaging.auth.a
    @NotNull
    public Future<String> a() throws AuthenticatorException {
        try {
            p pVarE = i.e(this.authenticationManager.f("async-messaging"));
            Intrinsics.checkNotNullExpressionValue(pVarE, "immediateFuture(...)");
            return pVarE;
        } catch (Throwable th) {
            throw new AuthenticatorException(th);
        }
    }

    @Override // com.disney.wdpro.async_messaging.auth.a
    @NotNull
    public Future<String> b() {
        p pVarE = i.e(this.authenticationManager.j("async-messaging"));
        Intrinsics.checkNotNullExpressionValue(pVarE, "immediateFuture(...)");
        return pVarE;
    }
}
