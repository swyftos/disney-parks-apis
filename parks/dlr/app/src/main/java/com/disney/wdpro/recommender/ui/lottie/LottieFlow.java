package com.disney.wdpro.recommender.ui.lottie;

import android.animation.Animator;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import be.b0;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001AB5\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00142\b\b\u0002\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u001dJ\r\u0010 \u001a\u00020\u0014¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010!J\u0019\u0010$\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010+\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b+\u0010)J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b,\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00101R$\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0012098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00101R\u0016\u0010@\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00101R\u0016\u0010\u001e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00101¨\u0006B"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/LottieFlow;", "Landroid/animation/Animator$AnimatorListener;", "Lbe/b0;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "utils", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "Landroid/widget/TextView;", "placeholder", "", "pauseOnLoad", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;Lcom/airbnb/lottie/LottieAnimationView;Landroid/widget/TextView;Z)V", "isAccessibilityEnabled", "()Z", "", "anim", "", "addAnimation", "(Ljava/lang/String;)V", "", "anims", "addAnimations", "(Ljava/util/List;)V", "state", "setLoopLastAnimation", "(Z)V", "isVirtualQueueAnimation", "start", "pause", "()V", "clear", "result", "onResult", "(Ljava/lang/Throwable;)V", "Landroid/animation/Animator;", "animation", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/widget/TextView;", "Z", "Lcom/disney/wdpro/recommender/ui/lottie/LottieFlow$LottieFlowListener;", "listener", "Lcom/disney/wdpro/recommender/ui/lottie/LottieFlow$LottieFlowListener;", "getListener", "()Lcom/disney/wdpro/recommender/ui/lottie/LottieFlow$LottieFlowListener;", "setListener", "(Lcom/disney/wdpro/recommender/ui/lottie/LottieFlow$LottieFlowListener;)V", "", "animations", "Ljava/util/List;", "", "currentAnimation", "I", "loopLastAnimation", "hasStarted", "LottieFlowListener", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class LottieFlow implements Animator.AnimatorListener, b0<Throwable> {
    public static final int $stable = 8;

    @NotNull
    private final List<String> animations;

    @NotNull
    private final Context context;
    private int currentAnimation;
    private boolean hasStarted;
    private boolean isVirtualQueueAnimation;

    @Nullable
    private LottieFlowListener listener;
    private boolean loopLastAnimation;

    @NotNull
    private final LottieAnimationView lottieAnimationView;
    private final boolean pauseOnLoad;

    @Nullable
    private final TextView placeholder;

    @NotNull
    private final PicassoUtils utils;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/LottieFlow$LottieFlowListener;", "", "lottieLoadingFinished", "", "lottieLoadingFailed", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface LottieFlowListener {
        void lottieLoadingFailed();

        void lottieLoadingFinished();
    }

    public LottieFlow(@NotNull Context context, @NotNull PicassoUtils picassoUtils, @NotNull LottieAnimationView lottieAnimationView, @Nullable TextView textView, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(picassoUtils, "utils");
        Intrinsics.checkNotNullParameter(lottieAnimationView, "lottieAnimationView");
        this.context = context;
        this.utils = picassoUtils;
        this.lottieAnimationView = lottieAnimationView;
        this.placeholder = textView;
        this.pauseOnLoad = z;
        this.animations = new ArrayList();
    }

    private final boolean isAccessibilityEnabled() {
        Object systemService = this.context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public static /* synthetic */ void start$default(LottieFlow lottieFlow, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        lottieFlow.start(z);
    }

    public final void addAnimation(@NotNull String anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        this.animations.add(anim);
    }

    public final void addAnimations(@NotNull List<String> anims) {
        Intrinsics.checkNotNullParameter(anims, "anims");
        this.animations.addAll(anims);
    }

    public final void clear() {
        this.lottieAnimationView.l();
        this.lottieAnimationView.v();
        this.animations.clear();
        this.hasStarted = false;
    }

    @Nullable
    public final LottieFlowListener getListener() {
        return this.listener;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.loopLastAnimation && !isAccessibilityEnabled()) {
            this.lottieAnimationView.setRepeatCount(-1);
            this.lottieAnimationView.setRepeatMode(1);
            if (this.animations.size() > 0) {
                PicassoUtils picassoUtils = this.utils;
                List<String> list = this.animations;
                picassoUtils.loadLottieAnimation(list.get(list.size() - 1), this.lottieAnimationView, null, this, this, this.pauseOnLoad, this.isVirtualQueueAnimation);
                return;
            }
            return;
        }
        int i = this.currentAnimation + 1;
        this.currentAnimation = i;
        if (i >= this.animations.size()) {
            if (isAccessibilityEnabled()) {
                this.lottieAnimationView.t();
                return;
            }
            this.currentAnimation = 0;
        }
        if (this.animations.size() > 1 || this.loopLastAnimation) {
            this.utils.loadLottieAnimation(this.animations.get(this.currentAnimation), this.lottieAnimationView, null, this, this, this.pauseOnLoad, this.isVirtualQueueAnimation);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.hasStarted) {
            return;
        }
        LottieFlowListener lottieFlowListener = this.listener;
        if (lottieFlowListener != null) {
            lottieFlowListener.lottieLoadingFinished();
        }
        this.hasStarted = true;
    }

    public final void pause() {
        this.lottieAnimationView.l();
        this.hasStarted = false;
    }

    public final void setListener(@Nullable LottieFlowListener lottieFlowListener) {
        this.listener = lottieFlowListener;
    }

    public final void setLoopLastAnimation(boolean state) {
        this.loopLastAnimation = state;
    }

    public final void start(boolean isVirtualQueueAnimation) {
        if (this.animations.isEmpty()) {
            return;
        }
        this.currentAnimation = 0;
        this.lottieAnimationView.setRepeatCount(0);
        this.lottieAnimationView.setRepeatMode(1);
        this.hasStarted = false;
        this.isVirtualQueueAnimation = isVirtualQueueAnimation;
        this.utils.loadLottieAnimation(this.animations.get(this.currentAnimation), this.lottieAnimationView, this.placeholder, this, this, this.pauseOnLoad, isVirtualQueueAnimation);
    }

    public void onResult(@Nullable Throwable result) {
        LottieFlowListener lottieFlowListener = this.listener;
        if (lottieFlowListener != null) {
            lottieFlowListener.lottieLoadingFailed();
        }
    }

    public /* synthetic */ LottieFlow(Context context, PicassoUtils picassoUtils, LottieAnimationView lottieAnimationView, TextView textView, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, picassoUtils, lottieAnimationView, (i & 8) != 0 ? null : textView, (i & 16) != 0 ? false : z);
    }
}
