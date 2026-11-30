package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0004\u001a\u00020\u0005*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u0007*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\b\u001a\u00020\t*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\n\u001a\u00020\u000b*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\f\u001a\u00020\r*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u000e\u001a\u00020\u000f*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0010\u001a\u00020\u0011*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0012\u001a\u00020\u0013*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0014\u001a\u00020\u0015*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0016\u001a\u00020\u0017*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¨\u0006\u0018"}, d2 = {"toActivatingString", "Lcom/disney/wdpro/eservices_ui/commons/dto/ActivatingStrings;", "", "", "toActivationString", "Lcom/disney/wdpro/eservices_ui/commons/dto/ActivationStrings;", "toCommonStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/CommonStrings;", "toLocationStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/LocationStrings;", "toMagicBandReminderString", "Lcom/disney/wdpro/eservices_ui/commons/dto/MagicBandReminderString;", "toMultiRoomStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/MultiRoomStrings;", "toRegisteredStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteredStrings;", "toRegisteringStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteringStrings;", "toUnlockStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/UnlockStrings;", "toBluetoothStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/BluetoothStrings;", "toNearbyDevicesStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/NearbyDevicesStrings;", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DigitalKeyStringsKt {
    @NotNull
    public static final ActivatingStrings toActivatingString(@Nullable Map<String, String> map) {
        return new ActivatingStrings(map != null ? map.get("error") : null, map != null ? map.get("errorDeactivated") : null, map != null ? map.get("errorNoRetry") : null, map != null ? map.get("headline") : null);
    }

    @NotNull
    public static final ActivationStrings toActivationString(@Nullable Map<String, String> map) {
        return new ActivationStrings(map != null ? map.get("acceptanceHeader") : null, map != null ? map.get("acceptanceMessage") : null, map != null ? map.get("acceptanceMessageHyperlink") : null, map != null ? map.get("nonDtrEligible") : null, map != null ? map.get("nonDtrEligibleAccessibilityLabel") : null, map != null ? map.get("optInAgreeButton") : null, map != null ? map.get("optInDisagreeButton") : null);
    }

    @NotNull
    public static final BluetoothStrings toBluetoothStrings(@Nullable Map<String, String> map) {
        return new BluetoothStrings(map != null ? map.get("deviceNotSupportBLEHeadline") : null, map != null ? map.get("bluetoothOffHeadline") : null, map != null ? map.get("bluetoothOffButton") : null, map != null ? map.get(DigitalKeyStrings.BLUETOOTH_ON_HEADLINE_KEY) : null);
    }

    @NotNull
    public static final CommonStrings toCommonStrings(@Nullable Map<String, String> map) {
        return new CommonStrings(map != null ? map.get("callServicesButton") : null, map != null ? map.get("errorMessagesAssaUnlockError") : null, map != null ? map.get("errorMessagesHardStopReference") : null, map != null ? map.get("learnMoreButton") : null, map != null ? map.get("loading") : null, map != null ? map.get("loadingAccessibility") : null, map != null ? map.get("tryAgainErrorButton") : null, map != null ? map.get(ResortConfigurationModel.WAIT_TO_UNLOCK_DOOR_COUNT_DOWN_KEY) : null);
    }

    @NotNull
    public static final LocationStrings toLocationStrings(@Nullable Map<String, String> map) {
        return new LocationStrings(map != null ? map.get("enableLocationButton") : null, map != null ? map.get("enableLocationButtonAccessibility") : null, map != null ? map.get("enableLocationDescription") : null, map != null ? map.get("enableLocationStatus") : null);
    }

    @NotNull
    public static final MagicBandReminderString toMagicBandReminderString(@Nullable Map<String, String> map) {
        return new MagicBandReminderString(map != null ? map.get("title") : null, map != null ? map.get("description") : null, map != null ? map.get("primaryButton") : null, map != null ? map.get("secondaryButton") : null, map != null ? map.get("icon") : null);
    }

    @NotNull
    public static final MultiRoomStrings toMultiRoomStrings(@Nullable Map<String, String> map) {
        return new MultiRoomStrings(map != null ? map.get("disclaimerText") : null, map != null ? map.get("roomCheckBackLabel") : null, map != null ? map.get("roomNotReady") : null, map != null ? map.get("roomNotReadyAccessibility") : null, map != null ? map.get("roomNumberEmpty") : null, map != null ? map.get("roomNumberLabel") : null, map != null ? map.get("showRoomNumberButton") : null, map != null ? map.get("title") : null);
    }

    @NotNull
    public static final NearbyDevicesStrings toNearbyDevicesStrings(@Nullable Map<String, String> map) {
        return new NearbyDevicesStrings(map != null ? map.get("enableNearbyDevicesButton") : null, map != null ? map.get("enableNearbyDevicesButtonAccessibility") : null, map != null ? map.get("enableNearbyDevicesDescription") : null, map != null ? map.get("enableNearbyDevicesStatus") : null);
    }

    @NotNull
    public static final RegisteredStrings toRegisteredStrings(@Nullable Map<String, String> map) {
        return new RegisteredStrings(map != null ? map.get("headline") : null, map != null ? map.get("startCheckInButton") : null);
    }

    @NotNull
    public static final RegisteringStrings toRegisteringStrings(@Nullable Map<String, String> map) {
        return new RegisteringStrings(map != null ? map.get("error") : null, map != null ? map.get("errorNoRetry") : null, map != null ? map.get("headline") : null, map != null ? map.get(ResortConfigurationModel.GUEST_NOT_IN_TRAVEL_PARTY) : null);
    }

    @NotNull
    public static final UnlockStrings toUnlockStrings(@Nullable Map<String, String> map) {
        return new UnlockStrings(map != null ? map.get("error") : null, map != null ? map.get("errorDeadBolt") : null, map != null ? map.get("errorNoRetry") : null, map != null ? map.get("errorWrongAccess") : null, map != null ? map.get("roomReadyHeadline") : null, map != null ? map.get("success") : null, map != null ? map.get("successHeading") : null);
    }
}
