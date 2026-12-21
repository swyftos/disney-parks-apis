package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: UnauthorizedInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/network/interceptors/UnauthorizedInterceptor;", "Lokhttp3/Interceptor;", "Lcom/go/disney/disneycruise/network/UnauthorizedHelper;", "unauthorizedHelper", "<init>", "(Lcom/go/disney/disneycruise/network/UnauthorizedHelper;)V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lcom/go/disney/disneycruise/network/UnauthorizedHelper;", "getUnauthorizedHelper", "()Lcom/go/disney/disneycruise/network/UnauthorizedHelper;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class UnauthorizedInterceptor implements Interceptor {
    private final UnauthorizedHelper unauthorizedHelper;
    public static final int $stable = 8;

    @Inject
    public UnauthorizedInterceptor(UnauthorizedHelper unauthorizedHelper) {
        Intrinsics.checkNotNullParameter(unauthorizedHelper, "unauthorizedHelper");
        this.unauthorizedHelper = unauthorizedHelper;
    }

    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        if (request.headers().get("authorization") != null) {
            this.unauthorizedHelper.shouldForceClean(Integer.valueOf(responseProceed.code()));
        }
        return responseProceed;
    }
}
