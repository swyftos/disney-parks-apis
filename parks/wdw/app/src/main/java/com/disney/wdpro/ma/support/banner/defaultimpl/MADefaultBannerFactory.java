package com.disney.wdpro.ma.support.banner.defaultimpl;

import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerAutoClosableObserver;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import javax.inject.Inject;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/defaultimpl/MADefaultBannerFactory;", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Landroidx/fragment/app/r;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "<init>", "(Landroidx/fragment/app/r;Landroidx/lifecycle/u;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "config", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "showBanner", "(Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "Landroidx/fragment/app/r;", "Landroidx/lifecycle/u;", "Companion", "ma-banner_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADefaultBannerFactory implements MABannerFactory {

    @NotNull
    private static final String ERROR_BANNER_TAG = "MABannerInstance";

    @NotNull
    private final r activity;

    @NotNull
    private final u lifecycle;

    @Inject
    public MADefaultBannerFactory(@NotNull r rVar, @NotNull u uVar) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        this.activity = rVar;
        this.lifecycle = uVar;
    }

    @Override // com.disney.wdpro.ma.support.banner.MABannerFactory
    public void showBanner(@NotNull MABannerConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Banner.dismissCurrentBanner();
        Throwable throwable = config.getThrowable();
        if (throwable != null) {
            throwable.getMessage();
            ExceptionsKt.stackTraceToString(throwable);
        }
        Banner.b bVarFrom = Banner.from(config.getMessage(), ERROR_BANNER_TAG, this.activity);
        String title = config.getTitle();
        if (title != null && title.length() != 0) {
            bVarFrom.C(config.getTitle());
        }
        final MABannerConfig.CtaConfig ctaConfig = config.getCtaConfig();
        if (ctaConfig != null) {
            if (ctaConfig.getWithRetry()) {
                bVarFrom.B();
            }
            if (ctaConfig.getActionListener() != null) {
                bVarFrom.c(new p.d() { // from class: com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory$showBanner$2$1$1
                    public void onErrorBannerDismiss(String tag) {
                        ctaConfig.getActionListener().invoke(new MABannerAction.Dismiss(tag));
                    }

                    public void onErrorBannerRetry(String tag) {
                        ctaConfig.getActionListener().invoke(new MABannerAction.Retry(tag));
                    }
                });
            }
        }
        bVarFrom.y();
        this.lifecycle.a(new MABannerAutoClosableObserver(this.activity, ERROR_BANNER_TAG));
    }
}
