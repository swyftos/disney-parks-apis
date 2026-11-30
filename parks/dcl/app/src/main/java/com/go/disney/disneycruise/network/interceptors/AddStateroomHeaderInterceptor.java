package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.cache.GuestData;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: AddStateroomHeaderInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/network/interceptors/AddStateroomHeaderInterceptor;", "Lokhttp3/Interceptor;", "guest", "Lcom/go/disney/disneycruise/cache/GuestData;", "<init>", "(Lcom/go/disney/disneycruise/cache/GuestData;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "sendValidStateroom", "", "stateroom", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
public final class AddStateroomHeaderInterceptor implements Interceptor {
    private final GuestData guest;

    @Inject
    public AddStateroomHeaderInterceptor(GuestData guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        this.guest = guest;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.header("X-Reservation-Staterooms", sendValidStateroom(this.guest.getStateroom()));
        return chain.proceed(OkHttp3Instrumentation.build(builderNewBuilder));
    }

    private final String sendValidStateroom(long stateroom) {
        return stateroom > 0 ? String.valueOf(stateroom) : "N/A";
    }
}
