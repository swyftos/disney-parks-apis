package com.go.disney.disneycruise.network.interceptors;

import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.ServiceResponseData;
import com.go.disney.disneycruise.util.DateUtils;
import java.io.IOException;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: FailureInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/network/interceptors/FailureInterceptor;", "Lokhttp3/Interceptor;", "networkPreferences", "Lcom/go/disney/disneycruise/network/NetworkPreferences;", "<init>", "(Lcom/go/disney/disneycruise/network/NetworkPreferences;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FailureInterceptor implements Interceptor {
    private final NetworkPreferences networkPreferences;

    public FailureInterceptor(NetworkPreferences networkPreferences) {
        Intrinsics.checkNotNullParameter(networkPreferences, "networkPreferences");
        this.networkPreferences = networkPreferences;
    }

    public Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        try {
            Response responseProceed = chain.proceed(request);
            if (!responseProceed.isSuccessful()) {
                try {
                    this.networkPreferences.putHistoricalFailedCallItem(new ServiceResponseData("HTTP " + responseProceed.code(), request.url().toString(), DateUtils.formatLocalDateTime(new Date()), null, Integer.valueOf(responseProceed.code()), 8, null));
                    return responseProceed;
                } catch (Exception e) {
                    DLog.w("Failed to log network error", new Object[]{e});
                }
            }
            return responseProceed;
        } catch (IOException e2) {
            try {
                this.networkPreferences.putHistoricalFailedCallItem(new ServiceResponseData(e2.getMessage(), request.url().toString(), DateUtils.formatLocalDateTime(new Date()), null, null, 8, null));
                throw e2;
            } catch (Exception e3) {
                DLog.w("Failed to log network error", new Object[]{e3});
                throw e2;
            }
        }
    }
}
