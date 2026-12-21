package com.disney.ix.asset.domain.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GameAssetsVersion.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "", "", "gameId", "", "assetsVersion", "", "Lcom/disney/ix/asset/domain/model/AssetFile;", "assets", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGameId", "I", "getAssetsVersion", "Ljava/util/List;", "getAssets", "()Ljava/util/List;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GameAssetsVersion {
    private final List<AssetFile> assets;
    private final int assetsVersion;
    private final String gameId;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GameAssetsVersion)) {
            return false;
        }
        GameAssetsVersion gameAssetsVersion = (GameAssetsVersion) other;
        return Intrinsics.areEqual(this.gameId, gameAssetsVersion.gameId) && this.assetsVersion == gameAssetsVersion.assetsVersion && Intrinsics.areEqual(this.assets, gameAssetsVersion.assets);
    }

    public int hashCode() {
        return (((this.gameId.hashCode() * 31) + Integer.hashCode(this.assetsVersion)) * 31) + this.assets.hashCode();
    }

    public String toString() {
        return "GameAssetsVersion(gameId=" + this.gameId + ", assetsVersion=" + this.assetsVersion + ", assets=" + this.assets + ")";
    }

    public GameAssetsVersion(String str, int i, List<AssetFile> list) {
        Intrinsics.checkNotNullParameter(str, "gameId");
        Intrinsics.checkNotNullParameter(list, "assets");
        this.gameId = str;
        this.assetsVersion = i;
        this.assets = list;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final int getAssetsVersion() {
        return this.assetsVersion;
    }

    public final List<AssetFile> getAssets() {
        return this.assets;
    }
}
