package com.disney.wdpro.dinecheckin.checkin;

import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JE\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/CheckInActionsActivity;", "", "", "message", CheckInServiceConstantsKt.PROPERTY_TITLE, "tag", "Lcom/disney/wdpro/support/dialog/c$c;", "hierarchy", "", "withRetry", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/c$c;ZLcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CheckInActionsActivity {
    void showErrorBanner(@NotNull String message, @Nullable String title, @Nullable String tag, @NotNull com.disney.wdpro.support.dialog.c.c hierarchy, boolean withRetry, @Nullable ErrorBannerFragment.d errorBannerListener);
}
