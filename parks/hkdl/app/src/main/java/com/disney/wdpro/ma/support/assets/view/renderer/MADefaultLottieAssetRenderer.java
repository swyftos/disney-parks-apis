package com.disney.wdpro.ma.support.assets.view.renderer;

import android.content.Context;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.r;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.google.ar.core.ImageMetadata;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qm.n;
import ud.b0;
import ud.j;
import ud.v;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 02\u00020\u0001:\u000210B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010,R\u001e\u0010.\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MADefaultLottieAssetRenderer;", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MALottieAssetRenderer;", "Lqm/n;", "crashHelper", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "crossFadeAnimator", "<init>", "(Lqm/n;Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "lottieAsset", "Landroid/content/Context;", "context", "", "playLottieAnimation", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Landroid/content/Context;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MANetworkLottieAsset;", "networkLottieAsset", "processNetworkLottieAsset", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MANetworkLottieAsset;Landroid/content/Context;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "localLottieAsset", "processLocalLottieAsset", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;Landroid/content/Context;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "loopMode", "processLoopMode", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "Landroid/view/View;", "placeholderView", "drawAsset", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Lcom/airbnb/lottie/LottieAnimationView;Landroid/view/View;)V", "clearState", "()V", "Lqm/n;", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "Lud/b0;", "", "lottieFailureListener", "Lud/b0;", "Lud/j;", "lottieSuccessListener", "Landroid/view/View;", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/airbnb/lottie/r;", "compositionTask", "Lcom/airbnb/lottie/r;", "Companion", "UnableToRenderLottieAsset", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMALottieAssetRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MALottieAssetRenderer.kt\ncom/disney/wdpro/ma/support/assets/view/renderer/MADefaultLottieAssetRenderer\n+ 2 NullabilityExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/NullabilityExtensionsKt\n*L\n1#1,112:1\n5#2:113\n*S KotlinDebug\n*F\n+ 1 MALottieAssetRenderer.kt\ncom/disney/wdpro/ma/support/assets/view/renderer/MADefaultLottieAssetRenderer\n*L\n48#1:113\n*E\n"})
public final class MADefaultLottieAssetRenderer implements MALottieAssetRenderer {
    public static final int REPEAT_ONCE = 1;
    private r<j> compositionTask;
    private final n crashHelper;
    private final MACrossFadeAnimator crossFadeAnimator;
    private LottieAnimationView lottieAnimationView;
    private final b0<Throwable> lottieFailureListener;
    private final b0<j> lottieSuccessListener;
    private View placeholderView;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MADefaultLottieAssetRenderer$UnableToRenderLottieAsset;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public static final class UnableToRenderLottieAsset extends Exception {
        public UnableToRenderLottieAsset(String str) {
            super(str);
        }
    }

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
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
    public MADefaultLottieAssetRenderer(n nVar, MACrossFadeAnimator mACrossFadeAnimator) {
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mACrossFadeAnimator, "crossFadeAnimator");
        this.crashHelper = nVar;
        this.crossFadeAnimator = mACrossFadeAnimator;
        this.lottieFailureListener = new b0() { // from class: com.disney.wdpro.ma.support.assets.view.renderer.a
            public final void onResult(Object obj) {
                MADefaultLottieAssetRenderer.lottieFailureListener$lambda$0(this.a, (Throwable) obj);
            }
        };
        this.lottieSuccessListener = new b0() { // from class: com.disney.wdpro.ma.support.assets.view.renderer.b
            public final void onResult(Object obj) {
                MADefaultLottieAssetRenderer.lottieSuccessListener$lambda$0(this.a, (j) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lottieFailureListener$lambda$0(MADefaultLottieAssetRenderer mADefaultLottieAssetRenderer, Throwable th) {
        mADefaultLottieAssetRenderer.crashHelper.recordHandledException(new UnableToRenderLottieAsset(th.getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lottieSuccessListener$lambda$0(MADefaultLottieAssetRenderer mADefaultLottieAssetRenderer, j jVar) {
        LottieAnimationView lottieAnimationView = mADefaultLottieAssetRenderer.lottieAnimationView;
        View view = mADefaultLottieAssetRenderer.placeholderView;
        if (lottieAnimationView == null || view == null) {
            return;
        }
        MACrossFadeAnimator.crossFade$default(mADefaultLottieAssetRenderer.crossFadeAnimator, lottieAnimationView, view, 0L, (Function0) null, 12, (Object) null);
        lottieAnimationView.setComposition(jVar);
        lottieAnimationView.t();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void playLottieAnimation(MAAssetType.MALottieAsset lottieAsset, Context context) throws NoWhenBranchMatchedException {
        if (lottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
            processNetworkLottieAsset((MAAssetType.MALottieAsset.MANetworkLottieAsset) lottieAsset, context);
        } else {
            if (!(lottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset)) {
                throw new NoWhenBranchMatchedException();
            }
            processLocalLottieAsset((MAAssetType.MALottieAsset.MALocalLottieAsset) lottieAsset, context);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processLocalLottieAsset(MAAssetType.MALottieAsset.MALocalLottieAsset localLottieAsset, Context context) throws NoWhenBranchMatchedException {
        processLoopMode(localLottieAsset.getLoopMode());
        this.compositionTask = v.F(context, localLottieAsset.getResourceId()).c(this.lottieFailureListener).d(this.lottieSuccessListener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processLoopMode(MAAssetType.MAVideoLoopMode loopMode) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[loopMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            LottieAnimationView lottieAnimationView = this.lottieAnimationView;
            if (lottieAnimationView != null) {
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
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setRepeatMode(1);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processNetworkLottieAsset(MAAssetType.MALottieAsset.MANetworkLottieAsset networkLottieAsset, Context context) throws NoWhenBranchMatchedException {
        processLoopMode(networkLottieAsset.getLoopMode());
        this.compositionTask = v.J(context, networkLottieAsset.getUrl()).c(this.lottieFailureListener).d(this.lottieSuccessListener);
    }

    @Override // com.disney.wdpro.ma.support.assets.view.renderer.MALottieAssetRenderer
    public void clearState() {
        r<j> rVar = this.compositionTask;
        if (rVar != null) {
            rVar.j(this.lottieFailureListener);
        }
        r<j> rVar2 = this.compositionTask;
        if (rVar2 != null) {
            rVar2.k(this.lottieSuccessListener);
        }
        LottieAnimationView lottieAnimationView = this.lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.u();
        }
        LottieAnimationView lottieAnimationView2 = this.lottieAnimationView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.k();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.support.assets.view.renderer.MALottieAssetRenderer
    public void drawAsset(MAAssetType.MALottieAsset lottieAsset, LottieAnimationView lottieAnimationView, View placeholderView) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(lottieAsset, "lottieAsset");
        Intrinsics.checkNotNullParameter(lottieAnimationView, "lottieAnimationView");
        Intrinsics.checkNotNullParameter(placeholderView, "placeholderView");
        this.lottieAnimationView = lottieAnimationView;
        this.placeholderView = placeholderView;
        Context context = lottieAnimationView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        playLottieAnimation(lottieAsset, context);
    }
}
