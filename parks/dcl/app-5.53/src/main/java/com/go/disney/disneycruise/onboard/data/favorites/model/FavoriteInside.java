package com.go.disney.disneycruise.onboard.data.favorites.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FavoriteInside.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/favorites/model/FavoriteInside;", "", AppMeasurementSdk.ConditionalUserProperty.ORIGIN, "", "favoritesList", "", "Lcom/go/disney/disneycruise/onboard/data/favorites/model/Favorite;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getOrigin", "()Ljava/lang/String;", "setOrigin", "(Ljava/lang/String;)V", "getFavoritesList", "()Ljava/util/List;", "setFavoritesList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FavoriteInside {
    private List<Favorite> favoritesList;
    private String origin;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FavoriteInside copy$default(FavoriteInside favoriteInside, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = favoriteInside.origin;
        }
        if ((i & 2) != 0) {
            list = favoriteInside.favoritesList;
        }
        return favoriteInside.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    public final List<Favorite> component2() {
        return this.favoritesList;
    }

    public final FavoriteInside copy(String origin, List<Favorite> favoritesList) {
        Intrinsics.checkNotNullParameter(origin, AppMeasurementSdk.ConditionalUserProperty.ORIGIN);
        Intrinsics.checkNotNullParameter(favoritesList, "favoritesList");
        return new FavoriteInside(origin, favoritesList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavoriteInside)) {
            return false;
        }
        FavoriteInside favoriteInside = (FavoriteInside) other;
        return Intrinsics.areEqual(this.origin, favoriteInside.origin) && Intrinsics.areEqual(this.favoritesList, favoriteInside.favoritesList);
    }

    public int hashCode() {
        return (this.origin.hashCode() * 31) + this.favoritesList.hashCode();
    }

    public String toString() {
        return "FavoriteInside(origin=" + this.origin + ", favoritesList=" + this.favoritesList + ")";
    }

    public FavoriteInside(String str, List<Favorite> list) {
        Intrinsics.checkNotNullParameter(str, AppMeasurementSdk.ConditionalUserProperty.ORIGIN);
        Intrinsics.checkNotNullParameter(list, "favoritesList");
        this.origin = str;
        this.favoritesList = list;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final void setOrigin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.origin = str;
    }

    public final List<Favorite> getFavoritesList() {
        return this.favoritesList;
    }

    public final void setFavoritesList(List<Favorite> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.favoritesList = list;
    }
}
