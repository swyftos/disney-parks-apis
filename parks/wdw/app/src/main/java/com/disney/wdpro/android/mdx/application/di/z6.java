package com.disney.wdpro.android.mdx.application.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/z6;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "a", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class z6 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/android/mdx/application/di/z6$a", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "Lcom/disney/wdpro/httpclient/v;", "getInterceptor", "()Lcom/disney/wdpro/httpclient/v;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements AuthInterceptorProvider {
        final /* synthetic */ AuthenticationManager $authenticationManager;

        a(AuthenticationManager authenticationManager) {
            this.$authenticationManager = authenticationManager;
        }

        public com.disney.wdpro.httpclient.v getInterceptor() {
            AuthenticationManager authenticationManager = this.$authenticationManager;
            return new com.disney.wdpro.httpclient.c(authenticationManager, "com.disney.android.guest", authenticationManager.getUserSwid(), (List) null, 8, (DefaultConstructorMarker) null);
        }
    }

    @NotNull
    public final AuthInterceptorProvider a(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return new a(authenticationManager);
    }
}
