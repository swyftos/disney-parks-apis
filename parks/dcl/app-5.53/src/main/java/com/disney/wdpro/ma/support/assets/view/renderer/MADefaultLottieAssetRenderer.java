package com.disney.wdpro.ma.support.assets.view.renderer;

import android.content.Context;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MALottieAssetRenderer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0002#$B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0018\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MADefaultLottieAssetRenderer;", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MALottieAssetRenderer;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "crossFadeAnimator", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "(Lcom/disney/wdpro/analytics/CrashHelper;Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;)V", "compositionTask", "Lcom/airbnb/lottie/LottieTask;", "Lcom/airbnb/lottie/LottieComposition;", "lottieAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieFailureListener", "Lcom/airbnb/lottie/LottieListener;", "", "lottieSuccessListener", "placeholderView", "Landroid/view/View;", "clearState", "", "drawAsset", "lottieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "playLottieAnimation", "context", "Landroid/content/Context;", "processLocalLottieAsset", "localLottieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "processLoopMode", "loopMode", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "processNetworkLottieAsset", "networkLottieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MANetworkLottieAsset;", "Companion", "UnableToRenderLottieAsset", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMALottieAssetRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MALottieAssetRenderer.kt\ncom/disney/wdpro/ma/support/assets/view/renderer/MADefaultLottieAssetRenderer\n+ 2 NullabilityExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/NullabilityExtensionsKt\n*L\n1#1,112:1\n5#2:113\n*S KotlinDebug\n*F\n+ 1 MALottieAssetRenderer.kt\ncom/disney/wdpro/ma/support/assets/view/renderer/MADefaultLottieAssetRenderer\n*L\n48#1:113\n*E\n"})
public final class MADefaultLottieAssetRenderer implements MALottieAssetRenderer {
    private LottieTask<LottieComposition> compositionTask;
    private final CrashHelper crashHelper;
    private final MACrossFadeAnimator crossFadeAnimator;
    private LottieAnimationView lottieAnimationView;
    private final LottieListener<Throwable> lottieFailureListener;
    private final LottieListener<LottieComposition> lottieSuccessListener;
    private View placeholderView;

    /* JADX INFO: compiled from: MALottieAssetRenderer.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAAssetType.MAVideoLoopMode.values().length];
            try {
                iArr[MAAssetType.MAVideoLoopMode.LOOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAAssetType.MAVideoLoopMode.ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public MADefaultLottieAssetRenderer(CrashHelper crashHelper, MACrossFadeAnimator crossFadeAnimator) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(crossFadeAnimator, "crossFadeAnimator");
        this.crashHelper = crashHelper;
        this.crossFadeAnimator = crossFadeAnimator;
        this.lottieFailureListener = new LottieListener() { // from class: com.disney.wdpro.ma.support.assets.view.renderer.MADefaultLottieAssetRenderer$$ExternalSyntheticLambda0
            public final void onResult(Object obj) {
                MADefaultLottieAssetRenderer.lottieFailureListener$lambda$0(this.f$0, (Throwable) obj);
            }
        };
        this.lottieSuccessListener = new LottieListener() { // from class: com.disney.wdpro.ma.support.assets.view.renderer.MADefaultLottieAssetRenderer$$ExternalSyntheticLambda1
            public final void onResult(Object obj) {
                MADefaultLottieAssetRenderer.lottieSuccessListener$lambda$2(this.f$0, (LottieComposition) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lottieFailureListener$lambda$0(MADefaultLottieAssetRenderer this$0, Throwable th) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.crashHelper.recordHandledException(new UnableToRenderLottieAsset(th.getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lottieSuccessListener$lambda$2(MADefaultLottieAssetRenderer this$0, LottieComposition lottieComposition) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LottieAnimationView lottieAnimationView = this$0.lottieAnimationView;
        View view = this$0.placeholderView;
        if (lottieAnimationView == null || view == null) {
            return;
        }
        MACrossFadeAnimator.crossFade$default(this$0.crossFadeAnimator, lottieAnimationView, view, 0L, null, 12, null);
        lottieAnimationView.setComposition(lottieComposition);
        lottieAnimationView.playAnimation();
    }

    @Override // com.disney.wdpro.ma.support.assets.view.renderer.MALottieAssetRenderer
    public void drawAsset(MAAssetType.MALottieAsset lottieAsset, LottieAnimationView lottieAnimationView, View placeholderView) {
        Intrinsics.checkNotNullParameter(lottieAsset, "lottieAsset");
        Intrinsics.checkNotNullParameter(lottieAnimationView, "lottieAnimationView");
        Intrinsics.checkNotNullParameter(placeholderView, "placeholderView");
        this.lottieAnimationView = lottieAnimationView;
        this.placeholderView = placeholderView;
        Context context = lottieAnimationView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "lottieAnimationView.context");
        playLottieAnimation(lottieAsset, context);
    }

    private final void playLottieAnimation(MAAssetType.MALottieAsset lottieAsset, Context context) {
        if (lottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
            processNetworkLottieAsset((MAAssetType.MALottieAsset.MANetworkLottieAsset) lottieAsset, context);
        } else if (lottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
            processLocalLottieAsset((MAAssetType.MALottieAsset.MALocalLottieAsset) lottieAsset, context);
        }
    }

    private final void processNetworkLottieAsset(MAAssetType.MALottieAsset.MANetworkLottieAsset networkLottieAsset, Context context) {
        processLoopMode(networkLottieAsset.getLoopMode());
        this.compositionTask = LottieCompositionFactory.fromUrl(context, networkLottieAsset.getUrl()).addFailureListener(this.lottieFailureListener).addListener(this.lottieSuccessListener);
    }

    private final void processLocalLottieAsset(MAAssetType.MALottieAsset.MALocalLottieAsset localLottieAsset, Context context) {
        processLoopMode(localLottieAsset.getLoopMode());
        this.compositionTask = LottieCompositionFactory.fromRawRes(context, localLottieAsset.getResourceId()).addFailureListener(this.lottieFailureListener).addListener(this.lottieSuccessListener);
    }

    private final void processLoopMode(MAAssetType.MAVideoLoopMode loopMode) {
        LottieAnimationView lottieAnimationView;
        int i = WhenMappings.$EnumSwitchMapping$0[loopMode.ordinal()];
        if (i != 1) {
            if (i == 2 && (lottieAnimationView = this.lottieAnimationView) != null) {
                lottieAnimationView.setRepeatCount(1);
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView2 = this.lottieAnimationView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setRepeatCount(-1);
        }
        LottieAnimationView lottieAnimationView3 = this.lottieAnimationView;
        if (lottieAnimationView3 == null) {
            return;
        }
        lottieAnimationView3.setRepeatMode(1);
    }

    @Override // com.disney.wdpro.ma.support.assets.view.renderer.MALottieAssetRenderer
    public void clearState() {
        LottieTask<LottieComposition> lottieTask = this.compositionTask;
        if (lottieTask != null) {
            lottieTask.removeFailureListener(this.lottieFailureListener);
        }
        LottieTask<LottieComposition> lottieTask2 = this.compositionTask;
        if (lottieTask2 != null) {
            lottieTask2.removeListener(this.lottieSuccessListener);
        }
        LottieAnimationView lottieAnimationView = this.lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.removeAllAnimatorListeners();
        }
        LottieAnimationView lottieAnimationView2 = this.lottieAnimationView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.cancelAnimation();
        }
    }

    /* JADX INFO: compiled from: MALottieAssetRenderer.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MADefaultLottieAssetRenderer$UnableToRenderLottieAsset;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "(Ljava/lang/String;)V", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class UnableToRenderLottieAsset extends Exception {
        public UnableToRenderLottieAsset(String str) {
            super(str);
        }
    }
}
