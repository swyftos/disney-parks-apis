package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import android.app.Activity;
import android.net.Uri;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.olci.mvp.model.EditNotificationsModel;
import com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tJ\u0018\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\"\u0010\u0011\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eJ\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eJ\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eJ\u001c\u0010\u0015\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0002J\u001a\u0010\u0016\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eJ\u0012\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J&\u0010\u001a\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0002J\u0006\u0010\u0017\u001a\u00020\tJ\u0006\u0010\u001b\u001a\u00020\tJ\u0006\u0010\u001c\u001a\u00020\tJ\u0006\u0010\u001d\u001a\u00020\tJ\u000e\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0010J\u0006\u0010 \u001a\u00020\tJ\u0006\u0010!\u001a\u00020\tJ\u0006\u0010\"\u001a\u00020\tJ\u0006\u0010#\u001a\u00020\tJ\u0013\u0010$\u001a\u00020\u0010*\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0002\u0010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditNotificationsPresenter;", "", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditNotificationsModel;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditNotificationsModel;)V", "view", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditNotificationsView;", "setView", "", "saveNotifications", "loadData", "setNotificationEmail", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "", "isEmailChecked", "", "validateNotificationEmailEntry", OlciAnalyticsUtils.MOBILE_KEY, "validateNotificationMobileEntry", "emailTextFieldLostFocus", "validate", "mobileTextFieldLostFocus", "validateForm", "activity", "Landroid/app/Activity;", "isFormValid", "onPrivacyPolicyTap", "trackEditNotificationsBackButton", "trackEditNotificationsDismissButton", "onViewNotificationsDetailsToggleChanged", "expanded", "onMobileTextChanged", "onEmailTextChanged", "onEmailCheckboxChanged", "onMobileCheckboxChanged", "nonNullBoolean", "(Ljava/lang/Boolean;)Z", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EditNotificationsPresenter {
    public static final int $stable = 8;

    @NotNull
    private final EditNotificationsModel model;

    @Nullable
    private EditNotificationsView view;

    @Inject
    public EditNotificationsPresenter(@NotNull EditNotificationsModel editNotificationsModel) {
        Intrinsics.checkNotNullParameter(editNotificationsModel, MMEConstants.ML_MODEL);
        this.model = editNotificationsModel;
    }

    private final boolean isFormValid(Activity activity, String email, String mobile) {
        EditNotificationsView editNotificationsView = this.view;
        if (editNotificationsView == null) {
            return false;
        }
        if (this.model.hasValidNotification(activity, email, mobile)) {
            editNotificationsView.enableContinueButton();
            return true;
        }
        editNotificationsView.disableContinueButton();
        return false;
    }

    private final boolean nonNullBoolean(Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final void validate(String email, String mobile) {
        EditNotificationsView editNotificationsView = this.view;
        if (editNotificationsView != null) {
            Activity activity = editNotificationsView.getActivity();
            String invalidEmailError = this.model.getInvalidEmailError(activity);
            String invalidMobilePhoneError = this.model.getInvalidMobilePhoneError(activity);
            if (this.model.hasEmptyNotificationFields(email, mobile) && !nonNullBoolean(Boolean.valueOf(editNotificationsView.isEmailTextFieldChecked())) && !nonNullBoolean(Boolean.valueOf(editNotificationsView.isMobileTextFieldChecked()))) {
                String emptyError = this.model.getEmptyError(activity);
                editNotificationsView.showEmailError(emptyError);
                editNotificationsView.showMobileError(emptyError);
                return;
            }
            if (mobile != null && mobile.length() != 0 && email != null && email.length() != 0 && !this.model.isValidMobile(mobile, editNotificationsView.getActivity()) && !this.model.isValidEmail(email, editNotificationsView.getActivity())) {
                editNotificationsView.showMobileError(invalidMobilePhoneError);
                editNotificationsView.showEmailError(invalidEmailError);
                return;
            }
            if (mobile != null && mobile.length() != 0 && !this.model.isValidMobile(mobile, editNotificationsView.getActivity())) {
                editNotificationsView.showMobileError(invalidMobilePhoneError);
                return;
            }
            if (email != null && email.length() != 0 && !this.model.isValidEmail(email, editNotificationsView.getActivity())) {
                editNotificationsView.showEmailError(invalidEmailError);
            } else {
                editNotificationsView.removeEmailError();
                editNotificationsView.removeMobileError();
            }
        }
    }

    private final void validateForm(Activity activity) {
        EditNotificationsView editNotificationsView = this.view;
        String emailNotification = editNotificationsView != null ? editNotificationsView.getEmailNotification() : null;
        if (emailNotification == null) {
            emailNotification = "";
        }
        EditNotificationsView editNotificationsView2 = this.view;
        String mobileNotification = editNotificationsView2 != null ? editNotificationsView2.getMobileNotification() : null;
        if (isFormValid(activity, emailNotification, mobileNotification != null ? mobileNotification : "")) {
            EditNotificationsView editNotificationsView3 = this.view;
            if (editNotificationsView3 != null) {
                editNotificationsView3.removeEmailError();
            }
            EditNotificationsView editNotificationsView4 = this.view;
            if (editNotificationsView4 != null) {
                editNotificationsView4.removeMobileError();
            }
        }
    }

    public final void emailTextFieldLostFocus(@Nullable String email, @Nullable String mobile) {
        validate(email, mobile);
    }

    public final void loadData() {
        EditNotificationsView editNotificationsView = this.view;
        if (editNotificationsView != null) {
            editNotificationsView.setViewModel(this.model.getViewModel(editNotificationsView != null ? editNotificationsView.getActivity() : null));
        }
        EditNotificationsView editNotificationsView2 = this.view;
        if (editNotificationsView2 != null) {
            editNotificationsView2.populateFields();
        }
        EditNotificationsModel editNotificationsModel = this.model;
        EditNotificationsView editNotificationsView3 = this.view;
        editNotificationsModel.trackStateEditNotificationsScreen(editNotificationsView3 != null ? editNotificationsView3.getActivity() : null);
    }

    public final void mobileTextFieldLostFocus(@Nullable String email, @Nullable String mobile) {
        EditNotificationsView editNotificationsView = this.view;
        if (editNotificationsView != null) {
            editNotificationsView.closeKeyboard();
        }
        validate(email, mobile);
    }

    public final void onEmailCheckboxChanged() {
        EditNotificationsView editNotificationsView = this.view;
        if (editNotificationsView != null) {
            editNotificationsView.saveEmailOnViewModel();
        }
    }

    public final void onEmailTextChanged() {
        EditNotificationsView editNotificationsView = this.view;
        if (editNotificationsView != null) {
            editNotificationsView.saveEmailOnViewModel();
        }
        validateForm();
    }

    public final void onMobileCheckboxChanged() {
        EditNotificationsView editNotificationsView = this.view;
        if (editNotificationsView != null) {
            editNotificationsView.saveMobileNumberOnViewModel();
        }
    }

    public final void onMobileTextChanged() {
        EditNotificationsView editNotificationsView = this.view;
        if (editNotificationsView != null) {
            editNotificationsView.saveMobileNumberOnViewModel();
        }
        validateForm();
    }

    public final void onPrivacyPolicyTap() {
        EditNotificationsView editNotificationsView = this.view;
        if (editNotificationsView != null) {
            Uri privacyUrl = this.model.getPrivacyUrl(editNotificationsView != null ? editNotificationsView.getActivity() : null);
            Intrinsics.checkNotNullExpressionValue(privacyUrl, "getPrivacyUrl(...)");
            editNotificationsView.openPrivacyPolicyWebPage(privacyUrl);
        }
    }

    public final void onViewNotificationsDetailsToggleChanged(boolean expanded) {
        if (expanded) {
            EditNotificationsModel editNotificationsModel = this.model;
            EditNotificationsView editNotificationsView = this.view;
            editNotificationsModel.trackViewNotificationDetailsNorgie(editNotificationsView != null ? editNotificationsView.getActivity() : null);
        }
    }

    public final void saveNotifications() {
        EditNotificationsModel editNotificationsModel = this.model;
        EditNotificationsView editNotificationsView = this.view;
        Activity activity = editNotificationsView != null ? editNotificationsView.getActivity() : null;
        EditNotificationsView editNotificationsView2 = this.view;
        String emailNotification = editNotificationsView2 != null ? editNotificationsView2.getEmailNotification() : null;
        EditNotificationsView editNotificationsView3 = this.view;
        editNotificationsModel.trackEditNotificationsContinueButton(activity, emailNotification, editNotificationsView3 != null ? editNotificationsView3.getMobileNotification() : null);
        EditNotificationsModel editNotificationsModel2 = this.model;
        EditNotificationsView editNotificationsView4 = this.view;
        Activity activity2 = editNotificationsView4 != null ? editNotificationsView4.getActivity() : null;
        EditNotificationsView editNotificationsView5 = this.view;
        String emailNotification2 = editNotificationsView5 != null ? editNotificationsView5.getEmailNotification() : null;
        EditNotificationsView editNotificationsView6 = this.view;
        editNotificationsModel2.saveNotificationsToCheckInData(activity2, emailNotification2, editNotificationsView6 != null ? editNotificationsView6.getMobileNotification() : null);
        EditNotificationsView editNotificationsView7 = this.view;
        if (editNotificationsView7 != null) {
            editNotificationsView7.goBack();
        }
    }

    public final void setNotificationEmail(@Nullable String email, boolean isEmailChecked) {
        EditNotificationsView editNotificationsView;
        EditNotificationsView editNotificationsView2 = this.view;
        Activity activity = editNotificationsView2 != null ? editNotificationsView2.getActivity() : null;
        String profileEmail = this.model.getProfileEmail(activity);
        String emailNotification = this.model.getEmailNotification(activity);
        if ((email == null || email.length() == 0) && profileEmail != null) {
            EditNotificationsView editNotificationsView3 = this.view;
            if (editNotificationsView3 != null) {
                editNotificationsView3.setEmail(profileEmail);
                return;
            }
            return;
        }
        if (isEmailChecked || emailNotification == null || (editNotificationsView = this.view) == null) {
            return;
        }
        editNotificationsView.setEmail(emailNotification);
    }

    public final void setView(@Nullable EditNotificationsView view) {
        this.view = view;
    }

    public final void trackEditNotificationsBackButton() {
        EditNotificationsModel editNotificationsModel = this.model;
        EditNotificationsView editNotificationsView = this.view;
        editNotificationsModel.trackEditNotificationsBackButton(editNotificationsView != null ? editNotificationsView.getActivity() : null);
    }

    public final void trackEditNotificationsDismissButton() {
        EditNotificationsModel editNotificationsModel = this.model;
        EditNotificationsView editNotificationsView = this.view;
        editNotificationsModel.trackEditNotificationsDismissButton(editNotificationsView != null ? editNotificationsView.getActivity() : null);
    }

    public final void validateNotificationEmailEntry(@Nullable String email, boolean isEmailChecked, @Nullable String mobile) {
        if ((email == null || email.length() == 0) && isEmailChecked) {
            setNotificationEmail(email, true);
        }
        validate(email, mobile);
        EditNotificationsView editNotificationsView = this.view;
        validateForm(editNotificationsView != null ? editNotificationsView.getActivity() : null);
    }

    public final void validateNotificationMobileEntry(@Nullable String email, @Nullable String mobile) {
        validate(email, mobile);
        EditNotificationsView editNotificationsView = this.view;
        validateForm(editNotificationsView != null ? editNotificationsView.getActivity() : null);
    }

    public final void validateForm() {
        EditNotificationsView editNotificationsView = this.view;
        validateForm(editNotificationsView != null ? editNotificationsView.getActivity() : null);
    }
}
