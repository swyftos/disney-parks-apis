package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase;

import android.annotation.SuppressLint;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMagicBandPlusDetailsUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.AssetState;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.Assets;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.DownloadLink;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.ImipBandPlusDefaults;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.LatestFirmwarePackage;
import com.go.disney.disneycruise.onboard.model.MagicBandUpdateMediaInformationResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HawkeyeGetMagicBandPlusDetailsUseCaseImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jn\u0010\u0004\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0005j\b\u0012\u0004\u0012\u00020\b`\t0\u00060\u0005j$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0005j\b\u0012\u0004\u0012\u00020\b`\t0\u0006`\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0097B¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J \u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMagicBandPlusDetailsUseCaseImpl;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/media/mbp/usecase/HawkeyeGetMagicBandPlusDetailsUseCase;", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "magicBandPlusDevices", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice;", "firmwareUpdateData", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "(Ljava/util/List;Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUpdateType", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "getLightingSequence", "", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeGetMagicBandPlusDetailsUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetMagicBandPlusDetailsUseCaseImpl.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMagicBandPlusDetailsUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n1567#2:57\n1598#2,4:58\n1567#2:62\n1598#2,4:63\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetMagicBandPlusDetailsUseCaseImpl.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMagicBandPlusDetailsUseCaseImpl\n*L\n19#1:57\n19#1:58,4\n51#1:62\n51#1:63,4\n*E\n"})
public final class HawkeyeGetMagicBandPlusDetailsUseCaseImpl implements HawkeyeGetMagicBandPlusDetailsUseCase {
    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMagicBandPlusDetailsUseCase
    @SuppressLint({"ResourceType"})
    public Object invoke(List<HawkeyeMbpBaseInfoWithPhysicalDevice> list, MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse, Continuation<? super Result<? extends Map<String, ? extends Result<HawkeyeMagicBandPlusDetails>>>> continuation) {
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) obj;
            String vid = hawkeyeMbpBaseInfoWithPhysicalDevice.getBaseInfo().getVid();
            arrayList.add(TuplesKt.to(vid, new Result.Success(new HawkeyeMagicBandPlusDetails(hawkeyeMbpBaseInfoWithPhysicalDevice.getBaseInfo().getAsset(), hawkeyeMbpBaseInfoWithPhysicalDevice.getBaseInfo().getName(), vid, vid, getUpdateType(magicBandUpdateMediaInformationResponse), hawkeyeMbpBaseInfoWithPhysicalDevice.getBaseInfo().getActivationStatus(), hawkeyeMbpBaseInfoWithPhysicalDevice.getBaseInfo().getXbandId()))));
            i = i2;
        }
        return new Result.Success(MapsKt.toMap(arrayList));
    }

    private final HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo getUpdateType(MagicBandUpdateMediaInformationResponse firmwareUpdateData) {
        AssetState assetState;
        Assets assets;
        ImipBandPlusDefaults imipBandPlusDefaults;
        LatestFirmwarePackage latestFirmwarePackage;
        DownloadLink downloadLink;
        LatestFirmwarePackage latestFirmwarePackage2;
        String assetChecksum = null;
        HawkeyeMagicBandPlusDetails.HawkeyeMbpFirmwareData hawkeyeMbpFirmwareData = new HawkeyeMagicBandPlusDetails.HawkeyeMbpFirmwareData((firmwareUpdateData == null || (latestFirmwarePackage2 = firmwareUpdateData.getLatestFirmwarePackage()) == null) ? null : latestFirmwarePackage2.getVersion(), (firmwareUpdateData == null || (latestFirmwarePackage = firmwareUpdateData.getLatestFirmwarePackage()) == null || (downloadLink = latestFirmwarePackage.getDownloadLink()) == null) ? null : downloadLink.getLink());
        if (firmwareUpdateData != null && (assetState = firmwareUpdateData.getAssetState()) != null && (assets = assetState.getAssets()) != null && (imipBandPlusDefaults = assets.getImipBandPlusDefaults()) != null) {
            assetChecksum = imipBandPlusDefaults.getAssetChecksum();
        }
        return new HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo(hawkeyeMbpFirmwareData, new HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData(String.valueOf(assetChecksum), getLightingSequence(firmwareUpdateData)));
    }

    private final Map<Integer, String> getLightingSequence(MagicBandUpdateMediaInformationResponse firmwareUpdateData) {
        AssetState assetState;
        Assets assets;
        ImipBandPlusDefaults imipBandPlusDefaults;
        ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> assets2;
        if (firmwareUpdateData != null && (assetState = firmwareUpdateData.getAssetState()) != null && (assets = assetState.getAssets()) != null && (imipBandPlusDefaults = assets.getImipBandPlusDefaults()) != null && (assets2 = imipBandPlusDefaults.getAssets()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(assets2, 10));
            int i = 0;
            for (Object obj : assets2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets assets3 = (com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets) obj;
                arrayList.add(TuplesKt.to(Integer.valueOf(Integer.parseInt(assets3.getInteractionMetadata().getMagicBandV3SlotId())), assets3.getMbv3Asset().getRawLightSequenceString()));
                i = i2;
            }
            Map<Integer, String> map = MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        return MapsKt.emptyMap();
    }
}
