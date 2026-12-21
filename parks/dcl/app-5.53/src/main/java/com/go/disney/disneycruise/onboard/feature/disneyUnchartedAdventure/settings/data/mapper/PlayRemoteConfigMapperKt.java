package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.mapper;

import com.disney.ix.asset.domain.model.AssetFile;
import com.disney.ix.asset.domain.model.GameAssetsVersion;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.model.ApiConfigDto;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.model.AssetFileDto;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.model.GameVersionAssetDto;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.model.PlayRemoteConfigDto;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.domain.exception.ConvertException;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.domain.model.ApiConfig;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.domain.model.PlayRemoteConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlayRemoteConfigMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0000\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u0000\u001a\u00020\u0007*\u00020\b¨\u0006\t"}, d2 = {"toDomain", "Lcom/disney/ix/asset/domain/model/GameAssetsVersion;", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/GameVersionAssetDto;", "Lcom/disney/ix/asset/domain/model/AssetFile;", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/AssetFileDto;", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/domain/model/ApiConfig;", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/ApiConfigDto;", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/domain/model/PlayRemoteConfig;", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/PlayRemoteConfigDto;", "dcl-onboard-commons_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPlayRemoteConfigMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayRemoteConfigMapper.kt\ncom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/mapper/PlayRemoteConfigMapperKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n1557#2:53\n1628#2,3:54\n1557#2:57\n1628#2,3:58\n1557#2:61\n1628#2,3:62\n*S KotlinDebug\n*F\n+ 1 PlayRemoteConfigMapper.kt\ncom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/mapper/PlayRemoteConfigMapperKt\n*L\n22#1:53\n22#1:54,3\n49#1:57\n49#1:58,3\n50#1:61\n50#1:62,3\n*E\n"})
public final class PlayRemoteConfigMapperKt {
    public static final GameAssetsVersion toDomain(GameVersionAssetDto gameVersionAssetDto) throws ConvertException {
        Intrinsics.checkNotNullParameter(gameVersionAssetDto, "<this>");
        String gameId = gameVersionAssetDto.getGameId();
        if (gameId == null) {
            throw new ConvertException("Unable to map gameId");
        }
        Integer assetsVersion = gameVersionAssetDto.getAssetsVersion();
        if (assetsVersion == null) {
            throw new ConvertException("Unable to map assetsVersion");
        }
        int iIntValue = assetsVersion.intValue();
        List<AssetFileDto> files = gameVersionAssetDto.getFiles();
        if (files == null) {
            throw new ConvertException("Unable to map assets");
        }
        List<AssetFileDto> list = files;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toDomain((AssetFileDto) it.next()));
        }
        return new GameAssetsVersion(gameId, iIntValue, arrayList);
    }

    public static final AssetFile toDomain(AssetFileDto assetFileDto) throws ConvertException {
        Intrinsics.checkNotNullParameter(assetFileDto, "<this>");
        String fileName = assetFileDto.getFileName();
        if (fileName == null) {
            throw new ConvertException("Unable to map fileName");
        }
        String fileSha256 = assetFileDto.getFileSha256();
        if (fileSha256 == null) {
            throw new ConvertException("Unable to map fileSha256");
        }
        String url = assetFileDto.getUrl();
        if (url != null) {
            return new AssetFile(fileName, fileSha256, url);
        }
        throw new ConvertException("Unable to map url");
    }

    public static final ApiConfig toDomain(ApiConfigDto apiConfigDto) throws ConvertException {
        Intrinsics.checkNotNullParameter(apiConfigDto, "<this>");
        String getAvatarData = apiConfigDto.getGetAvatarData();
        if (getAvatarData == null) {
            throw new ConvertException("Unable to map getAvatarData");
        }
        String getAvatarDataElement = apiConfigDto.getGetAvatarDataElement();
        if (getAvatarDataElement == null) {
            throw new ConvertException("Unable to map getAvatarDataElement");
        }
        String updateAvatarDataElement = apiConfigDto.getUpdateAvatarDataElement();
        if (updateAvatarDataElement == null) {
            throw new ConvertException("Unable to map updateAvatarDataElement");
        }
        String updateAvatarItemSeen = apiConfigDto.getUpdateAvatarItemSeen();
        if (updateAvatarItemSeen == null) {
            throw new ConvertException("Unable to map updateAvatarItemSeen");
        }
        String events = apiConfigDto.getEvents();
        if (events != null) {
            return new ApiConfig(getAvatarData, getAvatarDataElement, updateAvatarDataElement, updateAvatarItemSeen, events);
        }
        throw new ConvertException("Unable to map events");
    }

    public static final PlayRemoteConfig toDomain(PlayRemoteConfigDto playRemoteConfigDto) throws ConvertException {
        Intrinsics.checkNotNullParameter(playRemoteConfigDto, "<this>");
        ApiConfig domain = toDomain(playRemoteConfigDto.getApis());
        List<GameVersionAssetDto> assets = playRemoteConfigDto.getAssets();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(assets, 10));
        Iterator<T> it = assets.iterator();
        while (it.hasNext()) {
            arrayList.add(toDomain((GameVersionAssetDto) it.next()));
        }
        List<GameVersionAssetDto> data = playRemoteConfigDto.getData();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(data, 10));
        Iterator<T> it2 = data.iterator();
        while (it2.hasNext()) {
            arrayList2.add(toDomain((GameVersionAssetDto) it2.next()));
        }
        return new PlayRemoteConfig(domain, arrayList, arrayList2);
    }
}
