package com.disney.wdpro.ma_auth_http_client;

import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a3\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\u0007\u001a\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "Lcom/disney/wdpro/httpclient/w;", "interceptor", "setInterceptor", "(Lcom/disney/wdpro/httpclient/l$d;Lcom/disney/wdpro/httpclient/w;)Lcom/disney/wdpro/httpclient/l$d;", "asJson", "(Lcom/disney/wdpro/httpclient/l$d;)Lcom/disney/wdpro/httpclient/l$d;", "ma-auth-http-client_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class HttpRequestBuilderExtensionKt {
    @NotNull
    public static final <T> l.d<T> asJson(@NotNull l.d<T> dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        l.d<T> dVarM = dVar.d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        return dVarM;
    }

    @NotNull
    public static final <T> l.d<T> setInterceptor(@NotNull l.d<T> dVar, @NotNull w wVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(wVar, "interceptor");
        dVar.x(wVar);
        dVar.z(wVar);
        return dVar;
    }
}
