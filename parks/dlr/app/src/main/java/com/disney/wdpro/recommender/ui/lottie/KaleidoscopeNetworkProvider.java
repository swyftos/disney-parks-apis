package com.disney.wdpro.recommender.ui.lottie;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.interfaces.KaleidoscopeProvider;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.gson.JsonObject;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/KaleidoscopeNetworkProvider;", "Lcom/disney/wdpro/recommender/ui/interfaces/KaleidoscopeProvider;", "Lcom/disney/wdpro/httpclient/l;", "apiClient", "<init>", "(Lcom/disney/wdpro/httpclient/l;)V", "", "url", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/google/gson/JsonObject;", "fetchLottie", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/httpclient/l;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class KaleidoscopeNetworkProvider implements KaleidoscopeProvider {
    public static final int $stable = 8;

    @NotNull
    private final l apiClient;

    @Inject
    public KaleidoscopeNetworkProvider(@NotNull l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "apiClient");
        this.apiClient = lVar;
    }

    @Override // com.disney.wdpro.recommender.ui.interfaces.KaleidoscopeProvider
    @NotNull
    public Future<f0<JsonObject>> fetchLottie(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Future<f0<JsonObject>> futureJ = this.apiClient.g(url, JsonObject.class).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).j();
        Intrinsics.checkNotNullExpressionValue(futureJ, "executeAsync(...)");
        return futureJ;
    }
}
