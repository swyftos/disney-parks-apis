package com.disney.wdpro.opp.dine.common.kaleidoscope;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.y;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/kaleidoscope/KaleidoscopeNetworkProvider;", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/KaleidoscopeProvider;", "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "<init>", "(Lcom/disney/wdpro/httpclient/y;)V", "", "url", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/google/gson/JsonObject;", "fetchLottie", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/httpclient/y;", "getOAuthApiClient", "()Lcom/disney/wdpro/httpclient/y;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KaleidoscopeNetworkProvider implements KaleidoscopeProvider {
    public static final int $stable = 8;

    @NotNull
    private final y oAuthApiClient;

    @Inject
    public KaleidoscopeNetworkProvider(@NotNull y yVar) {
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        this.oAuthApiClient = yVar;
    }

    @Override // com.disney.wdpro.opp.dine.common.kaleidoscope.KaleidoscopeProvider
    @NotNull
    public Future<f0<JsonObject>> fetchLottie(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Future<f0<JsonObject>> futureJ = y.a.g(this.oAuthApiClient.c(url, JsonObject.class), (List) null, 1, (Object) null).q(60000).v(60000).j();
        Intrinsics.checkNotNullExpressionValue(futureJ, "executeAsync(...)");
        return futureJ;
    }

    @NotNull
    public final y getOAuthApiClient() {
        return this.oAuthApiClient;
    }
}
