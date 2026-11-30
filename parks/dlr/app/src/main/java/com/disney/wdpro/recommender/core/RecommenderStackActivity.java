package com.disney.wdpro.recommender.core;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.fragments.BackgroundFragment;
import com.disney.wdpro.recommender.core.fragments.ItineraryFragment;
import com.disney.wdpro.recommender.core.fragments.LottieLoaderFragment;
import com.disney.wdpro.recommender.core.fragments.LottieTransitionAnimationsFragment;
import com.disney.wdpro.recommender.core.fragments.PrePlanningFragment;
import com.disney.wdpro.recommender.core.interfaces.ActivityActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.services.model.GuestType;
import com.disney.wdpro.recommender.services.model.ResortGuestType;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.support.activities.n;
import com.google.android.material.bottomsheet.b;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0001ZB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015J1\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\u001f\u001a\u00020\u00072\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0004\b\u001f\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0004R(\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b.\u0010\u0004\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR$\u0010Y\u001a\u00020S2\u0006\u0010T\u001a\u00020S8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bU\u0010V\"\u0004\bW\u0010X¨\u0006["}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderStackActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/recommender/core/interfaces/ActivityActions;", "<init>", "()V", "Landroid/os/Bundle;", "data", "", "startFlow", "(Landroid/os/Bundle;)V", "savedInstanceState", "onCreate", "onPostCreate", "onBackPressed", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/google/android/material/bottomsheet/b;", "peekView", "showPeekView", "(Lcom/google/android/material/bottomsheet/b;)V", "showPeekViewNow", "hidePeekView", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "withAnims", "", "noPush", "withLoginCheck", "navigateTo", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/aligator/NavigationEntry$b;ZZ)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "", "navigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "navigateBack", "finish", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "prePlanningFragment", "Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "loaderFragment", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "Lcom/disney/wdpro/recommender/core/fragments/BackgroundFragment;", "backgroundFragment", "Lcom/disney/wdpro/recommender/core/fragments/BackgroundFragment;", "Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;", "uiFragment", "Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;", "Lcom/disney/wdpro/aligator/c;", "_", "getBaseNavigator", "()Lcom/disney/wdpro/aligator/c;", "setBaseNavigator", "(Lcom/disney/wdpro/aligator/c;)V", "baseNavigator", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderStackActivity extends DaggerOptionalFoundationStackActivity implements ActivityActions {

    @Nullable
    private BackgroundFragment backgroundFragment;

    @Inject
    public FacilityManager facilityManager;

    @Nullable
    private LottieLoaderFragment loaderFragment;
    private PrePlanningFragment prePlanningFragment;

    @Inject
    public RecommenderThemer recommenderThemer;

    @Inject
    public SharedPreferences sharedPreferences;

    @Nullable
    private LottieTransitionAnimationsFragment uiFragment;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderStackActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) RecommenderStackActivity.class);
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
                iArr[RecommenderEntryPoint.Onboarding_PreArrival.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_ParkHopper.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommenderEntryPoint.GeniePlusStandalone.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getSharedPreferences$annotations() {
    }

    private final void startFlow(Bundle data) {
        String string;
        r0<HashMap<String, List<Long>>> r0VarPassedInParkHoppingTimes$recommender_lib_release;
        Object obj;
        r0<HashMap<String, List<Long>>> r0VarPassedInParkHoppingTimes$recommender_lib_release2;
        String string2;
        OldOnboardingViewModel oldOnboardingViewModel;
        r0<String> r0VarPassedItineraryAnalyticsEntitlements$recommender_lib_release;
        r0<Float> r0VarGeniePlusPrice$recommender_lib_release;
        String string3;
        OldOnboardingViewModel oldOnboardingViewModel2;
        r0<Boolean> r0VarHasEnteredPark$recommender_lib_release;
        String string4;
        OldOnboardingViewModel oldOnboardingViewModel3;
        r0<String> r0VarPassedInConfirmationNumber$recommender_lib_release;
        String string5;
        OldOnboardingViewModel oldOnboardingViewModel4;
        r0<ResortGuestType> r0VarResortGuestType$recommender_lib_release;
        String string6;
        OldOnboardingViewModel oldOnboardingViewModel5;
        r0<String> r0VarSelectedParkId$recommender_lib_release;
        String string7;
        OldOnboardingViewModel oldOnboardingViewModel6;
        r0<String> r0VarPassedItineraryAnalyticsEntitlements$recommender_lib_release2;
        r0<Boolean> r0VarIsEditingPreferences$recommender_lib_release;
        String string8;
        OldOnboardingViewModel oldOnboardingViewModel7;
        r0<GuestType> r0VarGuestType$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel8;
        r0<String> r0VarPassedInGuestIds$recommender_lib_release;
        String string9;
        String strReplace$default;
        String string10;
        OldOnboardingViewModel oldOnboardingViewModel9;
        r0<Boolean> r0VarHasEnteredPark$recommender_lib_release2;
        r0<Boolean> r0VarHasGeniePlus$recommender_lib_release;
        r0<Boolean> r0VarHasOnboarded$recommender_lib_release;
        r0<Boolean> r0VarShowParkHopToggle$recommender_lib_release;
        String string11;
        OldOnboardingViewModel oldOnboardingViewModel10;
        r0<String> r0VarSelectedParkId$recommender_lib_release2;
        String string12;
        OldOnboardingViewModel oldOnboardingViewModel11;
        OldOnboardingViewModel oldOnboardingViewModel12;
        r0<Boolean> r0VarSkipEAs$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel13;
        r0<Boolean> r0VarSkipVQs$recommender_lib_release;
        getRecommenderThemer().refreshDocuments();
        this.prePlanningFragment = PrePlanningFragment.INSTANCE.newInstance(data);
        LottieLoaderFragment lottieLoaderFragmentNewInstance = LottieLoaderFragment.INSTANCE.newInstance(data);
        this.loaderFragment = lottieLoaderFragmentNewInstance;
        Fragment fragment = null;
        if (lottieLoaderFragmentNewInstance != null) {
            getSupportFragmentManager().r().b(R.id.lottie_loader, lottieLoaderFragmentNewInstance).k();
            PrePlanningFragment prePlanningFragment = this.prePlanningFragment;
            if (prePlanningFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prePlanningFragment");
                prePlanningFragment = null;
            }
            prePlanningFragment.setLoaderFragment(lottieLoaderFragmentNewInstance);
        }
        BackgroundFragment backgroundFragmentNewInstance = BackgroundFragment.INSTANCE.newInstance(data);
        this.backgroundFragment = backgroundFragmentNewInstance;
        if (backgroundFragmentNewInstance != null) {
            getSupportFragmentManager().r().b(R.id.backgroundFrame, backgroundFragmentNewInstance).k();
        }
        if (data == null || (string = data.getString(RecommenderConstants.ENTRY_POINT, RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.toString())) == null) {
            string = RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.toString();
        }
        RecommenderEntryPoint recommenderEntryPointValueOf = RecommenderEntryPoint.valueOf(string);
        String string13 = data != null ? data.getString(QueryParametersConstants.QP_DAY_VIEW, null) : null;
        Boolean boolValueOf = data != null ? Boolean.valueOf(data.getBoolean(QueryParametersConstants.QP_SKIP_VQS, false)) : null;
        if (boolValueOf != null && (oldOnboardingViewModel13 = this.viewModel) != null && (r0VarSkipVQs$recommender_lib_release = oldOnboardingViewModel13.skipVQs$recommender_lib_release()) != null) {
            r0VarSkipVQs$recommender_lib_release.setValue(boolValueOf);
        }
        Boolean boolValueOf2 = data != null ? Boolean.valueOf(data.getBoolean(QueryParametersConstants.QP_SKIP_EAS, false)) : null;
        if (boolValueOf2 != null && (oldOnboardingViewModel12 = this.viewModel) != null && (r0VarSkipEAs$recommender_lib_release = oldOnboardingViewModel12.skipEAs$recommender_lib_release()) != null) {
            r0VarSkipEAs$recommender_lib_release.setValue(boolValueOf2);
        }
        if (data != null && (string12 = data.getString("date", null)) != null && (oldOnboardingViewModel11 = this.viewModel) != null) {
            oldOnboardingViewModel11.updateDate$recommender_lib_release(string12);
        }
        if (data != null && (string11 = data.getString("parkId")) != null && (oldOnboardingViewModel10 = this.viewModel) != null && (r0VarSelectedParkId$recommender_lib_release2 = oldOnboardingViewModel10.selectedParkId$recommender_lib_release()) != null) {
            r0VarSelectedParkId$recommender_lib_release2.setValue(string11);
        }
        if (data != null) {
            boolean z = data.getBoolean("hasOnboarded", false);
            OldOnboardingViewModel oldOnboardingViewModel14 = this.viewModel;
            if (oldOnboardingViewModel14 != null && (r0VarShowParkHopToggle$recommender_lib_release = oldOnboardingViewModel14.showParkHopToggle$recommender_lib_release()) != null) {
                r0VarShowParkHopToggle$recommender_lib_release.setValue(Boolean.valueOf(z));
            }
            OldOnboardingViewModel oldOnboardingViewModel15 = this.viewModel;
            if (oldOnboardingViewModel15 != null && (r0VarHasOnboarded$recommender_lib_release = oldOnboardingViewModel15.hasOnboarded$recommender_lib_release()) != null) {
                r0VarHasOnboarded$recommender_lib_release.setValue(Boolean.valueOf(z));
            }
        }
        if (data != null) {
            boolean z2 = data.getBoolean(QueryParametersConstants.QP_IS_PARK_HOP_ELIGIBLE, false);
            OldOnboardingViewModel oldOnboardingViewModel16 = this.viewModel;
            if (oldOnboardingViewModel16 != null) {
                oldOnboardingViewModel16.setParkHopperFlow(z2);
            }
        }
        if (data != null) {
            boolean z3 = data.getBoolean("hasGeniePlus", false);
            OldOnboardingViewModel oldOnboardingViewModel17 = this.viewModel;
            if (oldOnboardingViewModel17 != null && (r0VarHasGeniePlus$recommender_lib_release = oldOnboardingViewModel17.hasGeniePlus$recommender_lib_release()) != null) {
                r0VarHasGeniePlus$recommender_lib_release.setValue(Boolean.valueOf(z3));
            }
        }
        if (data != null && (string10 = data.getString("hasGateClicked")) != null && (oldOnboardingViewModel9 = this.viewModel) != null && (r0VarHasEnteredPark$recommender_lib_release2 = oldOnboardingViewModel9.hasEnteredPark$recommender_lib_release()) != null) {
            r0VarHasEnteredPark$recommender_lib_release2.setValue(Boolean.valueOf(Intrinsics.areEqual(string10, StringUtils.STRING_TRUE)));
        }
        String strReplace$default2 = (data == null || (string9 = data.getString("guestIds", null)) == null || (strReplace$default = StringsKt.replace$default(string9, "[", "", false, 4, (Object) null)) == null) ? null : StringsKt.replace$default(strReplace$default, "]", "", false, 4, (Object) null);
        if (strReplace$default2 != null && (oldOnboardingViewModel8 = this.viewModel) != null && (r0VarPassedInGuestIds$recommender_lib_release = oldOnboardingViewModel8.passedInGuestIds$recommender_lib_release()) != null) {
            r0VarPassedInGuestIds$recommender_lib_release.setValue(strReplace$default2);
        }
        if (data != null && (string8 = data.getString("guestType")) != null && (oldOnboardingViewModel7 = this.viewModel) != null && (r0VarGuestType$recommender_lib_release = oldOnboardingViewModel7.guestType$recommender_lib_release()) != null) {
            r0VarGuestType$recommender_lib_release.setValue(GuestType.valueOf(string8));
        }
        if (data != null) {
            boolean z4 = data.getBoolean(RecommenderConstants.DeepLinkParameters.EDIT_PREFERENCES, false);
            OldOnboardingViewModel oldOnboardingViewModel18 = this.viewModel;
            if (oldOnboardingViewModel18 != null && (r0VarIsEditingPreferences$recommender_lib_release = oldOnboardingViewModel18.isEditingPreferences$recommender_lib_release()) != null) {
                r0VarIsEditingPreferences$recommender_lib_release.setValue(Boolean.valueOf(z4));
            }
        }
        if (data != null && (string7 = data.getString(QueryParametersConstants.QP_ITINERARY_ANALYTICS_ENTITLEMENTS)) != null && (oldOnboardingViewModel6 = this.viewModel) != null && (r0VarPassedItineraryAnalyticsEntitlements$recommender_lib_release2 = oldOnboardingViewModel6.passedItineraryAnalyticsEntitlements$recommender_lib_release()) != null) {
            r0VarPassedItineraryAnalyticsEntitlements$recommender_lib_release2.setValue(string7);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[recommenderEntryPointValueOf.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            LottieTransitionAnimationsFragment lottieTransitionAnimationsFragmentNewInstance = LottieTransitionAnimationsFragment.INSTANCE.newInstance(data, recommenderEntryPointValueOf);
            this.uiFragment = lottieTransitionAnimationsFragmentNewInstance;
            Intrinsics.checkNotNull(lottieTransitionAnimationsFragmentNewInstance, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.LottieTransitionAnimationsFragment");
            lottieTransitionAnimationsFragmentNewInstance.setNumProgStars(6);
            LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.uiFragment;
            if (lottieTransitionAnimationsFragment != null) {
                getSupportFragmentManager().r().b(R.id.lottie_lamp, lottieTransitionAnimationsFragment).k();
                PrePlanningFragment prePlanningFragment2 = this.prePlanningFragment;
                if (prePlanningFragment2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prePlanningFragment");
                    prePlanningFragment2 = null;
                }
                prePlanningFragment2.setUiFragment(lottieTransitionAnimationsFragment);
            }
            if (data == null || (obj = data.get(RecommenderConstants.DeepLinkParameters.PARK_HOPPING_TIMES)) == null) {
                OldOnboardingViewModel oldOnboardingViewModel19 = this.viewModel;
                if (oldOnboardingViewModel19 != null && (r0VarPassedInParkHoppingTimes$recommender_lib_release = oldOnboardingViewModel19.passedInParkHoppingTimes$recommender_lib_release()) != null) {
                    r0VarPassedInParkHoppingTimes$recommender_lib_release.setValue((Object) null);
                }
            } else {
                OldOnboardingViewModel oldOnboardingViewModel20 = this.viewModel;
                if (oldOnboardingViewModel20 != null && (r0VarPassedInParkHoppingTimes$recommender_lib_release2 = oldOnboardingViewModel20.passedInParkHoppingTimes$recommender_lib_release()) != null) {
                    r0VarPassedInParkHoppingTimes$recommender_lib_release2.setValue((HashMap) obj);
                }
            }
        } else if (i == 4) {
            if (data != null && (string6 = data.getString("parkId")) != null && (oldOnboardingViewModel5 = this.viewModel) != null && (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel5.selectedParkId$recommender_lib_release()) != null) {
                r0VarSelectedParkId$recommender_lib_release.setValue(string6);
            }
            if (data != null && (string5 = data.getString(QueryParametersConstants.QP_RESORT_GUEST_TYPE)) != null && (oldOnboardingViewModel4 = this.viewModel) != null && (r0VarResortGuestType$recommender_lib_release = oldOnboardingViewModel4.resortGuestType$recommender_lib_release()) != null) {
                r0VarResortGuestType$recommender_lib_release.setValue(ResortGuestType.valueOf(string5));
            }
            if (data != null && (string4 = data.getString("confirmationNumber")) != null && (oldOnboardingViewModel3 = this.viewModel) != null && (r0VarPassedInConfirmationNumber$recommender_lib_release = oldOnboardingViewModel3.passedInConfirmationNumber$recommender_lib_release()) != null) {
                r0VarPassedInConfirmationNumber$recommender_lib_release.setValue(string4);
            }
            if (data != null && (string3 = data.getString("hasGateClicked")) != null && (oldOnboardingViewModel2 = this.viewModel) != null && (r0VarHasEnteredPark$recommender_lib_release = oldOnboardingViewModel2.hasEnteredPark$recommender_lib_release()) != null) {
                r0VarHasEnteredPark$recommender_lib_release.setValue(Boolean.valueOf(Intrinsics.areEqual(string3, StringUtils.STRING_TRUE)));
            }
            if (data != null && data.containsKey(QueryParametersConstants.QP_GENIE_PLUS_PRICE)) {
                float f = data.getFloat(QueryParametersConstants.QP_GENIE_PLUS_PRICE);
                OldOnboardingViewModel oldOnboardingViewModel21 = this.viewModel;
                if (oldOnboardingViewModel21 != null && (r0VarGeniePlusPrice$recommender_lib_release = oldOnboardingViewModel21.geniePlusPrice$recommender_lib_release()) != null) {
                    r0VarGeniePlusPrice$recommender_lib_release.setValue(Float.valueOf(f));
                }
            }
            if (data != null && (string2 = data.getString(QueryParametersConstants.QP_ITINERARY_ANALYTICS_ENTITLEMENTS)) != null && (oldOnboardingViewModel = this.viewModel) != null && (r0VarPassedItineraryAnalyticsEntitlements$recommender_lib_release = oldOnboardingViewModel.passedItineraryAnalyticsEntitlements$recommender_lib_release()) != null) {
                r0VarPassedItineraryAnalyticsEntitlements$recommender_lib_release.setValue(string2);
            }
        }
        if (string13 != null) {
            ((d) this).navigator.v(ItineraryFragment.INSTANCE.newInstance(data)).m().navigate();
            return;
        }
        c cVar = ((d) this).navigator;
        Fragment fragment2 = this.prePlanningFragment;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prePlanningFragment");
        } else {
            fragment = fragment2;
        }
        cVar.v(fragment).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ActivityActions
    @NotNull
    public c getBaseNavigator() {
        c cVar = ((d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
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
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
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
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void hidePeekView(@NotNull b peekView) {
        Intrinsics.checkNotNullParameter(peekView, "peekView");
        if (peekView.isVisible()) {
            peekView.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.recommender.core.interfaces.ActivityActions
    public void navigateBack() {
        setTitle("");
        ((d) this).navigator.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.recommender.core.interfaces.ActivityActions
    public void navigateTo(@NotNull Fragment fragment, @Nullable NavigationEntry.b withAnims, boolean noPush, boolean withLoginCheck) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        setTitle("");
        FragmentNavigationEntry.b bVarV = ((d) this).navigator.v(fragment);
        if (withAnims != null) {
            bVarV.withAnimations(withAnims);
        }
        if (noPush) {
            bVarV.m();
        }
        if (withLoginCheck) {
            bVarV.withLoginCheck();
        }
        bVarV.navigate();
    }

    public void onBackPressed() {
        List<im.a> listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        for (im.a aVar : listE0) {
            if ((aVar instanceof im.a) && aVar.onBackPressed()) {
                return;
            }
        }
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((RecommenderComponentProvider) application).getRecommenderComponent().inject(this);
        this.viewModel = (OldOnboardingViewModel) v1.f(this, getViewModelFactory()).a(OldOnboardingViewModel.class);
        super/*androidx.appcompat.app.d*/.setContentView(R.layout.activity_recommender_stack);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = getApplicationContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        startFlow(getIntent().getExtras());
        n stackComponent = getStackComponent();
        if (stackComponent != null) {
            stackComponent.hideHeaderNoAnimation();
        }
        if (savedInstanceState != null) {
            if (getSharedPreferences().contains(RecommenderConstants.WELCOME_PAGE_SEEN_TIME)) {
                ((FrameLayout) findViewById(R.id.lottie_lamp)).setVisibility(8);
            } else {
                ((FrameLayout) findViewById(R.id.lottie_lamp)).setVisibility(0);
            }
        }
    }

    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        PrePlanningFragment prePlanningFragment = this.prePlanningFragment;
        if (prePlanningFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prePlanningFragment");
            prePlanningFragment = null;
        }
        prePlanningFragment.updateArguments(intent.getExtras());
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
    }

    protected void onPostCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.appcompat.app.d*/.onPostCreate(savedInstanceState);
        if (savedInstanceState != null) {
            ((d) this).crashHelper.recordHandledException(new Exception("RecommenderStackActivity is trying to restore"));
        }
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ActivityActions
    public void setBaseNavigator(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "_");
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void showPeekView(@NotNull b peekView) {
        Intrinsics.checkNotNullParameter(peekView, "peekView");
        if (peekView.isVisible()) {
            return;
        }
        peekView.show(getSupportFragmentManager(), peekView.getTag());
    }

    public final void showPeekViewNow(@NotNull b peekView) {
        Intrinsics.checkNotNullParameter(peekView, "peekView");
        if (peekView.isVisible()) {
            return;
        }
        peekView.showNow(getSupportFragmentManager(), peekView.getTag());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.recommender.core.interfaces.ActivityActions
    public void navigateTo(@Nullable NavigationEntry<? extends Object> navigationEntry) {
        if (navigationEntry != null) {
            setTitle("");
            ((d) this).navigator.o(navigationEntry);
        }
    }
}
