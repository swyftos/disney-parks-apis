package com.disney.wdpro.eservices_ui.olci.mvp.view;

import android.app.Activity;
import android.view.View;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.support.input.FloatLabelTextField;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u001a\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0005H&J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\u0012\u001a\u00020\u0005H&J\u001a\u0010\u0013\u001a\u00020\u00052\b\b\u0001\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007H&J\u001a\u0010\u0017\u001a\u00020\u00052\b\b\u0001\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0007H&J\u001a\u0010\u0019\u001a\u00020\u00052\b\b\u0001\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0007H&J\u001a\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u0015H&J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0015H&J\u001a\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001e\u001a\u00020\u0015H&J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0007H&¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/view/PinsView;", "", "getActivity", "Landroid/app/Activity;", "setTitleAndContentDescription", "", "title", "", "contentDescription", "showError", "textField", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", CallDialogFragment.MESSAGE_ARGS, "changeSaveButtonState", "isEnabled", "", "moveFocusToSaveButton", "removeError", "goBack", "addViewHeader", "headerResourceId", "", "header", "addViewYourPinHeader", "yourPinHeader", "addViewGuestPinHeader", "guestPinHeader", "addView", "view", "Landroid/view/View;", "position", "removeView", "updateAvatarUrl", "url", "setSaveButtonText", "text", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PinsView {
    void addView(@Nullable View view, int position);

    void addViewGuestPinHeader(int headerResourceId, @NotNull String guestPinHeader);

    void addViewHeader(int headerResourceId, @NotNull String header);

    void addViewYourPinHeader(int headerResourceId, @NotNull String yourPinHeader);

    void changeSaveButtonState(boolean isEnabled);

    @Nullable
    Activity getActivity();

    void goBack();

    void moveFocusToSaveButton();

    void removeError(@Nullable FloatLabelTextField textField);

    void removeView(int position);

    void setSaveButtonText(@NotNull String text);

    void setTitleAndContentDescription(@NotNull String title, @NotNull String contentDescription);

    void showError(@NotNull FloatLabelTextField textField, @Nullable String message);

    void updateAvatarUrl(@Nullable String url, int position);
}
