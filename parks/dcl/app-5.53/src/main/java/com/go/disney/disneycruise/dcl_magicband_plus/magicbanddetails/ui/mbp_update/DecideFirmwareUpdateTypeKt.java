package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.AssetState;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.Assets;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.DownloadLink;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.ImipBandPlusDefaults;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.LatestFirmwarePackage;
import com.go.disney.disneycruise.onboard.model.MagicBandUpdateMediaInformationResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DecideFirmwareUpdateType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0006"}, d2 = {"decideFirmwareUpdateType", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "versions", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceVersions;", "firmwareUpdateData", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "dcl-magicband-plus_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDecideFirmwareUpdateType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DecideFirmwareUpdateType.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/DecideFirmwareUpdateTypeKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n1557#2:128\n1628#2,3:129\n1557#2:132\n1628#2,3:133\n1557#2:136\n1628#2,3:137\n1557#2:140\n1628#2,3:141\n*S KotlinDebug\n*F\n+ 1 DecideFirmwareUpdateType.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/DecideFirmwareUpdateTypeKt\n*L\n30#1:128\n30#1:129,3\n48#1:132\n48#1:133,3\n69#1:136\n69#1:137,3\n82#1:140\n82#1:141,3\n*E\n"})
public final class DecideFirmwareUpdateTypeKt {
    public static final HawkeyeUpdateType decideFirmwareUpdateType(HawkeyePeripheralDeviceStatus.DeviceVersions deviceVersions, MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse) {
        List listEmptyList;
        AssetState assetState;
        Assets assets;
        ImipBandPlusDefaults imipBandPlusDefaults;
        ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> assets2;
        AssetState assetState2;
        Assets assets3;
        ImipBandPlusDefaults imipBandPlusDefaults2;
        String assetChecksum;
        List listEmptyList2;
        AssetState assetState3;
        Assets assets4;
        ImipBandPlusDefaults imipBandPlusDefaults3;
        ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> assets5;
        AssetState assetState4;
        Assets assets6;
        ImipBandPlusDefaults imipBandPlusDefaults4;
        String assetChecksum2;
        String version;
        LatestFirmwarePackage latestFirmwarePackage;
        DownloadLink downloadLink;
        String link;
        LatestFirmwarePackage latestFirmwarePackage2;
        String version2;
        String link2;
        List listEmptyList3;
        AssetState assetState5;
        Assets assets7;
        ImipBandPlusDefaults imipBandPlusDefaults5;
        ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> assets8;
        AssetState assetState6;
        Assets assets9;
        ImipBandPlusDefaults imipBandPlusDefaults6;
        String assetChecksum3;
        LatestFirmwarePackage latestFirmwarePackage3;
        DownloadLink downloadLink2;
        LatestFirmwarePackage latestFirmwarePackage4;
        String version3;
        String link3;
        List listEmptyList4;
        AssetState assetState7;
        Assets assets10;
        ImipBandPlusDefaults imipBandPlusDefaults7;
        ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> assets11;
        AssetState assetState8;
        Assets assets12;
        ImipBandPlusDefaults imipBandPlusDefaults8;
        String assetChecksum4;
        LatestFirmwarePackage latestFirmwarePackage5;
        DownloadLink downloadLink3;
        LatestFirmwarePackage latestFirmwarePackage6;
        Intrinsics.checkNotNullParameter(deviceVersions, "versions");
        FirmwareDecisionHelper firmwareDecisionHelper = new FirmwareDecisionHelper(deviceVersions, magicBandUpdateMediaInformationResponse);
        if (firmwareDecisionHelper.isUpToDate()) {
            return HawkeyeUpdateType.NoUpdate.INSTANCE;
        }
        String str = "";
        if (firmwareDecisionHelper.needsFirmwareAndAssetUpdate()) {
            if (magicBandUpdateMediaInformationResponse == null || (latestFirmwarePackage6 = magicBandUpdateMediaInformationResponse.getLatestFirmwarePackage()) == null || (version3 = latestFirmwarePackage6.getVersion()) == null) {
                version3 = "";
            }
            if (magicBandUpdateMediaInformationResponse == null || (latestFirmwarePackage5 = magicBandUpdateMediaInformationResponse.getLatestFirmwarePackage()) == null || (downloadLink3 = latestFirmwarePackage5.getDownloadLink()) == null || (link3 = downloadLink3.getLink()) == null) {
                link3 = "";
            }
            HawkeyeFirmwareUpdateConfig hawkeyeFirmwareUpdateConfig = new HawkeyeFirmwareUpdateConfig(version3, link3);
            if (magicBandUpdateMediaInformationResponse != null && (assetState8 = magicBandUpdateMediaInformationResponse.getAssetState()) != null && (assets12 = assetState8.getAssets()) != null && (imipBandPlusDefaults8 = assets12.getImipBandPlusDefaults()) != null && (assetChecksum4 = imipBandPlusDefaults8.getAssetChecksum()) != null) {
                str = assetChecksum4;
            }
            if (magicBandUpdateMediaInformationResponse == null || (assetState7 = magicBandUpdateMediaInformationResponse.getAssetState()) == null || (assets10 = assetState7.getAssets()) == null || (imipBandPlusDefaults7 = assets10.getImipBandPlusDefaults()) == null || (assets11 = imipBandPlusDefaults7.getAssets()) == null) {
                listEmptyList4 = CollectionsKt.emptyList();
            } else {
                listEmptyList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(assets11, 10));
                for (com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets assets13 : assets11) {
                    listEmptyList4.add(new HawkeyeMbpAsset(assets13.getInteractionMetadata().getMagicBandV3SlotId(), assets13.getMbv3Asset().getRawLightSequenceString()));
                }
            }
            return new HawkeyeUpdateType.AssetAndFirmwareUpdate(hawkeyeFirmwareUpdateConfig, new HawkeyeMbpAssetUpdateConfig(str, listEmptyList4));
        }
        if (firmwareDecisionHelper.needsFirmwareAndAutoAssetUpdate()) {
            if (magicBandUpdateMediaInformationResponse == null || (latestFirmwarePackage4 = magicBandUpdateMediaInformationResponse.getLatestFirmwarePackage()) == null || (version2 = latestFirmwarePackage4.getVersion()) == null) {
                version2 = "";
            }
            if (magicBandUpdateMediaInformationResponse == null || (latestFirmwarePackage3 = magicBandUpdateMediaInformationResponse.getLatestFirmwarePackage()) == null || (downloadLink2 = latestFirmwarePackage3.getDownloadLink()) == null || (link2 = downloadLink2.getLink()) == null) {
                link2 = "";
            }
            HawkeyeFirmwareUpdateConfig hawkeyeFirmwareUpdateConfig2 = new HawkeyeFirmwareUpdateConfig(version2, link2);
            if (magicBandUpdateMediaInformationResponse != null && (assetState6 = magicBandUpdateMediaInformationResponse.getAssetState()) != null && (assets9 = assetState6.getAssets()) != null && (imipBandPlusDefaults6 = assets9.getImipBandPlusDefaults()) != null && (assetChecksum3 = imipBandPlusDefaults6.getAssetChecksum()) != null) {
                str = assetChecksum3;
            }
            if (magicBandUpdateMediaInformationResponse == null || (assetState5 = magicBandUpdateMediaInformationResponse.getAssetState()) == null || (assets7 = assetState5.getAssets()) == null || (imipBandPlusDefaults5 = assets7.getImipBandPlusDefaults()) == null || (assets8 = imipBandPlusDefaults5.getAssets()) == null) {
                listEmptyList3 = CollectionsKt.emptyList();
            } else {
                listEmptyList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(assets8, 10));
                for (com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets assets14 : assets8) {
                    listEmptyList3.add(new HawkeyeMbpAsset(assets14.getInteractionMetadata().getMagicBandV3SlotId(), assets14.getMbv3Asset().getRawLightSequenceString()));
                }
            }
            return new HawkeyeUpdateType.FirmwareAndAutoAssetUpdate(hawkeyeFirmwareUpdateConfig2, new HawkeyeMbpAssetUpdateConfig(str, listEmptyList3));
        }
        if (firmwareDecisionHelper.needsFirmwareUpdate()) {
            if (magicBandUpdateMediaInformationResponse == null || (latestFirmwarePackage2 = magicBandUpdateMediaInformationResponse.getLatestFirmwarePackage()) == null || (version = latestFirmwarePackage2.getVersion()) == null) {
                version = "";
            }
            if (magicBandUpdateMediaInformationResponse != null && (latestFirmwarePackage = magicBandUpdateMediaInformationResponse.getLatestFirmwarePackage()) != null && (downloadLink = latestFirmwarePackage.getDownloadLink()) != null && (link = downloadLink.getLink()) != null) {
                str = link;
            }
            return new HawkeyeUpdateType.FirmwareUpdate(new HawkeyeFirmwareUpdateConfig(version, str));
        }
        if (firmwareDecisionHelper.needsAssetUpdate()) {
            if (magicBandUpdateMediaInformationResponse != null && (assetState4 = magicBandUpdateMediaInformationResponse.getAssetState()) != null && (assets6 = assetState4.getAssets()) != null && (imipBandPlusDefaults4 = assets6.getImipBandPlusDefaults()) != null && (assetChecksum2 = imipBandPlusDefaults4.getAssetChecksum()) != null) {
                str = assetChecksum2;
            }
            if (magicBandUpdateMediaInformationResponse == null || (assetState3 = magicBandUpdateMediaInformationResponse.getAssetState()) == null || (assets4 = assetState3.getAssets()) == null || (imipBandPlusDefaults3 = assets4.getImipBandPlusDefaults()) == null || (assets5 = imipBandPlusDefaults3.getAssets()) == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            } else {
                listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(assets5, 10));
                for (com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets assets15 : assets5) {
                    listEmptyList2.add(new HawkeyeMbpAsset(assets15.getInteractionMetadata().getMagicBandV3SlotId(), assets15.getMbv3Asset().getRawLightSequenceString()));
                }
            }
            return new HawkeyeUpdateType.AssetUpdate(new HawkeyeMbpAssetUpdateConfig(str, listEmptyList2));
        }
        if (!firmwareDecisionHelper.needsAutoUpdate()) {
            return HawkeyeUpdateType.NoUpdate.INSTANCE;
        }
        if (magicBandUpdateMediaInformationResponse != null && (assetState2 = magicBandUpdateMediaInformationResponse.getAssetState()) != null && (assets3 = assetState2.getAssets()) != null && (imipBandPlusDefaults2 = assets3.getImipBandPlusDefaults()) != null && (assetChecksum = imipBandPlusDefaults2.getAssetChecksum()) != null) {
            str = assetChecksum;
        }
        if (magicBandUpdateMediaInformationResponse == null || (assetState = magicBandUpdateMediaInformationResponse.getAssetState()) == null || (assets = assetState.getAssets()) == null || (imipBandPlusDefaults = assets.getImipBandPlusDefaults()) == null || (assets2 = imipBandPlusDefaults.getAssets()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(assets2, 10));
            for (com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets assets16 : assets2) {
                listEmptyList.add(new HawkeyeMbpAsset(assets16.getInteractionMetadata().getMagicBandV3SlotId(), assets16.getMbv3Asset().getRawLightSequenceString()));
            }
        }
        return new HawkeyeUpdateType.AutoAssetUpdate(new HawkeyeMbpAssetUpdateConfig(str, listEmptyList));
    }
}
