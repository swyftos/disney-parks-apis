package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.domain.model;

import com.disney.ix.asset.domain.model.GameAssetsVersion;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayRemoteConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/domain/model/PlayRemoteConfig;", "", "apis", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/domain/model/ApiConfig;", "assets", "", "Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "data", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/domain/model/ApiConfig;Ljava/util/List;Ljava/util/List;)V", "getApis", "()Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/domain/model/ApiConfig;", "getAssets", "()Ljava/util/List;", "getData", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PlayRemoteConfig {
    private final ApiConfig apis;
    private final List<GameAssetsVersion> assets;
    private final List<GameAssetsVersion> data;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlayRemoteConfig copy$default(PlayRemoteConfig playRemoteConfig, ApiConfig apiConfig, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            apiConfig = playRemoteConfig.apis;
        }
        if ((i & 2) != 0) {
            list = playRemoteConfig.assets;
        }
        if ((i & 4) != 0) {
            list2 = playRemoteConfig.data;
        }
        return playRemoteConfig.copy(apiConfig, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ApiConfig getApis() {
        return this.apis;
    }

    public final List<GameAssetsVersion> component2() {
        return this.assets;
    }

    public final List<GameAssetsVersion> component3() {
        return this.data;
    }

    public final PlayRemoteConfig copy(ApiConfig apis, List<GameAssetsVersion> assets, List<GameAssetsVersion> data) {
        Intrinsics.checkNotNullParameter(apis, "apis");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(data, "data");
        return new PlayRemoteConfig(apis, assets, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayRemoteConfig)) {
            return false;
        }
        PlayRemoteConfig playRemoteConfig = (PlayRemoteConfig) other;
        return Intrinsics.areEqual(this.apis, playRemoteConfig.apis) && Intrinsics.areEqual(this.assets, playRemoteConfig.assets) && Intrinsics.areEqual(this.data, playRemoteConfig.data);
    }

    public int hashCode() {
        return (((this.apis.hashCode() * 31) + this.assets.hashCode()) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "PlayRemoteConfig(apis=" + this.apis + ", assets=" + this.assets + ", data=" + this.data + ")";
    }

    public PlayRemoteConfig(ApiConfig apiConfig, List<GameAssetsVersion> list, List<GameAssetsVersion> list2) {
        Intrinsics.checkNotNullParameter(apiConfig, "apis");
        Intrinsics.checkNotNullParameter(list, "assets");
        Intrinsics.checkNotNullParameter(list2, "data");
        this.apis = apiConfig;
        this.assets = list;
        this.data = list2;
    }

    public final ApiConfig getApis() {
        return this.apis;
    }

    public final List<GameAssetsVersion> getAssets() {
        return this.assets;
    }

    public final List<GameAssetsVersion> getData() {
        return this.data;
    }
}
