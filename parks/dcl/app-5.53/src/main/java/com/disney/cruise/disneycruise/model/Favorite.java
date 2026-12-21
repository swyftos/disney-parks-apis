package com.disney.cruise.disneycruise.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Favorite.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/cruise/disneycruise/model/Favorite;", "", "", "favoriteId", "favoriteName", "typeId", "typeName", "", "myFavorite", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFavoriteId", "getFavoriteName", "getTypeId", "getTypeName", "Z", "getMyFavorite", "()Z", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Favorite {
    private final String favoriteId;
    private final String favoriteName;
    private final boolean myFavorite;
    private final String typeId;
    private final String typeName;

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
}
