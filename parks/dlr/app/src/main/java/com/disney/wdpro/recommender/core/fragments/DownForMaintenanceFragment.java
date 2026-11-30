package com.disney.wdpro.recommender.core.fragments;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.analytics.onboarding.DFMAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.FragmentMaintenanceBinding;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 ;2\u00020\u0001:\u0002;<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003R\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "<init>", "()V", "", "showFragment", "exitFlowAction", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "hideFragment", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/DFMAnalytics;", "analytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/DFMAnalytics;", "getAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/DFMAnalytics;", "setAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/DFMAnalytics;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Landroid/animation/ValueAnimator;", "fadeInAnimator", "Landroid/animation/ValueAnimator;", "Lcom/disney/wdpro/recommender/databinding/FragmentMaintenanceBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentMaintenanceBinding;", "binding", "Lcom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment$MaintenanceListener;", "listener", "Lcom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment$MaintenanceListener;", "Companion", "MaintenanceListener", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownForMaintenanceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownForMaintenanceFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,126:1\n295#2,2:127\n49#3:129\n85#3,18:130\n29#3:148\n85#3,18:149\n*S KotlinDebug\n*F\n+ 1 DownForMaintenanceFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment\n*L\n43#1:127,2\n96#1:129\n96#1:130,18\n99#1:148\n99#1:149,18\n*E\n"})
public class DownForMaintenanceFragment extends RecommenderBaseFragment {

    @Inject
    public DFMAnalytics analytics;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, DownForMaintenanceFragment$binding$2.INSTANCE);

    @Nullable
    private ValueAnimator fadeInAnimator;

    @Nullable
    private MaintenanceListener listener;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(DownForMaintenanceFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentMaintenanceBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DownForMaintenanceFragment newInstance() {
            return new DownForMaintenanceFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment$MaintenanceListener;", "", "onMaintenanceCtaClicked", "", "hideMaintenanceFragment", "downForMaintenanceFragment", "Lcom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MaintenanceListener {
        void hideMaintenanceFragment(@NotNull DownForMaintenanceFragment downForMaintenanceFragment);

        void onMaintenanceCtaClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void exitFlowAction() {
        hideFragment();
        MaintenanceListener maintenanceListener = this.listener;
        if (maintenanceListener != null) {
            maintenanceListener.onMaintenanceCtaClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentMaintenanceBinding getBinding() {
        return (FragmentMaintenanceBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final void showFragment() {
        View view = getView();
        if (view != null) {
            view.setAlpha(AnimUtils.SCALE_DOWN);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(AnimUtils.SCALE_DOWN, 1.0f);
        this.fadeInAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.fragments.m
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    DownForMaintenanceFragment.showFragment$lambda$0(this.a, valueAnimator);
                }
            });
        }
        ValueAnimator valueAnimator = this.fadeInAnimator;
        if (valueAnimator != null) {
            valueAnimator.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator2 = this.fadeInAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(400L);
        }
        ValueAnimator valueAnimator3 = this.fadeInAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.recommender.core.fragments.DownForMaintenanceFragment$showFragment$$inlined$doOnCancel$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    this.this$0.getBinding().maintenanceTitle.requestFocus();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
        }
        ValueAnimator valueAnimator4 = this.fadeInAnimator;
        if (valueAnimator4 != null) {
            valueAnimator4.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.recommender.core.fragments.DownForMaintenanceFragment$showFragment$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.this$0.getBinding().maintenanceTitle.requestFocus();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
        }
        ValueAnimator valueAnimator5 = this.fadeInAnimator;
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFragment$lambda$0(DownForMaintenanceFragment downForMaintenanceFragment, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "anim");
        View view = downForMaintenanceFragment.getView();
        if (view != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    @NotNull
    public final DFMAnalytics getAnalytics() {
        DFMAnalytics dFMAnalytics = this.analytics;
        if (dFMAnalytics != null) {
            return dFMAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void hideFragment() {
        MaintenanceListener maintenanceListener;
        if (isHidden() || (maintenanceListener = this.listener) == null) {
            return;
        }
        maintenanceListener.hideMaintenanceFragment(this);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onAttach(@NotNull Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        List listE0 = getParentFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        Iterator it = listE0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((Fragment) next) instanceof PrePlanningFragment));
        this.listener = next instanceof MaintenanceListener ? (MaintenanceListener) next : null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_maintenance, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        String string = getRecommenderThemer().getString(MerlinStringType.DownForMaintenanceTitle);
        String string2 = getRecommenderThemer().getString(MerlinStringType.DownForMaintenanceDescription);
        getBinding().maintenanceTitle.setText(string);
        getBinding().maintenanceTitle.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, getBinding().maintenanceTitle.getText()))));
        getBinding().maintenanceDescription.setText(string2);
        getBinding().maintenanceDescription.setContentDescription(string2);
        getBinding().maintenanceCtaButton.setText(getRecommenderThemer().getString(MerlinStringType.CommonClose));
        DFMAnalytics analytics = getAnalytics();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        analytics.trackDownForMaintenance(simpleName, string, string2);
        getBinding().maintenanceCtaButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.exitFlowAction();
            }
        });
        showFragment();
    }

    public final void setAnalytics(@NotNull DFMAnalytics dFMAnalytics) {
        Intrinsics.checkNotNullParameter(dFMAnalytics, "<set-?>");
        this.analytics = dFMAnalytics;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
