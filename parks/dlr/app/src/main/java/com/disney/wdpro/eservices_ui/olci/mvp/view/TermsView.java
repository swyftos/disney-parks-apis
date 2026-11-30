package com.disney.wdpro.eservices_ui.olci.mvp.view;

import android.app.Activity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/view/TermsView;", "", "getActivity", "Landroid/app/Activity;", "displayTermsAndConditions", "", "termsAndConditions", "", "setTitleAndContentDescription", "title", "", "contentDescription", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TermsView {
    void displayTermsAndConditions(@NotNull CharSequence termsAndConditions);

    @Nullable
    Activity getActivity();

    void setTitleAndContentDescription(@NotNull String title, @NotNull String contentDescription);
}
