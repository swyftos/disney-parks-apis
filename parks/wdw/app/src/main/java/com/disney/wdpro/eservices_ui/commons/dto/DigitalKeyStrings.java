package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b(\b\u0017\u0018\u0000 T2\u00020\u0001:\u0001TBk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010,\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u00100\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0016\u00102\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u0016\u00104\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u0016\u00106\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u0016\u00108\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010/R\u0016\u0010:\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010/R\u0016\u0010<\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010/R\u0016\u0010>\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/R\u0016\u0010@\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010/R\u0016\u0010B\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010/R\u0016\u0010D\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010/R\u0016\u0010F\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010/R\u0016\u0010H\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010/R\u0016\u0010J\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010/R\u0016\u0010L\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010/R\u0016\u0010N\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010/R\u0016\u0010P\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010/R\u0016\u0010R\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010/¨\u0006U"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/DigitalKeyStrings;", "", "activatingStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/ActivatingStrings;", "activationStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/ActivationStrings;", "commonStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/CommonStrings;", "locationStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/LocationStrings;", "multiRoomStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/MultiRoomStrings;", "registeringStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteringStrings;", "registeredStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteredStrings;", "unlockStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/UnlockStrings;", "bluetoothStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/BluetoothStrings;", "nearbyDevicesStrings", "Lcom/disney/wdpro/eservices_ui/commons/dto/NearbyDevicesStrings;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/dto/ActivatingStrings;Lcom/disney/wdpro/eservices_ui/commons/dto/ActivationStrings;Lcom/disney/wdpro/eservices_ui/commons/dto/CommonStrings;Lcom/disney/wdpro/eservices_ui/commons/dto/LocationStrings;Lcom/disney/wdpro/eservices_ui/commons/dto/MultiRoomStrings;Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteringStrings;Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteredStrings;Lcom/disney/wdpro/eservices_ui/commons/dto/UnlockStrings;Lcom/disney/wdpro/eservices_ui/commons/dto/BluetoothStrings;Lcom/disney/wdpro/eservices_ui/commons/dto/NearbyDevicesStrings;)V", "getActivatingStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/ActivatingStrings;", "getActivationStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/ActivationStrings;", "getCommonStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/CommonStrings;", "getLocationStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/LocationStrings;", "getMultiRoomStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/MultiRoomStrings;", "getRegisteringStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteringStrings;", "getRegisteredStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteredStrings;", "getUnlockStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/UnlockStrings;", "getBluetoothStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/BluetoothStrings;", "getNearbyDevicesStrings", "()Lcom/disney/wdpro/eservices_ui/commons/dto/NearbyDevicesStrings;", "registrationLabel", "", "getRegistrationLabel", "()Ljava/lang/String;", "loadingLabel", "getLoadingLabel", "waitToUnlockDoorCountDownLabel", "getWaitToUnlockDoorCountDownLabel", "notSupportedLabel", "getNotSupportedLabel", "learnMoreLabel", "getLearnMoreLabel", "activationLabel", "getActivationLabel", "activatingError", "getActivatingError", "registeredNotCheckedInLabel", "getRegisteredNotCheckedInLabel", "startCheckInLabel", "getStartCheckInLabel", "roomReadyLabel", "getRoomReadyLabel", ResortConfigurationModel.ROOM_NUMBER_LABEL_KEY, "getRoomNumberLabel", "nonDtrEligibleLabel", "getNonDtrEligibleLabel", "callGuestServiceLabel", "getCallGuestServiceLabel", "roomNotReadyButtonLabel", "getRoomNotReadyButtonLabel", "roomNumberButtonLabel", "getRoomNumberButtonLabel", "tryAgainLabel", "getTryAgainLabel", "referenceErrorLabel", "getReferenceErrorLabel", "deactivatedLabel", "getDeactivatedLabel", "unlockLabel", "getUnlockLabel", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DigitalKeyStrings {

    @NotNull
    public static final String BLUETOOTH_ON_HEADLINE_KEY = "bluetoothOnHeadline";

    @Nullable
    private final String activatingError;

    @Nullable
    private final ActivatingStrings activatingStrings;

    @Nullable
    private final String activationLabel;

    @Nullable
    private final ActivationStrings activationStrings;

    @Nullable
    private final BluetoothStrings bluetoothStrings;

    @Nullable
    private final String callGuestServiceLabel;

    @Nullable
    private final CommonStrings commonStrings;

    @Nullable
    private final String deactivatedLabel;

    @Nullable
    private final String learnMoreLabel;

    @Nullable
    private final String loadingLabel;

    @Nullable
    private final LocationStrings locationStrings;

    @Nullable
    private final MultiRoomStrings multiRoomStrings;

    @Nullable
    private final NearbyDevicesStrings nearbyDevicesStrings;

    @Nullable
    private final String nonDtrEligibleLabel;

    @Nullable
    private final String notSupportedLabel;

    @Nullable
    private final String referenceErrorLabel;

    @Nullable
    private final String registeredNotCheckedInLabel;

    @Nullable
    private final RegisteredStrings registeredStrings;

    @Nullable
    private final RegisteringStrings registeringStrings;

    @Nullable
    private final String registrationLabel;

    @Nullable
    private final String roomNotReadyButtonLabel;

    @Nullable
    private final String roomNumberButtonLabel;

    @Nullable
    private final String roomNumberLabel;

    @Nullable
    private final String roomReadyLabel;

    @Nullable
    private final String startCheckInLabel;

    @Nullable
    private final String tryAgainLabel;

    @Nullable
    private final String unlockLabel;

    @Nullable
    private final UnlockStrings unlockStrings;

    @Nullable
    private final String waitToUnlockDoorCountDownLabel;

    public DigitalKeyStrings(@Nullable ActivatingStrings activatingStrings, @Nullable ActivationStrings activationStrings, @Nullable CommonStrings commonStrings, @Nullable LocationStrings locationStrings, @Nullable MultiRoomStrings multiRoomStrings, @Nullable RegisteringStrings registeringStrings, @Nullable RegisteredStrings registeredStrings, @Nullable UnlockStrings unlockStrings, @Nullable BluetoothStrings bluetoothStrings, @Nullable NearbyDevicesStrings nearbyDevicesStrings) {
        this.activatingStrings = activatingStrings;
        this.activationStrings = activationStrings;
        this.commonStrings = commonStrings;
        this.locationStrings = locationStrings;
        this.multiRoomStrings = multiRoomStrings;
        this.registeringStrings = registeringStrings;
        this.registeredStrings = registeredStrings;
        this.unlockStrings = unlockStrings;
        this.bluetoothStrings = bluetoothStrings;
        this.nearbyDevicesStrings = nearbyDevicesStrings;
        RegisteringStrings registeringStrings2 = getRegisteringStrings();
        this.registrationLabel = registeringStrings2 != null ? registeringStrings2.getHeadline() : null;
        CommonStrings commonStrings2 = getCommonStrings();
        this.loadingLabel = commonStrings2 != null ? commonStrings2.getLoading() : null;
        CommonStrings commonStrings3 = getCommonStrings();
        this.waitToUnlockDoorCountDownLabel = commonStrings3 != null ? commonStrings3.getWaitToUnlockDoorCountDown() : null;
        BluetoothStrings bluetoothStrings2 = getBluetoothStrings();
        this.notSupportedLabel = bluetoothStrings2 != null ? bluetoothStrings2.getDeviceNotSupportBLEHeadline() : null;
        CommonStrings commonStrings4 = getCommonStrings();
        this.learnMoreLabel = commonStrings4 != null ? commonStrings4.getLearnMoreButton() : null;
        ActivatingStrings activatingStrings2 = getActivatingStrings();
        this.activationLabel = activatingStrings2 != null ? activatingStrings2.getHeadline() : null;
        ActivatingStrings activatingStrings3 = getActivatingStrings();
        this.activatingError = activatingStrings3 != null ? activatingStrings3.getError() : null;
        RegisteredStrings registeredStrings2 = getRegisteredStrings();
        this.registeredNotCheckedInLabel = registeredStrings2 != null ? registeredStrings2.getHeadline() : null;
        RegisteredStrings registeredStrings3 = getRegisteredStrings();
        this.startCheckInLabel = registeredStrings3 != null ? registeredStrings3.getStartCheckInButton() : null;
        UnlockStrings unlockStrings2 = getUnlockStrings();
        this.roomReadyLabel = unlockStrings2 != null ? unlockStrings2.getRoomReadyHeadline() : null;
        MultiRoomStrings multiRoomStrings2 = getMultiRoomStrings();
        this.roomNumberLabel = multiRoomStrings2 != null ? multiRoomStrings2.getRoomNumberLabel() : null;
        ActivationStrings activationStrings2 = getActivationStrings();
        this.nonDtrEligibleLabel = activationStrings2 != null ? activationStrings2.getNonDtrEligibleAccessibilityLabel() : null;
        CommonStrings commonStrings5 = getCommonStrings();
        this.callGuestServiceLabel = commonStrings5 != null ? commonStrings5.getCallServicesButton() : null;
        MultiRoomStrings multiRoomStrings3 = getMultiRoomStrings();
        this.roomNotReadyButtonLabel = multiRoomStrings3 != null ? multiRoomStrings3.getRoomNotReady() : null;
        MultiRoomStrings multiRoomStrings4 = getMultiRoomStrings();
        this.roomNumberButtonLabel = multiRoomStrings4 != null ? multiRoomStrings4.getShowRoomNumberButton() : null;
        CommonStrings commonStrings6 = getCommonStrings();
        this.tryAgainLabel = commonStrings6 != null ? commonStrings6.getTryAgainErrorButton() : null;
        CommonStrings commonStrings7 = getCommonStrings();
        this.referenceErrorLabel = commonStrings7 != null ? commonStrings7.getErrorMessagesHardStopReference() : null;
        ActivatingStrings activatingStrings4 = getActivatingStrings();
        this.deactivatedLabel = activatingStrings4 != null ? activatingStrings4.getErrorDeactivated() : null;
        UnlockStrings unlockStrings3 = getUnlockStrings();
        this.unlockLabel = unlockStrings3 != null ? unlockStrings3.getSuccess() : null;
    }

    @Nullable
    public String getActivatingError() {
        return this.activatingError;
    }

    @Nullable
    public ActivatingStrings getActivatingStrings() {
        return this.activatingStrings;
    }

    @Nullable
    public String getActivationLabel() {
        return this.activationLabel;
    }

    @Nullable
    public ActivationStrings getActivationStrings() {
        return this.activationStrings;
    }

    @Nullable
    public BluetoothStrings getBluetoothStrings() {
        return this.bluetoothStrings;
    }

    @Nullable
    public String getCallGuestServiceLabel() {
        return this.callGuestServiceLabel;
    }

    @Nullable
    public CommonStrings getCommonStrings() {
        return this.commonStrings;
    }

    @Nullable
    public String getDeactivatedLabel() {
        return this.deactivatedLabel;
    }

    @Nullable
    public String getLearnMoreLabel() {
        return this.learnMoreLabel;
    }

    @Nullable
    public String getLoadingLabel() {
        return this.loadingLabel;
    }

    @Nullable
    public LocationStrings getLocationStrings() {
        return this.locationStrings;
    }

    @Nullable
    public MultiRoomStrings getMultiRoomStrings() {
        return this.multiRoomStrings;
    }

    @Nullable
    public NearbyDevicesStrings getNearbyDevicesStrings() {
        return this.nearbyDevicesStrings;
    }

    @Nullable
    public String getNonDtrEligibleLabel() {
        return this.nonDtrEligibleLabel;
    }

    @Nullable
    public String getNotSupportedLabel() {
        return this.notSupportedLabel;
    }

    @Nullable
    public String getReferenceErrorLabel() {
        return this.referenceErrorLabel;
    }

    @Nullable
    public String getRegisteredNotCheckedInLabel() {
        return this.registeredNotCheckedInLabel;
    }

    @Nullable
    public RegisteredStrings getRegisteredStrings() {
        return this.registeredStrings;
    }

    @Nullable
    public RegisteringStrings getRegisteringStrings() {
        return this.registeringStrings;
    }

    @Nullable
    public String getRegistrationLabel() {
        return this.registrationLabel;
    }

    @Nullable
    public String getRoomNotReadyButtonLabel() {
        return this.roomNotReadyButtonLabel;
    }

    @Nullable
    public String getRoomNumberButtonLabel() {
        return this.roomNumberButtonLabel;
    }

    @Nullable
    public String getRoomNumberLabel() {
        return this.roomNumberLabel;
    }

    @Nullable
    public String getRoomReadyLabel() {
        return this.roomReadyLabel;
    }

    @Nullable
    public String getStartCheckInLabel() {
        return this.startCheckInLabel;
    }

    @Nullable
    public String getTryAgainLabel() {
        return this.tryAgainLabel;
    }

    @Nullable
    public String getUnlockLabel() {
        return this.unlockLabel;
    }

    @Nullable
    public UnlockStrings getUnlockStrings() {
        return this.unlockStrings;
    }

    @Nullable
    public String getWaitToUnlockDoorCountDownLabel() {
        return this.waitToUnlockDoorCountDownLabel;
    }
}
