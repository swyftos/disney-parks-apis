package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0004\u001a\u00020\u0005*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u0007*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\b\u001a\u00020\t*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\n\u001a\u00020\u000b*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\f\u001a\u00020\r*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u000e\u001a\u00020\u000f*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0010\u001a\u00020\u0011*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0012\u001a\u00020\u0013*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0014\u001a\u00020\u0015*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0016\u001a\u00020\u0017*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¨\u0006\u0018"}, d2 = {"toActivatingString", "Lcom/disney/wdpro/eservices_ui/commons/dto/ActivatingStrings;", "", "", "toActivationString", "Lcom/disney/wdpro/eservices_ui/commons/dto/ActivationStrings;", "toCommonStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/CommonStrings;", "toLocationStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/LocationStrings;", "toMagicBandReminderString", "Lcom/disney/wdpro/eservices_ui/commons/dto/MagicBandReminderString;", "toMultiRoomStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/MultiRoomStrings;", "toRegisteredStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteredStrings;", "toRegisteringStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteringStrings;", "toUnlockStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/UnlockStrings;", "toBluetoothStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/BluetoothStrings;", "toNearbyDevicesStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/NearbyDevicesStrings;", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DigitalKeyStringsKt {
    @NotNull
    public static final ActivatingStrings toActivatingString(@Nullable Map<String, String> map) {
        return new ActivatingStrings(map != null ? map.get(ResortConfigurationModel.ERROR_KEY) : null, map != null ? map.get(ResortConfigurationModel.ERROR_DEACTIVATED_KEY) : null, map != null ? map.get(ResortConfigurationModel.ERROR_NO_RETRY_KEY) : null, map != null ? map.get(ResortConfigurationModel.HEADLINE_KEY) : null);
    }

    @NotNull
    public static final ActivationStrings toActivationString(@Nullable Map<String, String> map) {
        return new ActivationStrings(map != null ? map.get(ResortConfigurationModel.ACCEPTANCE_HEADER_KEY) : null, map != null ? map.get(ResortConfigurationModel.ACCEPTANCE_MESSAGE_KEY) : null, map != null ? map.get(ResortConfigurationModel.ACCEPTANCE_MESSAGE_HYPER_LINK_KEY) : null, map != null ? map.get(ResortConfigurationModel.NON_DTR_ELIGIBLE_KEY) : null, map != null ? map.get(ResortConfigurationModel.NON_DTR_ELIGIBLE_ACCESSIBILITY_KEY) : null, map != null ? map.get(ResortConfigurationModel.OPT_IN_AGREE_BUTTON_KEY) : null, map != null ? map.get(ResortConfigurationModel.OPT_IN_DISAGREE_BUTTON_KEY) : null);
    }

    @NotNull
    public static final BluetoothStrings toBluetoothStrings(@Nullable Map<String, String> map) {
        return new BluetoothStrings(map != null ? map.get(ResortConfigurationModel.DEVICE_NOT_SUPPORT_BLE_HEADLINE_KEY) : null, map != null ? map.get(ResortConfigurationModel.BLUETOOTH_OFF_HEADLINE_KEY) : null, map != null ? map.get(ResortConfigurationModel.BLUETOOTH_OFF_BUTTON_KEY) : null, map != null ? map.get(DigitalKeyStrings.BLUETOOTH_ON_HEADLINE_KEY) : null);
    }

    @NotNull
    public static final CommonStrings toCommonStrings(@Nullable Map<String, String> map) {
        return new CommonStrings(map != null ? map.get(ResortConfigurationModel.CALL_SERVICES_BUTTON_KEY) : null, map != null ? map.get(ResortConfigurationModel.ASSA_UNLOCK_ERROR_KEY) : null, map != null ? map.get(ResortConfigurationModel.HARD_STOP_CODE_KEY) : null, map != null ? map.get(ResortConfigurationModel.LEAR_MORE_BUTTON_KEY) : null, map != null ? map.get(ResortConfigurationModel.LOADING_KEY) : null, map != null ? map.get(ResortConfigurationModel.LOADING_ACCESSIBILITY_KEY) : null, map != null ? map.get(ResortConfigurationModel.TRY_AGAIN_ERROR_BUTTON_KEY) : null, map != null ? map.get(ResortConfigurationModel.WAIT_TO_UNLOCK_DOOR_COUNT_DOWN_KEY) : null);
    }

    @NotNull
    public static final LocationStrings toLocationStrings(@Nullable Map<String, String> map) {
        return new LocationStrings(map != null ? map.get(ResortConfigurationModel.ENABLE_LOCATION_BUTTON_KEY) : null, map != null ? map.get(ResortConfigurationModel.ENABLE_LOCATION_BUTTON_ACCESSIBILITY_KEY) : null, map != null ? map.get(ResortConfigurationModel.ENABLE_LOCATION_DESCRIPTION_KEY) : null, map != null ? map.get(ResortConfigurationModel.ENABLE_LOCATION_STATUS_KEY) : null);
    }

    @NotNull
    public static final MagicBandReminderString toMagicBandReminderString(@Nullable Map<String, String> map) {
        return new MagicBandReminderString(map != null ? map.get("title") : null, map != null ? map.get(ResortConfigurationModel.MB_DESC_KEY) : null, map != null ? map.get(ResortConfigurationModel.MB_PRIMARY_BTN) : null, map != null ? map.get(ResortConfigurationModel.MB_SECONDARY_BTN) : null, map != null ? map.get(ResortConfigurationModel.MB_ICON) : null);
    }

    @NotNull
    public static final MultiRoomStrings toMultiRoomStrings(@Nullable Map<String, String> map) {
        return new MultiRoomStrings(map != null ? map.get(ResortConfigurationModel.DISCLAIMER_TEXT_KEY) : null, map != null ? map.get(ResortConfigurationModel.ROOM_CHECK_BACK_LABEL_KEY) : null, map != null ? map.get(ResortConfigurationModel.ROOM_NOT_READY_KEY) : null, map != null ? map.get(ResortConfigurationModel.ROOM_NOT_READY_ACCESSIBILITY_KEY) : null, map != null ? map.get(ResortConfigurationModel.ROOM_NUMBER_EMPTY_KEY) : null, map != null ? map.get(ResortConfigurationModel.ROOM_NUMBER_LABEL_KEY) : null, map != null ? map.get(ResortConfigurationModel.SHOW_ROOM_NUMBER_BUTTON_KEY) : null, map != null ? map.get("title") : null);
    }

    @NotNull
    public static final NearbyDevicesStrings toNearbyDevicesStrings(@Nullable Map<String, String> map) {
        return new NearbyDevicesStrings(map != null ? map.get(ResortConfigurationModel.ENABLE_NEARBY_DEVICES_BUTTON_KEY) : null, map != null ? map.get(ResortConfigurationModel.ENABLE_NEARBY_DEVICES_BUTTON_ACCESSIBILITY_KEY) : null, map != null ? map.get(ResortConfigurationModel.ENABLE_NEARBY_DEVICES_DESCRIPTION_KEY) : null, map != null ? map.get(ResortConfigurationModel.ENABLE_NEARBY_DEVICES_STATUS_KEY) : null);
    }

    @NotNull
    public static final RegisteredStrings toRegisteredStrings(@Nullable Map<String, String> map) {
        return new RegisteredStrings(map != null ? map.get(ResortConfigurationModel.HEADLINE_KEY) : null, map != null ? map.get(ResortConfigurationModel.START_CHECK_INT_BUTTON_KEY) : null);
    }

    @NotNull
    public static final RegisteringStrings toRegisteringStrings(@Nullable Map<String, String> map) {
        return new RegisteringStrings(map != null ? map.get(ResortConfigurationModel.ERROR_KEY) : null, map != null ? map.get(ResortConfigurationModel.ERROR_NO_RETRY_KEY) : null, map != null ? map.get(ResortConfigurationModel.HEADLINE_KEY) : null, map != null ? map.get(ResortConfigurationModel.GUEST_NOT_IN_TRAVEL_PARTY) : null);
    }

    @NotNull
    public static final UnlockStrings toUnlockStrings(@Nullable Map<String, String> map) {
        return new UnlockStrings(map != null ? map.get(ResortConfigurationModel.ERROR_KEY) : null, map != null ? map.get(ResortConfigurationModel.ERROR_DEAD_BOLT_KEY) : null, map != null ? map.get(ResortConfigurationModel.ERROR_NO_RETRY_KEY) : null, map != null ? map.get(ResortConfigurationModel.ERROR_WRONG_ACCESS_KEY) : null, map != null ? map.get(ResortConfigurationModel.ROOM_READY_HEADLINE_KEY) : null, map != null ? map.get(ResortConfigurationModel.SUCCESS_KEY) : null, map != null ? map.get(ResortConfigurationModel.SUCCESS_HEADING_KEY) : null);
    }
}
