package com.disney.wdpro.virtualqueue.ui.common;

import android.animation.Animator;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import be.b0;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001AB=\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0016¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001a\u00020\u0016¢\u0006\u0004\b#\u0010!J\u0019\u0010%\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b+\u0010*J\u0017\u0010,\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b,\u0010*J\u0017\u0010-\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b-\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00100R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00102R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00103R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00140;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00103R\u0016\u0010?\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00102R\u0016\u0010@\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00102¨\u0006B"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/LottieFlow;", "Landroid/animation/Animator$AnimatorListener;", "Lbe/b0;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "utils", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "Landroid/widget/TextView;", "placeholder", "", "pauseOnLoad", "", "progressState", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;Lcom/airbnb/lottie/LottieAnimationView;Landroid/widget/TextView;ZI)V", "isAccessibilityEnabled", "()Z", "", "anim", "", "addAnimation", "(Ljava/lang/String;)V", "", "anims", "addAnimations", "(Ljava/util/List;)V", "state", "setLoopLastAnimation", "(Z)V", TtmlNode.START, "()V", "pause", "clear", "result", "onResult", "(Ljava/lang/Throwable;)V", "Landroid/animation/Animator;", "animation", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/widget/TextView;", "Z", "I", "Lcom/disney/wdpro/virtualqueue/ui/common/LottieFlow$LottieFlowListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/wdpro/virtualqueue/ui/common/LottieFlow$LottieFlowListener;", "getListener", "()Lcom/disney/wdpro/virtualqueue/ui/common/LottieFlow$LottieFlowListener;", "setListener", "(Lcom/disney/wdpro/virtualqueue/ui/common/LottieFlow$LottieFlowListener;)V", "", "animations", "Ljava/util/List;", "currentAnimation", "loopLastAnimation", "hasStarted", "LottieFlowListener", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LottieFlow implements Animator.AnimatorListener, b0<Throwable> {
    public static final int $stable = 8;

    @NotNull
    private final List<String> animations;

    @NotNull
    private final Context context;
    private int currentAnimation;
    private boolean hasStarted;

    @Nullable
    private LottieFlowListener listener;
    private boolean loopLastAnimation;

    @NotNull
    private final LottieAnimationView lottieAnimationView;
    private final boolean pauseOnLoad;

    @Nullable
    private final TextView placeholder;
    private final int progressState;

    @NotNull
    private final PicassoUtils utils;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/LottieFlow$LottieFlowListener;", "", "lottieLoadingFinished", "", "lottieLoadingFailed", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface LottieFlowListener {
        void lottieLoadingFailed();

        void lottieLoadingFinished();
    }

    public LottieFlow(@NotNull Context context, @NotNull PicassoUtils picassoUtils, @NotNull LottieAnimationView lottieAnimationView, @Nullable TextView textView, boolean z, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(picassoUtils, "utils");
        Intrinsics.checkNotNullParameter(lottieAnimationView, "lottieAnimationView");
        this.context = context;
        this.utils = picassoUtils;
        this.lottieAnimationView = lottieAnimationView;
        this.placeholder = textView;
        this.pauseOnLoad = z;
        this.progressState = i;
        this.animations = new ArrayList();
    }

    private final boolean isAccessibilityEnabled() {
        Object systemService = this.context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAnimationEnd$lambda$0(LottieFlow lottieFlow, String str) {
        lottieFlow.utils.loadLottieAnimation(str, lottieFlow.lottieAnimationView, null, lottieFlow, lottieFlow, lottieFlow.pauseOnLoad);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAnimationEnd$lambda$1(LottieFlow lottieFlow, String str) {
        lottieFlow.utils.loadLottieAnimation(str, lottieFlow.lottieAnimationView, null, lottieFlow, lottieFlow, lottieFlow.pauseOnLoad);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAnimationRepeat$lambda$0$0(LottieFlow lottieFlow, String str) {
        lottieFlow.utils.loadLottieAnimation(str, lottieFlow.lottieAnimationView, null, lottieFlow, lottieFlow, lottieFlow.pauseOnLoad);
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
        this.lottieAnimationView.setRepeatCount(0);
        this.loopLastAnimation = false;
        this.animations.clear();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@NotNull Animator animation) {
        final String str;
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.loopLastAnimation && !isAccessibilityEnabled()) {
            this.lottieAnimationView.setRepeatCount(-1);
            this.lottieAnimationView.setRepeatMode(1);
            final String str2 = (String) CollectionsKt.lastOrNull(this.animations);
            if (str2 != null) {
                this.lottieAnimationView.post(new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        LottieFlow.onAnimationEnd$lambda$0(this.a, str2);
                    }
                });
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
        if ((this.animations.size() > 1 || this.loopLastAnimation) && (str = (String) CollectionsKt.getOrNull(this.animations, this.currentAnimation)) != null) {
            this.lottieAnimationView.post(new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.k
                @Override // java.lang.Runnable
                public final void run() {
                    LottieFlow.onAnimationEnd$lambda$1(this.a, str);
                }
            });
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.progressState == 5) {
            this.lottieAnimationView.v();
            this.lottieAnimationView.l();
            final String str = (String) CollectionsKt.lastOrNull(this.animations);
            if (str != null) {
                this.lottieAnimationView.setRepeatCount(-1);
                this.lottieAnimationView.setRepeatMode(1);
                this.lottieAnimationView.post(new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        LottieFlow.onAnimationRepeat$lambda$0$0(this.a, str);
                    }
                });
            }
        }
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
        this.lottieAnimationView.t();
        this.hasStarted = false;
    }

    public final void setListener(@Nullable LottieFlowListener lottieFlowListener) {
        this.listener = lottieFlowListener;
    }

    public final void setLoopLastAnimation(boolean state) {
        this.loopLastAnimation = state;
    }

    public final void start() {
        if (this.animations.isEmpty()) {
            return;
        }
        this.currentAnimation = 0;
        this.lottieAnimationView.setRepeatCount(0);
        this.lottieAnimationView.setRepeatMode(1);
        this.hasStarted = false;
        this.utils.loadLottieAnimation(this.animations.get(this.currentAnimation), this.lottieAnimationView, this.placeholder, this, this, this.pauseOnLoad);
    }

    public void onResult(@Nullable Throwable result) {
        LottieFlowListener lottieFlowListener = this.listener;
        if (lottieFlowListener != null) {
            lottieFlowListener.lottieLoadingFailed();
        }
    }

    public /* synthetic */ LottieFlow(Context context, PicassoUtils picassoUtils, LottieAnimationView lottieAnimationView, TextView textView, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, picassoUtils, lottieAnimationView, (i2 & 8) != 0 ? null : textView, (i2 & 16) != 0 ? false : z, i);
    }
}
