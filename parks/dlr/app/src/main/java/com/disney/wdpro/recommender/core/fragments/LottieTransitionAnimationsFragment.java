package com.disney.wdpro.recommender.core.fragments;

import android.animation.Animator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.databinding.LottieProgressStarBinding;
import com.disney.wdpro.recommender.databinding.LottieTransitionAnimationsFragmentBinding;
import com.disney.wdpro.recommender.databinding.ProgressStarbarBinding;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.ui.lottie.LampState;
import com.disney.wdpro.recommender.ui.lottie.LottieAnimation;
import com.disney.wdpro.recommender.ui.lottie.LottieAnimationInterface;
import com.disney.wdpro.recommender.ui.lottie.LottieLampAnimation;
import com.disney.wdpro.recommender.ui.lottie.LottieProgressStarAnimation;
import com.disney.wdpro.recommender.ui.lottie.OnLampStateChangeListener;
import com.disney.wdpro.recommender.ui.lottie.OnStarStateChangeListener;
import com.disney.wdpro.recommender.ui.lottie.StarLoader;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 W2\u00020\u0001:\u0001WB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\bJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0003J\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\u0003J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u0003J\r\u0010'\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u0003J\r\u0010(\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u0003J\r\u0010)\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\u0003J\r\u0010*\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u0003R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R$\u00103\u001a\u0012\u0012\u0004\u0012\u00020100j\b\u0012\u0004\u0012\u000201`28\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\"\u0010P\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010L\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010\bR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006X"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "<init>", "()V", "", "currentPosition", "", "initializeStarLoader", "(I)V", "updateAccessibility", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "totalSteps", "updateTotalProgressSteps", "(II)V", RecommenderThemerConstants.INDEX, "setProgStar", "playIntro", "Lcom/disney/wdpro/recommender/ui/lottie/OnLampStateChangeListener;", "stateChangeListener", "playOutro", "(Lcom/disney/wdpro/recommender/ui/lottie/OnLampStateChangeListener;)V", "clearListener", "playIdle", "playSpecial", "pauseCharacter", "showLamp", "hideLamp", "Lcom/disney/wdpro/recommender/ui/lottie/LottieLampAnimation;", "lampAnimation", "Lcom/disney/wdpro/recommender/ui/lottie/LottieLampAnimation;", "lampListener", "Lcom/disney/wdpro/recommender/ui/lottie/OnLampStateChangeListener;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/recommender/ui/lottie/LottieProgressStarAnimation;", "Lkotlin/collections/ArrayList;", "starAnims", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/recommender/databinding/LottieTransitionAnimationsFragmentBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/LottieTransitionAnimationsFragmentBinding;", "binding", "Lcom/disney/wdpro/recommender/databinding/ProgressStarbarBinding;", "progressStarbarBinding$delegate", "getProgressStarbarBinding", "()Lcom/disney/wdpro/recommender/databinding/ProgressStarbarBinding;", "progressStarbarBinding", "Lcom/disney/wdpro/recommender/databinding/LottieProgressStarBinding;", "progressStarBinding$delegate", "getProgressStarBinding", "()Lcom/disney/wdpro/recommender/databinding/LottieProgressStarBinding;", "progressStarBinding", "Lcom/airbnb/lottie/LottieAnimationView;", "progressStar", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/disney/wdpro/recommender/ui/lottie/StarLoader;", "starLoader", "Lcom/disney/wdpro/recommender/ui/lottie/StarLoader;", "currentPositionIndex", "I", "Lj4/f;", "progressAnimatorSet", "Lj4/f;", "numProgStars", "getNumProgStars", "()I", "setNumProgStars", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", RecommenderConstants.ENTRY_POINT, "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LottieTransitionAnimationsFragment extends RecommenderBaseFragment {
    private int currentPositionIndex;

    @Nullable
    private RecommenderEntryPoint entryPoint;

    @Nullable
    private LottieLampAnimation lampAnimation;

    @Nullable
    private OnLampStateChangeListener lampListener;

    @Nullable
    private j4.f progressAnimatorSet;
    private LottieAnimationView progressStar;
    private StarLoader starLoader;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(LottieTransitionAnimationsFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/LottieTransitionAnimationsFragmentBinding;", 0)), Reflection.property1(new PropertyReference1Impl(LottieTransitionAnimationsFragment.class, "progressStarbarBinding", "getProgressStarbarBinding()Lcom/disney/wdpro/recommender/databinding/ProgressStarbarBinding;", 0)), Reflection.property1(new PropertyReference1Impl(LottieTransitionAnimationsFragment.class, "progressStarBinding", "getProgressStarBinding()Lcom/disney/wdpro/recommender/databinding/LottieProgressStarBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final ArrayList<LottieProgressStarAnimation> starAnims = new ArrayList<>();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, LottieTransitionAnimationsFragment$binding$2.INSTANCE);

    /* JADX INFO: renamed from: progressStarbarBinding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate progressStarbarBinding = FragmentViewBindingDelegateKt.viewBinding(this, LottieTransitionAnimationsFragment$progressStarbarBinding$2.INSTANCE);

    /* JADX INFO: renamed from: progressStarBinding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate progressStarBinding = FragmentViewBindingDelegateKt.viewBinding(this, LottieTransitionAnimationsFragment$progressStarBinding$2.INSTANCE);
    private int numProgStars = 5;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;", "args", "Landroid/os/Bundle;", RecommenderConstants.ENTRY_POINT, "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ LottieTransitionAnimationsFragment newInstance$default(Companion companion, Bundle bundle, RecommenderEntryPoint recommenderEntryPoint, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle, recommenderEntryPoint);
        }

        @NotNull
        public final LottieTransitionAnimationsFragment newInstance(@Nullable Bundle args, @NotNull RecommenderEntryPoint entryPoint) {
            Intrinsics.checkNotNullParameter(entryPoint, RecommenderConstants.ENTRY_POINT);
            LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = new LottieTransitionAnimationsFragment();
            if (args == null) {
                args = new Bundle();
            }
            args.putString(RecommenderConstants.ENTRY_POINT, entryPoint.name());
            lottieTransitionAnimationsFragment.setArguments(args);
            return lottieTransitionAnimationsFragment;
        }

        private Companion() {
        }
    }

    private final LottieTransitionAnimationsFragmentBinding getBinding() {
        return (LottieTransitionAnimationsFragmentBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final LottieProgressStarBinding getProgressStarBinding() {
        return (LottieProgressStarBinding) this.progressStarBinding.getValue((Fragment) this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProgressStarbarBinding getProgressStarbarBinding() {
        return (ProgressStarbarBinding) this.progressStarbarBinding.getValue((Fragment) this, $$delegatedProperties[1]);
    }

    private final void initializeStarLoader(int currentPosition) {
        this.currentPositionIndex = currentPosition;
        StarLoader starLoader = this.starLoader;
        if (starLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("starLoader");
            starLoader = null;
        }
        starLoader.load();
        LottieProgressStarAnimation lottieProgressStarAnimation = (LottieProgressStarAnimation) CollectionsKt.firstOrNull(this.starAnims);
        if (currentPosition == 0) {
            if (lottieProgressStarAnimation != null) {
                lottieProgressStarAnimation.addListener(new Function2() { // from class: com.disney.wdpro.recommender.core.fragments.h2
                    public final Object invoke(Object obj, Object obj2) {
                        return Boolean.valueOf(LottieTransitionAnimationsFragment.initializeStarLoader$lambda$0((LottieAnimation.AnimationStateInfo) obj, (Animator) obj2));
                    }
                });
            }
            if (lottieProgressStarAnimation != null) {
                lottieProgressStarAnimation.idleActivate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initializeStarLoader$lambda$0(LottieAnimation.AnimationStateInfo animationStateInfo, Animator animator) {
        Intrinsics.checkNotNullParameter(animationStateInfo, "state");
        return animationStateInfo == LottieAnimation.AnimationStateInfo.End;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setProgStar$lambda$0(j4.w wVar, MotionLayout motionLayout, j4.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        Object objF = wVar.F();
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.Float");
        motionLayout.setProgress(((Float) objF).floatValue());
    }

    private final void updateAccessibility() {
        com.disney.wdpro.support.util.b.z(getProgressStarbarBinding().innerContainer, new String[]{getRecommenderThemer().getString(MerlinStringType.BackgroundProgressControlAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderThemerConstants.CURRENT, Integer.valueOf(this.currentPositionIndex + 1)), TuplesKt.to(RecommenderThemerConstants.TOTAL, Integer.valueOf(this.numProgStars))}))});
    }

    public static /* synthetic */ void updateTotalProgressSteps$default(LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        lottieTransitionAnimationsFragment.updateTotalProgressSteps(i, i2);
    }

    public final void clearListener() {
        LottieLampAnimation lottieLampAnimation = this.lampAnimation;
        if (lottieLampAnimation != null) {
            lottieLampAnimation.setStateChangeListener((OnLampStateChangeListener) null);
        }
    }

    public final int getNumProgStars() {
        return this.numProgStars;
    }

    public final void hideLamp() {
        LottieAnimationView view;
        LottieAnimationView view2;
        LottieLampAnimation lottieLampAnimation = this.lampAnimation;
        if (lottieLampAnimation != null && (view2 = lottieLampAnimation.getView()) != null) {
            view2.t();
        }
        LottieLampAnimation lottieLampAnimation2 = this.lampAnimation;
        if (lottieLampAnimation2 == null || (view = lottieLampAnimation2.getView()) == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LottieProgressStarAnimation.Companion.setLoadedPosition(0);
        View viewInflate = inflater.inflate(R.layout.lottie_transition_animations_fragment, container, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            RecommenderEntryPoint recommenderEntryPoint = RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded;
            String string = arguments.getString(RecommenderConstants.ENTRY_POINT, recommenderEntryPoint.toString());
            if (string == null) {
                string = recommenderEntryPoint.toString();
            }
            this.entryPoint = RecommenderEntryPoint.valueOf(string);
        }
        return viewInflate;
    }

    public void onDestroyView() {
        LottieAnimationView view;
        j4.f fVar = this.progressAnimatorSet;
        if (fVar != null) {
            fVar.o();
        }
        j4.f fVar2 = this.progressAnimatorSet;
        if (fVar2 != null) {
            fVar2.cancel();
        }
        this.progressAnimatorSet = null;
        LottieLampAnimation lottieLampAnimation = this.lampAnimation;
        if (lottieLampAnimation != null && (view = lottieLampAnimation.getView()) != null) {
            view.l();
        }
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        LottieAnimationInterface lottieAnimationInterface;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LottieAnimationView lottieAnimationView = getProgressStarBinding().lottieProgressStar;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "lottieProgressStar");
        this.progressStar = lottieAnimationView;
        this.starLoader = new StarLoader();
        androidx.fragment.app.r activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        String lottieUrl = getRecommenderThemer().getLottieUrl(getRecommenderThemer().getString(MerlinStringType.BackgroundProgressControlCombinedStarAnimationUrl));
        LottieAnimationView lottieAnimationView2 = this.progressStar;
        StarLoader starLoader = null;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressStar");
            lottieAnimationView2 = null;
        }
        LottieAnimationInterface lottieAnimationInterface2 = this.starLoader;
        if (lottieAnimationInterface2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("starLoader");
            lottieAnimationInterface = null;
        } else {
            lottieAnimationInterface = lottieAnimationInterface2;
        }
        this.starAnims.add(new LottieProgressStarAnimation(activity, lottieUrl, lottieAnimationView2, (OnStarStateChangeListener) null, 0, lottieAnimationInterface));
        StarLoader starLoader2 = this.starLoader;
        if (starLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("starLoader");
        } else {
            starLoader = starLoader2;
        }
        starLoader.setLottieAnimations(this.starAnims);
        androidx.fragment.app.r activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.content.Context");
        String lottieUrl2 = getRecommenderThemer().getLottieUrl(getRecommenderThemer().getString(MerlinStringType.WelcomeCharacterAnimationUrl));
        LottieAnimationView lottieAnimationView3 = getBinding().animationView;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView3, "animationView");
        LottieLampAnimation lottieLampAnimation = new LottieLampAnimation(activity2, lottieUrl2, lottieAnimationView3, this.lampListener, getRecommenderThemer());
        this.lampAnimation = lottieLampAnimation;
        if (this.entryPoint != RecommenderEntryPoint.Onboarding_ParkHopper) {
            lottieLampAnimation.start();
            LottieLampAnimation lottieLampAnimation2 = this.lampAnimation;
            if (lottieLampAnimation2 != null) {
                lottieLampAnimation2.addFrameListener();
            }
            LottieLampAnimation lottieLampAnimation3 = this.lampAnimation;
            if (lottieLampAnimation3 != null) {
                lottieLampAnimation3.setNewState(LampState.INTRO);
            }
        }
        if (savedInstanceState != null) {
            getBinding().animationView.setVisibility(8);
        }
    }

    public final void pauseCharacter() {
        LottieLampAnimation lottieLampAnimation = this.lampAnimation;
        if (lottieLampAnimation != null) {
            lottieLampAnimation.pause();
        }
    }

    public final void playIdle() {
        LottieLampAnimation lottieLampAnimation = this.lampAnimation;
        if (lottieLampAnimation != null) {
            lottieLampAnimation.playIdle();
        }
    }

    public final void playIntro() {
        LottieLampAnimation lottieLampAnimation = this.lampAnimation;
        if (lottieLampAnimation != null) {
            lottieLampAnimation.restart();
        }
    }

    public final void playOutro(@NotNull OnLampStateChangeListener stateChangeListener) {
        Intrinsics.checkNotNullParameter(stateChangeListener, "stateChangeListener");
        LottieLampAnimation lottieLampAnimation = this.lampAnimation;
        if (lottieLampAnimation != null) {
            lottieLampAnimation.setStateChangeListener(stateChangeListener);
        }
        LottieLampAnimation lottieLampAnimation2 = this.lampAnimation;
        if (lottieLampAnimation2 != null) {
            lottieLampAnimation2.playOutro();
        }
    }

    public final void playSpecial() {
        LottieLampAnimation lottieLampAnimation = this.lampAnimation;
        if (lottieLampAnimation != null) {
            lottieLampAnimation.playSpecial();
        }
    }

    public final void setNumProgStars(int i) {
        this.numProgStars = i;
    }

    public final void setProgStar(final int index) {
        final MotionLayout motionLayout = getProgressStarbarBinding().innerContainer;
        Intrinsics.checkNotNullExpressionValue(motionLayout, "innerContainer");
        int i = this.numProgStars;
        final j4.w wVarQ = j4.w.Q(new float[]{this.currentPositionIndex / i, index / i});
        Intrinsics.checkNotNullExpressionValue(wVarQ, "ofFloat(...)");
        wVarQ.d(new j4.d.b() { // from class: com.disney.wdpro.recommender.core.fragments.g2
            public final void a(j4.d dVar) {
                LottieTransitionAnimationsFragment.setProgStar$lambda$0(wVarQ, motionLayout, dVar);
            }
        });
        j4.f fVar = new j4.f();
        fVar.Q(wVarQ);
        fVar.V(500L);
        final LottieProgressStarAnimation lottieProgressStarAnimation = (LottieProgressStarAnimation) CollectionsKt.firstOrNull(this.starAnims);
        this.progressAnimatorSet = fVar;
        fVar.c(new j4.e() { // from class: com.disney.wdpro.recommender.core.fragments.LottieTransitionAnimationsFragment.setProgStar.2
            public /* bridge */ /* synthetic */ void onAnimationEnd(j4.d dVar, boolean z) {
                super/*j4.d.a*/.onAnimationEnd(dVar, z);
            }

            public /* bridge */ /* synthetic */ void onAnimationStart(j4.d dVar, boolean z) {
                super/*j4.d.a*/.onAnimationStart(dVar, z);
            }

            public void onAnimationEnd(j4.d animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (index == this.getNumProgStars() && this.getView() != null && this.isAdded()) {
                    LottieProgressStarAnimation lottieProgressStarAnimation2 = lottieProgressStarAnimation;
                    if (lottieProgressStarAnimation2 != null) {
                        lottieProgressStarAnimation2.extinguishStar();
                    }
                    this.getProgressStarbarBinding().acrossProgressBarBackground.setVisibility(0);
                }
                this.progressAnimatorSet = null;
            }
        });
        fVar.w();
        this.currentPositionIndex = index;
        updateAccessibility();
    }

    public final void showLamp() {
        LottieAnimationView view;
        LottieLampAnimation lottieLampAnimation = this.lampAnimation;
        if (lottieLampAnimation == null || (view = lottieLampAnimation.getView()) == null) {
            return;
        }
        view.setVisibility(0);
    }

    public final void updateTotalProgressSteps(int totalSteps, int currentPosition) {
        this.numProgStars = totalSteps;
        initializeStarLoader(currentPosition);
        setProgStar(currentPosition);
        updateAccessibility();
    }
}
