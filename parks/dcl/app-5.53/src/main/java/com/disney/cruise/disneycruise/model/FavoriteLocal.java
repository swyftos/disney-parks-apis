package com.disney.cruise.disneycruise.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FavoriteLocal.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u0017R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/cruise/disneycruise/model/FavoriteLocal;", "", "", "favoriteId", "favoriteName", "typeId", "typeName", "", "myFavorite", "synced", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFavoriteId", "setFavoriteId", "(Ljava/lang/String;)V", "getFavoriteName", "setFavoriteName", "getTypeId", "setTypeId", "getTypeName", "setTypeName", "Z", "getMyFavorite", "()Z", "setMyFavorite", "(Z)V", "getSynced", "setSynced", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FavoriteLocal {
    private String favoriteId;
    private String favoriteName;
    private boolean myFavorite;
    private boolean synced;
    private String typeId;
    private String typeName;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavoriteLocal)) {
            return false;
        }
        FavoriteLocal favoriteLocal = (FavoriteLocal) other;
        return Intrinsics.areEqual(this.favoriteId, favoriteLocal.favoriteId) && Intrinsics.areEqual(this.favoriteName, favoriteLocal.favoriteName) && Intrinsics.areEqual(this.typeId, favoriteLocal.typeId) && Intrinsics.areEqual(this.typeName, favoriteLocal.typeName) && this.myFavorite == favoriteLocal.myFavorite && this.synced == favoriteLocal.synced;
    }

    public int hashCode() {
        return (((((((((this.favoriteId.hashCode() * 31) + this.favoriteName.hashCode()) * 31) + this.typeId.hashCode()) * 31) + this.typeName.hashCode()) * 31) + Boolean.hashCode(this.myFavorite)) * 31) + Boolean.hashCode(this.synced);
    }

    public String toString() {
        return "FavoriteLocal(favoriteId=" + this.favoriteId + ", favoriteName=" + this.favoriteName + ", typeId=" + this.typeId + ", typeName=" + this.typeName + ", myFavorite=" + this.myFavorite + ", synced=" + this.synced + ")";
    }

    public FavoriteLocal(String str, String str2, String str3, String str4, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "favoriteId");
        Intrinsics.checkNotNullParameter(str2, "favoriteName");
        Intrinsics.checkNotNullParameter(str3, "typeId");
        Intrinsics.checkNotNullParameter(str4, "typeName");
        this.favoriteId = str;
        this.favoriteName = str2;
        this.typeId = str3;
        this.typeName = str4;
        this.myFavorite = z;
        this.synced = z2;
    }

    public final String getFavoriteId() {
        return this.favoriteId;
    }

    public final String getFavoriteName() {
        return this.favoriteName;
    }

    public final String getTypeId() {
        return this.typeId;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public final boolean getMyFavorite() {
        return this.myFavorite;
    }

    public final boolean getSynced() {
        return this.synced;
    }
}
