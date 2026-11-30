package com.disney.wdpro.httpclient;

import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0018B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0010\u001a\f\u0012\u0004\u0012\u00028\u00000\u000fR\u00020\u0000\"\u0004\b\u0000\u0010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0012\u001a\f\u0012\u0004\u0012\u00028\u00000\u000fR\u00020\u0000\"\u0004\b\u0000\u0010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0011J7\u0010\u0013\u001a\f\u0012\u0004\u0012\u00028\u00000\u000fR\u00020\u0000\"\u0004\b\u0000\u0010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0011J7\u0010\u0014\u001a\f\u0012\u0004\u0012\u00028\u00000\u000fR\u00020\u0000\"\u0004\b\u0000\u0010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/httpclient/x;", "", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authManager", "Lcom/disney/wdpro/httpclient/l;", "client", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "authConfig", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/httpclient/authentication/AuthConfig;)V", "T", "", "url", "Ljava/lang/Class;", "payloadClass", "Lcom/disney/wdpro/httpclient/x$a;", "c", "(Ljava/lang/String;Ljava/lang/Class;)Lcom/disney/wdpro/httpclient/x$a;", "d", "e", "b", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/httpclient/l;", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "a", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class x {

    @NotNull
    private final AuthConfig authConfig;

    @NotNull
    private final AuthenticationManager authManager;

    @NotNull
    private final l client;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\u0012\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u00000\u0003R\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0011\u001a\f\u0012\u0004\u0012\u00028\u00000\u0003R\u00020\u00042\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\f\u0012\u0004\u0012\u00028\u00000\u0003R\u00020\u00042\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0012R\u001e\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u00000\u0003R\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/httpclient/x$a;", "T", "", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "httpRequestBuilder", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/httpclient/l$d;)V", "", "authenticationType", "requesterSwid", "", "", "ignoreStatusCodes", "", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "c", "(Ljava/util/List;)Lcom/disney/wdpro/httpclient/l$d;", "f", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/c;", "interceptor", "Lcom/disney/wdpro/httpclient/c;", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a<T> {

        @NotNull
        private final l.d<T> httpRequestBuilder;

        @Nullable
        private c interceptor;
        final /* synthetic */ x this$0;

        public a(@NotNull x xVar, l.d<T> dVar) {
            Intrinsics.checkNotNullParameter(dVar, "httpRequestBuilder");
            this.this$0 = xVar;
            this.httpRequestBuilder = dVar;
        }

        private final void a(String authenticationType, String requesterSwid, List<Integer> ignoreStatusCodes) {
            c cVar = new c(this.this$0.authManager, authenticationType, requesterSwid, ignoreStatusCodes);
            this.interceptor = cVar;
            this.httpRequestBuilder.x(cVar);
            this.httpRequestBuilder.z(this.interceptor);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ l.d d(a aVar, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = null;
            }
            return aVar.c(list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ l.d g(a aVar, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = null;
            }
            return aVar.f(list);
        }

        @JvmOverloads
        @NotNull
        public final l.d<T> b() {
            return d(this, null, 1, null);
        }

        @JvmOverloads
        @NotNull
        public final l.d<T> c(@Nullable List<Integer> ignoreStatusCodes) {
            com.google.common.base.s.F(this.interceptor == null, "The authentication type is already set", new Object[0]);
            a("com.disney.android.guest", this.this$0.authManager.getUserSwid(), ignoreStatusCodes);
            return this.httpRequestBuilder;
        }

        @JvmOverloads
        @NotNull
        public final l.d<T> e() {
            return g(this, null, 1, null);
        }

        @JvmOverloads
        @NotNull
        public final l.d<T> f(@Nullable List<Integer> ignoreStatusCodes) {
            com.google.common.base.s.F(this.interceptor == null, "The authentication type is already set", new Object[0]);
            a("com.disney.android.public", null, ignoreStatusCodes);
            return this.httpRequestBuilder;
        }
    }

    @Inject
    public x(@NotNull AuthenticationManager authenticationManager, @NotNull l lVar, @NotNull AuthConfig authConfig) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authManager");
        Intrinsics.checkNotNullParameter(lVar, "client");
        Intrinsics.checkNotNullParameter(authConfig, "authConfig");
        this.authManager = authenticationManager;
        this.client = lVar;
        this.authConfig = authConfig;
    }

    @NotNull
    public final <T> a<T> b(@Nullable String url, @Nullable Class<T> payloadClass) {
        l.d<T> dVarF = this.client.f(url, payloadClass);
        Intrinsics.checkNotNullExpressionValue(dVarF, "delete(...)");
        return new a<>(this, dVarF);
    }

    @NotNull
    public final <T> a<T> c(@Nullable String url, @Nullable Class<T> payloadClass) {
        l.d<T> dVarG = this.client.g(url, payloadClass);
        Intrinsics.checkNotNullExpressionValue(dVarG, "get(...)");
        return new a<>(this, dVarG);
    }

    @NotNull
    public final <T> a<T> d(@Nullable String url, @Nullable Class<T> payloadClass) {
        l.d<T> dVarI = this.client.i(url, payloadClass);
        Intrinsics.checkNotNullExpressionValue(dVarI, "post(...)");
        return new a<>(this, dVarI);
    }

    @NotNull
    public final <T> a<T> e(@Nullable String url, @Nullable Class<T> payloadClass) {
        l.d<T> dVarJ = this.client.j(url, payloadClass);
        Intrinsics.checkNotNullExpressionValue(dVarJ, "put(...)");
        return new a<>(this, dVarJ);
    }
}
