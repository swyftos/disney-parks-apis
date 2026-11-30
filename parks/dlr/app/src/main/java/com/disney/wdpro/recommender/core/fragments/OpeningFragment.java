package com.disney.wdpro.recommender.core.fragments;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.ExperiencesAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.event.GetParkExperiencesEvent;
import com.disney.wdpro.recommender.core.manager.event.GetPriorityExperiencesEvent;
import com.disney.wdpro.recommender.core.model.ParkExperiencesData;
import com.disney.wdpro.recommender.core.model.PreferenceCategory;
import com.disney.wdpro.recommender.core.model.PreferenceExperience;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 N2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001NB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0005J\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0005J\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0005J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020&H\u0007¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b-\u0010,R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R(\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b=\u0010>\u0012\u0004\bC\u0010\u0005\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/OpeningFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "<init>", "()V", "", "setupViewObserving", "getPriorityExperiences", "saveUserId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetParkExperiencesEvent;", "event", "onGetParkExperiencesComplete", "(Lcom/disney/wdpro/recommender/core/manager/event/GetParkExperiencesEvent;)V", "onResume", "retryGetExperiences", "onCurrentPageActivate", "onCurrentPageDeactivate", "showFragment", "hideFragment", "Lcom/disney/wdpro/recommender/core/manager/event/GetPriorityExperiencesEvent;", "onGetPriorityExperiencesEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/GetPriorityExperiencesEvent;)V", "", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "experiencesAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "getExperiencesAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "setExperiencesAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOpeningFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpeningFragment.kt\ncom/disney/wdpro/recommender/core/fragments/OpeningFragment\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n28#2,12:190\n28#2,12:202\n1563#3:214\n1634#3,3:215\n*S KotlinDebug\n*F\n+ 1 OpeningFragment.kt\ncom/disney/wdpro/recommender/core/fragments/OpeningFragment\n*L\n151#1:190,12\n159#1:202,12\n68#1:214\n68#1:215,3\n*E\n"})
public final class OpeningFragment extends RecommenderBaseFragment implements ErrorBannerFragment.d, ViewPageActions {

    @Inject
    public ExperiencesAnalytics experiencesAnalytics;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public SharedPreferences sharedPreferences;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/OpeningFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/OpeningFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ OpeningFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final OpeningFragment newInstance(@Nullable Bundle args) {
            OpeningFragment openingFragment = new OpeningFragment();
            openingFragment.setArguments(args);
            return openingFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderEntryPoint.values().length];
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_Onboarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderEntryPoint.Preferences.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_PreArrival.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void getPriorityExperiences() {
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        saveUserId();
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showLoader(getRecommenderThemer().getString(MerlinStringType.ExperiencesLoadingDescription));
        }
        int i = WhenMappings.$EnumSwitchMapping$0[getEntryPoint(this.viewModel).ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            ExperiencesAnalytics experiencesAnalytics = getExperiencesAnalytics();
            String simpleName = OpeningFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            experiencesAnalytics.trackLoadingFavoriteExperiences$recommender_lib_release(simpleName, (oldOnboardingViewModel == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) ? 0 : list.size());
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null) {
                oldOnboardingViewModel2.getPriorityExperiences$recommender_lib_release();
            }
        }
    }

    public static /* synthetic */ void getSharedPreferences$annotations() {
    }

    private final void saveUserId() {
        getSharedPreferences().edit().putString(RecommenderConstants.LAST_USER_ID, ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid()).apply();
    }

    private final void setupViewObserving() {
        androidx.lifecycle.r0<PreferenceCategory> r0VarPriorityExperiences$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarPriorityExperiences$recommender_lib_release = oldOnboardingViewModel.priorityExperiences$recommender_lib_release()) == null) {
            return;
        }
        r0VarPriorityExperiences$recommender_lib_release.observe(getViewLifecycleOwner(), new OpeningFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.m2
            public final Object invoke(Object obj) {
                return OpeningFragment.setupViewObserving$lambda$0(this.a, (PreferenceCategory) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$0(OpeningFragment openingFragment, PreferenceCategory preferenceCategory) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<Conflict[]> r0VarConflicts$recommender_lib_release;
        Conflict[] conflictArr;
        androidx.lifecycle.r0<PreferenceCategory> r0VarPriorityExperiences$recommender_lib_release;
        PreferenceCategory preferenceCategory2;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        androidx.lifecycle.r0<PreferenceCategory> r0VarPriorityExperiences$recommender_lib_release2;
        OldOnboardingViewModel oldOnboardingViewModel = openingFragment.viewModel;
        String str = null;
        if (((oldOnboardingViewModel == null || (r0VarPriorityExperiences$recommender_lib_release2 = oldOnboardingViewModel.priorityExperiences$recommender_lib_release()) == null) ? null : (PreferenceCategory) r0VarPriorityExperiences$recommender_lib_release2.getValue()) != null) {
            OldOnboardingViewModel oldOnboardingViewModel2 = openingFragment.viewModel;
            if (oldOnboardingViewModel2 != null && (r0VarPriorityExperiences$recommender_lib_release = oldOnboardingViewModel2.priorityExperiences$recommender_lib_release()) != null && (preferenceCategory2 = (PreferenceCategory) r0VarPriorityExperiences$recommender_lib_release.getValue()) != null) {
                List<PreferenceExperience> preferences = preferenceCategory2.getPreferences();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(preferences, 10));
                Iterator<T> it = preferences.iterator();
                while (it.hasNext()) {
                    String facilityId = ((PreferenceExperience) it.next()).getFacilityId();
                    Intrinsics.checkNotNull(facilityId);
                    arrayList.add(facilityId);
                }
                if (!arrayList.isEmpty()) {
                    FacilityManager facilityManager = openingFragment.getFacilityManager();
                    OldOnboardingViewModel oldOnboardingViewModel3 = openingFragment.viewModel;
                    if (oldOnboardingViewModel3 != null && (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel3.selectedParkId$recommender_lib_release()) != null) {
                        str = (String) r0VarSelectedParkId$recommender_lib_release.getValue();
                    }
                    facilityManager.getExperiences(arrayList, String.valueOf(str));
                }
            }
        } else {
            OldOnboardingViewModel oldOnboardingViewModel4 = openingFragment.viewModel;
            if (((oldOnboardingViewModel4 == null || (r0VarConflicts$recommender_lib_release = oldOnboardingViewModel4.conflicts$recommender_lib_release()) == null || (conflictArr = (Conflict[]) r0VarConflicts$recommender_lib_release.getValue()) == null) ? 0 : conflictArr.length) > 0) {
                PrePlanningFragment prePlanningFragment = openingFragment.getPrePlanningFragment();
                if (prePlanningFragment != null) {
                    prePlanningFragment.hideLoader();
                }
                PrePlanningFragment prePlanningFragment2 = openingFragment.getPrePlanningFragment();
                if (prePlanningFragment2 != null) {
                    PrePlanningFragment.onContinuePressed$default(prePlanningFragment2, false, 1, null);
                }
            } else {
                PrePlanningFragment prePlanningFragment3 = openingFragment.getPrePlanningFragment();
                if (prePlanningFragment3 != null) {
                    prePlanningFragment3.hideLoader();
                }
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final ExperiencesAnalytics getExperiencesAnalytics() {
        ExperiencesAnalytics experiencesAnalytics = this.experiencesAnalytics;
        if (experiencesAnalytics != null) {
            return experiencesAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("experiencesAnalytics");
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
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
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
        if (isHidden() || !isAdded()) {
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

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_opening, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
        requireActivity().finish();
    }

    public void onErrorBannerRetry(@Nullable String tag) {
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        getPriorityExperiences();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Subscribe
    public final void onGetParkExperiencesComplete(@NotNull GetParkExperiencesEvent event) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<ParkExperiencesData> r0VarParkExperiences$recommender_lib_release;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zIsSuccess = event.isSuccess();
        if (!zIsSuccess) {
            if (zIsSuccess) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarParkExperiences$recommender_lib_release = oldOnboardingViewModel.parkExperiences$recommender_lib_release()) != null) {
            r0VarParkExperiences$recommender_lib_release.setValue(event.getPayload());
        }
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hideLoader();
        }
        PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
        if (prePlanningFragment2 != null) {
            PrePlanningFragment.onContinuePressed$default(prePlanningFragment2, false, 1, null);
        }
    }

    @Subscribe
    public final void onGetPriorityExperiencesEvent(@NotNull GetPriorityExperiencesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            return;
        }
        View view = getView();
        if (view != null) {
            view.setVisibility(0);
        }
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hideLoader();
        }
        PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
        if (prePlanningFragment2 != null) {
            PrePlanningFragment.fadeIn$default(prePlanningFragment2, null, 1, null);
        }
        showGenericErrorBanner(this, true, false);
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        getPriorityExperiences();
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViewObserving();
    }

    public final void retryGetExperiences() {
        getPriorityExperiences();
    }

    public final void setExperiencesAnalytics(@NotNull ExperiencesAnalytics experiencesAnalytics) {
        Intrinsics.checkNotNullParameter(experiencesAnalytics, "<set-?>");
        this.experiencesAnalytics = experiencesAnalytics;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void showFragment() {
        if (isVisible() || !isAdded()) {
            return;
        }
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        androidx.fragment.app.n0 n0VarR = parentFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
        n0VarR.v(R.id.welcome_fragment_container, this);
        n0VarR.k();
    }
}
