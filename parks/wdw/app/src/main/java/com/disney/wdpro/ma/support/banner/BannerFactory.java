package com.disney.wdpro.ma.support.banner;

import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.ma.support.banner.BaseBannerMessageType;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Deprecated(message = "Use the MADefaultBannerFactory instead.", replaceWith = @ReplaceWith(expression = "MADefaultBannerFactory", imports = {"import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory"}))
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\b\b\u0007\u0018\u0000 \u001d*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0005:\u0001\u001dB-\b\u0007\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00028\u0001\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00028\u00002\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00028\u00002\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\n\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/support/banner/BaseBannerMessageType;", "MessageType", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "DataSource", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Landroidx/fragment/app/r;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "errorContentDataSource", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroidx/fragment/app/r;Landroidx/lifecycle/u;Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;Lcom/disney/wdpro/analytics/o;)V", "errorType", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "actionListener", "showBannerForMessageType", "(Lcom/disney/wdpro/ma/support/banner/BaseBannerMessageType;Lkotlin/jvm/functions/Function1;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "throwable", "(Lcom/disney/wdpro/ma/support/banner/BaseBannerMessageType;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "Landroidx/fragment/app/r;", "Landroidx/lifecycle/u;", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/analytics/o;", "Companion", "ma-banner_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BannerFactory<MessageType extends BaseBannerMessageType, DataSource extends BannerMessagesDataSource<MessageType>> {

    @NotNull
    private static final String ERROR_BANNER_TAG = "MaErrorBannerFactoryTag";

    @NotNull
    private final r activity;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DataSource errorContentDataSource;

    @NotNull
    private final u lifecycle;

    @Inject
    public BannerFactory(@BannerParentActivity @NotNull r rVar, @BannerOwnerLifecycle @NotNull u uVar, @NotNull DataSource datasource, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        Intrinsics.checkNotNullParameter(datasource, "errorContentDataSource");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.activity = rVar;
        this.lifecycle = uVar;
        this.errorContentDataSource = datasource;
        this.crashHelper = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showBannerForMessageType$default(BannerFactory bannerFactory, BaseBannerMessageType baseBannerMessageType, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        bannerFactory.showBannerForMessageType(baseBannerMessageType, function1);
    }

    @Deprecated(message = "Use the overload with the Throwable parameter for better logging", replaceWith = @ReplaceWith(expression = "showBannerForMessageType(errorType, throwable, actionListener)", imports = {}))
    public final void showBannerForMessageType(@NotNull MessageType errorType, @Nullable Function1<? super BannerAction, Unit> actionListener) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        showBannerForMessageType(errorType, null, actionListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showBannerForMessageType$default(BannerFactory bannerFactory, BaseBannerMessageType baseBannerMessageType, Throwable th, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        bannerFactory.showBannerForMessageType(baseBannerMessageType, th, function1);
    }

    public final void showBannerForMessageType(@NotNull MessageType errorType, @Nullable Throwable throwable, @Nullable final Function1<? super BannerAction, Unit> actionListener) {
        BannerContent bannerContent;
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        if (throwable != null) {
            throwable.getMessage();
            ExceptionsKt.stackTraceToString(throwable);
        }
        try {
            bannerContent = this.errorContentDataSource.getBannerContentForMessageType(errorType);
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
            bannerContent = new BannerContent(null, null);
        }
        String title = bannerContent.getTitle();
        String message = bannerContent.getMessage();
        if ((title == null || title.length() == 0) && (message == null || message.length() == 0)) {
            return;
        }
        Banner.dismissCurrentBanner();
        if (message == null || message.length() == 0) {
            message = title;
        }
        Banner.b bVarFrom = Banner.from(message, ERROR_BANNER_TAG, this.activity);
        if (title != null && title.length() != 0) {
            bVarFrom.C(title);
        }
        if (errorType.getWithRetry()) {
            bVarFrom.B();
        }
        if (actionListener != null) {
            bVarFrom.c(new p.d() { // from class: com.disney.wdpro.ma.support.banner.BannerFactory$showBannerForMessageType$2$1
                public void onErrorBannerDismiss(String tag) {
                    actionListener.invoke(new BannerAction.Dismiss(tag));
                }

                public void onErrorBannerRetry(String tag) {
                    actionListener.invoke(new BannerAction.Retry(tag));
                }
            });
        }
        bVarFrom.y();
        this.lifecycle.a(new BannerAutocloseObserver(this.activity, ERROR_BANNER_TAG));
    }
}
