package com.disney.wdpro.recommender.core.fragments;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.LoadErrorAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.FragmentUnavailableBinding;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.services.model.ConflictType;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 X2\u00020\u0001:\u0003YZXB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0003R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010O\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006["}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "<init>", "()V", "", "button1Text", "button2Text", "", "setButtonText", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "prePlanningFragment", "showFragment", "(Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;)V", "hideFragment", "onDetach", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/LoadErrorAnalytics;", "loadErrorAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/LoadErrorAnalytics;", "getLoadErrorAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/LoadErrorAnalytics;", "setLoadErrorAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/LoadErrorAnalytics;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Landroid/animation/ValueAnimator;", "fadeInAnimator", "Landroid/animation/ValueAnimator;", "Lcom/disney/wdpro/recommender/databinding/FragmentUnavailableBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentUnavailableBinding;", "binding", "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;", RecommenderThemerConstants.TYPE, "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;", "getType", "()Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;", "setType", "(Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;)V", "Lcom/disney/wdpro/recommender/services/model/ConflictType;", "conflictType", "Lcom/disney/wdpro/recommender/services/model/ConflictType;", "getConflictType", "()Lcom/disney/wdpro/recommender/services/model/ConflictType;", "setConflictType", "(Lcom/disney/wdpro/recommender/services/model/ConflictType;)V", "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorListener;", "errorListener", "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorListener;", "Companion", "ErrorType", "ErrorListener", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ErrorFragment\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,210:1\n32#2,8:211\n*S KotlinDebug\n*F\n+ 1 ErrorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ErrorFragment\n*L\n140#1:211,8\n*E\n"})
public class ErrorFragment extends RecommenderBaseFragment {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, ErrorFragment$binding$2.INSTANCE);

    @Nullable
    private ConflictType conflictType;

    @Nullable
    private ErrorListener errorListener;

    @Nullable
    private ValueAnimator fadeInAnimator;

    @Inject
    public LoadErrorAnalytics loadErrorAnalytics;

    @Inject
    public com.disney.wdpro.commons.x time;
    public ErrorType type;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ErrorFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentUnavailableBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment;", "title", "", RecommenderThemerConstants.DESCRIPTION, "cta1text", "cta2text", RecommenderThemerConstants.TYPE, "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;", "conflictType", "Lcom/disney/wdpro/recommender/services/model/ConflictType;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ErrorFragment newInstance$default(Companion companion, String str, String str2, String str3, String str4, ErrorType errorType, ConflictType conflictType, int i, Object obj) {
            if ((i & 8) != 0) {
                str4 = null;
            }
            if ((i & 32) != 0) {
                conflictType = null;
            }
            return companion.newInstance(str, str2, str3, str4, errorType, conflictType);
        }

        @NotNull
        public final ErrorFragment newInstance(@NotNull String title, @NotNull String description, @NotNull String cta1text, @Nullable String cta2text, @NotNull ErrorType type, @Nullable ConflictType conflictType) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, RecommenderThemerConstants.DESCRIPTION);
            Intrinsics.checkNotNullParameter(cta1text, "cta1text");
            Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
            ErrorFragment errorFragment = new ErrorFragment();
            Bundle bundle = new Bundle();
            bundle.putString(RecommenderConstants.ERROR_TITLE, title);
            bundle.putString(RecommenderConstants.ERROR_DESCRIPTION, description);
            bundle.putString(RecommenderConstants.ERROR_CTA_1_TEXT, cta1text);
            bundle.putString(RecommenderConstants.ERROR_CTA_2_TEXT, cta2text);
            bundle.putSerializable(RecommenderConstants.ERROR_TYPE, type);
            bundle.putSerializable(RecommenderConstants.ERROR_CONFLICT_TYPE, conflictType);
            errorFragment.setArguments(bundle);
            return errorFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorListener;", "", "onClickCta1", "", "onClickCta2", "hideErrorFragment", "errorFragment", "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ErrorListener {
        void hideErrorFragment(@NotNull ErrorFragment errorFragment);

        void onClickCta1();

        void onClickCta2();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "VQ", "VQ_V3", "VQnoRetry", "Itinerary", "Conflict", "PriorityExperiences", "DateAndPark", "GetLinkedGuests", "PriorityExperiencesSelection", "BuildItinerary", "BuildRecommendations", "EA", "EAFlex", "GeniePlus", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ErrorType implements Serializable {
        VQ,
        VQ_V3,
        VQnoRetry,
        Itinerary,
        Conflict,
        PriorityExperiences,
        DateAndPark,
        GetLinkedGuests,
        PriorityExperiencesSelection,
        BuildItinerary,
        BuildRecommendations,
        EA,
        EAFlex,
        GeniePlus;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConflictType.values().length];
            try {
                iArr[ConflictType.NO_TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConflictType.NO_PARK_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final FragmentUnavailableBinding getBinding() {
        return (FragmentUnavailableBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(ErrorFragment errorFragment, long j, View view) {
        ConflictType conflictType = errorFragment.conflictType;
        int i = conflictType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[conflictType.ordinal()];
        if (i == 1) {
            errorFragment.getLoadErrorAnalytics().trackLoadError_LinkTicket(j);
        } else if (i != 2) {
            errorFragment.getLoadErrorAnalytics().trackLoadError_TryAgain(j);
        } else {
            errorFragment.getLoadErrorAnalytics().trackLoadError_MakeReservation(j);
        }
        ErrorListener errorListener = errorFragment.errorListener;
        if (errorListener != null) {
            errorListener.onClickCta1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(ErrorFragment errorFragment, long j, View view) {
        ConflictType conflictType = errorFragment.conflictType;
        if ((conflictType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[conflictType.ordinal()]) == 1) {
            errorFragment.getLoadErrorAnalytics().trackLoadError_BuyTickets(j);
        } else {
            errorFragment.getLoadErrorAnalytics().trackLoadError_Close(j);
        }
        ErrorListener errorListener = errorFragment.errorListener;
        if (errorListener != null) {
            errorListener.onClickCta2();
        }
    }

    private final void setButtonText(String button1Text, String button2Text) {
        getBinding().ctaButton1.setText(button1Text);
        if (button2Text == null) {
            getBinding().ctaButton2.setVisibility(8);
        } else {
            getBinding().ctaButton2.setVisibility(0);
            getBinding().ctaButton2.setText(button2Text);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFragment$lambda$1(ErrorFragment errorFragment, PrePlanningFragment prePlanningFragment, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "anim");
        View view = errorFragment.getView();
        if (view != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        prePlanningFragment.setFragmentNameAlpha(((Float) animatedValue2).floatValue());
    }

    @Nullable
    public final ConflictType getConflictType() {
        return this.conflictType;
    }

    @NotNull
    public final LoadErrorAnalytics getLoadErrorAnalytics() {
        LoadErrorAnalytics loadErrorAnalytics = this.loadErrorAnalytics;
        if (loadErrorAnalytics != null) {
            return loadErrorAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadErrorAnalytics");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final ErrorType getType() {
        ErrorType errorType = this.type;
        if (errorType != null) {
            return errorType;
        }
        Intrinsics.throwUninitializedPropertyAccessException(RecommenderThemerConstants.TYPE);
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
        ErrorListener errorListener;
        if (isHidden() || (errorListener = this.errorListener) == null) {
            return;
        }
        errorListener.hideErrorFragment(this);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ErrorListener parentFragment = getParentFragment();
        this.errorListener = parentFragment instanceof ErrorListener ? parentFragment : null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Serializable serializable;
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (serializable = arguments.getSerializable(RecommenderConstants.ERROR_TYPE)) != null) {
            setType((ErrorType) serializable);
        }
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable(RecommenderConstants.ERROR_CONFLICT_TYPE) : null;
        if (serializable2 != null) {
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.ConflictType");
            this.conflictType = (ConflictType) serializable2;
        } else {
            this.conflictType = ConflictType.LOAD_ERROR;
        }
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_unavailable, container, false);
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        this.errorListener = null;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String string;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        String string2 = arguments != null ? arguments.getString(RecommenderConstants.ERROR_TITLE, "") : null;
        Bundle arguments2 = getArguments();
        String string3 = arguments2 != null ? arguments2.getString(RecommenderConstants.ERROR_DESCRIPTION, "") : null;
        com.disney.wdpro.commons.x time = getTime();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        final long jOrTodayTrimedTime = DateTimeUtilsKt.orTodayTrimedTime(time, (oldOnboardingViewModel == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue());
        getBinding().unavailableTitle.setText(string2);
        getBinding().unavailableDescription.setText(string3);
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString(RecommenderConstants.ERROR_CTA_1_TEXT, "")) != null) {
            Bundle arguments4 = getArguments();
            setButtonText(string, arguments4 != null ? arguments4.getString(RecommenderConstants.ERROR_CTA_2_TEXT, null) : null);
        }
        getBinding().ctaButton1.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ErrorFragment.onViewCreated$lambda$1(this.a, jOrTodayTrimedTime, view2);
            }
        });
        getBinding().ctaButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ErrorFragment.onViewCreated$lambda$2(this.a, jOrTodayTrimedTime, view2);
            }
        });
        LoadErrorAnalytics loadErrorAnalytics = getLoadErrorAnalytics();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        String strValueOf = String.valueOf(this.conflictType);
        if (string2 == null) {
            string2 = "";
        }
        loadErrorAnalytics.trackLoadError(simpleName, strValueOf, string2, string3 != null ? string3 : "");
        if (this.conflictType == ConflictType.NO_PARK_PASS) {
            getBinding().ctaButton2.setVisibility(8);
        } else {
            getBinding().ctaButton2.setVisibility(0);
        }
    }

    public final void setConflictType(@Nullable ConflictType conflictType) {
        this.conflictType = conflictType;
    }

    public final void setLoadErrorAnalytics(@NotNull LoadErrorAnalytics loadErrorAnalytics) {
        Intrinsics.checkNotNullParameter(loadErrorAnalytics, "<set-?>");
        this.loadErrorAnalytics = loadErrorAnalytics;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setType(@NotNull ErrorType errorType) {
        Intrinsics.checkNotNullParameter(errorType, "<set-?>");
        this.type = errorType;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void showFragment(@NotNull final PrePlanningFragment prePlanningFragment) {
        Intrinsics.checkNotNullParameter(prePlanningFragment, "prePlanningFragment");
        if (isVisible()) {
            return;
        }
        FragmentManager childFragmentManager = prePlanningFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        androidx.fragment.app.n0 n0VarR = childFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
        n0VarR.v(R.id.problem_fragment_container, this);
        n0VarR.l();
        View view = getView();
        if (view != null) {
            view.setAlpha(AnimUtils.SCALE_DOWN);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(AnimUtils.SCALE_DOWN, 1.0f);
        this.fadeInAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.fragments.q
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ErrorFragment.showFragment$lambda$1(this.a, prePlanningFragment, valueAnimator);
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
}
