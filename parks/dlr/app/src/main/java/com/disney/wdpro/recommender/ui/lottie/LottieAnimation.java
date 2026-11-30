package com.disney.wdpro.recommender.ui.lottie;

import android.animation.Animator;
import android.content.Context;
import be.b0;
import be.j;
import be.v;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.r;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 72\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u000278B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJG\u0010\u0018\u001a\u00020\u001728\u0010\u0016\u001a4\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0019\u0010\u001f\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010\"J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimation;", "Landroid/animation/Animator$AnimatorListener;", "Lbe/b0;", "", "Landroid/content/Context;", "context", "", "lottieFile", "Lcom/airbnb/lottie/LottieAnimationView;", "view", "Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimationInterface;", "lottieAnimationInterface", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/airbnb/lottie/LottieAnimationView;Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimationInterface;)V", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimation$AnimationStateInfo;", "Lkotlin/ParameterName;", ServicesConstants.NAME, "state", "Landroid/animation/Animator;", "animation", "", "action", "", "addListener", "(Lkotlin/jvm/functions/Function2;)V", "clearListeners", "()V", "onLoaded", "start", "result", "onResult", "(Ljava/lang/Throwable;)V", "onAnimationCancel", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "Lcom/airbnb/lottie/LottieAnimationView;", "getView", "()Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimationInterface;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "isLoaded", "Z", "Companion", "AnimationStateInfo", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public class LottieAnimation implements Animator.AnimatorListener, b0<Throwable> {

    @NotNull
    private final Context context;
    private boolean isLoaded;

    @Nullable
    private final LottieAnimationInterface lottieAnimationInterface;

    @NotNull
    private final String lottieFile;

    @Inject
    public RecommenderThemer recommenderThemer;

    @NotNull
    private final LottieAnimationView view;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimation$AnimationStateInfo;", "", "<init>", "(Ljava/lang/String;I)V", "Start", "End", "Cancel", "Repeat", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum AnimationStateInfo {
        Start,
        End,
        Cancel,
        Repeat;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AnimationStateInfo> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012JY\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimation$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "filePath", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "", "pauseOnLoad", "Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimation;", "animation", "Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimationInterface;", "lottieAnimationInterface", "", "loadLottieAnimation", "(Landroid/content/Context;Ljava/lang/String;Lcom/airbnb/lottie/LottieAnimationView;ZLcom/disney/wdpro/recommender/ui/lottie/LottieAnimation;Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimationInterface;)V", "Landroid/animation/Animator$AnimatorListener;", "listener", "Lbe/b0;", "", "failureListener", "(Landroid/content/Context;Ljava/lang/String;Lcom/airbnb/lottie/LottieAnimationView;Landroid/animation/Animator$AnimatorListener;Lbe/b0;ZLcom/disney/wdpro/recommender/ui/lottie/LottieAnimation;Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimationInterface;)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void loadLottieAnimation$default(Companion companion, Context context, String str, LottieAnimationView lottieAnimationView, boolean z, LottieAnimation lottieAnimation, LottieAnimationInterface lottieAnimationInterface, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            companion.loadLottieAnimation(context, str, lottieAnimationView, z, lottieAnimation, lottieAnimationInterface);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void loadLottieAnimation$lambda$0(LottieAnimationView lottieAnimationView, Animator.AnimatorListener animatorListener, boolean z, LottieAnimation lottieAnimation, LottieAnimationInterface lottieAnimationInterface, j jVar) {
            lottieAnimationView.setComposition(jVar);
            if (animatorListener != null) {
                lottieAnimationView.i(animatorListener);
            }
            lottieAnimationView.u();
            if (z) {
                lottieAnimationView.setFrame(0);
                lottieAnimationView.t();
            }
            lottieAnimation.onLoaded();
            if (lottieAnimationInterface != null) {
                lottieAnimationInterface.onLoaded(lottieAnimation);
            }
        }

        public final void loadLottieAnimation(@NotNull Context context, @NotNull String filePath, @NotNull LottieAnimationView lottieView, boolean pauseOnLoad, @NotNull LottieAnimation animation, @Nullable LottieAnimationInterface lottieAnimationInterface) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(lottieView, "lottieView");
            Intrinsics.checkNotNullParameter(animation, "animation");
            loadLottieAnimation(context, filePath, lottieView, null, null, pauseOnLoad, animation, lottieAnimationInterface);
        }

        private Companion() {
        }

        public final void loadLottieAnimation(@NotNull Context context, @NotNull String filePath, @NotNull final LottieAnimationView lottieView, @Nullable final Animator.AnimatorListener listener, @Nullable b0<Throwable> failureListener, final boolean pauseOnLoad, @NotNull final LottieAnimation animation, @Nullable final LottieAnimationInterface lottieAnimationInterface) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(lottieView, "lottieView");
            Intrinsics.checkNotNullParameter(animation, "animation");
            r rVarJ = v.J(context, filePath);
            rVarJ.d(new b0() { // from class: com.disney.wdpro.recommender.ui.lottie.f
                public final void onResult(Object obj) {
                    LottieAnimation.Companion.loadLottieAnimation$lambda$0(lottieView, listener, pauseOnLoad, animation, lottieAnimationInterface, (j) obj);
                }
            });
            if (failureListener != null) {
                rVarJ.c(failureListener);
            }
        }
    }

    public LottieAnimation(@NotNull Context context, @NotNull String str, @NotNull LottieAnimationView lottieAnimationView, @Nullable LottieAnimationInterface lottieAnimationInterface) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "lottieFile");
        Intrinsics.checkNotNullParameter(lottieAnimationView, "view");
        this.context = context;
        this.lottieFile = str;
        this.view = lottieAnimationView;
        this.lottieAnimationInterface = lottieAnimationInterface;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    public final void addListener(@NotNull final Function2<? super AnimationStateInfo, ? super Animator, Boolean> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.view.i(new Animator.AnimatorListener() { // from class: com.disney.wdpro.recommender.ui.lottie.LottieAnimation.addListener.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (((Boolean) action.invoke(AnimationStateInfo.Cancel, animation)).booleanValue()) {
                    this.getView().w(this);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (((Boolean) action.invoke(AnimationStateInfo.End, animation)).booleanValue()) {
                    this.getView().w(this);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (((Boolean) action.invoke(AnimationStateInfo.Repeat, animation)).booleanValue()) {
                    this.getView().w(this);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (((Boolean) action.invoke(AnimationStateInfo.Start, animation)).booleanValue()) {
                    this.getView().w(this);
                }
            }
        });
    }

    public final void clearListeners() {
        this.view.v();
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    @NotNull
    public final LottieAnimationView getView() {
        return this.view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public void onLoaded() {
        this.isLoaded = true;
    }

    public void onResult(@Nullable Throwable result) {
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public void start() {
        this.view.setRepeatMode(1);
        INSTANCE.loadLottieAnimation(this.context, this.lottieFile, this.view, this, this, false, this, this.lottieAnimationInterface);
    }

    public /* synthetic */ LottieAnimation(Context context, String str, LottieAnimationView lottieAnimationView, LottieAnimationInterface lottieAnimationInterface, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, lottieAnimationView, (i & 8) != 0 ? null : lottieAnimationInterface);
    }
}
