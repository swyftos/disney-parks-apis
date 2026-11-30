package com.disney.wdpr_digital_key_plugin.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.domain.models.OptIntTitle;
import com.disney.wdpro.digital_key_core.domain.states.Active;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyButtonInfo;
import com.disney.wdpro.digital_key_core.domain.states.Error;
import com.disney.wdpro.digital_key_core.domain.states.Inactive;
import com.disney.wdpro.digital_key_core.domain.states.Opening;
import com.disney.wdpro.digital_key_core.domain.states.TypeState;
import com.disney.wdpro.digital_key_core.domain.states.activation.ActivatingState;
import com.disney.wdpro.digital_key_core.domain.states.activation.ActivationHardStopState;
import com.disney.wdpro.digital_key_core.domain.states.activation.ActivationStatusPendingState;
import com.disney.wdpro.digital_key_core.domain.states.activation.DeactivatedDeviceState;
import com.disney.wdpro.digital_key_core.domain.states.activation.NonDTRState;
import com.disney.wdpro.digital_key_core.domain.states.activation.OptInState;
import com.disney.wdpro.digital_key_core.domain.states.activation.RetryActivationState;
import com.disney.wdpro.digital_key_core.domain.states.common.BluetoothOffInactiveState;
import com.disney.wdpro.digital_key_core.domain.states.common.LoadingInactiveState;
import com.disney.wdpro.digital_key_core.domain.states.common.LocationPermissionNotGrantedState;
import com.disney.wdpro.digital_key_core.domain.states.registration.DeviceNotSupportedState;
import com.disney.wdpro.digital_key_core.domain.states.registration.InvitationCodePendingState;
import com.disney.wdpro.digital_key_core.domain.states.registration.PostRegistrationState;
import com.disney.wdpro.digital_key_core.domain.states.registration.RegisteringState;
import com.disney.wdpro.digital_key_core.domain.states.registration.RegistrationHardStopState;
import com.disney.wdpro.digital_key_core.domain.states.registration.RetryRegistrationState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.AtWrongDoorState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.DeadBoltDoorState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.HardStopDeadBoltState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.HardStopUnlockState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.HardStopWrongDoorState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.RetryUnlockState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.RoomReadyState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.UnlockSuccessState;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMapper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0018\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004*\u00020\u0006\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u0007\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\b\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\t\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\n\u001a\u0018\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004*\u00020\u000b\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\f\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\r\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u000e\u001a\u0016\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u000f\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u0010\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u0011\u001a,\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001\u001a,\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0001\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u0015\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u0016\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u0017\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u0018\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u0019\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u001a\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u001b\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u001c\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u001d\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u001e\u001a$\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004*\u00020\u001f¨\u0006 "}, d2 = {"asString", "", "Lcom/disney/wdpro/digital_key_core/domain/states/TypeState;", "toMap", "", "", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyButtonInfo;", "Lcom/disney/wdpro/digital_key_core/domain/states/common/LoadingInactiveState;", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/RoomReadyState;", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/ActivatingState;", "Lcom/disney/wdpro/digital_key_core/domain/states/common/LocationPermissionNotGrantedState;", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/ActivationStatusPendingState;", "Lcom/disney/wdpro/digital_key_core/domain/states/registration/DeviceNotSupportedState;", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/DeactivatedDeviceState;", "Lcom/disney/wdpro/digital_key_core/domain/states/registration/RegisteringState;", "Lcom/disney/wdpro/digital_key_core/domain/states/registration/InvitationCodePendingState;", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/RetryActivationState;", "Lcom/disney/wdpro/digital_key_core/domain/states/registration/RetryRegistrationState;", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/ActivationHardStopState;", NewRelicUtils.CODE_KEY, "Lcom/disney/wdpro/digital_key_core/domain/states/registration/RegistrationHardStopState;", "Lcom/disney/wdpro/digital_key_core/domain/states/registration/PostRegistrationState;", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/NonDTRState;", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/OptInState;", "Lcom/disney/wdpro/digital_key_core/domain/states/common/BluetoothOffInactiveState;", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/UnlockSuccessState;", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/RetryUnlockState;", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/HardStopUnlockState;", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/AtWrongDoorState;", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/HardStopWrongDoorState;", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/DeadBoltDoorState;", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/HardStopDeadBoltState;", "wdpr_digital_key_plugin_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class StateMapperKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String asString(TypeState typeState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(typeState, "<this>");
        if (Intrinsics.areEqual(typeState, Inactive.INSTANCE)) {
            return "inactive";
        }
        if (Intrinsics.areEqual(typeState, Active.INSTANCE)) {
            return "active";
        }
        if (Intrinsics.areEqual(typeState, Opening.INSTANCE)) {
            return "opening";
        }
        if (Intrinsics.areEqual(typeState, Error.INSTANCE)) {
            return "error";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Map<String, Object> toMap(DigitalKeyButtonInfo digitalKeyButtonInfo) {
        Intrinsics.checkNotNullParameter(digitalKeyButtonInfo, "<this>");
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("title", digitalKeyButtonInfo.getTitle()), TuplesKt.to("action", digitalKeyButtonInfo.getActionName()), TuplesKt.to(MapAttributes.BUTTON_LINK_ACTION, ""), TuplesKt.to("style", digitalKeyButtonInfo.getStyle())});
    }

    public static final Map<String, Map<String, Object>> toMap(LoadingInactiveState loadingInactiveState) {
        Intrinsics.checkNotNullParameter(loadingInactiveState, "<this>");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, loadingInactiveState.getHeaderTitle());
        TypeState type = loadingInactiveState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, loadingInactiveState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, CollectionsKt.emptyList());
        return MapsKt.mapOf(TuplesKt.to(loadingInactiveState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(RoomReadyState roomReadyState) {
        Intrinsics.checkNotNullParameter(roomReadyState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = roomReadyState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, roomReadyState.getHeaderTitle());
        TypeState type = roomReadyState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, roomReadyState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        return MapsKt.mapOf(TuplesKt.to(roomReadyState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(ActivatingState activatingState) {
        Intrinsics.checkNotNullParameter(activatingState, "<this>");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, activatingState.getHeaderTitle());
        TypeState type = activatingState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, activatingState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, CollectionsKt.emptyList());
        return MapsKt.mapOf(TuplesKt.to(activatingState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(LocationPermissionNotGrantedState locationPermissionNotGrantedState) {
        Intrinsics.checkNotNullParameter(locationPermissionNotGrantedState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = locationPermissionNotGrantedState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, locationPermissionNotGrantedState.getHeaderTitle());
        pairArr[1] = TuplesKt.to(MapAttributes.HEADER_SUBTITLE, locationPermissionNotGrantedState.getHeaderSubtitle());
        TypeState type = locationPermissionNotGrantedState.getType();
        pairArr[2] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[3] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, locationPermissionNotGrantedState.getOutlineType());
        pairArr[4] = TuplesKt.to(MapAttributes.HEADER_TYPE, "label");
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        return MapsKt.mapOf(TuplesKt.to(locationPermissionNotGrantedState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Object> toMap(ActivationStatusPendingState activationStatusPendingState) {
        Intrinsics.checkNotNullParameter(activationStatusPendingState, "<this>");
        return MapsKt.mapOf(TuplesKt.to(ConstantsKt.GEM_ACTIVATION_DEVICE_SERVICE, activationStatusPendingState.getMap()));
    }

    public static final Map<String, Map<String, Object>> toMap(DeviceNotSupportedState deviceNotSupportedState) {
        Intrinsics.checkNotNullParameter(deviceNotSupportedState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = deviceNotSupportedState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, deviceNotSupportedState.getHeaderTitle());
        TypeState type = deviceNotSupportedState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, deviceNotSupportedState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        return MapsKt.mapOf(TuplesKt.to(deviceNotSupportedState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(DeactivatedDeviceState deactivatedDeviceState) {
        Intrinsics.checkNotNullParameter(deactivatedDeviceState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = deactivatedDeviceState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, deactivatedDeviceState.getHeaderTitle());
        TypeState type = deactivatedDeviceState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, deactivatedDeviceState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_ERROR_CODE, deactivatedDeviceState.getErrorLabel());
        pairArr[6] = TuplesKt.to(MapAttributes.FOOTER_TYPE, FooterTypeAttributes.ERROR_LABEL);
        return MapsKt.mapOf(TuplesKt.to(deactivatedDeviceState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(RegisteringState registeringState) {
        Intrinsics.checkNotNullParameter(registeringState, "<this>");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, registeringState.getHeaderTitle());
        TypeState type = registeringState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, registeringState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, CollectionsKt.emptyList());
        return MapsKt.mapOf(TuplesKt.to(registeringState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Object> toMap(InvitationCodePendingState invitationCodePendingState) {
        Intrinsics.checkNotNullParameter(invitationCodePendingState, "<this>");
        return MapsKt.mapOf(TuplesKt.to(ConstantsKt.GEM_REGISTER_DEVICE_SERVICE, invitationCodePendingState.getMap()));
    }

    public static final Map<String, Map<String, Object>> toMap(RetryActivationState retryActivationState) {
        Intrinsics.checkNotNullParameter(retryActivationState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = retryActivationState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, retryActivationState.getHeaderTitle());
        TypeState type = retryActivationState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, retryActivationState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_ERROR_CODE, retryActivationState.getErrorLabel());
        pairArr[6] = TuplesKt.to(MapAttributes.FOOTER_TYPE, FooterTypeAttributes.ERROR_LABEL);
        return MapsKt.mapOf(TuplesKt.to(retryActivationState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(RetryRegistrationState retryRegistrationState) {
        Intrinsics.checkNotNullParameter(retryRegistrationState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = retryRegistrationState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, retryRegistrationState.getHeaderTitle());
        TypeState type = retryRegistrationState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, retryRegistrationState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_ERROR_CODE, retryRegistrationState.getErrorLabel());
        pairArr[6] = TuplesKt.to(MapAttributes.FOOTER_TYPE, FooterTypeAttributes.ERROR_LABEL);
        return MapsKt.mapOf(TuplesKt.to(retryRegistrationState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(ActivationHardStopState activationHardStopState, String str) {
        Intrinsics.checkNotNullParameter(activationHardStopState, "<this>");
        Intrinsics.checkNotNullParameter(str, NewRelicUtils.CODE_KEY);
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = activationHardStopState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, activationHardStopState.getHeaderTitle());
        TypeState type = activationHardStopState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, activationHardStopState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_ERROR_CODE, activationHardStopState.getErrorLabel());
        pairArr[6] = TuplesKt.to(MapAttributes.FOOTER_TYPE, FooterTypeAttributes.ERROR_LABEL);
        return MapsKt.mapOf(TuplesKt.to(activationHardStopState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(RegistrationHardStopState registrationHardStopState, String str) {
        Intrinsics.checkNotNullParameter(registrationHardStopState, "<this>");
        Intrinsics.checkNotNullParameter(str, NewRelicUtils.CODE_KEY);
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = registrationHardStopState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, registrationHardStopState.getHeaderTitle());
        TypeState type = registrationHardStopState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, registrationHardStopState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_ERROR_CODE, registrationHardStopState.getErrorLabel());
        pairArr[6] = TuplesKt.to(MapAttributes.FOOTER_TYPE, FooterTypeAttributes.ERROR_LABEL);
        return MapsKt.mapOf(TuplesKt.to(registrationHardStopState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(PostRegistrationState postRegistrationState) {
        Intrinsics.checkNotNullParameter(postRegistrationState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = postRegistrationState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, postRegistrationState.getHeaderTitle());
        TypeState type = postRegistrationState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, postRegistrationState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        return MapsKt.mapOf(TuplesKt.to(postRegistrationState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(NonDTRState nonDTRState) {
        Intrinsics.checkNotNullParameter(nonDTRState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = nonDTRState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, nonDTRState.getHeaderTitle());
        TypeState type = nonDTRState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, nonDTRState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        return MapsKt.mapOf(TuplesKt.to(nonDTRState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(OptInState optInState) {
        Intrinsics.checkNotNullParameter(optInState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = optInState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[2];
        OptIntTitle optIntTitle = optInState.getOptIntTitle();
        pairArr[0] = TuplesKt.to("description", optIntTitle != null ? optIntTitle.getDescription() : null);
        OptIntTitle optIntTitle2 = optInState.getOptIntTitle();
        pairArr[1] = TuplesKt.to(MapAttributes.OPTIN_SELECTABLE_TEXT, optIntTitle2 != null ? optIntTitle2.getSelectableText() : null);
        Map mapMapOf = MapsKt.mapOf(pairArr);
        Pair[] pairArr2 = new Pair[8];
        pairArr2[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, optInState.getHeaderTitle());
        TypeState type = optInState.getType();
        pairArr2[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr2[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, optInState.getOutlineType());
        pairArr2[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, FooterTypeAttributes.BUTTON);
        pairArr2[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        DigitalKeyButtonInfo headerButton = optInState.getHeaderButton();
        pairArr2[5] = TuplesKt.to(MapAttributes.HEADER_BUTTON, headerButton != null ? toMap(headerButton) : null);
        pairArr2[6] = TuplesKt.to(MapAttributes.SHOULD_SHOW_OPT_IN_BANNER, Boolean.valueOf(optInState.getShowOptIn()));
        pairArr2[7] = TuplesKt.to(MapAttributes.OPTIN_TITLE, mapMapOf);
        return MapsKt.mapOf(TuplesKt.to(optInState.getState(), MapsKt.mapOf(pairArr2)));
    }

    public static final Map<String, Map<String, Object>> toMap(BluetoothOffInactiveState bluetoothOffInactiveState) {
        Intrinsics.checkNotNullParameter(bluetoothOffInactiveState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = bluetoothOffInactiveState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, bluetoothOffInactiveState.getHeaderTitle());
        TypeState type = bluetoothOffInactiveState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, bluetoothOffInactiveState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_TYPE, "none");
        return MapsKt.mapOf(TuplesKt.to(bluetoothOffInactiveState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(UnlockSuccessState unlockSuccessState) {
        Intrinsics.checkNotNullParameter(unlockSuccessState, "<this>");
        TypeState type = unlockSuccessState.getType();
        return MapsKt.mapOf(TuplesKt.to(unlockSuccessState.getState(), MapsKt.mapOf(TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null))));
    }

    public static final Map<String, Map<String, Object>> toMap(RetryUnlockState retryUnlockState) {
        Intrinsics.checkNotNullParameter(retryUnlockState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = retryUnlockState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, retryUnlockState.getHeaderTitle());
        TypeState type = retryUnlockState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, retryUnlockState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_ERROR_CODE, retryUnlockState.getErrorLabel());
        pairArr[6] = TuplesKt.to(MapAttributes.FOOTER_TYPE, FooterTypeAttributes.ERROR_LABEL);
        return MapsKt.mapOf(TuplesKt.to(retryUnlockState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(HardStopUnlockState hardStopUnlockState) {
        Intrinsics.checkNotNullParameter(hardStopUnlockState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = hardStopUnlockState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, hardStopUnlockState.getHeaderTitle());
        TypeState type = hardStopUnlockState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, hardStopUnlockState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_ERROR_CODE, hardStopUnlockState.getErrorLabel());
        pairArr[6] = TuplesKt.to(MapAttributes.FOOTER_TYPE, FooterTypeAttributes.ERROR_LABEL);
        return MapsKt.mapOf(TuplesKt.to(hardStopUnlockState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(AtWrongDoorState atWrongDoorState) {
        Intrinsics.checkNotNullParameter(atWrongDoorState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = atWrongDoorState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, atWrongDoorState.getHeaderTitle());
        TypeState type = atWrongDoorState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, atWrongDoorState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_ERROR_CODE, atWrongDoorState.getErrorLabel());
        pairArr[6] = TuplesKt.to(MapAttributes.FOOTER_TYPE, FooterTypeAttributes.ERROR_LABEL);
        return MapsKt.mapOf(TuplesKt.to(atWrongDoorState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(HardStopWrongDoorState hardStopWrongDoorState) {
        Intrinsics.checkNotNullParameter(hardStopWrongDoorState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = hardStopWrongDoorState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, hardStopWrongDoorState.getHeaderTitle());
        TypeState type = hardStopWrongDoorState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, hardStopWrongDoorState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_ERROR_CODE, hardStopWrongDoorState.getErrorLabel());
        pairArr[6] = TuplesKt.to(MapAttributes.FOOTER_TYPE, FooterTypeAttributes.ERROR_LABEL);
        return MapsKt.mapOf(TuplesKt.to(hardStopWrongDoorState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(DeadBoltDoorState deadBoltDoorState) {
        Intrinsics.checkNotNullParameter(deadBoltDoorState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = deadBoltDoorState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, deadBoltDoorState.getHeaderTitle());
        TypeState type = deadBoltDoorState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, deadBoltDoorState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_ERROR_CODE, deadBoltDoorState.getErrorLabel());
        pairArr[6] = TuplesKt.to(MapAttributes.FOOTER_TYPE, FooterTypeAttributes.ERROR_LABEL);
        return MapsKt.mapOf(TuplesKt.to(deadBoltDoorState.getState(), MapsKt.mapOf(pairArr)));
    }

    public static final Map<String, Map<String, Object>> toMap(HardStopDeadBoltState hardStopDeadBoltState) {
        Intrinsics.checkNotNullParameter(hardStopDeadBoltState, "<this>");
        ArrayList arrayList = new ArrayList();
        List<DigitalKeyButtonInfo> footerButtons = hardStopDeadBoltState.getFooterButtons();
        if (footerButtons != null) {
            Iterator<T> it = footerButtons.iterator();
            while (it.hasNext()) {
                arrayList.add(toMap((DigitalKeyButtonInfo) it.next()));
            }
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(MapAttributes.HEADER_TEXT, hardStopDeadBoltState.getHeaderTitle());
        TypeState type = hardStopDeadBoltState.getType();
        pairArr[1] = TuplesKt.to(MapAttributes.STATE_TYPE, type != null ? asString(type) : null);
        pairArr[2] = TuplesKt.to(MapAttributes.OUTLINE_TYPE, hardStopDeadBoltState.getOutlineType());
        pairArr[3] = TuplesKt.to(MapAttributes.HEADER_TYPE, "none");
        pairArr[4] = TuplesKt.to(MapAttributes.FOOTER_BUTTONS, arrayList);
        pairArr[5] = TuplesKt.to(MapAttributes.FOOTER_ERROR_CODE, hardStopDeadBoltState.getErrorLabel());
        pairArr[6] = TuplesKt.to(MapAttributes.FOOTER_TYPE, FooterTypeAttributes.ERROR_LABEL);
        return MapsKt.mapOf(TuplesKt.to(hardStopDeadBoltState.getState(), MapsKt.mapOf(pairArr)));
    }
}
