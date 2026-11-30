package com.disney.wdpro.profile_ui.mvp;

import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/mvp/LoadingIndicatorWithErrorState;", "Lcom/disney/wdpro/profile_ui/mvp/LoadingIndicatorView;", "", "getErrorTitle", "()Ljava/lang/String;", "errorTitle", "getErrorMessage", "errorMessage", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "getErrorListener", "()Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorListener", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LoadingIndicatorWithErrorState extends LoadingIndicatorView {
    @Nullable
    ErrorBannerFragment.d getErrorListener();

    @Nullable
    String getErrorMessage();

    @Nullable
    String getErrorTitle();
}
