package com.go.disney.disneycruise.onboard.data.favorites.remote;

import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.go.disney.disneycruise.onboard.data.favorites.model.FavoriteRemote;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.PUT;
import retrofit2.http.Url;

/* JADX INFO: compiled from: FavoritesApiService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\tH'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/favorites/remote/FavoritesApiService;", "", "updateFavorite", "Lretrofit2/Call;", "Ljava/lang/Void;", "url", "", "authorization", "favorites", "Lcom/go/disney/disneycruise/onboard/data/favorites/model/FavoriteRemote;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FavoritesApiService {
    @PUT
    Call<Void> updateFavorite(@Url String url, @Header(AbstractCBLWebSocket.HEADER_AUTH) String authorization, @Body FavoriteRemote favorites);
}
