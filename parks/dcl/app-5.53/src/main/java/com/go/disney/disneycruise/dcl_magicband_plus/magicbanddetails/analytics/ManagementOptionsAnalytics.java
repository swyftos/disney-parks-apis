package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.dcl_magicband_plus.R$string;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.ResourceProvider;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManagementOptionsAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\nJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\nJ\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nJ\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nJ\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\nJ\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nJ\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\nJ\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\b¢\u0006\u0004\b\"\u0010\nJ\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010\nJ\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\nJ\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\nJ\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010\nJ\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\nJ\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\nJ\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\nJ\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010\nJ\r\u0010+\u001a\u00020\b¢\u0006\u0004\b+\u0010\nJ\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010\nJ\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\nJ\r\u0010.\u001a\u00020\b¢\u0006\u0004\b.\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100¨\u00061"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "dclOnBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/ResourceProvider;", "resourcesProvider", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/ResourceProvider;)V", "", "trackYourMagicBandState", "()V", "trackUpdateMagicBandState", "trackChangeSettingsAction", "trackDownloadAndInstallAction", "trackDownloadUpdate25Action", "trackDownloadUpdate33Action", "trackDownloadUpdate50Action", "trackDownloadUpdate67Action", "trackDownloadUpdate75Action", "trackDownloadAssetUpdate100Action", "trackDownloadUpdate100Action", "trackCloseMagicBandsAction", "trackBatteryLowUpdateMagicBandsAction", "trackUpdateTakingLongerMagicBandsAction", "", AnalyticsConstants.WEB_FLOW_ERROR, "trackUpdateErrorMagicBandsAction", "(Ljava/lang/String;)V", "", "bandLight", "reducedBrightness", "vibration", "trackSettingsModalStateMagicBandAction", "(ZZZ)V", "trackPairMagicBandMagicBandAction", "trackRepairMagicBandMagicBandAction", "trackPairMagicBandState", "trackBluetoothCancelMagicBandsAction", "trackBluetoothPairMagicBandsAction", "trackBluetoothSkipForNowMagicBandsAction", "trackPairingInProgressMagicBandsAction", "trackPairingCompleteMagicBandsAction", "trackPairingCelebrationMagicBandsAction", "trackCloseCelebrationMagicBandsAction", "trackUpdateThisMagicBandAction", "trackFirmwareUpdateMagicBandState", "trackAssetUpdateMagicBandState", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/ResourceProvider;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ManagementOptionsAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;
    private final ResourceProvider resourcesProvider;

    @Inject
    public ManagementOptionsAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "dclOnBoardAnalyticsHelper");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourcesProvider");
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
        this.resourcesProvider = resourceProvider;
    }

    public final void trackYourMagicBandState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS).trackState(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BAND_STATE);
    }

    public final void trackUpdateMagicBandState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.MAGIC_BAND_UPDATE).trackState(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.SOFTWARE_UPDATE_MAGIC_BAND_STATE);
    }

    public final void trackChangeSettingsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.CHANGE_SETTINGS_ACTION);
    }

    public final void trackDownloadAndInstallAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_INITIATED_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_TYPE_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DOWNLOAD_AND_INSTALL_MAGIC_BANDS_ACTION);
    }

    public final void trackDownloadUpdate25Action() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.FIRMWARE_UPDATE_MAGIC_BANDS_LINK_CATEGORY_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DOWNLOAD_UPDATE_25_MAGIC_BANDS_ACTION);
    }

    public final void trackDownloadUpdate33Action() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.ASSET_UPDATE_MAGIC_BANDS_LINK_CATEGORY_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DOWNLOAD_UPDATE_33_MAGIC_BANDS_ACTION);
    }

    public final void trackDownloadUpdate50Action() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.FIRMWARE_UPDATE_MAGIC_BANDS_LINK_CATEGORY_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DOWNLOAD_UPDATE_50_MAGIC_BANDS_ACTION);
    }

    public final void trackDownloadUpdate67Action() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.ASSET_UPDATE_MAGIC_BANDS_LINK_CATEGORY_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DOWNLOAD_UPDATE_67_MAGIC_BANDS_ACTION);
    }

    public final void trackDownloadUpdate75Action() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.FIRMWARE_UPDATE_MAGIC_BANDS_LINK_CATEGORY_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DOWNLOAD_UPDATE_75_MAGIC_BANDS_ACTION);
    }

    public final void trackDownloadAssetUpdate100Action() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_TYPE_CONTEXT).addContextData("Selfservice.completed", "1").addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.ASSET_UPDATE_MAGIC_BANDS_LINK_CATEGORY_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DOWNLOAD_UPDATE_100_MAGIC_BANDS_ACTION);
    }

    public final void trackDownloadUpdate100Action() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_TYPE_CONTEXT).addContextData("Selfservice.completed", "1").addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.FIRMWARE_UPDATE_MAGIC_BANDS_LINK_CATEGORY_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DOWNLOAD_UPDATE_100_MAGIC_BANDS_ACTION);
    }

    public final void trackCloseMagicBandsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.FIRMWARE_UPDATE_MAGIC_BANDS_LINK_CATEGORY_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DOWNLOAD_UPDATE_CLOSE_MAGIC_BANDS_ACTION);
    }

    public final void trackBatteryLowUpdateMagicBandsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.BATTERY_LOW_UPDATE_MAGIC_BANDS_ACTION);
    }

    public final void trackUpdateTakingLongerMagicBandsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_UPDATE_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.UPDATE_TAKING_LONGER_MAGIC_BANDS_ACTION);
    }

    public final void trackUpdateErrorMagicBandsAction(String error) {
        Intrinsics.checkNotNullParameter(error, AnalyticsConstants.WEB_FLOW_ERROR);
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.ALERT_MESSAGE, error).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.UPDATE_ERROR_MAGIC_BANDS_ACTION);
    }

    public final void trackSettingsModalStateMagicBandAction(boolean bandLight, boolean reducedBrightness, boolean vibration) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.SETTINGS_MAGIC_BANDS_CONTEXT);
        ResourceProvider resourceProvider = this.resourcesProvider;
        int i = R$string.magicband_settings_analytics_format;
        String string = bandLight ? resourceProvider.getString(R$string.magicband_settings_analytics_On, new Object[0]) : resourceProvider.getString(R$string.magicband_settings_analytics_Off, new Object[0]);
        String string2 = reducedBrightness ? this.resourcesProvider.getString(R$string.magicband_settings_analytics_On, new Object[0]) : this.resourcesProvider.getString(R$string.magicband_settings_analytics_Off, new Object[0]);
        ResourceProvider resourceProvider2 = this.resourcesProvider;
        analyticsBuilderAddContextData.addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.EDIT_FILTER, resourceProvider.getString(i, string, string2, vibration ? resourceProvider2.getString(R$string.magicband_settings_analytics_On, new Object[0]) : resourceProvider2.getString(R$string.magicband_settings_analytics_Off, new Object[0]))).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.SAVE_SETTINGS_MAGIC_BANDS_ACTION);
    }

    public final void trackPairMagicBandMagicBandAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.GENERAL_SELF_SERVICE_INITIATED).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.BLUETOOTH_MAGIC_BANDS_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIR_MAGIC_BANDS_ACTION);
    }

    public final void trackRepairMagicBandMagicBandAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.GENERAL_SELF_SERVICE_INITIATED).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.BLUETOOTH_MAGIC_BANDS_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.REPAIR_MAGIC_BANDS_ACTION);
    }

    public final void trackPairMagicBandState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.YOUR_MAGIC_BANDS).trackState(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIR_MAGIC_BAND_STATE);
    }

    public final void trackBluetoothCancelMagicBandsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIR_MAGIC_BANDS_UPDATE_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.BLUETOOTH_CANCEL_MAGIC_BANDS_ACTION);
    }

    public final void trackBluetoothPairMagicBandsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIR_MAGIC_BANDS_UPDATE_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.BLUETOOTH_PAIR_MAGIC_BANDS_ACTION);
    }

    public final void trackBluetoothSkipForNowMagicBandsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIR_MAGIC_BANDS_UPDATE_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.BLUETOOTH_SKIP_FOR_NOW_MAGIC_BANDS_ACTION);
    }

    public final void trackPairingInProgressMagicBandsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIR_MAGIC_BANDS_UPDATE_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIRING_IN_PROGRESS_MAGIC_BANDS_ACTION);
    }

    public final void trackPairingCompleteMagicBandsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIR_MAGIC_BANDS_UPDATE_CONTEXT).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.GENERAL_SELF_SERVICE_INITIATED).addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.BLUETOOTH_MAGIC_BANDS_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIRING_COMPLETE_MAGIC_BANDS_ACTION);
    }

    public final void trackPairingCelebrationMagicBandsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIR_MAGIC_BANDS_UPDATE_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIRING_CELEBRATION_MAGIC_BANDS_ACTION);
    }

    public final void trackCloseCelebrationMagicBandsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIR_MAGIC_BANDS_UPDATE_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.CLOSE_CELEBRATION_MAGIC_BANDS_ACTION);
    }

    public final void trackUpdateThisMagicBandAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAIR_MAGIC_BANDS_UPDATE_CONTEXT).trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.UPDATE_THIS_MAGIC_BANDS_ACTION);
    }

    public final void trackFirmwareUpdateMagicBandState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.FIRMWARE_UPDATE).trackState(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.FIRMWARE_SOFTWARE_UPDATE_MAGIC_BAND_STATE);
    }

    public final void trackAssetUpdateMagicBandState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("entity.type", com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.ASSET_UPDATE).trackState(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.ASSET_SOFTWARE_UPDATE_MAGIC_BAND_STATE);
    }
}
