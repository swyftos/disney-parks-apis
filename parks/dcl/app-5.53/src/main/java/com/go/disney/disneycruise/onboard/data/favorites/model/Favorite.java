package com.go.disney.disneycruise.onboard.data.favorites.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Favorite.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/favorites/model/Favorite;", "", "favoriteId", "", "favoriteName", "typeId", "typeName", "myFavorite", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getFavoriteId", "()Ljava/lang/String;", "setFavoriteId", "(Ljava/lang/String;)V", "getFavoriteName", "setFavoriteName", "getTypeId", "setTypeId", "getTypeName", "setTypeName", "getMyFavorite", "()Z", "setMyFavorite", "(Z)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Favorite {
    private String favoriteId;
    private String favoriteName;
    private boolean myFavorite;
    private String typeId;
    private String typeName;

    public static /* synthetic */ Favorite copy$default(Favorite favorite, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = favorite.favoriteId;
        }
        if ((i & 2) != 0) {
            str2 = favorite.favoriteName;
        }
        if ((i & 4) != 0) {
            str3 = favorite.typeId;
        }
        if ((i & 8) != 0) {
            str4 = favorite.typeName;
        }
        if ((i & 16) != 0) {
            z = favorite.myFavorite;
        }
        boolean z2 = z;
        String str5 = str3;
        return favorite.copy(str, str2, str5, str4, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFavoriteId() {
        return this.favoriteId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFavoriteName() {
        return this.favoriteName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTypeId() {
        return this.typeId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTypeName() {
        return this.typeName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getMyFavorite() {
        return this.myFavorite;
    }

    public final Favorite copy(String favoriteId, String favoriteName, String typeId, String typeName, boolean myFavorite) {
        Intrinsics.checkNotNullParameter(favoriteId, "favoriteId");
        Intrinsics.checkNotNullParameter(favoriteName, "favoriteName");
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        Intrinsics.checkNotNullParameter(typeName, "typeName");
        return new Favorite(favoriteId, favoriteName, typeId, typeName, myFavorite);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Favorite)) {
            return false;
        }
        Favorite favorite = (Favorite) other;
        return Intrinsics.areEqual(this.favoriteId, favorite.favoriteId) && Intrinsics.areEqual(this.favoriteName, favorite.favoriteName) && Intrinsics.areEqual(this.typeId, favorite.typeId) && Intrinsics.areEqual(this.typeName, favorite.typeName) && this.myFavorite == favorite.myFavorite;
    }

    public int hashCode() {
        return (((((((this.favoriteId.hashCode() * 31) + this.favoriteName.hashCode()) * 31) + this.typeId.hashCode()) * 31) + this.typeName.hashCode()) * 31) + Boolean.hashCode(this.myFavorite);
    }

    public String toString() {
        return "Favorite(favoriteId=" + this.favoriteId + ", favoriteName=" + this.favoriteName + ", typeId=" + this.typeId + ", typeName=" + this.typeName + ", myFavorite=" + this.myFavorite + ")";
    }

    public Favorite(String str, String str2, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "favoriteId");
        Intrinsics.checkNotNullParameter(str2, "favoriteName");
        Intrinsics.checkNotNullParameter(str3, "typeId");
        Intrinsics.checkNotNullParameter(str4, "typeName");
        this.favoriteId = str;
        this.favoriteName = str2;
        this.typeId = str3;
        this.typeName = str4;
        this.myFavorite = z;
    }

    public final String getFavoriteId() {
        return this.favoriteId;
    }

    public final void setFavoriteId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.favoriteId = str;
    }

    public final String getFavoriteName() {
        return this.favoriteName;
    }

    public final void setFavoriteName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.favoriteName = str;
    }

    public final String getTypeId() {
        return this.typeId;
    }

    public final void setTypeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.typeId = str;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public final void setTypeName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.typeName = str;
    }

    public final boolean getMyFavorite() {
        return this.myFavorite;
    }

    public final void setMyFavorite(boolean z) {
        this.myFavorite = z;
    }
}
