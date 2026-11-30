package com.disney.wdpro.opp.dine.common.kaleidoscope;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.google.gson.JsonObject;
import java.util.concurrent.Future;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/kaleidoscope/KaleidoscopeProvider;", "", "", "url", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/google/gson/JsonObject;", "fetchLottie", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KaleidoscopeProvider {
    @Async
    @NotNull
    Future<f0<JsonObject>> fetchLottie(@NotNull String url);
}
