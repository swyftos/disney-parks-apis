package com.disney.wdpro.ma.das.ui.common.ui;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.das.ui.common.models.DasFullScreenLoaderConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import dagger.android.support.c;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b'\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u00072\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000eH\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008$X¤\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/common/ui/DasFragment;", "Ldagger/android/support/c;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Landroid/view/ViewGroup;", "rootView", _UrlKt.FRAGMENT_ENCODE_SET, "ensureOverlayAttached", "(Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "loaderConfig", "showLoadingScreen", "(Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;)V", "Lkotlin/Function0;", "onDismissed", "dismissLoadingScreen", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "snowballHeaderHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getSnowballHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setSnowballHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper", "(Lcom/disney/wdpro/analytics/o;)V", "Landroid/widget/FrameLayout;", "loaderOverlay", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loaderView", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroid/widget/TextView;", "loaderMessageView", "Landroid/widget/TextView;", _UrlKt.FRAGMENT_ENCODE_SET, "getScreenLoaderTag", "()Ljava/lang/String;", "screenLoaderTag", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DasFragment extends c implements MAViewAccessibilityExtensions {
    private static final long DISMISS_FADE_DELAY_MS = 200;
    private static final long DISMISS_FADE_DURATION_MS = 500;
    private static final float MESSAGE_BOTTOM_MARGIN_DP = 80.0f;
    private static final int OPAQUE_ALPHA = 255;
    private static final int TRANSLUCENT_ALPHA = 178;

    @Inject
    public o crashHelper;

    @Nullable
    private TextView loaderMessageView;

    @Nullable
    private FrameLayout loaderOverlay;

    @Nullable
    private VistaRadialLoader loaderView;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public MAHeaderHelper snowballHeaderHelper;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void dismissLoadingScreen$default(DasFragment dasFragment, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissLoadingScreen");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        dasFragment.dismissLoadingScreen(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismissLoadingScreen$lambda$0(VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout, Function0 function0) {
        vistaRadialLoader.stop();
        frameLayout.setVisibility(8);
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void ensureOverlayAttached(ViewGroup rootView) {
        if (this.loaderOverlay != null) {
            return;
        }
        Context context = rootView.getContext();
        int iApplyDimension = (int) TypedValue.applyDimension(1, MESSAGE_BOTTOM_MARGIN_DP, context.getResources().getDisplayMetrics());
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setClickable(true);
        frameLayout.setVisibility(8);
        Intrinsics.checkNotNull(context);
        View vistaRadialLoader = new VistaRadialLoader(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        vistaRadialLoader.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        TextView textView = new TextView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = iApplyDimension;
        textView.setLayoutParams(layoutParams);
        frameLayout.addView(vistaRadialLoader);
        frameLayout.addView(textView);
        vistaRadialLoader.i(new g("genie_loader.json", new i(_UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, (Integer) null, 4, (DefaultConstructorMarker) null), h.MEDIUM, f.STACKED, d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a(getScreenLoaderTag(), Reflection.getOrCreateKotlinClass(getClass()).getSimpleName(), t.c.MA, t.b.FULL, MapsKt.emptyMap()));
        rootView.addView(frameLayout);
        this.loaderOverlay = frameLayout;
        this.loaderView = vistaRadialLoader;
        this.loaderMessageView = textView;
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    protected final void dismissLoadingScreen(@Nullable final Function0<Unit> onDismissed) {
        final FrameLayout frameLayout = this.loaderOverlay;
        final VistaRadialLoader vistaRadialLoader = this.loaderView;
        if (frameLayout == null || vistaRadialLoader == null) {
            if (onDismissed != null) {
                onDismissed.invoke();
            }
        } else if (frameLayout.getVisibility() == 0) {
            frameLayout.animate().cancel();
            frameLayout.animate().alpha(0.0f).setStartDelay(DISMISS_FADE_DELAY_MS).setDuration(DISMISS_FADE_DURATION_MS).withEndAction(new Runnable() { // from class: com.disney.wdpro.ma.das.ui.common.ui.a
                @Override // java.lang.Runnable
                public final void run() {
                    DasFragment.dismissLoadingScreen$lambda$0(vistaRadialLoader, frameLayout, onDismissed);
                }
            }).start();
        } else {
            vistaRadialLoader.stop();
            if (onDismissed != null) {
                onDismissed.invoke();
            }
        }
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @NotNull
    public final o getCrashHelper() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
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

    @NotNull
    protected abstract String getScreenLoaderTag();

    @NotNull
    public final MAHeaderHelper getSnowballHeaderHelper() {
        MAHeaderHelper mAHeaderHelper = this.snowballHeaderHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeaderHelper");
        return null;
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public final void setCrashHelper(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public final void setRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    public final void setSnowballHeaderHelper(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.snowballHeaderHelper = mAHeaderHelper;
    }

    protected final void showLoadingScreen(@NotNull DasFullScreenLoaderConfig loaderConfig) {
        final VistaRadialLoader vistaRadialLoader;
        TextView textView;
        Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
        View view = getView();
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return;
        }
        ensureOverlayAttached(viewGroup);
        FrameLayout frameLayout = this.loaderOverlay;
        if (frameLayout == null || (vistaRadialLoader = this.loaderView) == null || (textView = this.loaderMessageView) == null) {
            return;
        }
        frameLayout.setBackgroundColor(Color.argb(loaderConfig.isTranslucent() ? TRANSLUCENT_ALPHA : OPAQUE_ALPHA, OPAQUE_ALPHA, OPAQUE_ALPHA, OPAQUE_ALPHA));
        textView.setText(loaderConfig.getMessage());
        frameLayout.setAlpha(1.0f);
        frameLayout.setVisibility(0);
        vistaRadialLoader.stop();
        vistaRadialLoader.post(new Runnable() { // from class: com.disney.wdpro.ma.das.ui.common.ui.b
            @Override // java.lang.Runnable
            public final void run() {
                vistaRadialLoader.u();
            }
        });
    }
}
