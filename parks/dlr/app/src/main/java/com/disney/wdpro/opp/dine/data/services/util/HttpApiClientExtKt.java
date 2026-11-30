package com.disney.wdpro.opp.dine.data.services.util;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a3\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001aA\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0001R\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\f\u001a\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0004\u0012\u00028\u00000\u0001R\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"T", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "", "newRelicSessionId", "withNewRelicHeader", "(Lcom/disney/wdpro/httpclient/l$d;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", "appVersion", "setupMooRequestBuilder", "(Lcom/disney/wdpro/httpclient/l$d;Lcom/disney/wdpro/httpclient/h$a;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/l$d;", "setupRequestBuilder", "(Lcom/disney/wdpro/httpclient/l$d;Lcom/disney/wdpro/httpclient/h$a;)Lcom/disney/wdpro/httpclient/l$d;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class HttpApiClientExtKt {
    @Nullable
    public static final <T> l.d<T> setupMooRequestBuilder(@NotNull l.d<T> dVar, @Nullable h.a aVar, @Nullable String str) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return setupRequestBuilder(dVar, aVar).x(new OppMooRequestInterceptor(str));
    }

    @NotNull
    public static final <T> l.d<T> setupRequestBuilder(@NotNull l.d<T> dVar, @Nullable h.a aVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        l.d<T> dVarD = dVar.m().y(aVar).d();
        Intrinsics.checkNotNullExpressionValue(dVarD, "acceptsJson(...)");
        return dVarD;
    }

    @NotNull
    public static final <T> l.d<T> withNewRelicHeader(@NotNull l.d<T> dVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "newRelicSessionId");
        dVar.t("x-disney-internal-new-relic-session-id", str);
        return dVar;
    }
}
