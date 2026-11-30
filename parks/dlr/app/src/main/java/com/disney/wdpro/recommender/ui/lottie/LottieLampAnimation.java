package com.disney.wdpro.recommender.ui.lottie;

import android.animation.ValueAnimator;
import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\"J\u0006\u0010$\u001a\u00020\"J\u0006\u0010%\u001a\u00020\"J\u0006\u0010&\u001a\u00020\"J\u0006\u0010'\u001a\u00020\"J\u0006\u0010(\u001a\u00020\"J\b\u0010)\u001a\u00020\"H\u0002J\u000e\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/LottieLampAnimation;", "Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimation;", "context", "Landroid/content/Context;", "lottieFile", "", "view", "Lcom/airbnb/lottie/LottieAnimationView;", "stateChangeListener", "Lcom/disney/wdpro/recommender/ui/lottie/OnLampStateChangeListener;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/airbnb/lottie/LottieAnimationView;Lcom/disney/wdpro/recommender/ui/lottie/OnLampStateChangeListener;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "getStateChangeListener", "()Lcom/disney/wdpro/recommender/ui/lottie/OnLampStateChangeListener;", "setStateChangeListener", "(Lcom/disney/wdpro/recommender/ui/lottie/OnLampStateChangeListener;)V", "state", "Lcom/disney/wdpro/recommender/ui/lottie/LampState;", "getState", "()Lcom/disney/wdpro/recommender/ui/lottie/LampState;", "setState", "(Lcom/disney/wdpro/recommender/ui/lottie/LampState;)V", "introStartFrame", "", "introEndFrame", "idleStartFrame", "idleEndFrame", "outroStartFrame", "outroEndFrame", "specialStartFrame", "specialEndFrame", "restart", "", "playOutro", "playIntro", "pause", "playIdle", "playSpecial", "addFrameListener", "frameListener", "setNewState", "newState", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class LottieLampAnimation extends LottieAnimation {
    public static final int $stable = 8;
    private final int idleEndFrame;
    private final int idleStartFrame;
    private final int introEndFrame;
    private final int introStartFrame;
    private final int outroEndFrame;
    private final int outroStartFrame;
    private final int specialEndFrame;
    private final int specialStartFrame;

    @NotNull
    private LampState state;

    @Nullable
    private OnLampStateChangeListener stateChangeListener;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LampState.values().length];
            try {
                iArr[LampState.INTRO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LampState.SPECIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LampState.OUTRO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieLampAnimation(@NotNull Context context, @NotNull String str, @NotNull LottieAnimationView lottieAnimationView, @Nullable OnLampStateChangeListener onLampStateChangeListener, @NotNull RecommenderThemer recommenderThemer) {
        super(context, str, lottieAnimationView, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "lottieFile");
        Intrinsics.checkNotNullParameter(lottieAnimationView, "view");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.stateChangeListener = onLampStateChangeListener;
        this.state = LampState.OTHER;
        this.introStartFrame = recommenderThemer.getInt(MerlinIntType.WelcomeCharacterIntroStartFrame);
        this.introEndFrame = recommenderThemer.getInt(MerlinIntType.WelcomeCharacterIntroEndFrame);
        this.idleStartFrame = recommenderThemer.getInt(MerlinIntType.WelcomeCharacterIdleStartFrame);
        this.idleEndFrame = recommenderThemer.getInt(MerlinIntType.WelcomeCharacterIdleEndFrame);
        this.outroStartFrame = recommenderThemer.getInt(MerlinIntType.WelcomeCharacterOutroStartFrame);
        this.outroEndFrame = recommenderThemer.getInt(MerlinIntType.WelcomeCharacterOutroEndFrame);
        this.specialStartFrame = recommenderThemer.getInt(MerlinIntType.WelcomeCharacterSpecialStartFrame);
        this.specialEndFrame = recommenderThemer.getInt(MerlinIntType.WelcomeCharacterSpecialEndFrame);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFrameListener$lambda$0(LottieLampAnimation lottieLampAnimation, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        lottieLampAnimation.frameListener();
    }

    private final void frameListener() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i == 1) {
            if (getView().getFrame() >= this.introEndFrame) {
                playIdle();
            }
        } else if (i == 2) {
            if (getView().getFrame() >= this.specialEndFrame) {
                playIdle();
            }
        } else if (i == 3 && getView().getFrame() >= this.outroEndFrame) {
            setNewState(LampState.OTHER);
        }
    }

    public final void addFrameListener() {
        getView().j(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.ui.lottie.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LottieLampAnimation.addFrameListener$lambda$0(this.a, valueAnimator);
            }
        });
    }

    @NotNull
    public final LampState getState() {
        return this.state;
    }

    @Nullable
    public final OnLampStateChangeListener getStateChangeListener() {
        return this.stateChangeListener;
    }

    public final void pause() {
        getView().B(this.idleStartFrame, this.idleEndFrame);
        getView().setRepeatCount(0);
        getView().u();
        setNewState(LampState.IDLE);
    }

    public final void playIdle() {
        getView().setSpeed(1.0f);
        setNewState(LampState.IDLE);
        getView().B(this.idleStartFrame, this.idleEndFrame);
        getView().u();
        getView().setRepeatCount(-1);
    }

    public final void playIntro() {
        getView().setFrame(this.introStartFrame);
        getView().setSpeed(1.0f);
        setNewState(LampState.INTRO);
        getView().B(this.introStartFrame, this.introEndFrame);
        getView().u();
        getView().setRepeatCount(-1);
    }

    public final void playOutro() {
        setNewState(LampState.OUTRO);
        getView().setSpeed(1.0f);
        getView().setFrame(this.outroStartFrame);
        getView().B(this.outroStartFrame, this.outroEndFrame);
        getView().setRepeatCount(0);
        getView().u();
    }

    public final void playSpecial() {
        getView().setSpeed(1.0f);
        setNewState(LampState.SPECIAL);
        getView().B(this.specialStartFrame, this.specialEndFrame);
        getView().u();
        getView().setRepeatCount(0);
    }

    public final void restart() {
        playIntro();
    }

    public final void setNewState(@NotNull LampState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (newState != this.state) {
            OnLampStateChangeListener onLampStateChangeListener = this.stateChangeListener;
            if (onLampStateChangeListener != null) {
                onLampStateChangeListener.onStateChanged(newState);
            }
            this.state = newState;
        }
    }

    public final void setState(@NotNull LampState lampState) {
        Intrinsics.checkNotNullParameter(lampState, "<set-?>");
        this.state = lampState;
    }

    public final void setStateChangeListener(@Nullable OnLampStateChangeListener onLampStateChangeListener) {
        this.stateChangeListener = onLampStateChangeListener;
    }
}
