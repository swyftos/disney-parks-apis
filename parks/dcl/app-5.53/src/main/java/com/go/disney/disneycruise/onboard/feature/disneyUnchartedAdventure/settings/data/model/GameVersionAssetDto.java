package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GameVersionAssetDto.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/GameVersionAssetDto;", "", "gameId", "", "assetsVersion", "", "compatibleWIth", "", "files", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/AssetFileDto;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "getGameId", "()Ljava/lang/String;", "getAssetsVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCompatibleWIth", "()Ljava/util/List;", "getFiles", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/GameVersionAssetDto;", "equals", "", "other", "hashCode", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GameVersionAssetDto {
    private final Integer assetsVersion;
    private final List<String> compatibleWIth;
    private final List<AssetFileDto> files;
    private final String gameId;

    public GameVersionAssetDto() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GameVersionAssetDto copy$default(GameVersionAssetDto gameVersionAssetDto, String str, Integer num, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gameVersionAssetDto.gameId;
        }
        if ((i & 2) != 0) {
            num = gameVersionAssetDto.assetsVersion;
        }
        if ((i & 4) != 0) {
            list = gameVersionAssetDto.compatibleWIth;
        }
        if ((i & 8) != 0) {
            list2 = gameVersionAssetDto.files;
        }
        return gameVersionAssetDto.copy(str, num, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGameId() {
        return this.gameId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getAssetsVersion() {
        return this.assetsVersion;
    }

    public final List<String> component3() {
        return this.compatibleWIth;
    }

    public final List<AssetFileDto> component4() {
        return this.files;
    }

    public final GameVersionAssetDto copy(String gameId, Integer assetsVersion, List<String> compatibleWIth, List<AssetFileDto> files) {
        return new GameVersionAssetDto(gameId, assetsVersion, compatibleWIth, files);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GameVersionAssetDto)) {
            return false;
        }
        GameVersionAssetDto gameVersionAssetDto = (GameVersionAssetDto) other;
        return Intrinsics.areEqual(this.gameId, gameVersionAssetDto.gameId) && Intrinsics.areEqual(this.assetsVersion, gameVersionAssetDto.assetsVersion) && Intrinsics.areEqual(this.compatibleWIth, gameVersionAssetDto.compatibleWIth) && Intrinsics.areEqual(this.files, gameVersionAssetDto.files);
    }

    public int hashCode() {
        String str = this.gameId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.assetsVersion;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.compatibleWIth;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<AssetFileDto> list2 = this.files;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "GameVersionAssetDto(gameId=" + this.gameId + ", assetsVersion=" + this.assetsVersion + ", compatibleWIth=" + this.compatibleWIth + ", files=" + this.files + ")";
    }

    public GameVersionAssetDto(String str, Integer num, List<String> list, List<AssetFileDto> list2) {
        this.gameId = str;
        this.assetsVersion = num;
        this.compatibleWIth = list;
        this.files = list2;
    }

    public /* synthetic */ GameVersionAssetDto(String str, Integer num, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2);
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final Integer getAssetsVersion() {
        return this.assetsVersion;
    }

    public final List<String> getCompatibleWIth() {
        return this.compatibleWIth;
    }

    public final List<AssetFileDto> getFiles() {
        return this.files;
    }
}
