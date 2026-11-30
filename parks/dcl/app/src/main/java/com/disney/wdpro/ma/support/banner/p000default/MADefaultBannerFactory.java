package com.disney.wdpro.ma.support.banner.p000default;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerAutoClosableObserver;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import javax.inject.Inject;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MADefaultBannerFactory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/default/MADefaultBannerFactory;", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "activity", "Landroidx/fragment/app/FragmentActivity;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/fragment/app/FragmentActivity;Landroidx/lifecycle/Lifecycle;)V", "showBanner", "", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "Companion", "ma-banner_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MADefaultBannerFactory implements MABannerFactory {
    private final FragmentActivity activity;
    private final Lifecycle lifecycle;

    @Inject
    public MADefaultBannerFactory(FragmentActivity activity, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.activity = activity;
        this.lifecycle = lifecycle;
    }

    @Override // com.disney.wdpro.ma.support.banner.MABannerFactory
    public void showBanner(MABannerConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Banner.dismissCurrentBanner();
        Throwable throwable = config.getThrowable();
        if (throwable != null) {
            DLog.d("Something Went Wrong: " + throwable.getMessage() + "\n" + ExceptionsKt.stackTraceToString(throwable), new Object[0]);
        }
        Banner.Builder builderFrom = Banner.from(config.getMessage(), "MABannerInstance", this.activity);
        String title = config.getTitle();
        if (title != null && title.length() != 0) {
            builderFrom.withTitle(config.getTitle());
        }
        final MABannerConfig.CtaConfig ctaConfig = config.getCtaConfig();
        if (ctaConfig != null) {
            if (ctaConfig.getWithRetry()) {
                builderFrom.withRetry();
            }
            if (ctaConfig.getActionListener() != null) {
                builderFrom.addListener(new ErrorBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.ma.support.banner.default.MADefaultBannerFactory$showBanner$2$1$1
                    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
                    public void onErrorBannerRetry(String tag) {
                        ctaConfig.getActionListener().invoke(new MABannerAction.Retry(tag));
                    }

                    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
                    public void onErrorBannerDismiss(String tag) {
                        ctaConfig.getActionListener().invoke(new MABannerAction.Dismiss(tag));
                    }
                });
            }
        }
        builderFrom.show();
        this.lifecycle.addObserver(new MABannerAutoClosableObserver(this.activity, "MABannerInstance"));
    }
}
