package com.go.disney.disneycruise.onboard.data.favorites.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FavoriteRemote.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/favorites/model/FavoriteRemote;", "", "favorites", "", "Lcom/go/disney/disneycruise/onboard/data/favorites/model/FavoriteInside;", "<init>", "(Ljava/util/List;)V", "getFavorites", "()Ljava/util/List;", "setFavorites", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FavoriteRemote {
    private List<FavoriteInside> favorites;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FavoriteRemote copy$default(FavoriteRemote favoriteRemote, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = favoriteRemote.favorites;
        }
        return favoriteRemote.copy(list);
    }

    public final List<FavoriteInside> component1() {
        return this.favorites;
    }

    public final FavoriteRemote copy(List<FavoriteInside> favorites) {
        Intrinsics.checkNotNullParameter(favorites, "favorites");
        return new FavoriteRemote(favorites);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FavoriteRemote) && Intrinsics.areEqual(this.favorites, ((FavoriteRemote) other).favorites);
    }

    public int hashCode() {
        return this.favorites.hashCode();
    }

    public String toString() {
        return "FavoriteRemote(favorites=" + this.favorites + ")";
    }

    public FavoriteRemote(List<FavoriteInside> list) {
        Intrinsics.checkNotNullParameter(list, "favorites");
        this.favorites = list;
    }

    public final List<FavoriteInside> getFavorites() {
        return this.favorites;
    }

    public final void setFavorites(List<FavoriteInside> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.favorites = list;
    }
}
