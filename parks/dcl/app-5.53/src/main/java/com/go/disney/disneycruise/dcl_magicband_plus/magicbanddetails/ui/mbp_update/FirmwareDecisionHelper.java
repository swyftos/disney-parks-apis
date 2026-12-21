package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.AssetState;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.Assets;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.DownloadLink;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.ImipBandPlusDefaults;
import com.go.disney.disneycruise.onboard.data.magicband.updateinformation.LatestFirmwarePackage;
import com.go.disney.disneycruise.onboard.model.MagicBandUpdateMediaInformationResponse;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DecideFirmwareUpdateType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\b\u0010\u000b\u001a\u00020\tH\u0002J\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\b\u0010\u000e\u001a\u00020\tH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0002J\u0006\u0010\u0010\u001a\u00020\tJ\u0006\u0010\u0011\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/FirmwareDecisionHelper;", "", "versions", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceVersions;", "firmwareUpdateData", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceVersions;Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;)V", "isUpToDate", "", "needsFirmwareUpdate", "hasFirmwareUpdate", "needsAssetUpdate", "needsAutoUpdate", "hasBrokenAssetVersion", "hasAssetUpdate", "needsFirmwareAndAssetUpdate", "needsFirmwareAndAutoAssetUpdate", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FirmwareDecisionHelper {
    private final MagicBandUpdateMediaInformationResponse firmwareUpdateData;
    private final HawkeyePeripheralDeviceStatus.DeviceVersions versions;

    public FirmwareDecisionHelper(HawkeyePeripheralDeviceStatus.DeviceVersions deviceVersions, MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse) {
        Intrinsics.checkNotNullParameter(deviceVersions, "versions");
        this.versions = deviceVersions;
        this.firmwareUpdateData = magicBandUpdateMediaInformationResponse;
    }

    public final boolean isUpToDate() {
        AssetState assetState;
        Assets assets;
        ImipBandPlusDefaults imipBandPlusDefaults;
        LatestFirmwarePackage latestFirmwarePackage;
        String firmwareVersion = this.versions.getFirmwareVersion();
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse = this.firmwareUpdateData;
        String assetChecksum = null;
        if (!Intrinsics.areEqual(firmwareVersion, (magicBandUpdateMediaInformationResponse == null || (latestFirmwarePackage = magicBandUpdateMediaInformationResponse.getLatestFirmwarePackage()) == null) ? null : latestFirmwarePackage.getVersion())) {
            return false;
        }
        String assetVersion = this.versions.getAssetVersion();
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse2 = this.firmwareUpdateData;
        if (magicBandUpdateMediaInformationResponse2 != null && (assetState = magicBandUpdateMediaInformationResponse2.getAssetState()) != null && (assets = assetState.getAssets()) != null && (imipBandPlusDefaults = assets.getImipBandPlusDefaults()) != null) {
            assetChecksum = imipBandPlusDefaults.getAssetChecksum();
        }
        return Intrinsics.areEqual(assetVersion, assetChecksum);
    }

    public final boolean needsFirmwareUpdate() {
        LatestFirmwarePackage latestFirmwarePackage;
        if (!hasFirmwareUpdate()) {
            return false;
        }
        String firmwareVersion = this.versions.getFirmwareVersion();
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse = this.firmwareUpdateData;
        return !Intrinsics.areEqual(firmwareVersion, (magicBandUpdateMediaInformationResponse == null || (latestFirmwarePackage = magicBandUpdateMediaInformationResponse.getLatestFirmwarePackage()) == null) ? null : latestFirmwarePackage.getVersion());
    }

    private final boolean hasFirmwareUpdate() {
        LatestFirmwarePackage latestFirmwarePackage;
        String version;
        DownloadLink downloadLink;
        String link;
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse = this.firmwareUpdateData;
        return (magicBandUpdateMediaInformationResponse == null || (latestFirmwarePackage = magicBandUpdateMediaInformationResponse.getLatestFirmwarePackage()) == null || (version = latestFirmwarePackage.getVersion()) == null || version.length() <= 0 || (downloadLink = this.firmwareUpdateData.getLatestFirmwarePackage().getDownloadLink()) == null || (link = downloadLink.getLink()) == null || link.length() <= 0) ? false : true;
    }

    public final boolean needsAssetUpdate() {
        AssetState assetState;
        Assets assets;
        ImipBandPlusDefaults imipBandPlusDefaults;
        if (!hasAssetUpdate() || hasBrokenAssetVersion()) {
            return false;
        }
        String assetVersion = this.versions.getAssetVersion();
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse = this.firmwareUpdateData;
        return !Intrinsics.areEqual(assetVersion, (magicBandUpdateMediaInformationResponse == null || (assetState = magicBandUpdateMediaInformationResponse.getAssetState()) == null || (assets = assetState.getAssets()) == null || (imipBandPlusDefaults = assets.getImipBandPlusDefaults()) == null) ? null : imipBandPlusDefaults.getAssetChecksum());
    }

    public final boolean needsAutoUpdate() {
        return hasAssetUpdate() && hasBrokenAssetVersion();
    }

    private final boolean hasBrokenAssetVersion() {
        return Intrinsics.areEqual(this.versions.getAssetVersion(), AnalyticsConstants.PAST_RESERVATION_ARRIVAL_WINDOW) || Intrinsics.areEqual(this.versions.getAssetVersion(), "0") || Intrinsics.areEqual(this.versions.getAssetVersion(), "0.0") || this.versions.getAssetVersion().length() == 0;
    }

    private final boolean hasAssetUpdate() {
        AssetState assetState;
        Assets assets;
        ImipBandPlusDefaults imipBandPlusDefaults;
        String assetChecksum;
        Assets assets2;
        ImipBandPlusDefaults imipBandPlusDefaults2;
        ArrayList<com.go.disney.disneycruise.onboard.data.magicband.updateinformation.assets.Assets> assets3;
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse = this.firmwareUpdateData;
        return (magicBandUpdateMediaInformationResponse == null || (assetState = magicBandUpdateMediaInformationResponse.getAssetState()) == null || (assets = assetState.getAssets()) == null || (imipBandPlusDefaults = assets.getImipBandPlusDefaults()) == null || (assetChecksum = imipBandPlusDefaults.getAssetChecksum()) == null || assetChecksum.length() <= 0 || (assets2 = this.firmwareUpdateData.getAssetState().getAssets()) == null || (imipBandPlusDefaults2 = assets2.getImipBandPlusDefaults()) == null || (assets3 = imipBandPlusDefaults2.getAssets()) == null || !(assets3.isEmpty() ^ true)) ? false : true;
    }

    public final boolean needsFirmwareAndAssetUpdate() {
        return needsFirmwareUpdate() && needsAssetUpdate();
    }

    public final boolean needsFirmwareAndAutoAssetUpdate() {
        return needsFirmwareUpdate() && needsAutoUpdate();
    }
}
