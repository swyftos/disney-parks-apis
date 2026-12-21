package com.go.disney.disneycruise.onboard.data.favorites;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.onboard.data.favorites.model.Favorite;
import com.go.disney.disneycruise.onboard.data.favorites.remote.FavoritesApiClient;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FavoritesRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/favorites/FavoritesRepository;", "", "favoritesApiClient", "Lcom/go/disney/disneycruise/onboard/data/favorites/remote/FavoritesApiClient;", "favoritesPreferences", "Lcom/go/disney/disneycruise/onboard/data/favorites/FavoritesPreferences;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/favorites/remote/FavoritesApiClient;Lcom/go/disney/disneycruise/onboard/data/favorites/FavoritesPreferences;)V", "updateFavorite", "", "favorite", "Lcom/go/disney/disneycruise/onboard/data/favorites/model/Favorite;", Constants.TOKEN_KEY, "", "guestId", "callback", "Lcom/go/disney/disneycruise/onboard/remote/MegalodonCallback;", "Ljava/lang/Void;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FavoritesRepository {
    private FavoritesApiClient favoritesApiClient;
    private FavoritesPreferences favoritesPreferences;

    public FavoritesRepository(FavoritesApiClient favoritesApiClient, FavoritesPreferences favoritesPreferences) {
        Intrinsics.checkNotNullParameter(favoritesApiClient, "favoritesApiClient");
        Intrinsics.checkNotNullParameter(favoritesPreferences, "favoritesPreferences");
        this.favoritesApiClient = favoritesApiClient;
        this.favoritesPreferences = favoritesPreferences;
    }

    public final void updateFavorite(Favorite favorite, String token, String guestId, MegalodonCallback<Void> callback) {
        Intrinsics.checkNotNullParameter(favorite, "favorite");
        Intrinsics.checkNotNullParameter(token, Constants.TOKEN_KEY);
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.favoritesPreferences.setLocalFavoritesChanged(true);
        this.favoritesApiClient.updateFavorite(favorite, token, guestId, callback);
    }
}
