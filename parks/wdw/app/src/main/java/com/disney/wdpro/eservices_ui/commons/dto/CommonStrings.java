package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/CommonStrings;", "", ResortConfigurationModel.CALL_SERVICES_BUTTON_KEY, "", ResortConfigurationModel.ASSA_UNLOCK_ERROR_KEY, ResortConfigurationModel.HARD_STOP_CODE_KEY, ResortConfigurationModel.LEAR_MORE_BUTTON_KEY, ResortConfigurationModel.LOADING_KEY, ResortConfigurationModel.LOADING_ACCESSIBILITY_KEY, ResortConfigurationModel.TRY_AGAIN_ERROR_BUTTON_KEY, ResortConfigurationModel.WAIT_TO_UNLOCK_DOOR_COUNT_DOWN_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCallServicesButton", "()Ljava/lang/String;", "getErrorMessagesAssaUnlockError", "getErrorMessagesHardStopReference", "getLearnMoreButton", "getLoading", "getLoadingAccessibility", "getTryAgainErrorButton", "getWaitToUnlockDoorCountDown", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CommonStrings {

    @Nullable
    private final String callServicesButton;

    @Nullable
    private final String errorMessagesAssaUnlockError;

    @Nullable
    private final String errorMessagesHardStopReference;

    @Nullable
    private final String learnMoreButton;

    @Nullable
    private final String loading;

    @Nullable
    private final String loadingAccessibility;

    @Nullable
    private final String tryAgainErrorButton;

    @Nullable
    private final String waitToUnlockDoorCountDown;

    public CommonStrings(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.callServicesButton = str;
        this.errorMessagesAssaUnlockError = str2;
        this.errorMessagesHardStopReference = str3;
        this.learnMoreButton = str4;
        this.loading = str5;
        this.loadingAccessibility = str6;
        this.tryAgainErrorButton = str7;
        this.waitToUnlockDoorCountDown = str8;
    }

    @Nullable
    public String getCallServicesButton() {
        return this.callServicesButton;
    }

    @Nullable
    public String getErrorMessagesAssaUnlockError() {
        return this.errorMessagesAssaUnlockError;
    }

    @Nullable
    public String getErrorMessagesHardStopReference() {
        return this.errorMessagesHardStopReference;
    }

    @Nullable
    public String getLearnMoreButton() {
        return this.learnMoreButton;
    }

    @Nullable
    public String getLoading() {
        return this.loading;
    }

    @Nullable
    public String getLoadingAccessibility() {
        return this.loadingAccessibility;
    }

    @Nullable
    public String getTryAgainErrorButton() {
        return this.tryAgainErrorButton;
    }

    @Nullable
    public String getWaitToUnlockDoorCountDown() {
        return this.waitToUnlockDoorCountDown;
    }
}
