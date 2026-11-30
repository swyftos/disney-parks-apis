package com.disney.wdpro.recommender.core.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.OnboardingCompleteAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.interfaces.ActivityActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.core.viewmodels.event.BuildItineraryAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.BuildItineraryV3Attempt;
import com.disney.wdpro.recommender.core.viewmodels.event.BuildRecommendationsV3Attempt;
import com.disney.wdpro.recommender.core.viewmodels.event.Event;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.PerformanceUtils;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 _2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001_B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0005J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J\u0019\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b&\u0010%R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b6\u00107\u0012\u0004\b<\u0010\u0005\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001c\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00060\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006`"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/GenerateItineraryFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "<init>", "()V", "", "setupViewObserving", "generateItinerary", "setShownNotAllMustDos", "processSuccessBuildAttempt", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "retryGenerateItinerary", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "onCurrentPageActivate", "onCurrentPageDeactivate", "showFragment", "hideFragment", "", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/OnboardingCompleteAnalytics;", "onboardingCompleteAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/OnboardingCompleteAnalytics;", "getOnboardingCompleteAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/OnboardingCompleteAnalytics;", "setOnboardingCompleteAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/OnboardingCompleteAnalytics;)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lkotlin/Function0;", "itineraryAction", "Lkotlin/jvm/functions/Function0;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenerateItineraryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenerateItineraryFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GenerateItineraryFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,275:1\n1563#2:276\n1634#2,3:277\n28#3,12:280\n28#3,12:292\n*S KotlinDebug\n*F\n+ 1 GenerateItineraryFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GenerateItineraryFragment\n*L\n195#1:276\n195#1:277,3\n247#1:280,12\n255#1:292,12\n*E\n"})
public final class GenerateItineraryFragment extends RecommenderBaseFragment implements ErrorBannerFragment.d, ViewPageActions {

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Inject
    public FacilityManager facilityManager;
    private Function0<Unit> itineraryAction;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @Inject
    public OnboardingCompleteAnalytics onboardingCompleteAnalytics;

    @Inject
    public SharedPreferences sharedPreferences;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/GenerateItineraryFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/GenerateItineraryFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ GenerateItineraryFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final GenerateItineraryFragment newInstance(@Nullable Bundle args) {
            GenerateItineraryFragment generateItineraryFragment = new GenerateItineraryFragment();
            generateItineraryFragment.setArguments(args);
            return generateItineraryFragment;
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
                iArr[RecommenderEntryPoint.Onboarding_ParkHopper.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_Onboarded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_PreArrival.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_RopeDrop.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void generateItinerary() {
        Function0<Unit> function0;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showLoader(getRecommenderThemer().getString(MerlinStringType.ItineraryOnboardingLoadingDescription));
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.allowPendingItineraryAttempt$recommender_lib_release();
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        Long l = null;
        RecommenderEntryPoint recommenderEntryPoint = (oldOnboardingViewModel2 == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel2.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue();
        if ((recommenderEntryPoint == null ? -1 : WhenMappings.$EnumSwitchMapping$0[recommenderEntryPoint.ordinal()]) == 1) {
            try {
                DateTimeUtils dateTimeUtils = getDateTimeUtils();
                com.disney.wdpro.commons.x time = getTime();
                OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
                if (oldOnboardingViewModel3 != null && (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel3.selectedDate$recommender_lib_release()) != null) {
                    l = (Long) r0VarSelectedDate$recommender_lib_release.getValue();
                }
                Intrinsics.checkNotNull(l);
                Date dateJ = time.j(l.longValue());
                Intrinsics.checkNotNullExpressionValue(dateJ, "getDate(...)");
                function0 = dateTimeUtils.differenceBetweenDays(dateJ, getDateTimeUtils().serverTodayStart()) > 0 ? new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.w
                    public final Object invoke() {
                        return GenerateItineraryFragment.generateItinerary$lambda$0(this.a);
                    }
                } : new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.x
                    public final Object invoke() {
                        return GenerateItineraryFragment.generateItinerary$lambda$1(this.a);
                    }
                };
            } catch (Exception unused) {
                function0 = new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.y
                    public final Object invoke() {
                        return GenerateItineraryFragment.generateItinerary$lambda$2(this.a);
                    }
                };
            }
        } else {
            function0 = new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.z
                public final Object invoke() {
                    return GenerateItineraryFragment.generateItinerary$lambda$3(this.a);
                }
            };
        }
        this.itineraryAction = function0;
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generateItinerary$lambda$0(GenerateItineraryFragment generateItineraryFragment) {
        OldOnboardingViewModel oldOnboardingViewModel = generateItineraryFragment.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.buildItinerary$recommender_lib_release();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generateItinerary$lambda$1(GenerateItineraryFragment generateItineraryFragment) {
        generateItineraryFragment.setShownNotAllMustDos();
        OldOnboardingViewModel oldOnboardingViewModel = generateItineraryFragment.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.buildItinerary$recommender_lib_release();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generateItinerary$lambda$2(GenerateItineraryFragment generateItineraryFragment) {
        generateItineraryFragment.setShownNotAllMustDos();
        OldOnboardingViewModel oldOnboardingViewModel = generateItineraryFragment.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.buildItinerary$recommender_lib_release();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generateItinerary$lambda$3(GenerateItineraryFragment generateItineraryFragment) {
        generateItineraryFragment.setShownNotAllMustDos();
        OldOnboardingViewModel oldOnboardingViewModel = generateItineraryFragment.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.buildItinerary$recommender_lib_release();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void getSharedPreferences$annotations() {
    }

    private final void processSuccessBuildAttempt() {
        androidx.lifecycle.r0<Float> r0VarOnboardingBatteryStart$recommender_lib_release;
        androidx.lifecycle.r0<Long> r0VarOnboardingStartTime$recommender_lib_release;
        com.disney.wdpro.aligator.c baseNavigator;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        int i;
        Object second;
        String parkName;
        androidx.lifecycle.r0<Float> r0VarRopeDropBatteryStart$recommender_lib_release;
        androidx.lifecycle.r0<Long> r0VarRopeDropStartTime$recommender_lib_release;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release2;
        View view = getView();
        if (view != null) {
            view.setVisibility(0);
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        RecommenderEntryPoint recommenderEntryPoint = (oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release2 = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release2.getValue();
        int i2 = recommenderEntryPoint == null ? -1 : WhenMappings.$EnumSwitchMapping$0[recommenderEntryPoint.ordinal()];
        if (i2 == 2 || i2 == 3 || i2 == 4) {
            PerformanceUtils performanceUtils = PerformanceUtils.INSTANCE;
            com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            Long l = (oldOnboardingViewModel2 == null || (r0VarOnboardingStartTime$recommender_lib_release = oldOnboardingViewModel2.onboardingStartTime$recommender_lib_release()) == null) ? null : (Long) r0VarOnboardingStartTime$recommender_lib_release.getValue();
            OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
            Float f = (oldOnboardingViewModel3 == null || (r0VarOnboardingBatteryStart$recommender_lib_release = oldOnboardingViewModel3.onboardingBatteryStart$recommender_lib_release()) == null) ? null : (Float) r0VarOnboardingBatteryStart$recommender_lib_release.getValue();
            Intent intent = requireActivity().getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            performanceUtils.logExperienceTime(oVar, RecommenderConstants.RECOMMENDER_PERFORMANCE_ONBOARDING_TIME, l, f, intent);
        } else if (i2 == 5) {
            PerformanceUtils performanceUtils2 = PerformanceUtils.INSTANCE;
            com.disney.wdpro.analytics.o oVar2 = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(oVar2, "crashHelper");
            OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
            Long l2 = (oldOnboardingViewModel4 == null || (r0VarRopeDropStartTime$recommender_lib_release = oldOnboardingViewModel4.ropeDropStartTime$recommender_lib_release()) == null) ? null : (Long) r0VarRopeDropStartTime$recommender_lib_release.getValue();
            OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
            Float f2 = (oldOnboardingViewModel5 == null || (r0VarRopeDropBatteryStart$recommender_lib_release = oldOnboardingViewModel5.ropeDropBatteryStart$recommender_lib_release()) == null) ? null : (Float) r0VarRopeDropBatteryStart$recommender_lib_release.getValue();
            Intent intent2 = requireActivity().getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            performanceUtils2.logExperienceTime(oVar2, RecommenderConstants.RECOMMENDER_PERFORMANCE_ROPE_DROP_TIME, l2, f2, intent2);
        }
        requireActivity().setResult(10);
        requireActivity().finish();
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(getRecommenderThemer().getString(MerlinStringType.ItineraryDayDeepLink)).k();
        OldOnboardingViewModel oldOnboardingViewModel6 = this.viewModel;
        if (oldOnboardingViewModel6 != null) {
            long jOrTodayTrimedTime = DateTimeUtilsKt.orTodayTrimedTime(getTime(), (Long) oldOnboardingViewModel6.selectedDate$recommender_lib_release().getValue());
            List list = (List) oldOnboardingViewModel6.guestsInParty$recommender_lib_release().getValue();
            if (list != null) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
                }
                Pair<Integer, String> partyInfo$recommender_lib_release = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList);
                int iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
                second = partyInfo$recommender_lib_release.getSecond();
                i = iIntValue;
            } else {
                i = 0;
                second = "";
            }
            String str = (String) oldOnboardingViewModel6.selectedParkId$recommender_lib_release().getValue();
            String strSubstringBefore$default = str != null ? StringsKt.substringBefore$default(str, ';', (String) null, 2, (Object) null) : null;
            RecommenderThemer recommenderThemer = getRecommenderThemer();
            if (strSubstringBefore$default == null) {
                strSubstringBefore$default = "";
            }
            ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(strSubstringBefore$default);
            String str2 = (itineraryParkHeader == null || (parkName = itineraryParkHeader.getParkName()) == null) ? "" : parkName;
            OnboardingCompleteAnalytics onboardingCompleteAnalytics = getOnboardingCompleteAnalytics();
            String simpleName = GenerateItineraryFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            onboardingCompleteAnalytics.trackOnboardingFinalLoading(simpleName, str2, jOrTodayTrimedTime, i, (String) second);
        }
        OldOnboardingViewModel oldOnboardingViewModel7 = this.viewModel;
        if (oldOnboardingViewModel7 != null && (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel7.onboardingFlowEntryPoint$recommender_lib_release()) != null) {
            r0VarOnboardingFlowEntryPoint$recommender_lib_release.setValue((Object) null);
        }
        getSharedPreferences().edit().putBoolean(RecommenderConstants.SHARED_PREFS_IGNORE_REFRESH, true).apply();
        getSharedPreferences().edit().putBoolean(RecommenderConstants.SHARED_PREFS_IGNORE_REFRESH_HOME_TILE, true).apply();
        OldOnboardingViewModel oldOnboardingViewModel8 = this.viewModel;
        String itineraryDateOrSelectedDateString$recommender_lib_release = oldOnboardingViewModel8 != null ? oldOnboardingViewModel8.getItineraryDateOrSelectedDateString$recommender_lib_release() : null;
        if (itineraryDateOrSelectedDateString$recommender_lib_release != null) {
            deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(getRecommenderThemer().getThemedString(RecommenderConstants.MY_DAY_DEEPLINK_WITH_DATE, MapsKt.mapOf(new Pair[]{TuplesKt.to("site", RecommenderItineraryUtils.INSTANCE.getSiteScheme(getDestinationCode())), TuplesKt.to("date", itineraryDateOrSelectedDateString$recommender_lib_release)}))).k();
        }
        ActivityActions activityActions = getActivityActions();
        if (activityActions == null || (baseNavigator = activityActions.getBaseNavigator()) == null) {
            return;
        }
        baseNavigator.o(deepLinkNavigationEntryK);
    }

    private final void setShownNotAllMustDos() {
        Date itineraryDateOrSelectedDate$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (itineraryDateOrSelectedDate$recommender_lib_release = oldOnboardingViewModel.getItineraryDateOrSelectedDate$recommender_lib_release()) == null || !getTime().L(itineraryDateOrSelectedDate$recommender_lib_release.getTime())) {
            return;
        }
        getSharedPreferences().edit().putBoolean(RecommenderConstants.REC_HAS_SHOWN_ALL_MUST_DOS, false).apply();
    }

    private final void setupViewObserving() {
        androidx.lifecycle.m0<Event<BuildItineraryV3Attempt>> buildItineraryV3Attempt;
        androidx.lifecycle.m0<Event<BuildItineraryAttempt>> buildItineraryAttempt;
        androidx.lifecycle.m0<Event<BuildRecommendationsV3Attempt>> buildRecommendationsV3Attempt;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (buildRecommendationsV3Attempt = oldOnboardingViewModel.getBuildRecommendationsV3Attempt()) != null) {
            buildRecommendationsV3Attempt.observe(getViewLifecycleOwner(), new GenerateItineraryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.t
                public final Object invoke(Object obj) {
                    return GenerateItineraryFragment.setupViewObserving$lambda$0(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (buildItineraryAttempt = oldOnboardingViewModel2.getBuildItineraryAttempt()) != null) {
            buildItineraryAttempt.observe(getViewLifecycleOwner(), new GenerateItineraryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.u
                public final Object invoke(Object obj) {
                    return GenerateItineraryFragment.setupViewObserving$lambda$1(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 == null || (buildItineraryV3Attempt = oldOnboardingViewModel3.getBuildItineraryV3Attempt()) == null) {
            return;
        }
        buildItineraryV3Attempt.observe(getViewLifecycleOwner(), new GenerateItineraryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.v
            public final Object invoke(Object obj) {
                return GenerateItineraryFragment.setupViewObserving$lambda$2(this.a, (Event) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$0(GenerateItineraryFragment generateItineraryFragment, Event event) {
        String error = ((BuildRecommendationsV3Attempt) event.peekContent()).getError();
        if (error == null || StringsKt.isBlank(error)) {
            generateItineraryFragment.processSuccessBuildAttempt();
        } else {
            View view = generateItineraryFragment.getView();
            if (view != null) {
                view.setVisibility(4);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$1(GenerateItineraryFragment generateItineraryFragment, Event event) {
        String error = ((BuildItineraryAttempt) event.peekContent()).getError();
        if (error == null || StringsKt.isBlank(error)) {
            generateItineraryFragment.processSuccessBuildAttempt();
        } else {
            View view = generateItineraryFragment.getView();
            if (view != null) {
                view.setVisibility(4);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$2(GenerateItineraryFragment generateItineraryFragment, Event event) {
        String error = ((BuildItineraryV3Attempt) event.peekContent()).getError();
        if (error == null || StringsKt.isBlank(error)) {
            generateItineraryFragment.processSuccessBuildAttempt();
        } else {
            View view = generateItineraryFragment.getView();
            if (view != null) {
                view.setVisibility(4);
            }
        }
        return Unit.INSTANCE;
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
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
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
    public final OnboardingCompleteAnalytics getOnboardingCompleteAnalytics() {
        OnboardingCompleteAnalytics onboardingCompleteAnalytics = this.onboardingCompleteAnalytics;
        if (onboardingCompleteAnalytics != null) {
            return onboardingCompleteAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onboardingCompleteAnalytics");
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
    public void hideFragment() {
        PrePlanningFragment prePlanningFragment;
        FragmentManager parentFragmentManager;
        if (isHidden() || (prePlanningFragment = getPrePlanningFragment()) == null || (parentFragmentManager = prePlanningFragment.getParentFragmentManager()) == null) {
            return;
        }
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
        return inflater.inflate(R.layout.fragment_generate_itinerary, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        generateItinerary();
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.ignoreAnyPendingItineraryAttempt$recommender_lib_release();
        }
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
        requireActivity().finish();
    }

    public void onErrorBannerRetry(@Nullable String tag) {
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        generateItinerary();
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViewObserving();
    }

    public final void retryGenerateItinerary() {
        generateItinerary();
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setOnboardingCompleteAnalytics(@NotNull OnboardingCompleteAnalytics onboardingCompleteAnalytics) {
        Intrinsics.checkNotNullParameter(onboardingCompleteAnalytics, "<set-?>");
        this.onboardingCompleteAnalytics = onboardingCompleteAnalytics;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void showFragment() {
        PrePlanningFragment prePlanningFragment;
        FragmentManager parentFragmentManager;
        if (isVisible() || (prePlanningFragment = getPrePlanningFragment()) == null || (parentFragmentManager = prePlanningFragment.getParentFragmentManager()) == null) {
            return;
        }
        androidx.fragment.app.n0 n0VarR = parentFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
        n0VarR.v(R.id.welcome_fragment_container, this);
        n0VarR.k();
    }
}
