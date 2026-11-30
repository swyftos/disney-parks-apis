package com.disney.wdpro.profile_ui.mvp;

import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J!\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/mvp/LoadingIndicatorView;", "Lcom/disney/wdpro/profile_ui/mvp/BaseView;", "", "renderLoading", "()V", "hideLoading", "Lcom/disney/wdpro/profile_ui/mvp/BaseErrorModel;", "errorModel", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "render", "(Lcom/disney/wdpro/profile_ui/mvp/BaseErrorModel;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LoadingIndicatorView extends BaseView {
    void hideLoading();

    void render(BaseErrorModel errorModel, ErrorBannerFragment.d listener);

    void renderLoading();
}
