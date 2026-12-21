package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayRemoteConfigDto.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/PlayRemoteConfigDto;", "", "apis", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/ApiConfigDto;", "assets", "", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/GameVersionAssetDto;", "data", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/ApiConfigDto;Ljava/util/List;Ljava/util/List;)V", "getApis", "()Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/ApiConfigDto;", "getAssets", "()Ljava/util/List;", "getData", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PlayRemoteConfigDto {

    @SerializedName("apis")
    private final ApiConfigDto apis;

    @SerializedName("assets")
    private final List<GameVersionAssetDto> assets;

    @SerializedName("data")
    private final List<GameVersionAssetDto> data;

    public PlayRemoteConfigDto() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlayRemoteConfigDto copy$default(PlayRemoteConfigDto playRemoteConfigDto, ApiConfigDto apiConfigDto, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            apiConfigDto = playRemoteConfigDto.apis;
        }
        if ((i & 2) != 0) {
            list = playRemoteConfigDto.assets;
        }
        if ((i & 4) != 0) {
            list2 = playRemoteConfigDto.data;
        }
        return playRemoteConfigDto.copy(apiConfigDto, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ApiConfigDto getApis() {
        return this.apis;
    }

    public final List<GameVersionAssetDto> component2() {
        return this.assets;
    }

    public final List<GameVersionAssetDto> component3() {
        return this.data;
    }

    public final PlayRemoteConfigDto copy(ApiConfigDto apis, List<GameVersionAssetDto> assets, List<GameVersionAssetDto> data) {
        Intrinsics.checkNotNullParameter(apis, "apis");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(data, "data");
        return new PlayRemoteConfigDto(apis, assets, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayRemoteConfigDto)) {
            return false;
        }
        PlayRemoteConfigDto playRemoteConfigDto = (PlayRemoteConfigDto) other;
        return Intrinsics.areEqual(this.apis, playRemoteConfigDto.apis) && Intrinsics.areEqual(this.assets, playRemoteConfigDto.assets) && Intrinsics.areEqual(this.data, playRemoteConfigDto.data);
    }

    public int hashCode() {
        return (((this.apis.hashCode() * 31) + this.assets.hashCode()) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "PlayRemoteConfigDto(apis=" + this.apis + ", assets=" + this.assets + ", data=" + this.data + ")";
    }

    public PlayRemoteConfigDto(ApiConfigDto apiConfigDto, List<GameVersionAssetDto> list, List<GameVersionAssetDto> list2) {
        Intrinsics.checkNotNullParameter(apiConfigDto, "apis");
        Intrinsics.checkNotNullParameter(list, "assets");
        Intrinsics.checkNotNullParameter(list2, "data");
        this.apis = apiConfigDto;
        this.assets = list;
        this.data = list2;
    }

    public final ApiConfigDto getApis() {
        return this.apis;
    }

    public /* synthetic */ PlayRemoteConfigDto(ApiConfigDto apiConfigDto, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ApiConfigDto(null, null, null, null, null, 31, null) : apiConfigDto, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<GameVersionAssetDto> getAssets() {
        return this.assets;
    }

    public final List<GameVersionAssetDto> getData() {
        return this.data;
    }
}
