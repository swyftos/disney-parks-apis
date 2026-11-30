package com.disney.wdpro.recommender.core.fragments;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ConflictData;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.analytics.onboarding.NotSoFastAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.FragmentConflictBinding;
import com.disney.wdpro.recommender.databinding.FragmentPreplanningBinding;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.ConflictBehavior;
import com.disney.wdpro.recommender.services.model.ConflictType;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 E2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ConflictFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "<init>", "()V", "", "showFragment", "handleContinueButton", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "enabled", "setContinueButtonEnabled", "(Z)V", "hideFragment", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/NotSoFastAnalytics;", "notSoFastAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/NotSoFastAnalytics;", "getNotSoFastAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/NotSoFastAnalytics;", "setNotSoFastAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/NotSoFastAnalytics;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;", "conflictBehavior", "Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;", "Landroid/animation/ValueAnimator;", "fadeInAnimator", "Landroid/animation/ValueAnimator;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData;", "conflictData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData;", "Lcom/disney/wdpro/recommender/databinding/FragmentConflictBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentConflictBinding;", "binding", "Lcom/disney/wdpro/recommender/databinding/FragmentPreplanningBinding;", "prePlanningBinding", "Lcom/disney/wdpro/recommender/databinding/FragmentPreplanningBinding;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflictFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflictFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ConflictFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,160:1\n295#2,2:161\n28#3,12:163\n*S KotlinDebug\n*F\n+ 1 ConflictFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ConflictFragment\n*L\n55#1:161,2\n140#1:163,12\n*E\n"})
public class ConflictFragment extends RecommenderBaseFragment {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, ConflictFragment$binding$2.INSTANCE);

    @Nullable
    private ConflictBehavior conflictBehavior;

    @Nullable
    private ConflictData conflictData;

    @Nullable
    private ValueAnimator fadeInAnimator;

    @Inject
    public NotSoFastAnalytics notSoFastAnalytics;

    @Nullable
    private FragmentPreplanningBinding prePlanningBinding;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ConflictFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentConflictBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ConflictFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/ConflictFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ConflictFragment newInstance() {
            return new ConflictFragment();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConflictType.values().length];
            try {
                iArr[ConflictType.NO_PARK_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConflictType.INVALID_PARK_ADMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConflictType.INVALID_PARK_PASS_TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConflictType.INVALID_PARK_TICKET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final FragmentConflictBinding getBinding() {
        return (FragmentConflictBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleContinueButton() throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<Conflict[]> r0VarConflicts$recommender_lib_release;
        String analyticsTag;
        String analyticsTag2;
        ConflictBehavior conflictBehavior = this.conflictBehavior;
        if (conflictBehavior != null) {
            String str = "";
            if (conflictBehavior == ConflictBehavior.HARD) {
                NotSoFastAnalytics notSoFastAnalytics = getNotSoFastAnalytics();
                ConflictData conflictData = this.conflictData;
                if (conflictData != null && (analyticsTag2 = conflictData.getAnalyticsTag()) != null) {
                    str = analyticsTag2;
                }
                notSoFastAnalytics.trackCloseNotSoFast(str);
                requireActivity().finish();
                return;
            }
            if (conflictBehavior == ConflictBehavior.SOFT) {
                NotSoFastAnalytics notSoFastAnalytics2 = getNotSoFastAnalytics();
                ConflictData conflictData2 = this.conflictData;
                if (conflictData2 != null && (analyticsTag = conflictData2.getAnalyticsTag()) != null) {
                    str = analyticsTag;
                }
                notSoFastAnalytics2.trackContinueNotSoFast(str);
                OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
                if (oldOnboardingViewModel != null && (r0VarConflicts$recommender_lib_release = oldOnboardingViewModel.conflicts$recommender_lib_release()) != null) {
                    r0VarConflicts$recommender_lib_release.setValue(new Conflict[0]);
                }
                PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
                if (prePlanningFragment != null) {
                    prePlanningFragment.checkConflicts();
                }
            }
        }
    }

    private final void showFragment() {
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        this.prePlanningBinding = prePlanningFragment != null ? prePlanningFragment.getBinding() : null;
        View view = getView();
        if (view != null) {
            view.setAlpha(AnimUtils.SCALE_DOWN);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(AnimUtils.SCALE_DOWN, 1.0f);
        this.fadeInAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.fragments.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ConflictFragment.showFragment$lambda$0(this.a, valueAnimator);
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
            valueAnimator3.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFragment$lambda$0(ConflictFragment conflictFragment, ValueAnimator valueAnimator) {
        TextView textView;
        Intrinsics.checkNotNullParameter(valueAnimator, "anim");
        View view = conflictFragment.getView();
        if (view != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
        FragmentPreplanningBinding fragmentPreplanningBinding = conflictFragment.prePlanningBinding;
        if (fragmentPreplanningBinding == null || (textView = fragmentPreplanningBinding.fragmentNameDisplay) == null) {
            return;
        }
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue2).floatValue());
    }

    @NotNull
    public final NotSoFastAnalytics getNotSoFastAnalytics() {
        NotSoFastAnalytics notSoFastAnalytics = this.notSoFastAnalytics;
        if (notSoFastAnalytics != null) {
            return notSoFastAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notSoFastAnalytics");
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
        if (isHidden()) {
            return;
        }
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        androidx.fragment.app.n0 n0VarR = parentFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
        n0VarR.u(this);
        n0VarR.k();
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
        setPrePlanningFragment(next instanceof PrePlanningFragment ? (PrePlanningFragment) next : null);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_conflict, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String analyticsTag;
        androidx.lifecycle.r0<Conflict[]> r0VarConflicts$recommender_lib_release;
        Conflict[] conflictArr;
        Conflict conflict;
        String[] guestIds;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        Long l;
        androidx.lifecycle.r0<Conflict[]> r0VarConflicts$recommender_lib_release2;
        Conflict[] conflictArr2;
        Conflict conflict2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarConflicts$recommender_lib_release2 = oldOnboardingViewModel.conflicts$recommender_lib_release()) != null && (conflictArr2 = (Conflict[]) r0VarConflicts$recommender_lib_release2.getValue()) != null && (conflict2 = (Conflict) ArraysKt.firstOrNull(conflictArr2)) != null) {
            this.conflictBehavior = conflict2.getConflictBehavior();
            ConflictData conflict3 = getRecommenderThemer().getConflict(conflict2.getConflictType());
            if (conflict3 != null) {
                this.conflictData = conflict3;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[conflict2.getConflictType().ordinal()];
            if (i == 1) {
                getBinding().conflictHeader.setText(getRecommenderThemer().getString(MerlinStringType.ConflictNoParkPassTitle));
                getBinding().conflictDescription.setText(getRecommenderThemer().getString(MerlinStringType.ConflictNoParkPassDescription));
            } else if (i == 2) {
                getBinding().conflictHeader.setText(getRecommenderThemer().getString(MerlinStringType.ConflictInvalidAdmissionTitle));
                getBinding().conflictDescription.setText(getRecommenderThemer().getString(MerlinStringType.ConflictInvalidAdmissionDescription));
            } else if (i == 3 || i == 4) {
                getBinding().conflictHeader.setText(getRecommenderThemer().getString(MerlinStringType.ConflictInvalidParkPassTimeTitle));
                getBinding().conflictHeader.setText(getRecommenderThemer().getString(MerlinStringType.ConflictInvalidParkPassTimeDescription));
            }
            ConflictBehavior conflictBehavior = this.conflictBehavior;
            if (conflictBehavior != null) {
                if (conflictBehavior == ConflictBehavior.HARD) {
                    getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.CommonClose));
                } else if (conflictBehavior == ConflictBehavior.SOFT) {
                    getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.CommonContinue));
                }
            }
        }
        NotSoFastAnalytics notSoFastAnalytics = getNotSoFastAnalytics();
        ConflictData conflictData = this.conflictData;
        if (conflictData == null || (analyticsTag = conflictData.getAnalyticsTag()) == null) {
            analyticsTag = "";
        }
        String str = analyticsTag;
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        long jLongValue = (oldOnboardingViewModel2 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) == null || (l = (Long) r0VarSelectedDate$recommender_lib_release.getValue()) == null) ? 0L : l.longValue();
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        int length = (oldOnboardingViewModel3 == null || (r0VarConflicts$recommender_lib_release = oldOnboardingViewModel3.conflicts$recommender_lib_release()) == null || (conflictArr = (Conflict[]) r0VarConflicts$recommender_lib_release.getValue()) == null || (conflict = (Conflict) ArraysKt.firstOrNull(conflictArr)) == null || (guestIds = conflict.getGuestIds()) == null) ? 0 : guestIds.length;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        notSoFastAnalytics.trackNotSoFastLoad(str, jLongValue, length, simpleName);
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.a
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NoWhenBranchMatchedException {
                this.a.handleContinueButton();
            }
        });
        showFragment();
    }

    public final void setContinueButtonEnabled(boolean enabled) {
        getBinding().continueButton.setEnabled(enabled);
    }

    public final void setNotSoFastAnalytics(@NotNull NotSoFastAnalytics notSoFastAnalytics) {
        Intrinsics.checkNotNullParameter(notSoFastAnalytics, "<set-?>");
        this.notSoFastAnalytics = notSoFastAnalytics;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
