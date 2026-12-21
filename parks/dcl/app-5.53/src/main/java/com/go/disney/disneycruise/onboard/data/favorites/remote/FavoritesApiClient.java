package com.go.disney.disneycruise.onboard.data.favorites.remote;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.data.favorites.model.Favorite;
import com.go.disney.disneycruise.onboard.data.favorites.model.FavoriteInside;
import com.go.disney.disneycruise.onboard.data.favorites.model.FavoriteRemote;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.RestUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FavoritesApiClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ,\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/favorites/remote/FavoritesApiClient;", "", "retrofitHelper", "Lcom/go/disney/disneycruise/network/RetrofitHelper;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "configBaseProxy", "Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;", "<init>", "(Lcom/go/disney/disneycruise/network/RetrofitHelper;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;)V", AppMeasurementSdk.ConditionalUserProperty.ORIGIN, "", "updateFavorite", "", "favorite", "Lcom/go/disney/disneycruise/onboard/data/favorites/model/Favorite;", Constants.TOKEN_KEY, "guestId", "callback", "Lcom/go/disney/disneycruise/onboard/remote/MegalodonCallback;", "Ljava/lang/Void;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FavoritesApiClient {
    private ConfigBaseProxy configBaseProxy;
    private final String origin;
    private RemoteConfig remoteConfig;
    private RetrofitHelper retrofitHelper;

    public FavoritesApiClient(RetrofitHelper retrofitHelper, RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy) {
        Intrinsics.checkNotNullParameter(retrofitHelper, "retrofitHelper");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(configBaseProxy, "configBaseProxy");
        this.retrofitHelper = retrofitHelper;
        this.remoteConfig = remoteConfig;
        this.configBaseProxy = configBaseProxy;
        this.origin = "app";
    }

    public final void updateFavorite(Favorite favorite, String token, String guestId, MegalodonCallback<Void> callback) {
        Intrinsics.checkNotNullParameter(favorite, "favorite");
        Intrinsics.checkNotNullParameter(token, Constants.TOKEN_KEY);
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = new ArrayList();
        arrayList.add(favorite);
        FavoriteInside favoriteInside = new FavoriteInside(this.origin, arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(favoriteInside);
        FavoriteRemote favoriteRemote = new FavoriteRemote(arrayList2);
        Object objCreateService = this.retrofitHelper.createService(this.configBaseProxy.getFavoriteBaseUrl(), FavoritesApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreateService, "createService(...)");
        String strReplaceGuestIdPlaceholderWithActualId = RestUtils.replaceGuestIdPlaceholderWithActualId(this.remoteConfig.getRemoteFavoritesEndPointPath(), guestId);
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(token);
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        ((FavoritesApiService) objCreateService).updateFavorite(strReplaceGuestIdPlaceholderWithActualId, authorizationHeaderValue, favoriteRemote).enqueue(callback);
    }
}
