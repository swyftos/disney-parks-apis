package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: ShipValidationInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/network/interceptors/ShipValidationInterceptor;", "Lokhttp3/Interceptor;", "connectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "<init>", "(Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/go/disney/disneycruise/cache/GuestData;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class ShipValidationInterceptor implements Interceptor {
    private final NetworkConnectionHelper connectionHelper;
    private final GuestData guestData;

    @Inject
    public ShipValidationInterceptor(NetworkConnectionHelper networkConnectionHelper, GuestData guestData) {
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "connectionHelper");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        this.connectionHelper = networkConnectionHelper;
        this.guestData = guestData;
    }

    public Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (this.connectionHelper.getIsConnectedToWrongShip() && this.guestData.isLoggedIn()) {
            ResponseBody responseBodyCreate = ResponseBody.Companion.create("{\"error\":\"wrong_ship_network\"}", MediaType.Companion.get("application/json"));
            Response.Builder builderMessage = new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(499).message("Aborted network request: connected to an incorrect DCL ship network");
            return (builderMessage == null ? builderMessage.body(responseBodyCreate) : OkHttp3Instrumentation.body(builderMessage, responseBodyCreate)).build();
        }
        return chain.proceed(request);
    }
}
