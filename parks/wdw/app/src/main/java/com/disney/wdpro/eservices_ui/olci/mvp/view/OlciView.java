package com.disney.wdpro.eservices_ui.olci.mvp.view;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckedInContent;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.support.dialog.p;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\u0007J#\u0010\u0010\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0012H&¢\u0006\u0004\b\u0010\u0010\u0013J\u0019\u0010\u0010\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0014J+\u0010\u0017\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u0019\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u001a\u0010\u0013J\u0019\u0010\u001a\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\rH&¢\u0006\u0004\b\u001a\u0010\u0014J#\u0010\u001a\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\rH&¢\u0006\u0004\b\u001a\u0010\u0011J\u001b\u0010\u001d\u001a\u00020\u00052\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H&¢\u0006\u0004\b\u001f\u0010\u0007J\u000f\u0010 \u001a\u00020\u0005H&¢\u0006\u0004\b \u0010\u0007J\u001f\u0010\"\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0012H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0012H&¢\u0006\u0004\b$\u0010\u0013J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0012H&¢\u0006\u0004\b&\u0010\u0013J\u0019\u0010)\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010'H&¢\u0006\u0004\b)\u0010*¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/view/OlciView;", "", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "", "loginUser", "()V", "showForm", "hideForm", "showPageAlert", "hidePageAlert", "showNetworkError", "", "title", CallDialogFragment.MESSAGE_ARGS, "showError", "(II)V", "", "(Ljava/lang/String;)V", "(I)V", "Lcom/disney/wdpro/support/dialog/p$d;", "errorBannerListener", "showErrorRetry", "(IILcom/disney/wdpro/support/dialog/p$d;)V", "showErrorRetryWithContent", "showErrorBanner", "Landroidx/recyclerview/widget/RecyclerView$h;", "adapter", "setRecyclerAdapter", "(Landroidx/recyclerview/widget/RecyclerView$h;)V", "enableCtaButton", "disableCtaButton", "contentDescription", "setTitleAndContentDescription", "(Ljava/lang/String;Ljava/lang/String;)V", "setPageAlertErrorMessage", "text", "setButtonText", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;", "checkedInContent", "showCheckedInError", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OlciView {
    void disableCtaButton();

    void enableCtaButton();

    @NotNull
    Activity getActivity();

    void hideForm();

    void hidePageAlert();

    void loginUser();

    void setButtonText(@NotNull String text);

    void setPageAlertErrorMessage(@NotNull String message);

    void setRecyclerAdapter(@NotNull RecyclerView.h<?> adapter);

    void setTitleAndContentDescription(@NotNull String title, @NotNull String contentDescription);

    void showCheckedInError(@Nullable CheckedInContent checkedInContent);

    void showError(int message);

    void showError(int title, int message);

    void showError(@NotNull String message);

    void showErrorBanner(int message);

    void showErrorBanner(int title, int message);

    void showErrorBanner(@Nullable String message);

    void showErrorRetry(int title, int message, @NotNull p.d errorBannerListener);

    void showErrorRetryWithContent(int title, int message, @NotNull p.d errorBannerListener);

    void showForm();

    void showNetworkError();

    void showPageAlert();
}
