package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule;

import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBleTokenStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.MBPlusNewRelicModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.exceptions.HawkeyeReportingFailureException;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HawkeyeReporterProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010$\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\u0018\u0000 82\u00020\u0001:\u000278B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ*\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\u000eJ&\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ \u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ \u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ(\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tJ0\u0010 \u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u0018J\u000e\u0010%\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0018\u0010&\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\tJ\u000e\u0010(\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010)\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0018\u0010*\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\tJ\u000e\u0010+\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ(\u0010,\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0018J4\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t03H\u0002J,\u00104\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u00106\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;", "", "reporter", "Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;)V", "reportPairingBegin", "", "vid", "", "guestId", "reportPairingFail", AnalyticsConstants.REASON_EVENT_ATTRIBUTE, "skippedPairingError", "", "reportPairingSuccess", "batteryPercentage", "", "versions", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceVersions;", "reportRePairingBegin", "reportOTAStart", "mbpVid", "deviceStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "updateInformation", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider$HawkeyeOTAUpdateReportingInformation;", "reportOTASuccess", "reportOTAFail", "failureReason", "reportSettingsUpdate", "settingType", "reportSettingSave", "currentStatusLed", "currentStatusBrightness", "currentStatusHaptic", "magicBandPlusDeviceStatus", "reportFetchProductsBegin", "reportFetchProductsFail", "exception", "reportFetchProductsSuccess", "reportFirmwareUpdateBegin", "reportFirmwareUpdateFail", "reportFirmwareUpdateSuccess", "reportBandUpdate", "updateAvailable", "reportCustomEvent", "moduleName", "type", "message", "attributes", "", "getBaseAttributesMap", "", "getEmptyDeviceStatus", "HawkeyeOTAUpdateReportingInformation", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeReporterProvider {
    private final NewRelicAnalyticsHelper reporter;

    @Inject
    public HawkeyeReporterProvider(NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(newRelicAnalyticsHelper, "reporter");
        this.reporter = newRelicAnalyticsHelper;
    }

    public final void reportPairingBegin(String vid, String guestId) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        reportCustomEvent(MBPlusNewRelicModule.PAIRING.getValue(), "Bluetooth Pairing", "Initializing Pairing", MapsKt.mapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("GuestId", guestId)}));
    }

    public static /* synthetic */ void reportPairingFail$default(HawkeyeReporterProvider hawkeyeReporterProvider, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        hawkeyeReporterProvider.reportPairingFail(str, str2, str3, z);
    }

    public final void reportPairingFail(String vid, String guestId, String reason, boolean skippedPairingError) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        if (skippedPairingError) {
            strReplace$default = "User has skipped the Pairing";
        } else {
            if (reason == null) {
                reason = "";
            }
            strReplace$default = StringsKt.replace$default("Pairing failed due to error: {errorDescription}", "{errorDescription}", reason, false, 4, (Object) null);
        }
        reportCustomEvent(MBPlusNewRelicModule.PAIRING.getValue(), "Bluetooth Pairing", strReplace$default, MapsKt.mapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("GuestId", guestId)}));
    }

    public final void reportPairingSuccess(String vid, String guestId, int batteryPercentage, HawkeyePeripheralDeviceStatus.DeviceVersions versions) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(versions, "versions");
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("GuestId", guestId)});
        String strValueOf = String.valueOf(batteryPercentage);
        String assetVersion = versions.getAssetVersion();
        String agtSdkVersion = versions.getAgtSdkVersion();
        String firmwareVersion = versions.getFirmwareVersion();
        mapMutableMapOf.put("BandBattery", strValueOf);
        mapMutableMapOf.put("BandAmazonVersion", agtSdkVersion);
        mapMutableMapOf.put("BandAssetVersion", assetVersion);
        mapMutableMapOf.put("BandDisneyVersion", firmwareVersion);
        reportCustomEvent(MBPlusNewRelicModule.PAIRING.getValue(), "Bluetooth Pairing", "Pairing completed", mapMutableMapOf);
    }

    public final void reportRePairingBegin(String vid, String guestId) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        reportCustomEvent(MBPlusNewRelicModule.REPAIRING.getValue(), "Bluetooth Re-Pairing", "Initializing Re-Pairing", MapsKt.mapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("GuestId", guestId)}));
    }

    public final void reportOTAStart(String mbpVid, HawkeyePeripheralDeviceStatus deviceStatus, HawkeyeOTAUpdateReportingInformation updateInformation) {
        Intrinsics.checkNotNullParameter(mbpVid, "mbpVid");
        Intrinsics.checkNotNullParameter(updateInformation, "updateInformation");
        String value = MBPlusNewRelicModule.OTA.getValue();
        if (deviceStatus == null) {
            deviceStatus = getEmptyDeviceStatus();
        }
        reportCustomEvent(value, "OTA Update", "Starting OTA Update", getBaseAttributesMap(mbpVid, deviceStatus, updateInformation));
    }

    public final void reportOTASuccess(String mbpVid, HawkeyePeripheralDeviceStatus deviceStatus, HawkeyeOTAUpdateReportingInformation updateInformation) {
        Intrinsics.checkNotNullParameter(mbpVid, "mbpVid");
        Intrinsics.checkNotNullParameter(updateInformation, "updateInformation");
        String value = MBPlusNewRelicModule.OTA.getValue();
        if (deviceStatus == null) {
            deviceStatus = getEmptyDeviceStatus();
        }
        reportCustomEvent(value, "OTA Update", "OTA Update succeeded", getBaseAttributesMap(mbpVid, deviceStatus, updateInformation));
    }

    public final void reportOTAFail(String failureReason, String mbpVid, HawkeyePeripheralDeviceStatus deviceStatus, HawkeyeOTAUpdateReportingInformation updateInformation) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(mbpVid, "mbpVid");
        Intrinsics.checkNotNullParameter(updateInformation, "updateInformation");
        if (deviceStatus == null) {
            deviceStatus = getEmptyDeviceStatus();
        }
        reportCustomEvent(MBPlusNewRelicModule.OTA.getValue(), "OTA Update", StringsKt.replace$default("OTA Update Failed due to error: {errorDescription}", "{errorDescription}", failureReason, false, 4, (Object) null), getBaseAttributesMap(mbpVid, deviceStatus, updateInformation));
    }

    public final void reportSettingsUpdate(String vid, String settingType) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(settingType, "settingType");
        reportCustomEvent(MBPlusNewRelicModule.SETTINGS.getValue(), "Settings Update", "Updating settings", MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("SettingsType", settingType)}));
    }

    public final void reportSettingSave(String vid, boolean currentStatusLed, boolean currentStatusBrightness, boolean currentStatusHaptic, HawkeyePeripheralDeviceStatus magicBandPlusDeviceStatus) {
        HawkeyePeripheralDeviceStatus.DeviceVersions versions;
        HawkeyePeripheralDeviceStatus.DeviceVersions versions2;
        HawkeyePeripheralDeviceStatus.DeviceVersions versions3;
        HawkeyePeripheralBatteryStatus batteryStatus;
        Intrinsics.checkNotNullParameter(vid, "vid");
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("BandLedsDisabled", String.valueOf(currentStatusLed)), TuplesKt.to("BandBrightnessReduced", String.valueOf(currentStatusBrightness)), TuplesKt.to("BandHaptics", String.valueOf(currentStatusHaptic))});
        String firmwareVersion = null;
        String strValueOf = String.valueOf((magicBandPlusDeviceStatus == null || (batteryStatus = magicBandPlusDeviceStatus.getBatteryStatus()) == null) ? null : Integer.valueOf(batteryStatus.getChargePercentage()));
        String assetVersion = (magicBandPlusDeviceStatus == null || (versions3 = magicBandPlusDeviceStatus.getVersions()) == null) ? null : versions3.getAssetVersion();
        String agtSdkVersion = (magicBandPlusDeviceStatus == null || (versions2 = magicBandPlusDeviceStatus.getVersions()) == null) ? null : versions2.getAgtSdkVersion();
        if (magicBandPlusDeviceStatus != null && (versions = magicBandPlusDeviceStatus.getVersions()) != null) {
            firmwareVersion = versions.getFirmwareVersion();
        }
        mapMutableMapOf.put("BandBattery", strValueOf);
        mapMutableMapOf.put("BandAmazonVersion", String.valueOf(agtSdkVersion));
        mapMutableMapOf.put("BandAssetVersion", String.valueOf(assetVersion));
        mapMutableMapOf.put("BandDisneyVersion", String.valueOf(firmwareVersion));
        reportCustomEvent(MBPlusNewRelicModule.BAND_CONNECTED.getValue(), "Band Connected", "Band is now connected", mapMutableMapOf);
    }

    public final void reportFetchProductsBegin(String guestId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        reportCustomEvent(MBPlusNewRelicModule.HAWKEYE_MANAGE.getValue(), "Fetch Magic Band Details", "Fetching Magic Band Details Information", MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("ProductCategory", "BAND_PLUS")}));
    }

    public final void reportFetchProductsFail(String guestId, String exception) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        reportCustomEvent(MBPlusNewRelicModule.HAWKEYE_MANAGE.getValue(), "Fetch Magic Band Details", StringsKt.replace$default("Product service call failed with error: {errorDescription}", "{errorDescription}", String.valueOf(exception), false, 4, (Object) null), MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("ProductCategory", "BAND_PLUS")}));
    }

    public final void reportFetchProductsSuccess(String guestId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        reportCustomEvent(MBPlusNewRelicModule.HAWKEYE_MANAGE.getValue(), "Fetch Magic Band Details", "Fetching Magic Band details succeeded", MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("ProductCategory", "BAND_PLUS")}));
    }

    public final void reportFirmwareUpdateBegin(String guestId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        reportCustomEvent(MBPlusNewRelicModule.HAWKEYE_MANAGE.getValue(), "Fetch Magic Band Firmware Info", "Fetching Magic Band Firmware Information", MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("ProductCategory", "BAND_PLUS")}));
    }

    public final void reportFirmwareUpdateFail(String guestId, String exception) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        reportCustomEvent(MBPlusNewRelicModule.HAWKEYE_MANAGE.getValue(), "Fetch Magic Band Firmware Info", StringsKt.replace$default("Magic Band Firmware service call failed with error: {errorDescription}", "{errorDescription}", String.valueOf(exception), false, 4, (Object) null), MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("ProductCategory", "BAND_PLUS")}));
    }

    public final void reportFirmwareUpdateSuccess(String guestId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        reportCustomEvent(MBPlusNewRelicModule.HAWKEYE_MANAGE.getValue(), "Fetch Magic Band Firmware Info", "Fetching Magic Band Firmware Information succeeded", MapsKt.mapOf(new Pair[]{TuplesKt.to("GuestId", guestId), TuplesKt.to("ProductCategory", "BAND_PLUS")}));
    }

    public final void reportBandUpdate(String guestId, String vid, String updateAvailable, HawkeyePeripheralDeviceStatus magicBandPlusDeviceStatus) {
        HawkeyePeripheralDeviceStatus.DeviceVersions versions;
        HawkeyePeripheralDeviceStatus.DeviceVersions versions2;
        HawkeyePeripheralDeviceStatus.DeviceVersions versions3;
        HawkeyePeripheralBatteryStatus batteryStatus;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(updateAvailable, "updateAvailable");
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("VID", vid), TuplesKt.to("GuestId", guestId), TuplesKt.to("BandUpdateAvailable", updateAvailable)});
        String firmwareVersion = null;
        Integer numValueOf = (magicBandPlusDeviceStatus == null || (batteryStatus = magicBandPlusDeviceStatus.getBatteryStatus()) == null) ? null : Integer.valueOf(batteryStatus.getChargePercentage());
        String assetVersion = (magicBandPlusDeviceStatus == null || (versions3 = magicBandPlusDeviceStatus.getVersions()) == null) ? null : versions3.getAssetVersion();
        String agtSdkVersion = (magicBandPlusDeviceStatus == null || (versions2 = magicBandPlusDeviceStatus.getVersions()) == null) ? null : versions2.getAgtSdkVersion();
        if (magicBandPlusDeviceStatus != null && (versions = magicBandPlusDeviceStatus.getVersions()) != null) {
            firmwareVersion = versions.getFirmwareVersion();
        }
        mapMutableMapOf.put("BandBattery", String.valueOf(numValueOf));
        mapMutableMapOf.put("BandAmazonVersion", String.valueOf(agtSdkVersion));
        mapMutableMapOf.put("BandAssetVersion", String.valueOf(assetVersion));
        mapMutableMapOf.put("BandDisneyVersion", String.valueOf(firmwareVersion));
        reportCustomEvent(MBPlusNewRelicModule.HAWKEYE_MANAGE.getValue(), "Band Update", "Band has update available", mapMutableMapOf);
    }

    private final void reportCustomEvent(String moduleName, String type, String message, Map<String, String> attributes) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("Type", type);
            linkedHashMap.put("Message", message);
            obj = Result.constructor-impl(Boolean.valueOf(this.reporter.recordCustomEvent("DCL_Mobile_Hawkeye", moduleName, MapsKt.plus(linkedHashMap, attributes))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            this.reporter.recordHandledException(new HawkeyeReportingFailureException(th2));
        }
    }

    private final Map<String, String> getBaseAttributesMap(String vid, HawkeyePeripheralDeviceStatus deviceStatus, HawkeyeOTAUpdateReportingInformation updateInformation) {
        Pair pair = TuplesKt.to("VID", vid);
        Pair pair2 = TuplesKt.to("BandBattery", String.valueOf(deviceStatus.getBatteryStatus().getChargePercentage()));
        Pair pair3 = TuplesKt.to("BandAssetVersion", deviceStatus.getVersions().getAssetVersion());
        Pair pair4 = TuplesKt.to("BandUpdateFirmwareVersion", deviceStatus.getVersions().getFirmwareVersion());
        Pair pair5 = TuplesKt.to("BandAmazonVersion", deviceStatus.getVersions().getAgtSdkVersion());
        Pair pair6 = TuplesKt.to("BandUpdateAvailable", updateInformation.getUpdateType().name());
        String desiredAssetVersion = updateInformation.getDesiredAssetVersion();
        if (desiredAssetVersion == null) {
            desiredAssetVersion = "";
        }
        Pair pair7 = TuplesKt.to("BandUpdateAssetVersion", desiredAssetVersion);
        String desiredFirmwareVersion = updateInformation.getDesiredFirmwareVersion();
        return MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to("BandUpdateFirmwareVersion", desiredFirmwareVersion != null ? desiredFirmwareVersion : "")});
    }

    private final HawkeyePeripheralDeviceStatus getEmptyDeviceStatus() {
        return new HawkeyePeripheralDeviceStatus("Empty", new HawkeyePeripheralBatteryStatus(-1, false), new HawkeyePeripheralDeviceStatus.DeviceVersions("Unknown", "Unknown", "Unknown"), new HawkeyePeripheralBleTokenStatus(false, 0L), new HawkeyePeripheralDeviceStatus.DeviceTogglesStatus(false, false, false, false, false, false));
    }

    /* JADX INFO: compiled from: HawkeyeReporterProvider.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider$HawkeyeOTAUpdateReportingInformation;", "", "", "desiredAssetVersion", "desiredFirmwareVersion", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider$HawkeyeOTAUpdateReportingInformation$UpdateType;", "updateType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider$HawkeyeOTAUpdateReportingInformation$UpdateType;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDesiredAssetVersion", "getDesiredFirmwareVersion", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider$HawkeyeOTAUpdateReportingInformation$UpdateType;", "getUpdateType", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider$HawkeyeOTAUpdateReportingInformation$UpdateType;", "UpdateType", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeOTAUpdateReportingInformation {
        private final String desiredAssetVersion;
        private final String desiredFirmwareVersion;
        private final UpdateType updateType;

        /* JADX INFO: compiled from: HawkeyeReporterProvider.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider$HawkeyeOTAUpdateReportingInformation$UpdateType;", "", "<init>", "(Ljava/lang/String;I)V", "FIRMWARE", "ASSET", "FIRMWARE_ASSET", "NONE", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public enum UpdateType {
            FIRMWARE,
            ASSET,
            FIRMWARE_ASSET,
            NONE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeOTAUpdateReportingInformation)) {
                return false;
            }
            HawkeyeOTAUpdateReportingInformation hawkeyeOTAUpdateReportingInformation = (HawkeyeOTAUpdateReportingInformation) other;
            return Intrinsics.areEqual(this.desiredAssetVersion, hawkeyeOTAUpdateReportingInformation.desiredAssetVersion) && Intrinsics.areEqual(this.desiredFirmwareVersion, hawkeyeOTAUpdateReportingInformation.desiredFirmwareVersion) && this.updateType == hawkeyeOTAUpdateReportingInformation.updateType;
        }

        public int hashCode() {
            String str = this.desiredAssetVersion;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.desiredFirmwareVersion;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.updateType.hashCode();
        }

        public String toString() {
            return "HawkeyeOTAUpdateReportingInformation(desiredAssetVersion=" + this.desiredAssetVersion + ", desiredFirmwareVersion=" + this.desiredFirmwareVersion + ", updateType=" + this.updateType + ")";
        }

        public HawkeyeOTAUpdateReportingInformation(String str, String str2, UpdateType updateType) {
            Intrinsics.checkNotNullParameter(updateType, "updateType");
            this.desiredAssetVersion = str;
            this.desiredFirmwareVersion = str2;
            this.updateType = updateType;
        }

        public final String getDesiredAssetVersion() {
            return this.desiredAssetVersion;
        }

        public final String getDesiredFirmwareVersion() {
            return this.desiredFirmwareVersion;
        }

        public final UpdateType getUpdateType() {
            return this.updateType;
        }
    }
}
