package com.disney.wdpro.eservices_ui.key.mvp.view;

import android.app.Activity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J4\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/mvp/view/MagicBandReminderView;", "", "getActivity", "Landroid/app/Activity;", "setInfo", "", "title", "", "description", "button", "secondaryButton", "icon", "goToLearnMore", "url", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MagicBandReminderView {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void setInfo$default(MagicBandReminderView magicBandReminderView, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setInfo");
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        magicBandReminderView.setInfo(str, str2, str3, str4, str5);
    }

    @Nullable
    Activity getActivity();

    void goToLearnMore(@NotNull String url);

    void setInfo(@NotNull String title, @NotNull String description, @NotNull String button, @NotNull String secondaryButton, @Nullable String icon);
}
