package com.disney.wdpro.dinecheckin.review;

import android.telephony.PhoneNumberUtils;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.monitor.ProfileExtKt;
import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.partymix.model.QuestionnaireButtonState;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.service.model.Profile;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J!\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0010J\r\u0010!\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\u0010J\u0015\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0014¢\u0006\u0004\b&\u0010$J!\u0010'\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010\u0017J\u0019\u0010(\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u001c0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0016\u00102\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020.0\u001b8F¢\u0006\u0006\u001a\u0004\b6\u0010\u001e¨\u00068"}, d2 = {"Lcom/disney/wdpro/dinecheckin/review/NotificationViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInPhoneNumberFloatLabelTextField$InputFieldActions;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;", "mixedAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;)V", "Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;", "buildContactInformationModelWrapper", "()Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;", "", "showNoNotificationTextIfNeeded", "()V", "validatePhoneNumber", "", CheckInServiceConstantsKt.PROPERTY_PHONE_NUMBER, "", "isValid", "onPhoneNumberDataChanged", "(Ljava/lang/String;Z)V", "filterPhoneNumberFromProfile", "()Ljava/lang/String;", "updateSubmitButton", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "getButtonStateLiveData$dinecheckin_release", "()Landroidx/lifecycle/m0;", "getButtonStateLiveData", "start", "onSubmitClicked", "checked", "textMessageCheckBoxChecked", "(Z)V", "flowEnabled", "notificationEnabledFlow", "onTextEntered", "onFocusLost", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState;", "state", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "buttonStateLiveData", "isPhoneNumberValid", "Z", "modelWrapper", "Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;", "getStateLiveData", "stateLiveData", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NotificationViewModel extends r1 implements CheckInPhoneNumberFloatLabelTextField.InputFieldActions {
    public static final int $stable = 8;

    @NotNull
    private final SingleLiveEventMediator<QuestionnaireButtonState> buttonStateLiveData;

    @NotNull
    private final CheckInSession checkInSession;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;
    private boolean isPhoneNumberValid;

    @NotNull
    private final MixedAnalyticsHelper mixedAnalyticsHelper;
    private NotificationModelWrapper modelWrapper;

    @NotNull
    private final SingleLiveEventMediator<NotificationState> state;

    @Inject
    public NotificationViewModel(@NotNull CheckInSession checkInSession, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull MixedAnalyticsHelper mixedAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mixedAnalyticsHelper, "mixedAnalyticsHelper");
        this.checkInSession = checkInSession;
        this.copyProvider = dineCheckInCopyProvider;
        this.mixedAnalyticsHelper = mixedAnalyticsHelper;
        this.state = new SingleLiveEventMediator<>();
        this.buttonStateLiveData = new SingleLiveEventMediator<>();
    }

    private final NotificationModelWrapper buildContactInformationModelWrapper() {
        return new NotificationModelWrapper(this.copyProvider.getSubmitButtonText(), filterPhoneNumberFromProfile(), this.copyProvider.getInvalidPhoneNumberErrorMessage(), this.copyProvider.getNotificationsModuleTitle(), this.copyProvider.getNotificationsModuleNotificationsEnabledReminder(), this.copyProvider.getNotificationsModuleNotificationsEnabledIcon(), this.copyProvider.getNotificationsModuleSmsReminder(), this.copyProvider.getNotificationsModuleSmsIcon(), this.copyProvider.getNotificationsModuleSmsDisclaimer(), this.copyProvider.getNotificationsModulePrivacyRights(), this.copyProvider.getSubmitHalfStackMessage(), this.copyProvider.getSubmitHalfStackConfirmCTA(), this.copyProvider.getSubmitHalfStackCancelCTA(), this.checkInSession.getNotificationInlineMessage());
    }

    private final String filterPhoneNumberFromProfile() {
        CheckInSession checkInSession = this.checkInSession;
        Profile profile = checkInSession.getProfile();
        String phoneNumberString = profile != null ? ProfileExtKt.getPhoneNumberString(profile, 10, this.copyProvider.getRegexUSPhone()) : null;
        if (phoneNumberString == null) {
            phoneNumberString = "";
        }
        checkInSession.setPhoneNumber(phoneNumberString);
        return this.checkInSession.getPhoneNumber();
    }

    private final void onPhoneNumberDataChanged(String phoneNumber, boolean isValid) {
        if (isValid) {
            CheckInSession checkInSession = this.checkInSession;
            if (phoneNumber == null) {
                phoneNumber = "";
            }
            checkInSession.setPhoneNumber(phoneNumber);
        }
        updateSubmitButton();
    }

    private final void showNoNotificationTextIfNeeded() {
        if (this.checkInSession.getIsTextMessageSelected() || this.checkInSession.getIsNotificationEnabledFlow()) {
            return;
        }
        this.state.setValue(new NotificationState.ShowNoNotificationSelectionText(buildContactInformationModelWrapper()));
    }

    private final void updateSubmitButton() {
        if (!this.checkInSession.getIsTextMessageSelected() || this.isPhoneNumberValid) {
            this.buttonStateLiveData.setValue(new QuestionnaireButtonState.Enabled(this.copyProvider.getSubmitButtonText()));
        } else {
            this.buttonStateLiveData.setValue(new QuestionnaireButtonState.Disabled(this.copyProvider.getSubmitButtonText()));
        }
    }

    private final void validatePhoneNumber() {
        if (this.isPhoneNumberValid) {
            this.state.setValue(NotificationState.DismissPhoneNumberError.INSTANCE);
        } else {
            this.state.setValue(NotificationState.ShowPhoneNumberError.INSTANCE);
        }
    }

    @NotNull
    public final m0<QuestionnaireButtonState> getButtonStateLiveData$dinecheckin_release() {
        return this.buttonStateLiveData;
    }

    @NotNull
    public final m0<NotificationState> getStateLiveData() {
        return this.state;
    }

    public final void notificationEnabledFlow(boolean flowEnabled) {
        this.checkInSession.setNotificationEnabledFlow(flowEnabled);
        showNoNotificationTextIfNeeded();
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField.InputFieldActions
    public void onFocusLost(@Nullable String phoneNumber) {
        validatePhoneNumber();
        onPhoneNumberDataChanged(PhoneNumberUtils.stripSeparators(phoneNumber), this.isPhoneNumberValid);
    }

    public final void onSubmitClicked() {
        SingleLiveEventMediator<NotificationState> singleLiveEventMediator = this.state;
        NotificationModelWrapper notificationModelWrapper = this.modelWrapper;
        if (notificationModelWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modelWrapper");
            notificationModelWrapper = null;
        }
        singleLiveEventMediator.setValue(new NotificationState.Submit(notificationModelWrapper));
        this.mixedAnalyticsHelper.trackQuestionnaireConfirmAction(this.checkInSession);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField.InputFieldActions
    public void onTextEntered(@Nullable String phoneNumber, boolean isValid) {
        this.isPhoneNumberValid = isValid;
        onPhoneNumberDataChanged(PhoneNumberUtils.stripSeparators(phoneNumber), isValid);
        this.state.setValue(NotificationState.DismissPhoneNumberError.INSTANCE);
    }

    public final void start() {
        this.modelWrapper = buildContactInformationModelWrapper();
        SingleLiveEventMediator<NotificationState> singleLiveEventMediator = this.state;
        NotificationModelWrapper notificationModelWrapper = this.modelWrapper;
        if (notificationModelWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modelWrapper");
            notificationModelWrapper = null;
        }
        singleLiveEventMediator.setValue(new NotificationState.Initialized(notificationModelWrapper));
        this.buttonStateLiveData.setValue(new QuestionnaireButtonState.Enabled(this.copyProvider.getSubmitButtonText()));
    }

    public final void textMessageCheckBoxChecked(boolean checked) {
        this.checkInSession.setTextMessageSelected(checked);
        this.state.setValue(checked ? NotificationState.ShowPhoneNumberTextField.INSTANCE : NotificationState.HidePhoneNumberTextField.INSTANCE);
        showNoNotificationTextIfNeeded();
        updateSubmitButton();
    }
}
