package com.go.disney.disneycruise.data.shipnetworkservice;

import android.content.Context;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.model.NetworkVoyageStatus;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.util.NetworkUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: compiled from: ShipNetworkServiceApiClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/data/shipnetworkservice/ShipNetworkServiceApiClient;", "", "retrofitHelper", "Lcom/go/disney/disneycruise/network/RetrofitHelper;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "context", "Landroid/content/Context;", "<init>", "(Lcom/go/disney/disneycruise/network/RetrofitHelper;Lcom/go/disney/disneycruise/cache/GuestData;Landroid/content/Context;)V", "fetchVoyageStateInfo", "Lretrofit2/Response;", "Lcom/go/disney/disneycruise/model/NetworkVoyageStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ShipNetworkServiceApiClient {
    private final Context context;
    private final GuestData guestData;
    private final RetrofitHelper retrofitHelper;
    public static final int $stable = 8;

    @Inject
    public ShipNetworkServiceApiClient(RetrofitHelper retrofitHelper, GuestData guestData, Context context) {
        Intrinsics.checkNotNullParameter(retrofitHelper, "retrofitHelper");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(context, "context");
        this.retrofitHelper = retrofitHelper;
        this.guestData = guestData;
        this.context = context;
    }

    public final Object fetchVoyageStateInfo(Continuation<? super Response<NetworkVoyageStatus>> continuation) {
        VoyageApiService voyageApiService = (VoyageApiService) this.retrofitHelper.createService(this.context.getString(R$string.settings_assembly_base_url), VoyageApiService.class, false);
        String authorizationHeaderValue = NetworkUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return voyageApiService.getVoyageStatus("/dclm-navigator-assembly-svc/voyage-status", authorizationHeaderValue, continuation);
    }
}
