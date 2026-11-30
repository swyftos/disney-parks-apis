package com.disney.wdpro.recommender.ui.lottie;

import android.animation.ValueAnimator;
import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020%H\u0016J\u0006\u0010'\u001a\u00020%J\u0006\u0010(\u001a\u00020%J\u0006\u0010)\u001a\u00020%J\u0006\u0010*\u001a\u00020%J\u0006\u0010\u001b\u001a\u00020%J\u0006\u0010\u001c\u001a\u00020%J\u0006\u0010+\u001a\u00020%J\u0006\u0010,\u001a\u00020%J\b\u0010-\u001a\u00020%H\u0002J\u000e\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u00020\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00061"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/LottieProgressStarAnimation;", "Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimation;", "context", "Landroid/content/Context;", "lottieFile", "", "view", "Lcom/airbnb/lottie/LottieAnimationView;", "stateChangeListener", "Lcom/disney/wdpro/recommender/ui/lottie/OnStarStateChangeListener;", "position", "", "lottieAnimationInterface", "Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimationInterface;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/airbnb/lottie/LottieAnimationView;Lcom/disney/wdpro/recommender/ui/lottie/OnStarStateChangeListener;ILcom/disney/wdpro/recommender/ui/lottie/LottieAnimationInterface;)V", "getStateChangeListener", "()Lcom/disney/wdpro/recommender/ui/lottie/OnStarStateChangeListener;", "setStateChangeListener", "(Lcom/disney/wdpro/recommender/ui/lottie/OnStarStateChangeListener;)V", "getPosition", "()I", "activeStarIdleStart", "activeStarIdleEnd", "starIdleStart", "starIdleEnd", "activateStarStart", "extinguishStar", "moveForward", "totalFrames", "state", "Lcom/disney/wdpro/recommender/ui/lottie/StarState;", "getState", "()Lcom/disney/wdpro/recommender/ui/lottie/StarState;", "setState", "(Lcom/disney/wdpro/recommender/ui/lottie/StarState;)V", "start", "", "onLoaded", "activateStar", "idleActivate", "activeToPassive", "idleStar", "notActive", "addFrameListener", "frameListener", "setNewState", "newState", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@Instrumented
public final class LottieProgressStarAnimation extends LottieAnimation {
    private static int loadedPosition;
    private final int activateStarStart;
    private final int activeStarIdleEnd;
    private final int activeStarIdleStart;
    private final int extinguishStar;
    private final int moveForward;
    private final int position;
    private final int starIdleEnd;
    private final int starIdleStart;

    @NotNull
    private StarState state;

    @Nullable
    private OnStarStateChangeListener stateChangeListener;
    private int totalFrames;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/LottieProgressStarAnimation$Companion;", "", "<init>", "()V", "loadedPosition", "", "getLoadedPosition", "()I", "setLoadedPosition", "(I)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getLoadedPosition() {
            return LottieProgressStarAnimation.loadedPosition;
        }

        public final void setLoadedPosition(int i) {
            LottieProgressStarAnimation.loadedPosition = i;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StarState.values().length];
            try {
                iArr[StarState.ACTIVATE_STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StarState.MOVE_FORWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StarState.LARGE_TO_SMALL_TRANSITION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieProgressStarAnimation(@NotNull Context context, @NotNull String str, @NotNull LottieAnimationView lottieAnimationView, @Nullable OnStarStateChangeListener onStarStateChangeListener, int i, @NotNull LottieAnimationInterface lottieAnimationInterface) {
        super(context, str, lottieAnimationView, lottieAnimationInterface);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "lottieFile");
        Intrinsics.checkNotNullParameter(lottieAnimationView, "view");
        Intrinsics.checkNotNullParameter(lottieAnimationInterface, "lottieAnimationInterface");
        this.stateChangeListener = onStarStateChangeListener;
        this.position = i;
        this.activeStarIdleStart = getRecommenderThemer().getInt(MerlinIntType.BackgroundProgressActiveStarIdleStart);
        this.activeStarIdleEnd = getRecommenderThemer().getInt(MerlinIntType.BackgroundProgressActiveStarIdleEnd);
        this.starIdleStart = getRecommenderThemer().getInt(MerlinIntType.BackgroundProgressStarIdleStart);
        this.starIdleEnd = getRecommenderThemer().getInt(MerlinIntType.BackgroundProgressStarIdleEnd);
        this.activateStarStart = getRecommenderThemer().getInt(MerlinIntType.BackgroundProgressActivateStarStart);
        this.extinguishStar = getRecommenderThemer().getInt(MerlinIntType.BackgroundProgressExtinguishStar);
        this.moveForward = getRecommenderThemer().getInt(MerlinIntType.BackgroundProgressMoveForward);
        this.state = StarState.OTHER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFrameListener$lambda$0(LottieProgressStarAnimation lottieProgressStarAnimation, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        lottieProgressStarAnimation.frameListener();
    }

    private final void frameListener() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i == 1) {
            if (getView().getFrame() >= this.activateStarStart - 1) {
                idleActivate();
            }
        } else if (i == 2) {
            if (getView().getFrame() >= this.totalFrames) {
                activateStar();
            }
        } else if (i == 3 && getView().getFrame() >= this.starIdleStart) {
            LogInstrumentation.i("lottie", "idle it");
            idleStar();
        }
    }

    public final void activateStar() {
        LogInstrumentation.i("lottie", "activateStar");
        setNewState(StarState.ACTIVATE_STAR);
        getView().B(this.starIdleEnd, this.activateStarStart);
        getView().setRepeatCount(0);
        getView().u();
    }

    public final void activeToPassive() {
        LogInstrumentation.i("lottie", "activeToPassive");
        setNewState(StarState.LARGE_TO_SMALL_TRANSITION);
        getView().B(this.activeStarIdleEnd, this.starIdleStart);
        getView().u();
    }

    public final void addFrameListener() {
        getView().j(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.ui.lottie.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LottieProgressStarAnimation.addFrameListener$lambda$0(this.a, valueAnimator);
            }
        });
    }

    public final void extinguishStar() {
        LogInstrumentation.i("lottie", "extinguishStar");
        setNewState(StarState.EXTINGUISH);
        getView().B(this.extinguishStar, this.moveForward);
        getView().setRepeatCount(0);
        getView().u();
    }

    public final int getPosition() {
        return this.position;
    }

    @NotNull
    public final StarState getState() {
        return this.state;
    }

    @Nullable
    public final OnStarStateChangeListener getStateChangeListener() {
        return this.stateChangeListener;
    }

    public final void idleActivate() {
        LogInstrumentation.i("lottie", "idleActive");
        setNewState(StarState.ACTIVE_STAR_IDLE);
        getView().B(this.activeStarIdleStart, this.activeStarIdleEnd);
        getView().setRepeatCount(0);
        getView().u();
    }

    public final void idleStar() {
        LogInstrumentation.i("lottie", "idleStar");
        setNewState(StarState.STAR_IDLE);
        getView().B(this.starIdleStart, this.starIdleEnd);
        getView().setRepeatCount(-1);
        getView().u();
    }

    public final void moveForward() {
        LogInstrumentation.i("lottie", "moveForward");
        setNewState(StarState.MOVE_FORWARD);
        getView().B(this.extinguishStar, this.totalFrames);
        getView().u();
    }

    public final void notActive() {
        LogInstrumentation.i("lottie", "notActive");
        setNewState(StarState.INACTIVE);
        getView().setRepeatCount(0);
        LottieAnimationView view = getView();
        int i = this.starIdleEnd;
        view.B(i, i);
    }

    @Override // com.disney.wdpro.recommender.ui.lottie.LottieAnimation
    public void onLoaded() {
        LogInstrumentation.i("onLoaded", String.valueOf(this.position));
        super.onLoaded();
    }

    public final void setNewState(@NotNull StarState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (newState != this.state) {
            OnStarStateChangeListener onStarStateChangeListener = this.stateChangeListener;
            if (onStarStateChangeListener != null) {
                onStarStateChangeListener.onStateChanged(newState);
            }
            this.state = newState;
        }
    }

    public final void setState(@NotNull StarState starState) {
        Intrinsics.checkNotNullParameter(starState, "<set-?>");
        this.state = starState;
    }

    public final void setStateChangeListener(@Nullable OnStarStateChangeListener onStarStateChangeListener) {
        this.stateChangeListener = onStarStateChangeListener;
    }

    @Override // com.disney.wdpro.recommender.ui.lottie.LottieAnimation
    public void start() {
        super.start();
        this.totalFrames = (int) getView().getMaxFrame();
        getView().setSpeed(1.0f);
    }
}
