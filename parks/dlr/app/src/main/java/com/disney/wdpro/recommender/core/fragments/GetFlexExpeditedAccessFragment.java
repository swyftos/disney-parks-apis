package com.disney.wdpro.recommender.core.fragments;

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
import com.disney.wdpro.recommender.RecommenderBlankDateException;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkTimeData;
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
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessMainAdapter;
import com.disney.wdpro.recommender.ui.get_ea.GetFlexExpeditedAccessItemAdapter;
import com.disney.wdpro.recommender.ui.sticky_headers.StickyHeadersItemDecoration;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballAnimationUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballItemAnimator;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 y2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001yB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u001d\u0010\u0017\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001a\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001d\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0006J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J-\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00072\u0006\u00100\u001a\u00020-2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u00020\u00072\b\u00103\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\u00072\b\u00103\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u0010\u0006J\u000f\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u0010\u0006J\u0017\u00109\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b9\u00105J\u0017\u0010:\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u00105J\r\u0010;\u001a\u00020\u0007¢\u0006\u0004\b;\u0010\u0006R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u0018\u0010q\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w¨\u0006z"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/GetFlexExpeditedAccessFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "Lcom/disney/wdpro/recommender/core/interfaces/GetExpeditedAccessActions;", "<init>", "()V", "", "processContinueButtonAnalytics", "", "shouldRequestEAExperiences", "()Z", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "eaExperience", "", "facilityId", "Lkotlin/Pair;", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry$b;", "generateFlexEANavigationEntry", "(Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;Ljava/lang/String;)Lkotlin/Pair;", "setupViewObserving", "", "availableExperiences", "processEAs", "([Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;)V", "uAvailableExperiences", "processTrackJoinEAExperiencesLoadedAnalytics", "([Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;)V", "unavailableExperiences", "setData", "([Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;[Ljava/lang/String;)V", "loadEAExperiences", "handleContinue", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "onCurrentPageActivate", "onCurrentPageDeactivate", "navigateToExpeditedAccess", "navigateToFlexExpeditedAccess", "retryGetFlexExpeditedAccess", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/EAExperiencesAnalytics;", "eaExperiencesAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/EAExperiencesAnalytics;", "getEaExperiencesAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/EAExperiencesAnalytics;", "setEaExperiencesAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/EAExperiencesAnalytics;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lyn/m;", "facilityStatusRepository", "Lyn/m;", "getFacilityStatusRepository", "()Lyn/m;", "setFacilityStatusRepository", "(Lyn/m;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessMainAdapter;", "adapter", "Lcom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessMainAdapter;", "Lcom/disney/wdpro/recommender/databinding/FragmentGetExpeditedAccessBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentGetExpeditedAccessBinding;", "binding", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetFlexExpeditedAccessFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetFlexExpeditedAccessFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetFlexExpeditedAccessFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,446:1\n1#2:447\n1400#3,2:448\n3919#3:463\n4434#3,2:464\n774#4:450\n865#4,2:451\n1878#4,3:453\n774#4:456\n865#4,2:457\n1563#4:459\n1634#4,3:460\n37#5,2:466\n*S KotlinDebug\n*F\n+ 1 GetFlexExpeditedAccessFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetFlexExpeditedAccessFragment\n*L\n183#1:448,2\n407#1:463\n407#1:464,2\n231#1:450\n231#1:451,2\n233#1:453,3\n299#1:456\n299#1:457,2\n360#1:459\n360#1:460,3\n410#1:466,2\n*E\n"})
public final class GetFlexExpeditedAccessFragment extends RecommenderBaseFragment implements ErrorBannerFragment.d, ViewPageActions, GetExpeditedAccessActions {

    @Nullable
    private GetExpeditedAccessMainAdapter adapter;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, GetFlexExpeditedAccessFragment$binding$2.INSTANCE);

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
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(GetFlexExpeditedAccessFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentGetExpeditedAccessBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/GetFlexExpeditedAccessFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/GetFlexExpeditedAccessFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ GetFlexExpeditedAccessFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final GetFlexExpeditedAccessFragment newInstance(@Nullable Bundle args) {
            GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment = new GetFlexExpeditedAccessFragment();
            getFlexExpeditedAccessFragment.setArguments(args);
            return getFlexExpeditedAccessFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Pair<DeepLinkNavigationEntry.b, String> generateFlexEANavigationEntry(NextAvailEAExperience eaExperience, String facilityId) throws NoWhenBranchMatchedException, ParseException {
        String startTime;
        List list;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        int iIntValue;
        String string = getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessGetEACompletionDeepLink);
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        Integer merlinStep = prePlanningFragment != null ? prePlanningFragment.getMerlinStep(this) : null;
        if (merlinStep != null && (iIntValue = merlinStep.intValue()) > -1) {
            string = StringsKt.replace$default(string, "6", String.valueOf(iIntValue + 1), false, 4, (Object) null);
        }
        DeepLinkNavigationEntry.b bVarI = new DeepLinkNavigationEntry.b(getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessGetEADeepLink)).i(getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessGetEADeepLinkFacilityIdParam), facilityId).i(getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessGetEACompletionDeepLinkParam), string);
        String string2 = getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessGetEADeepLinkAvailTimeParam);
        String str = "";
        if (!StringsKt.isBlank(string2)) {
            DateTimeRange nextAvailableReturnTime = eaExperience.getNextAvailableReturnTime();
            String startTime2 = nextAvailableReturnTime != null ? nextAvailableReturnTime.getStartTime() : null;
            if (startTime2 != null && !StringsKt.isBlank(startTime2)) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, Locale.getDefault());
                DateTimeRange nextAvailableReturnTime2 = eaExperience.getNextAvailableReturnTime();
                if (nextAvailableReturnTime2 != null && (startTime = nextAvailableReturnTime2.getStartTime()) != null) {
                    Date date = simpleDateFormat.parse(startTime);
                    if (date != null) {
                        str = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(date);
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        bVarI.i(string2, str);
                    }
                    OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
                    if (oldOnboardingViewModel == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) {
                        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
                        list = (oldOnboardingViewModel2 == null || (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel2.linkedGuests$recommender_lib_release()) == null) ? null : (List) r0VarLinkedGuests$recommender_lib_release.getValue();
                    }
                    if (list != null) {
                        Iterable iterable = (Iterable) getLinkedGuestUtils().generateGuestsAndGuestIdsList(list).getFirst();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : iterable) {
                            String str2 = (String) obj;
                            if (!StringsKt.contains$default(str2, StringUtils.LEFT_BRACE, false, 2, (Object) null) || !StringsKt.contains$default(str2, StringUtils.RIGHT_BRACE, false, 2, (Object) null)) {
                                arrayList.add(obj);
                            }
                        }
                        bVarI.i("onboardedGuestIds", ListExtensionsKt.joinWithCommas(arrayList));
                    }
                    bVarI.i("hasSeenIntro", StringUtils.STRING_TRUE);
                    bVarI.i("showCloseIcon", StringUtils.STRING_FALSE);
                }
            }
        }
        return new Pair<>(bVarI, str);
    }

    private final FragmentGetExpeditedAccessBinding getBinding() {
        return (FragmentGetExpeditedAccessBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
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

    private final void loadEAExperiences() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.f0
            public final Object invoke() {
                return GetFlexExpeditedAccessFragment.loadEAExperiences$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadEAExperiences$lambda$0(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment) {
        if (getFlexExpeditedAccessFragment.viewModel != null) {
            getFlexExpeditedAccessFragment.getBinding().getExpeditedAccessGroup.setVisibility(4);
            PrePlanningFragment prePlanningFragment = getFlexExpeditedAccessFragment.getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.showLoader(getFlexExpeditedAccessFragment.getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessLoadingMessage));
            }
            EAExperiencesAnalytics eaExperiencesAnalytics = getFlexExpeditedAccessFragment.getEaExperiencesAnalytics();
            String simpleName = GetFlexExpeditedAccessFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            eaExperiencesAnalytics.trackGetEAExperiencesLoadingScreen(simpleName);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCurrentPageDeactivate$lambda$0(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment) {
        getFlexExpeditedAccessFragment.getBinding().getRoot().setVisibility(4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onViewCreated$lambda$0(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, View view) throws NoWhenBranchMatchedException {
        PrePlanningFragment prePlanningFragment = getFlexExpeditedAccessFragment.getPrePlanningFragment();
        if (prePlanningFragment == null || !prePlanningFragment.isDownForMaintenance()) {
            getFlexExpeditedAccessFragment.processContinueButtonAnalytics();
            getFlexExpeditedAccessFragment.handleContinue();
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0062 A[PHI: r1
  0x0062: PHI (r1v7 java.lang.String) = (r1v5 java.lang.String), (r1v10 java.lang.String) binds: [B:41:0x007a, B:31:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    private final void processContinueButtonAnalytics() {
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
            getEaExperiencesAnalytics().trackEAExperienceSkip("SelectGeniePlusReserve_NotNow", l, str);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processEAs(final NextAvailEAExperience[] availableExperiences) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<String[]> r0VarGeniePlusUnavailableExperienceIds$recommender_lib_release;
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hideLoader();
        }
        getBinding().getExpeditedAccessGroup.setVisibility(0);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarGeniePlusUnavailableExperienceIds$recommender_lib_release = oldOnboardingViewModel.geniePlusUnavailableExperienceIds$recommender_lib_release()) != null) {
            r0VarGeniePlusUnavailableExperienceIds$recommender_lib_release.observe(getViewLifecycleOwner(), new GetFlexExpeditedAccessFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.h0
                public final Object invoke(Object obj) {
                    return GetFlexExpeditedAccessFragment.processEAs$lambda$0$0(this.a, availableExperiences, (String[]) obj);
                }
            }));
        }
        if (!(availableExperiences.length == 0)) {
            getBinding().getRoot().setVisibility(0);
            return;
        }
        PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
        if (prePlanningFragment2 != null) {
            prePlanningFragment2.showLoader(getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessNoEAsMessage));
        }
        EAExperiencesAnalytics eaExperiencesAnalytics = getEaExperiencesAnalytics();
        String simpleName = GetFlexExpeditedAccessFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        eaExperiencesAnalytics.trackNoEAExperiencesLoadingScreen(simpleName);
        int i = getRecommenderThemer().getInt(MerlinIntType.GetFlexExpeditedAccessNoEAsDelayMilliseconds);
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new GetFlexExpeditedAccessFragment$processEAs$1$2(i, this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processEAs$lambda$0$0(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, NextAvailEAExperience[] nextAvailEAExperienceArr, String[] strArr) {
        getFlexExpeditedAccessFragment.processTrackJoinEAExperiencesLoadedAnalytics(nextAvailEAExperienceArr, null);
        getFlexExpeditedAccessFragment.setData(nextAvailEAExperienceArr, strArr);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    private final void processTrackJoinEAExperiencesLoadedAnalytics(NextAvailEAExperience[] availableExperiences, NextAvailEAExperience[] uAvailableExperiences) {
        int iIntValue;
        Object second;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release;
        Facility facility;
        String ancestorThemePark;
        String str;
        String sListPartyInfo;
        FragmentPreplanningBinding binding;
        TextView textView;
        List<Guest> currentGuestsForAnalytics$recommender_lib_release;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release2;
        Facility facility2;
        String ancestorThemeParkId;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        Long l;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) {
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
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        long time = (oldOnboardingViewModel2 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) == null || (l = (Long) r0VarSelectedDate$recommender_lib_release.getValue()) == null) ? getTime().w().getTime() : l.longValue();
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        CharSequence text = null;
        String strSubstringBefore$default = (oldOnboardingViewModel3 == null || (r0VarSelectedPark$recommender_lib_release2 = oldOnboardingViewModel3.selectedPark$recommender_lib_release()) == null || (facility2 = (Facility) r0VarSelectedPark$recommender_lib_release2.getValue()) == null || (ancestorThemeParkId = facility2.getAncestorThemeParkId()) == null) ? null : StringsKt.substringBefore$default(ancestorThemeParkId, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
        if (strSubstringBefore$default == null || getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default) == null) {
            OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
            if (oldOnboardingViewModel4 == null || (r0VarSelectedPark$recommender_lib_release = oldOnboardingViewModel4.selectedPark$recommender_lib_release()) == null || (facility = (Facility) r0VarSelectedPark$recommender_lib_release.getValue()) == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
                ancestorThemePark = "";
            }
            str = ancestorThemePark;
        } else {
            ItineraryParkHeaderData itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default);
            String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
            if (parkName == null || StringsKt.isBlank(parkName)) {
                str = "";
            } else {
                if (itineraryParkHeader == null || (ancestorThemePark = itineraryParkHeader.getParkName()) == null) {
                    ancestorThemePark = "";
                }
                str = ancestorThemePark;
            }
        }
        OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
        if (oldOnboardingViewModel5 == null || (currentGuestsForAnalytics$recommender_lib_release = oldOnboardingViewModel5.getCurrentGuestsForAnalytics$recommender_lib_release()) == null) {
            sListPartyInfo = null;
        } else {
            AnalyticsUtils analyticsUtils = getAnalyticsUtils();
            OldOnboardingViewModel oldOnboardingViewModel6 = this.viewModel;
            sListPartyInfo = analyticsUtils.formatSListPartyInfo(currentGuestsForAnalytics$recommender_lib_release, oldOnboardingViewModel6 != null ? OldOnboardingViewModel.getPrimaryGuestId$default(oldOnboardingViewModel6, null, 1, null) : null);
        }
        EAExperiencesAnalytics eaExperiencesAnalytics = getEaExperiencesAnalytics();
        String simpleName = GetFlexExpeditedAccessFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        String str2 = (String) second;
        OldOnboardingViewModel oldOnboardingViewModel7 = this.viewModel;
        String itineraryAnalyticsEntitlements$recommender_lib_release = oldOnboardingViewModel7 != null ? oldOnboardingViewModel7.getItineraryAnalyticsEntitlements$recommender_lib_release() : null;
        String str3 = itineraryAnalyticsEntitlements$recommender_lib_release == null ? "" : itineraryAnalyticsEntitlements$recommender_lib_release;
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null && (binding = prePlanningFragment.getBinding()) != null && (textView = binding.fragmentNameDisplay) != null) {
            text = textView.getText();
        }
        eaExperiencesAnalytics.trackJoinEAExperiencesLoaded("tools/experience/buildmyday/selectgenieplusreserve", simpleName, null, availableExperiences, null, uAvailableExperiences, i, str2, time, str, "Onboarding", str3, String.valueOf(text), String.valueOf(sListPartyInfo));
    }

    private final void setData(NextAvailEAExperience[] availableExperiences, String[] unavailableExperiences) {
        String[] strArr;
        if (unavailableExperiences != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : unavailableExperiences) {
                WaitTimeInfo facilityStatus = getFacilityManager().getFacilityStatus(str);
                if (facilityStatus != null && facilityStatus.isOperating()) {
                    arrayList.add(str);
                }
            }
            strArr = (String[]) arrayList.toArray(new String[0]);
        } else {
            strArr = null;
        }
        GetExpeditedAccessMainAdapter getExpeditedAccessMainAdapter = this.adapter;
        if (getExpeditedAccessMainAdapter != null) {
            getExpeditedAccessMainAdapter.setGeniePlusEAExperiences(availableExperiences, strArr);
        }
    }

    private final void setupViewObserving() {
        androidx.lifecycle.r0<NextAvailEAExperience[]> r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release;
        com.disney.wdpro.dash.g gVarA = getFacilityStatusRepository().a();
        Intrinsics.checkNotNullExpressionValue(gVarA, "retrieveWaitTimesForDestination(...)");
        com.disney.wdpro.facilityui.util.h0.a(gVarA).observe(getViewLifecycleOwner(), new GetFlexExpeditedAccessFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.j0
            public final Object invoke(Object obj) {
                return GetFlexExpeditedAccessFragment.setupViewObserving$lambda$0(this.a, (com.disney.wdpro.dash.g) obj);
            }
        }));
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release = oldOnboardingViewModel.geniePlusNextAvailableEAExperiences$recommender_lib_release()) == null) {
            return;
        }
        r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release.observe(getViewLifecycleOwner(), new GetFlexExpeditedAccessFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.k0
            public final Object invoke(Object obj) {
                return GetFlexExpeditedAccessFragment.setupViewObserving$lambda$1(this.a, (NextAvailEAExperience[]) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$0(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, com.disney.wdpro.dash.g gVar) {
        GetExpeditedAccessMainAdapter getExpeditedAccessMainAdapter = getFlexExpeditedAccessFragment.adapter;
        if (getExpeditedAccessMainAdapter != null) {
            getExpeditedAccessMainAdapter.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$1(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, NextAvailEAExperience[] nextAvailEAExperienceArr) throws NoWhenBranchMatchedException {
        PrePlanningFragment prePlanningFragment = getFlexExpeditedAccessFragment.getPrePlanningFragment();
        if (prePlanningFragment != null && prePlanningFragment.isViewPagerOnFragment(getFlexExpeditedAccessFragment)) {
            PrePlanningFragment prePlanningFragment2 = getFlexExpeditedAccessFragment.getPrePlanningFragment();
            RecommenderBaseFragment conflictFragment = prePlanningFragment2 != null ? prePlanningFragment2.getConflictFragment() : null;
            ErrorFragment errorFragment = conflictFragment instanceof ErrorFragment ? (ErrorFragment) conflictFragment : null;
            if ((errorFragment != null ? errorFragment.getType() : null) != ErrorFragment.ErrorType.EAFlex) {
                if (nextAvailEAExperienceArr != null) {
                    getFlexExpeditedAccessFragment.processEAs(nextAvailEAExperienceArr);
                } else {
                    getFlexExpeditedAccessFragment.handleContinue();
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final boolean shouldRequestEAExperiences() {
        androidx.lifecycle.r0<String[]> r0VarGeniePlusUnavailableExperienceIds$recommender_lib_release;
        androidx.lifecycle.r0<NextAvailEAExperience[]> r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        String[] strArr = null;
        if (((oldOnboardingViewModel == null || (r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release = oldOnboardingViewModel.geniePlusNextAvailableEAExperiences$recommender_lib_release()) == null) ? null : (NextAvailEAExperience[]) r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release.getValue()) != null) {
            return false;
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarGeniePlusUnavailableExperienceIds$recommender_lib_release = oldOnboardingViewModel2.geniePlusUnavailableExperienceIds$recommender_lib_release()) != null) {
            strArr = (String[]) r0VarGeniePlusUnavailableExperienceIds$recommender_lib_release.getValue();
        }
        return strArr == null;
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

    @Override // com.disney.wdpro.recommender.core.interfaces.GetExpeditedAccessActions
    public void navigateToExpeditedAccess(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:109:0x0206  */
    /* JADX WARN: Code duplicated, block: B:119:0x0228  */
    /* JADX WARN: Code duplicated, block: B:122:0x0233  */
    /* JADX WARN: Code duplicated, block: B:125:0x0246  */
    /* JADX WARN: Code duplicated, block: B:126:0x0248  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4 A[PHI: r8
  0x00d4: PHI (r8v13 java.lang.String) = (r8v0 java.lang.String), (r8v2 java.lang.String) binds: [B:48:0x00d2, B:72:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:75:0x014a  */
    /* JADX WARN: Code duplicated, block: B:76:0x014f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0152  */
    /* JADX WARN: Code duplicated, block: B:79:0x0157  */
    @Override // com.disney.wdpro.recommender.core.interfaces.GetExpeditedAccessActions
    public void navigateToFlexExpeditedAccess(@NotNull String facilityId) throws NoWhenBranchMatchedException, ParseException {
        androidx.lifecycle.r0<NextAvailEAExperience[]> r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release;
        NextAvailEAExperience[] nextAvailEAExperienceArr;
        Long l;
        NextAvailEAExperience nextAvailEAExperience;
        com.disney.wdpro.aligator.c baseNavigator;
        String ancestorThemePark;
        String str;
        DateTimeRange nextAvailableReturnTime;
        String startDate;
        String startTime;
        String startDate2;
        String str2;
        String startTime2;
        GetExpeditedAccessMainAdapter getExpeditedAccessMainAdapter;
        int i;
        PrePlanningFragment prePlanningFragment;
        CharSequence text;
        OldOnboardingViewModel oldOnboardingViewModel;
        String sListPartyInfo;
        String productId;
        String str3;
        OldOnboardingViewModel oldOnboardingViewModel2;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        List<Guest> currentGuestsForAnalytics$recommender_lib_release;
        FragmentPreplanningBinding binding;
        TextView textView;
        List items;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 == null || (r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release = oldOnboardingViewModel3.geniePlusNextAvailableEAExperiences$recommender_lib_release()) == null || (nextAvailEAExperienceArr = (NextAvailEAExperience[]) r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release.getValue()) == null) {
            return;
        }
        int length = nextAvailEAExperienceArr.length;
        int i2 = 0;
        while (true) {
            l = null;
            if (i2 >= length) {
                nextAvailEAExperience = null;
                break;
            }
            nextAvailEAExperience = nextAvailEAExperienceArr[i2];
            if (Intrinsics.areEqual(nextAvailEAExperience.getFacilityId(), facilityId)) {
                break;
            } else {
                i2++;
            }
        }
        if (nextAvailEAExperience != null) {
            Pair<DeepLinkNavigationEntry.b, String> pairGenerateFlexEANavigationEntry = generateFlexEANavigationEntry(nextAvailEAExperience, facilityId);
            Boolean hideNextAvailEABookingTime = nextAvailEAExperience.getHideNextAvailEABookingTime();
            Boolean bool = Boolean.TRUE;
            String strReplace$default = "ND";
            String str4 = Intrinsics.areEqual(hideNextAvailEABookingTime, bool) ? "ND" : (String) pairGenerateFlexEANavigationEntry.getSecond();
            DeepLinkNavigationEntry deepLinkNavigationEntryK = ((DeepLinkNavigationEntry.b) pairGenerateFlexEANavigationEntry.getFirst()).k();
            Facility facility = getFacilityManager().getFacility(facilityId);
            OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
            int size = (oldOnboardingViewModel4 == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel4.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) ? 1 : list.size();
            if (facility != null) {
                String ancestorThemeParkId = facility.getAncestorThemeParkId();
                Intrinsics.checkNotNullExpressionValue(ancestorThemeParkId, "getAncestorThemeParkId(...)");
                String strSubstringBefore$default = StringsKt.substringBefore$default(ancestorThemeParkId, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
                if (getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default) != null) {
                    ItineraryParkHeaderData itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default);
                    String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
                    if (parkName == null || StringsKt.isBlank(parkName)) {
                        str = "";
                    } else if (itineraryParkHeader == null || (ancestorThemePark = itineraryParkHeader.getParkName()) == null) {
                        ancestorThemePark = "";
                    }
                    if (Intrinsics.areEqual(nextAvailEAExperience.getHideNextAvailEABookingTime(), bool)) {
                        str2 = strReplace$default;
                    } else {
                        nextAvailableReturnTime = nextAvailEAExperience.getNextAvailableReturnTime();
                        if (nextAvailableReturnTime != null) {
                            startDate = nextAvailableReturnTime.getStartDate();
                        } else {
                            startDate = null;
                        }
                        if (startDate != null && !StringsKt.isBlank(startDate)) {
                            if (nextAvailableReturnTime != null) {
                                startTime2 = nextAvailableReturnTime.getStartTime();
                            } else {
                                startTime2 = null;
                            }
                            if (startTime2 == null && !StringsKt.isBlank(startTime2)) {
                                DateTimeUtils dateTimeUtils = getDateTimeUtils();
                                String startDate3 = nextAvailableReturnTime != null ? nextAvailableReturnTime.getStartDate() : null;
                                String startTime3 = nextAvailableReturnTime != null ? nextAvailableReturnTime.getStartTime() : null;
                                com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
                                Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
                                strReplace$default = StringsKt.replace$default(getAnalyticsUtils().searchTimeFormat$recommender_lib_release(IDateTimeUtils.makeDateFromDateAndTime$default(dateTimeUtils, startDate3, (String) null, startTime3, (String) null, oVar, 10, (Object) null)), RecommenderConstants.SPACE, "", false, 4, (Object) null);
                                str2 = strReplace$default;
                            }
                        }
                        com.disney.wdpro.analytics.o oVar2 = ((com.disney.wdpro.commons.f) this).crashHelper;
                        if (nextAvailableReturnTime != null) {
                            startTime = nextAvailableReturnTime.getStartTime();
                        } else {
                            startTime = null;
                        }
                        if (nextAvailableReturnTime != null) {
                            startDate2 = nextAvailableReturnTime.getStartDate();
                        } else {
                            startDate2 = null;
                        }
                        oVar2.recordHandledException(new RecommenderBlankDateException("Start Date or start time is blank in GetFlexExpeditedAccessFragment. Start Time " + startTime + ". Start Date: " + startDate2 + " Facility Id is: " + nextAvailEAExperience.getFacilityId() + " Park Name is: " + str));
                        str2 = null;
                    }
                    getExpeditedAccessMainAdapter = this.adapter;
                    if (getExpeditedAccessMainAdapter != null || (items = getExpeditedAccessMainAdapter.getItems()) == null) {
                        i = 1;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : items) {
                            if (((com.disney.wdpro.commons.adapter.g) obj).getViewType() == 10076) {
                                arrayList.add(obj);
                            }
                        }
                        i = 1;
                        int i3 = 0;
                        for (Object obj2 : arrayList) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            GetFlexExpeditedAccessItemAdapter.GetFlexExpeditedAccessViewItem getFlexExpeditedAccessViewItem = (com.disney.wdpro.commons.adapter.g) obj2;
                            Intrinsics.checkNotNull(getFlexExpeditedAccessViewItem, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.get_ea.GetFlexExpeditedAccessItemAdapter.GetFlexExpeditedAccessViewItem");
                            if (Intrinsics.areEqual(getFlexExpeditedAccessViewItem.getAvailableEAExperience().getFacilityId(), nextAvailEAExperience.getFacilityId())) {
                                i = i4;
                            }
                            i3 = i4;
                        }
                    }
                    prePlanningFragment = getPrePlanningFragment();
                    if (prePlanningFragment != null || (binding = prePlanningFragment.getBinding()) == null || (textView = binding.fragmentNameDisplay) == null) {
                        text = null;
                    } else {
                        text = textView.getText();
                    }
                    String strValueOf = String.valueOf(text);
                    oldOnboardingViewModel = this.viewModel;
                    if (oldOnboardingViewModel != null || (currentGuestsForAnalytics$recommender_lib_release = oldOnboardingViewModel.getCurrentGuestsForAnalytics$recommender_lib_release()) == null) {
                        sListPartyInfo = null;
                    } else {
                        AnalyticsUtils analyticsUtils = getAnalyticsUtils();
                        OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
                        sListPartyInfo = analyticsUtils.formatSListPartyInfo(currentGuestsForAnalytics$recommender_lib_release, oldOnboardingViewModel5 != null ? OldOnboardingViewModel.getPrimaryGuestId$default(oldOnboardingViewModel5, null, 1, null) : null);
                    }
                    AnalyticsUtils analyticsUtils2 = getAnalyticsUtils();
                    NextAvailEAExperience[] nextAvailEAExperienceArr2 = {nextAvailEAExperience};
                    if (sListPartyInfo == null) {
                        sListPartyInfo = "";
                    }
                    String sListFromNextEAAvailableExperiences$recommender_lib_release = analyticsUtils2.getSListFromNextEAAvailableExperiences$recommender_lib_release(nextAvailEAExperienceArr2, strValueOf, sListPartyInfo, Integer.valueOf(i));
                    EAExperiencesAnalytics eaExperiencesAnalytics = getEaExperiencesAnalytics();
                    productId = nextAvailEAExperience.getProductId();
                    if (productId == null) {
                        str3 = "";
                    } else {
                        str3 = productId;
                    }
                    com.disney.wdpro.commons.x time = getTime();
                    oldOnboardingViewModel2 = this.viewModel;
                    if (oldOnboardingViewModel2 != null && (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) != null) {
                        l = (Long) r0VarSelectedDate$recommender_lib_release.getValue();
                    }
                    eaExperiencesAnalytics.trackEAExperienceSelect("SelectGeniePlusReserve_Select", str3, facility, str, size, null, str4, null, Long.valueOf(DateTimeUtilsKt.orTodayTrimedTime(time, l)), str2, sListFromNextEAAvailableExperiences$recommender_lib_release);
                } else {
                    ancestorThemePark = facility.getAncestorThemePark();
                    Intrinsics.checkNotNullExpressionValue(ancestorThemePark, "getAncestorThemePark(...)");
                }
                str = ancestorThemePark;
                if (Intrinsics.areEqual(nextAvailEAExperience.getHideNextAvailEABookingTime(), bool)) {
                    nextAvailableReturnTime = nextAvailEAExperience.getNextAvailableReturnTime();
                    if (nextAvailableReturnTime != null) {
                        startDate = nextAvailableReturnTime.getStartDate();
                    } else {
                        startDate = null;
                    }
                    if (startDate != null) {
                        if (nextAvailableReturnTime != null) {
                            startTime2 = nextAvailableReturnTime.getStartTime();
                        } else {
                            startTime2 = null;
                        }
                        if (startTime2 == null) {
                        }
                    }
                    com.disney.wdpro.analytics.o oVar3 = ((com.disney.wdpro.commons.f) this).crashHelper;
                    if (nextAvailableReturnTime != null) {
                        startTime = nextAvailableReturnTime.getStartTime();
                    } else {
                        startTime = null;
                    }
                    if (nextAvailableReturnTime != null) {
                        startDate2 = nextAvailableReturnTime.getStartDate();
                    } else {
                        startDate2 = null;
                    }
                    oVar3.recordHandledException(new RecommenderBlankDateException("Start Date or start time is blank in GetFlexExpeditedAccessFragment. Start Time " + startTime + ". Start Date: " + startDate2 + " Facility Id is: " + nextAvailEAExperience.getFacilityId() + " Park Name is: " + str));
                    str2 = null;
                } else {
                    str2 = strReplace$default;
                }
                getExpeditedAccessMainAdapter = this.adapter;
                if (getExpeditedAccessMainAdapter != null) {
                    i = 1;
                } else {
                    i = 1;
                }
                prePlanningFragment = getPrePlanningFragment();
                if (prePlanningFragment != null) {
                    text = null;
                } else {
                    text = null;
                }
                String strValueOf2 = String.valueOf(text);
                oldOnboardingViewModel = this.viewModel;
                if (oldOnboardingViewModel != null) {
                    sListPartyInfo = null;
                } else {
                    sListPartyInfo = null;
                }
                AnalyticsUtils analyticsUtils3 = getAnalyticsUtils();
                NextAvailEAExperience[] nextAvailEAExperienceArr3 = {nextAvailEAExperience};
                if (sListPartyInfo == null) {
                    sListPartyInfo = "";
                }
                String sListFromNextEAAvailableExperiences$recommender_lib_release2 = analyticsUtils3.getSListFromNextEAAvailableExperiences$recommender_lib_release(nextAvailEAExperienceArr3, strValueOf2, sListPartyInfo, Integer.valueOf(i));
                EAExperiencesAnalytics eaExperiencesAnalytics2 = getEaExperiencesAnalytics();
                productId = nextAvailEAExperience.getProductId();
                if (productId == null) {
                    str3 = "";
                } else {
                    str3 = productId;
                }
                com.disney.wdpro.commons.x time2 = getTime();
                oldOnboardingViewModel2 = this.viewModel;
                if (oldOnboardingViewModel2 != null) {
                    l = (Long) r0VarSelectedDate$recommender_lib_release.getValue();
                }
                eaExperiencesAnalytics2.trackEAExperienceSelect("SelectGeniePlusReserve_Select", str3, facility, str, size, null, str4, null, Long.valueOf(DateTimeUtilsKt.orTodayTrimedTime(time2, l)), str2, sListFromNextEAAvailableExperiences$recommender_lib_release2);
            }
            ActivityActions activityActions = getActivityActions();
            if (activityActions == null || (baseNavigator = activityActions.getBaseNavigator()) == null) {
                return;
            }
            baseNavigator.o(deepLinkNavigationEntryK);
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_get_genie_plus_expedited_access, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<NextAvailEAExperience[]> r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release;
        NextAvailEAExperience[] nextAvailEAExperienceArr;
        if (shouldRequestEAExperiences()) {
            loadEAExperiences();
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release = oldOnboardingViewModel.geniePlusNextAvailableEAExperiences$recommender_lib_release()) == null || (nextAvailEAExperienceArr = (NextAvailEAExperience[]) r0VarGeniePlusNextAvailableEAExperiences$recommender_lib_release.getValue()) == null) {
            handleContinue();
        } else {
            processEAs(nextAvailEAExperienceArr);
        }
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.i0
            public final Object invoke() {
                return GetFlexExpeditedAccessFragment.onCurrentPageDeactivate$lambda$0(this.a);
            }
        });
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
        getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessContinueCta));
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.g0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NoWhenBranchMatchedException {
                GetFlexExpeditedAccessFragment.onViewCreated$lambda$0(this.a, view2);
            }
        });
        getBinding().getRoot().setVisibility(4);
    }

    public final void retryGetFlexExpeditedAccess() {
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
