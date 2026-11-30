package com.disney.wdpro.recommender.core.fragments;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.EAExperiencesAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.ActivityActions;
import com.disney.wdpro.recommender.core.interfaces.GetExpeditedAccessActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.FragmentGetExpeditedAccessBinding;
import com.disney.wdpro.recommender.databinding.FragmentPreplanningBinding;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.IEAExperience;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.V3EAExperience;
import com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessMainAdapter;
import com.disney.wdpro.recommender.ui.sticky_headers.StickyHeadersItemDecoration;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballAnimationUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballItemAnimator;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Deprecated(message = "Get Expedited Access is deprecated and will be removed in future releases.")
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 q2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001qB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J'\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0006J-\u0010\u0014\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0006J\u0017\u00101\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b1\u0010-J\u0017\u00102\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u0010-J\r\u00103\u001a\u00020\u0007¢\u0006\u0004\b3\u0010\u0006R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001b\u0010p\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o¨\u0006r"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/GetExpeditedAccessFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "Lcom/disney/wdpro/recommender/core/interfaces/GetExpeditedAccessActions;", "<init>", "()V", "", "handleButtonAnalytics", "", "facilityId", "Lcom/disney/wdpro/recommender/services/model/IEAExperience;", "eaExperience", "outputTime", "processTrackEAExperienceAnalytics", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/IEAExperience;Ljava/lang/String;)V", "setupViewObserving", "", "eaExperiences", "uEAExperiences", "trackJoinEAExperiencesLoadedAnalytics", "([Lcom/disney/wdpro/recommender/services/model/IEAExperience;[Lcom/disney/wdpro/recommender/services/model/IEAExperience;)V", "showNoEAExperiences", "loadEAExperiences", "handleContinue", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "onCurrentPageActivate", "onCurrentPageDeactivate", "navigateToFlexExpeditedAccess", "navigateToExpeditedAccess", "retryGetExpeditedAccess", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/EAExperiencesAnalytics;", "eaExperiencesAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/EAExperiencesAnalytics;", "getEaExperiencesAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/EAExperiencesAnalytics;", "setEaExperiencesAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/EAExperiencesAnalytics;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lyn/m;", "facilityStatusRepository", "Lyn/m;", "getFacilityStatusRepository", "()Lyn/m;", "setFacilityStatusRepository", "(Lyn/m;)V", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessMainAdapter;", "adapter", "Lcom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessMainAdapter;", "Lcom/disney/wdpro/recommender/databinding/FragmentGetExpeditedAccessBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentGetExpeditedAccessBinding;", "binding", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetExpeditedAccessFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetExpeditedAccessFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetExpeditedAccessFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,366:1\n1400#2,2:367\n13805#2,2:373\n1563#3:369\n1634#3,3:370\n774#3:375\n865#3,2:376\n37#4,2:378\n37#4,2:380\n*S KotlinDebug\n*F\n+ 1 GetExpeditedAccessFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetExpeditedAccessFragment\n*L\n161#1:367,2\n247#1:373,2\n291#1:369\n291#1:370,3\n250#1:375\n250#1:376,2\n258#1:378,2\n261#1:380,2\n*E\n"})
public final class GetExpeditedAccessFragment extends RecommenderBaseFragment implements ErrorBannerFragment.d, ViewPageActions, GetExpeditedAccessActions {

    @Nullable
    private GetExpeditedAccessMainAdapter adapter;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, GetExpeditedAccessFragment$binding$2.INSTANCE);

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Inject
    public EAExperiencesAnalytics eaExperiencesAnalytics;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public yn.m facilityStatusRepository;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(GetExpeditedAccessFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentGetExpeditedAccessBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/GetExpeditedAccessFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/GetExpeditedAccessFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ GetExpeditedAccessFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final GetExpeditedAccessFragment newInstance(@Nullable Bundle args) {
            GetExpeditedAccessFragment getExpeditedAccessFragment = new GetExpeditedAccessFragment();
            getExpeditedAccessFragment.setArguments(args);
            return getExpeditedAccessFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.GetExpeditedAccessFragment$showNoEAExperiences$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.GetExpeditedAccessFragment$showNoEAExperiences$1", f = "GetExpeditedAccessFragment.kt", i = {}, l = {336}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $delay;
        int label;
        final /* synthetic */ GetExpeditedAccessFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, GetExpeditedAccessFragment getExpeditedAccessFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$delay = i;
            this.this$0 = getExpeditedAccessFragment;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$delay, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$delay;
                this.label = 1;
                if (kotlinx.coroutines.z0.b(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PrePlanningFragment prePlanningFragment = this.this$0.getPrePlanningFragment();
            if ((prePlanningFragment != null ? prePlanningFragment.getCurrentFragment() : null) instanceof GetExpeditedAccessFragment) {
                this.this$0.handleContinue();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final FragmentGetExpeditedAccessBinding getBinding() {
        return (FragmentGetExpeditedAccessBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0062 A[PHI: r1
  0x0062: PHI (r1v7 java.lang.String) = (r1v5 java.lang.String), (r1v10 java.lang.String) binds: [B:41:0x007a, B:31:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    private final void handleButtonAnalytics() {
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release;
        Facility facility;
        String ancestorThemePark;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release2;
        Facility facility2;
        String ancestorThemeParkId;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        Long l = (oldOnboardingViewModel == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        String strSubstringBefore$default = (oldOnboardingViewModel2 == null || (r0VarSelectedPark$recommender_lib_release2 = oldOnboardingViewModel2.selectedPark$recommender_lib_release()) == null || (facility2 = (Facility) r0VarSelectedPark$recommender_lib_release2.getValue()) == null || (ancestorThemeParkId = facility2.getAncestorThemeParkId()) == null) ? null : StringsKt.substringBefore$default(ancestorThemeParkId, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
        String str = "";
        if (strSubstringBefore$default == null || getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default) == null) {
            OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
            if (oldOnboardingViewModel3 != null && (r0VarSelectedPark$recommender_lib_release = oldOnboardingViewModel3.selectedPark$recommender_lib_release()) != null && (facility = (Facility) r0VarSelectedPark$recommender_lib_release.getValue()) != null && (ancestorThemePark = facility.getAncestorThemePark()) != null) {
                str = ancestorThemePark;
            }
        } else {
            ItineraryParkHeaderData itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default);
            String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
            if (parkName != null && !StringsKt.isBlank(parkName) && itineraryParkHeader != null && (ancestorThemePark = itineraryParkHeader.getParkName()) != null) {
                str = ancestorThemePark;
            }
        }
        if (l != null) {
            getEaExperiencesAnalytics().trackEAExperienceSkip("SelectEA_NotNow", l, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleContinue() throws NoWhenBranchMatchedException {
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hideLoader();
        }
        PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
        if (prePlanningFragment2 != null) {
            PrePlanningFragment.onContinuePressed$default(prePlanningFragment2, false, 1, null);
        }
    }

    @Deprecated(message = "No longer used")
    private final void loadEAExperiences() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCurrentPageActivate$lambda$0(GetExpeditedAccessFragment getExpeditedAccessFragment) {
        getExpeditedAccessFragment.loadEAExperiences();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onViewCreated$lambda$0(GetExpeditedAccessFragment getExpeditedAccessFragment, View view) throws NoWhenBranchMatchedException {
        getExpeditedAccessFragment.handleButtonAnalytics();
        getExpeditedAccessFragment.handleContinue();
    }

    private final void processTrackEAExperienceAnalytics(String facilityId, IEAExperience eaExperience, String outputTime) {
        String ancestorThemePark;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        Facility facility = getFacilityManager().getFacility(facilityId);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        int size = (oldOnboardingViewModel == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) ? 1 : list.size();
        float f = size;
        Float pricePerPerson = eaExperience.getPricePerPerson();
        float fFloatValue = AnimUtils.SCALE_DOWN;
        float fFloatValue2 = f * (pricePerPerson != null ? pricePerPerson.floatValue() : 0.0f);
        if (facility != null) {
            String ancestorThemeParkId = facility.getAncestorThemeParkId();
            Intrinsics.checkNotNullExpressionValue(ancestorThemeParkId, "getAncestorThemeParkId(...)");
            Long l = null;
            String strSubstringBefore$default = StringsKt.substringBefore$default(ancestorThemeParkId, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
            ItineraryParkHeaderData itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default);
            String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
            if (parkName == null || StringsKt.isBlank(parkName)) {
                ancestorThemePark = facility.getAncestorThemePark();
            } else {
                ItineraryParkHeaderData itineraryParkHeader2 = getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default);
                if (itineraryParkHeader2 == null || (ancestorThemePark = itineraryParkHeader2.getParkName()) == null) {
                    ancestorThemePark = "";
                }
            }
            EAExperiencesAnalytics eaExperiencesAnalytics = getEaExperiencesAnalytics();
            String productId = eaExperience.getProductId();
            String str = productId != null ? productId : "";
            Intrinsics.checkNotNull(ancestorThemePark);
            Float fValueOf = Float.valueOf(fFloatValue2);
            Float pricePerPerson2 = eaExperience.getPricePerPerson();
            if (pricePerPerson2 != null) {
                fFloatValue = pricePerPerson2.floatValue();
            }
            Float fValueOf2 = Float.valueOf(fFloatValue);
            com.disney.wdpro.commons.x time = getTime();
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null && (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) != null) {
                l = (Long) r0VarSelectedDate$recommender_lib_release.getValue();
            }
            EAExperiencesAnalytics.trackEAExperienceSelect$default(eaExperiencesAnalytics, "SelectEA_Purchase", str, facility, ancestorThemePark, size, fValueOf, outputTime, fValueOf2, Long.valueOf(DateTimeUtilsKt.orTodayTrimedTime(time, l)), null, null, 1536, null);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void setupViewObserving() {
        androidx.lifecycle.r0<IEAExperience[]> r0VarAvailableEAExperiences$recommender_lib_release;
        com.disney.wdpro.dash.g gVarA = getFacilityStatusRepository().a();
        Intrinsics.checkNotNullExpressionValue(gVarA, "retrieveWaitTimesForDestination(...)");
        com.disney.wdpro.facilityui.util.h0.a(gVarA).observe(getViewLifecycleOwner(), new GetExpeditedAccessFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.a0
            public final Object invoke(Object obj) {
                return GetExpeditedAccessFragment.setupViewObserving$lambda$0(this.a, (com.disney.wdpro.dash.g) obj);
            }
        }));
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarAvailableEAExperiences$recommender_lib_release = oldOnboardingViewModel.availableEAExperiences$recommender_lib_release()) == null) {
            return;
        }
        r0VarAvailableEAExperiences$recommender_lib_release.observe(getViewLifecycleOwner(), new GetExpeditedAccessFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.b0
            public final Object invoke(Object obj) {
                return GetExpeditedAccessFragment.setupViewObserving$lambda$1(this.a, (IEAExperience[]) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$0(GetExpeditedAccessFragment getExpeditedAccessFragment, com.disney.wdpro.dash.g gVar) {
        GetExpeditedAccessMainAdapter getExpeditedAccessMainAdapter = getExpeditedAccessFragment.adapter;
        if (getExpeditedAccessMainAdapter != null) {
            getExpeditedAccessMainAdapter.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$1(final GetExpeditedAccessFragment getExpeditedAccessFragment, IEAExperience[] iEAExperienceArr) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<IEAExperience[]> r0VarAvailableEAExperiences$recommender_lib_release;
        final IEAExperience[] iEAExperienceArr2;
        OldOnboardingViewModel oldOnboardingViewModel;
        androidx.lifecycle.r0<String[]> r0VarUnavailableEAExperiences$recommender_lib_release;
        androidx.lifecycle.r0<IEAExperience[]> r0VarAvailableEAExperiences$recommender_lib_release2;
        PrePlanningFragment prePlanningFragment = getExpeditedAccessFragment.getPrePlanningFragment();
        if (prePlanningFragment != null && prePlanningFragment.isViewPagerOnFragment(getExpeditedAccessFragment)) {
            OldOnboardingViewModel oldOnboardingViewModel2 = getExpeditedAccessFragment.viewModel;
            if (((oldOnboardingViewModel2 == null || (r0VarAvailableEAExperiences$recommender_lib_release2 = oldOnboardingViewModel2.availableEAExperiences$recommender_lib_release()) == null) ? null : (IEAExperience[]) r0VarAvailableEAExperiences$recommender_lib_release2.getValue()) != null) {
                OldOnboardingViewModel oldOnboardingViewModel3 = getExpeditedAccessFragment.viewModel;
                if (oldOnboardingViewModel3 != null && (r0VarAvailableEAExperiences$recommender_lib_release = oldOnboardingViewModel3.availableEAExperiences$recommender_lib_release()) != null && (iEAExperienceArr2 = (IEAExperience[]) r0VarAvailableEAExperiences$recommender_lib_release.getValue()) != null && (oldOnboardingViewModel = getExpeditedAccessFragment.viewModel) != null && (r0VarUnavailableEAExperiences$recommender_lib_release = oldOnboardingViewModel.unavailableEAExperiences$recommender_lib_release()) != null) {
                    r0VarUnavailableEAExperiences$recommender_lib_release.observe(getExpeditedAccessFragment.getViewLifecycleOwner(), new GetExpeditedAccessFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.d0
                        public final Object invoke(Object obj) {
                            return GetExpeditedAccessFragment.setupViewObserving$lambda$1$0$0(this.a, iEAExperienceArr2, (String[]) obj);
                        }
                    }));
                }
            } else {
                getExpeditedAccessFragment.handleContinue();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$1$0$0(GetExpeditedAccessFragment getExpeditedAccessFragment, IEAExperience[] iEAExperienceArr, String[] strArr) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<String[]> r0VarUnavailableEAExperiences$recommender_lib_release;
        String[] strArr2;
        androidx.lifecycle.r0<String[]> r0VarUnavailableEAExperiences$recommender_lib_release2;
        OldOnboardingViewModel oldOnboardingViewModel = getExpeditedAccessFragment.viewModel;
        if (((oldOnboardingViewModel == null || (r0VarUnavailableEAExperiences$recommender_lib_release2 = oldOnboardingViewModel.unavailableEAExperiences$recommender_lib_release()) == null) ? null : (String[]) r0VarUnavailableEAExperiences$recommender_lib_release2.getValue()) != null) {
            OldOnboardingViewModel oldOnboardingViewModel2 = getExpeditedAccessFragment.viewModel;
            if (oldOnboardingViewModel2 != null && (r0VarUnavailableEAExperiences$recommender_lib_release = oldOnboardingViewModel2.unavailableEAExperiences$recommender_lib_release()) != null && (strArr2 = (String[]) r0VarUnavailableEAExperiences$recommender_lib_release.getValue()) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = new ArrayList();
                for (String str : strArr2) {
                    ((List) objectRef.element).add(new V3EAExperience(str, (Boolean) null, (Conflict[]) null, (String) null, (DateTimeRange) null, (Float) null, (Boolean) null, 126, (DefaultConstructorMarker) null));
                }
                Iterable iterable = (Iterable) objectRef.element;
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    WaitTimeInfo facilityStatus = getExpeditedAccessFragment.getFacilityManager().getFacilityStatus(((IEAExperience) obj).getFacilityId());
                    if (facilityStatus != null && facilityStatus.isOperating()) {
                        arrayList.add(obj);
                    }
                }
                List mutableList = CollectionsKt.toMutableList(arrayList);
                objectRef.element = mutableList;
                if (iEAExperienceArr.length == 0 && mutableList.isEmpty()) {
                    getExpeditedAccessFragment.showNoEAExperiences();
                } else {
                    PrePlanningFragment prePlanningFragment = getExpeditedAccessFragment.getPrePlanningFragment();
                    if (prePlanningFragment != null) {
                        prePlanningFragment.hideLoader();
                    }
                    getExpeditedAccessFragment.getBinding().getExpeditedAccessGroup.setVisibility(0);
                    getExpeditedAccessFragment.trackJoinEAExperiencesLoadedAnalytics(iEAExperienceArr, (IEAExperience[]) ((Collection) objectRef.element).toArray(new IEAExperience[0]));
                    GetExpeditedAccessMainAdapter getExpeditedAccessMainAdapter = getExpeditedAccessFragment.adapter;
                    if (getExpeditedAccessMainAdapter != null) {
                        getExpeditedAccessMainAdapter.setEAExperiences(iEAExperienceArr, (IEAExperience[]) ((Collection) objectRef.element).toArray(new IEAExperience[0]));
                    }
                }
            }
        } else if (iEAExperienceArr.length == 0) {
            getExpeditedAccessFragment.showNoEAExperiences();
        } else {
            PrePlanningFragment prePlanningFragment2 = getExpeditedAccessFragment.getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                prePlanningFragment2.hideLoader();
            }
            getExpeditedAccessFragment.getBinding().getExpeditedAccessGroup.setVisibility(0);
            getExpeditedAccessFragment.trackJoinEAExperiencesLoadedAnalytics(iEAExperienceArr, null);
            GetExpeditedAccessMainAdapter getExpeditedAccessMainAdapter2 = getExpeditedAccessFragment.adapter;
            if (getExpeditedAccessMainAdapter2 != null) {
                getExpeditedAccessMainAdapter2.setEAExperiences(iEAExperienceArr, (IEAExperience[]) null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void showNoEAExperiences() throws NoWhenBranchMatchedException {
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showLoader(getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessNoEAsMessage));
        }
        EAExperiencesAnalytics eaExperiencesAnalytics = getEaExperiencesAnalytics();
        String simpleName = GetExpeditedAccessFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        eaExperiencesAnalytics.trackNoEAExperiencesLoadingScreen(simpleName);
        int i = getRecommenderThemer().getInt(MerlinIntType.GetExpeditedAccessNoEAsDelayMilliseconds);
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(i, this, null), 3, (Object) null);
    }

    private final void trackJoinEAExperiencesLoadedAnalytics(IEAExperience[] eaExperiences, IEAExperience[] uEAExperiences) {
        int iIntValue;
        Object second;
        OldOnboardingViewModel oldOnboardingViewModel;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release;
        Facility facility;
        String ancestorThemePark;
        String sListPartyInfo;
        FragmentPreplanningBinding binding;
        TextView textView;
        List<Guest> currentGuestsForAnalytics$recommender_lib_release;
        ItineraryParkHeaderData itineraryParkHeader;
        String parkName;
        ItineraryParkHeaderData itineraryParkHeader2;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release2;
        Facility facility2;
        String ancestorThemeParkId;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        Long l;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel2.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) {
            iIntValue = 0;
            second = "";
        } else {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
            }
            Pair<Integer, String> partyInfo$recommender_lib_release = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList);
            iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
            second = partyInfo$recommender_lib_release.getSecond();
        }
        int i = iIntValue;
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        long time = (oldOnboardingViewModel3 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel3.selectedDate$recommender_lib_release()) == null || (l = (Long) r0VarSelectedDate$recommender_lib_release.getValue()) == null) ? getTime().w().getTime() : l.longValue();
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        CharSequence text = null;
        String strSubstringBefore$default = (oldOnboardingViewModel4 == null || (r0VarSelectedPark$recommender_lib_release2 = oldOnboardingViewModel4.selectedPark$recommender_lib_release()) == null || (facility2 = (Facility) r0VarSelectedPark$recommender_lib_release2.getValue()) == null || (ancestorThemeParkId = facility2.getAncestorThemeParkId()) == null) ? null : StringsKt.substringBefore$default(ancestorThemeParkId, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
        String str = (strSubstringBefore$default == null || (itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default)) == null || (parkName = itineraryParkHeader.getParkName()) == null || !(StringsKt.isBlank(parkName) ^ true) ? (oldOnboardingViewModel = this.viewModel) == null || (r0VarSelectedPark$recommender_lib_release = oldOnboardingViewModel.selectedPark$recommender_lib_release()) == null || (facility = (Facility) r0VarSelectedPark$recommender_lib_release.getValue()) == null || (ancestorThemePark = facility.getAncestorThemePark()) == null : (itineraryParkHeader2 = getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default)) == null || (ancestorThemePark = itineraryParkHeader2.getParkName()) == null) ? "" : ancestorThemePark;
        OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
        if (oldOnboardingViewModel5 == null || (currentGuestsForAnalytics$recommender_lib_release = oldOnboardingViewModel5.getCurrentGuestsForAnalytics$recommender_lib_release()) == null) {
            sListPartyInfo = null;
        } else {
            AnalyticsUtils analyticsUtils = getAnalyticsUtils();
            OldOnboardingViewModel oldOnboardingViewModel6 = this.viewModel;
            sListPartyInfo = analyticsUtils.formatSListPartyInfo(currentGuestsForAnalytics$recommender_lib_release, oldOnboardingViewModel6 != null ? OldOnboardingViewModel.getPrimaryGuestId$default(oldOnboardingViewModel6, null, 1, null) : null);
        }
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null && (binding = prePlanningFragment.getBinding()) != null && (textView = binding.fragmentNameDisplay) != null) {
            text = textView.getText();
        }
        String strValueOf = String.valueOf(text);
        EAExperiencesAnalytics eaExperiencesAnalytics = getEaExperiencesAnalytics();
        String simpleName = GetExpeditedAccessFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        eaExperiencesAnalytics.trackJoinEAExperiencesLoaded("tools/experience/buildmyday/selectexpaccess", simpleName, eaExperiences, null, uEAExperiences, null, i, (String) second, time, str, (2048 & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? "Onboarding" : "Onboarding", (2048 & 2048) != 0 ? null : null, strValueOf, String.valueOf(sListPartyInfo));
    }

    @NotNull
    public final DateTimeUtils getDateTimeUtils() {
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        if (dateTimeUtils != null) {
            return dateTimeUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dateTimeUtils");
        return null;
    }

    @NotNull
    public final EAExperiencesAnalytics getEaExperiencesAnalytics() {
        EAExperiencesAnalytics eAExperiencesAnalytics = this.eaExperiencesAnalytics;
        if (eAExperiencesAnalytics != null) {
            return eAExperiencesAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eaExperiencesAnalytics");
        return null;
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    @NotNull
    public final yn.m getFacilityStatusRepository() {
        yn.m mVar = this.facilityStatusRepository;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityStatusRepository");
        return null;
    }

    @NotNull
    public final LinkedGuestUtils getLinkedGuestUtils() {
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        if (linkedGuestUtils != null) {
            return linkedGuestUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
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
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.interfaces.GetExpeditedAccessActions
    public void navigateToExpeditedAccess(@NotNull String facilityId) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<IEAExperience[]> r0VarAvailableEAExperiences$recommender_lib_release;
        IEAExperience[] iEAExperienceArr;
        IEAExperience iEAExperience;
        String strConvertTimeHHmmaaToHHmmss;
        com.disney.wdpro.aligator.c baseNavigator;
        DateTimeRange nextAvailableReturnTime;
        String startTime;
        DateTimeRange nextAvailableReturnTime2;
        String startTime2;
        String productId;
        List<String> currentGuestIds$recommender_lib_release;
        int iIntValue;
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarAvailableEAExperiences$recommender_lib_release = oldOnboardingViewModel.availableEAExperiences$recommender_lib_release()) == null || (iEAExperienceArr = (IEAExperience[]) r0VarAvailableEAExperiences$recommender_lib_release.getValue()) == null) {
            return;
        }
        int length = iEAExperienceArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                iEAExperience = null;
                break;
            }
            iEAExperience = iEAExperienceArr[i];
            if (Intrinsics.areEqual(iEAExperience.getFacilityId(), facilityId)) {
                break;
            } else {
                i++;
            }
        }
        if (iEAExperience != null) {
            String string = getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessGetEACompletionDeepLink);
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            Integer merlinStep = prePlanningFragment != null ? prePlanningFragment.getMerlinStep(this) : null;
            if (merlinStep != null && (iIntValue = merlinStep.intValue()) > -1) {
                string = StringsKt.replace$default(string, "6", String.valueOf(iIntValue + 1), false, 4, (Object) null);
            }
            DeepLinkNavigationEntry.b bVarI = new DeepLinkNavigationEntry.b(getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessGetEADeepLink)).i(getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessGetEADeepLinkFacilityIdParam), facilityId).i(getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessGetEACompletionDeepLinkParam), string);
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null && (currentGuestIds$recommender_lib_release = oldOnboardingViewModel2.getCurrentGuestIds$recommender_lib_release()) != null && !currentGuestIds$recommender_lib_release.isEmpty()) {
                bVarI.i("onboardedGuestIds", ListExtensionsKt.joinWithCommas(currentGuestIds$recommender_lib_release));
            }
            String string2 = getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessGetEADeepLinkProductIdParam);
            if (!StringsKt.isBlank(string2) && (productId = iEAExperience.getProductId()) != null && !StringsKt.isBlank(productId)) {
                String productId2 = iEAExperience.getProductId();
                Intrinsics.checkNotNull(productId2);
                bVarI.i(string2, productId2);
            }
            String string3 = getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessGetEADeepLinkAvailTimeParam);
            if (StringsKt.isBlank(string3) || (nextAvailableReturnTime = iEAExperience.getNextAvailableReturnTime()) == null || (startTime = nextAvailableReturnTime.getStartTime()) == null || StringsKt.isBlank(startTime) || (nextAvailableReturnTime2 = iEAExperience.getNextAvailableReturnTime()) == null || (startTime2 = nextAvailableReturnTime2.getStartTime()) == null) {
                strConvertTimeHHmmaaToHHmmss = "";
            } else {
                strConvertTimeHHmmaaToHHmmss = getDateTimeUtils().convertTimeHHmmaaToHHmmss(startTime2);
                bVarI.i(string3, strConvertTimeHHmmaaToHHmmss);
            }
            DeepLinkNavigationEntry deepLinkNavigationEntryK = bVarI.k();
            if (iEAExperience.getProductId() != null && iEAExperience.getPricePerPerson() != null) {
                processTrackEAExperienceAnalytics(facilityId, iEAExperience, strConvertTimeHHmmaaToHHmmss);
            }
            ActivityActions activityActions = getActivityActions();
            if (activityActions == null || (baseNavigator = activityActions.getBaseNavigator()) == null) {
                return;
            }
            baseNavigator.o(deepLinkNavigationEntryK);
        }
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.GetExpeditedAccessActions
    public void navigateToFlexExpeditedAccess(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_get_expedited_access, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.c0
            public final Object invoke() {
                return GetExpeditedAccessFragment.onCurrentPageActivate$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
    }

    public void onErrorBannerRetry(@Nullable String tag) {
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViewObserving();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        SnowballItemAnimator defaultItemAnimator = SnowballAnimationUtils.getDefaultItemAnimator(getResources());
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        GetExpeditedAccessMainAdapter getExpeditedAccessMainAdapter = new GetExpeditedAccessMainAdapter(rVarRequireActivity, this);
        this.adapter = getExpeditedAccessMainAdapter;
        StickyHeadersItemDecoration stickyHeadersItemDecoration = new StickyHeadersItemDecoration(getExpeditedAccessMainAdapter);
        getBinding().rvContent.setItemAnimator(defaultItemAnimator);
        getBinding().rvContent.setLayoutManager(linearLayoutManager);
        getBinding().rvContent.setAdapter(this.adapter);
        getBinding().rvContent.addItemDecoration(stickyHeadersItemDecoration);
        getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessContinueCta));
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.e0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NoWhenBranchMatchedException {
                GetExpeditedAccessFragment.onViewCreated$lambda$0(this.a, view2);
            }
        });
    }

    public final void retryGetExpeditedAccess() {
        loadEAExperiences();
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setEaExperiencesAnalytics(@NotNull EAExperiencesAnalytics eAExperiencesAnalytics) {
        Intrinsics.checkNotNullParameter(eAExperiencesAnalytics, "<set-?>");
        this.eaExperiencesAnalytics = eAExperiencesAnalytics;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setFacilityStatusRepository(@NotNull yn.m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "<set-?>");
        this.facilityStatusRepository = mVar;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
