package com.disney.wdpro.ma.orion.ui.common.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.ma_loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.ma.support.ma_loader.MAFullScreenLoaderConfig;
import com.disney.wdpro.ma.support.ma_loader.MALoaderExtensions;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\u0005J?\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R2\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020)0(j\u0002`*8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/ui/OrionFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "obtainLoaderOverlay", "()Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "", "onDestroyView", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "loaderConfig", "showLoading", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "dismissLoading", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "errorType", "", "goBackOnDismiss", "Lkotlin/Function0;", "retryTask", "", "throwable", "showErrorBanner", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;ZLkotlin/jvm/functions/Function0;Ljava/lang/Throwable;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "navHeaderHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getNavHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setNavHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$orion_ui_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFragment.kt\ncom/disney/wdpro/ma/orion/ui/common/ui/OrionFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
public abstract class OrionFragment extends Fragment implements MALoaderExtensions, MAViewAccessibilityExtensions, TraceFieldInterface {
    public static final int $stable = 8;
    public Trace _nr_trace;

    @Inject
    public BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory;

    @Inject
    public o crashHelper;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;

    @Inject
    public MAHeaderHelper navHeaderHelper;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    private final OrionVistaLoaderOverlay obtainLoaderOverlay() {
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            return orionVistaLoaderOverlay;
        }
        View view = getView();
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return null;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = new OrionVistaLoaderOverlay(contextRequireContext, null, 0, 6, null);
        orionVistaLoaderOverlay2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        orionVistaLoaderOverlay2.setVisibility(8);
        viewGroup.addView(orionVistaLoaderOverlay2);
        this.loaderOverlay = orionVistaLoaderOverlay2;
        return orionVistaLoaderOverlay2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit showErrorBanner$lambda$0(OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Function0 function0, boolean z, OrionFragment orionFragment, BannerAction bannerAction) throws NoWhenBranchMatchedException {
        r activity;
        Intrinsics.checkNotNullParameter(bannerAction, "bannerAction");
        if (bannerAction instanceof BannerAction.Retry) {
            if (orionFullScreenLoaderConfig != null) {
                orionFragment.showLoading(orionFullScreenLoaderConfig);
            }
            function0.invoke();
        } else {
            if (!(bannerAction instanceof BannerAction.Dismiss)) {
                throw new NoWhenBranchMatchedException();
            }
            if (z && (activity = orionFragment.getActivity()) != null) {
                activity.onBackPressed();
            }
        }
        return Unit.INSTANCE;
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissFullScreenLoader(@NotNull Fragment fragment) {
        super.dismissFullScreenLoader(fragment);
    }

    protected void dismissLoading() {
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissMAFullScreenLoader(@NotNull Fragment fragment) {
        super.dismissMAFullScreenLoader(fragment);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @NotNull
    public final BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> getBannerFactory$orion_ui_release() {
        BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final o getCrashHelper$orion_ui_release() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getNavHeaderHelper() {
        MAHeaderHelper mAHeaderHelper = this.navHeaderHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navHeaderHelper");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getRendererFactory() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    public void onDestroyView() {
        this.loaderOverlay = null;
        super.onDestroyView();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public final void setBannerFactory$orion_ui_release(@NotNull BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setCrashHelper$orion_ui_release(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public final void setNavHeaderHelper(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.navHeaderHelper = mAHeaderHelper;
    }

    public final void setRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    protected void showErrorBanner(@NotNull OrionErrors errorType, @Nullable final OrionFullScreenLoaderConfig loaderConfig, final boolean goBackOnDismiss, @NotNull final Function0<Unit> retryTask, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(retryTask, "retryTask");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        getBannerFactory$orion_ui_release().showBannerForMessageType(errorType, throwable, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.common.ui.a
            public final Object invoke(Object obj) {
                return OrionFragment.showErrorBanner$lambda$0(loaderConfig, retryTask, goBackOnDismiss, this, (BannerAction) obj);
            }
        });
    }

    @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showFullScreenLoader(@NotNull Fragment fragment, @NotNull FullScreenLoaderDialogFragment.Config config) {
        super.showFullScreenLoader(fragment, config);
    }

    protected void showLoading(@NotNull OrionFullScreenLoaderConfig loaderConfig) {
        Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        String loaderTag = loaderConfig.getLoaderTag();
        if (loaderTag.length() == 0) {
            loaderTag = (simpleName != null ? StringsKt.removeSuffix(simpleName, "Fragment") : null) + "Loader";
        }
        String str = loaderTag;
        OrionVistaLoaderOverlay orionVistaLoaderOverlayObtainLoaderOverlay = obtainLoaderOverlay();
        if (orionVistaLoaderOverlayObtainLoaderOverlay == null) {
            return;
        }
        OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlayObtainLoaderOverlay, str, simpleName, null, null, 12, null);
        orionVistaLoaderOverlayObtainLoaderOverlay.show(new TextWithAccessibility(loaderConfig.getMessage(), (String) null, 2, (DefaultConstructorMarker) null), loaderConfig.getElapsedLoadingMessage(), loaderConfig.getElapsedLoadingMessageThresholdInSeconds(), loaderConfig.isTranslucent());
    }

    @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showMAFullScreenLoader(@NotNull Fragment fragment, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
        super.showMAFullScreenLoader(fragment, mAFullScreenLoaderConfig);
    }

    @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissFullScreenLoader(@NotNull r rVar) {
        super.dismissFullScreenLoader(rVar);
    }

    @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissMAFullScreenLoader(@NotNull r rVar) {
        super.dismissMAFullScreenLoader(rVar);
    }

    @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showFullScreenLoader(@NotNull r rVar, @NotNull FullScreenLoaderDialogFragment.Config config) {
        super.showFullScreenLoader(rVar, config);
    }

    @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showMAFullScreenLoader(@NotNull r rVar, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
        super.showMAFullScreenLoader(rVar, mAFullScreenLoaderConfig);
    }
}
