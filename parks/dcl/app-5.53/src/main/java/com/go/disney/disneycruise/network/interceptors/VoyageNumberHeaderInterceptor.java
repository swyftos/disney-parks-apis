package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: VoyageNumberHeaderInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/network/interceptors/VoyageNumberHeaderInterceptor;", "Lokhttp3/Interceptor;", "voyageShipData", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "<init>", "(Lcom/go/disney/disneycruise/cache/VoyageShipData;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "sendValidVoyageNumber", "", "voyageNumber", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class VoyageNumberHeaderInterceptor implements Interceptor {
    private final VoyageShipData voyageShipData;

    @Inject
    public VoyageNumberHeaderInterceptor(VoyageShipData voyageShipData) {
        Intrinsics.checkNotNullParameter(voyageShipData, "voyageShipData");
        this.voyageShipData = voyageShipData;
    }

    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.addHeader("X-Disney-Internal-VoyageNumber", sendValidVoyageNumber(this.voyageShipData.getVoyageNumber()));
        return chain.proceed(OkHttp3Instrumentation.build(builderNewBuilder));
    }

    private final String sendValidVoyageNumber(String voyageNumber) {
        return (voyageNumber == null || voyageNumber.length() == 0) ? "N/A" : voyageNumber;
    }
}
