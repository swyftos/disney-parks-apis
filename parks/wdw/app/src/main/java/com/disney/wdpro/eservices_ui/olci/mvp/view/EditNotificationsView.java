package com.disney.wdpro.eservices_ui.olci.mvp.view;

import android.app.Activity;
import android.net.Uri;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditNotificationsViewModel;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\bH&J\b\u0010\r\u001a\u00020\bH&J\b\u0010\u000e\u001a\u00020\bH&J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0005H&J\b\u0010\u0013\u001a\u00020\bH&J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0005H&J\b\u0010\u0015\u001a\u00020\bH&J\b\u0010\u0016\u001a\u00020\bH&J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\bH&J\b\u0010\u001b\u001a\u00020\bH&J\b\u0010\u001c\u001a\u00020\u001dH&J\b\u0010\u001e\u001a\u00020\u001dH&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditNotificationsView;", "", "getActivity", "Landroid/app/Activity;", "getEmailNotification", "", "getMobileNotification", "goBack", "", "setViewModel", "viewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditNotificationsViewModel;", "populateFields", "enableContinueButton", "disableContinueButton", "setEmail", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "showEmailError", CallDialogFragment.MESSAGE_ARGS, "removeEmailError", "showMobileError", "removeMobileError", "closeKeyboard", "openPrivacyPolicyWebPage", "privacyUrl", "Landroid/net/Uri;", "saveMobileNumberOnViewModel", "saveEmailOnViewModel", "isEmailTextFieldChecked", "", "isMobileTextFieldChecked", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface EditNotificationsView {
    void closeKeyboard();

    void disableContinueButton();

    void enableContinueButton();

    @Nullable
    Activity getActivity();

    @Nullable
    String getEmailNotification();

    @Nullable
    String getMobileNotification();

    void goBack();

    boolean isEmailTextFieldChecked();

    boolean isMobileTextFieldChecked();

    void openPrivacyPolicyWebPage(@NotNull Uri privacyUrl);

    void populateFields();

    void removeEmailError();

    void removeMobileError();

    void saveEmailOnViewModel();

    void saveMobileNumberOnViewModel();

    void setEmail(@NotNull String email);

    void setViewModel(@NotNull EditNotificationsViewModel viewModel);

    void showEmailError(@NotNull String message);

    void showMobileError(@NotNull String message);
}
