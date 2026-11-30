package com.disney.wdpro.recommender.core.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.analytics.onboarding.CreatePartyAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.ExperiencesAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.JAMAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewSelectParkFragment;
import com.disney.wdpro.recommender.core.interfaces.ParkTimeActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.event.GetParkExperiencesEvent;
import com.disney.wdpro.recommender.core.model.ParkExperiencesData;
import com.disney.wdpro.recommender.core.model.PreferenceCategory;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.core.viewmodels.event.Event;
import com.disney.wdpro.recommender.core.viewmodels.event.ValidatePartyAttempt;
import com.disney.wdpro.recommender.databinding.FragmentParkTimeBinding;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.ui.park_time.ParkTimeMainAdapter;
import com.disney.wdpro.recommender.ui.park_time.ParkTimeResult;
import com.disney.wdpro.recommender.ui.park_time.RecommenderParkTimeViewModel;
import com.disney.wdpro.recommender.ui.sticky_headers.StickyHeadersItemDecoration;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballAnimationUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballItemAnimator;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.squareup.otto.Subscribe;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u0092\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0092\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J-\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b'\u0010(J!\u0010)\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0006J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b6\u0010\u0014J\u0019\u00107\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b7\u0010\u0014R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010m\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010t\u001a\u00020s8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR*\u0010|\u001a\b\u0012\u0004\u0012\u00020{0z8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0086\u0001\u001a\u00020{8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008a\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010DR\u0018\u0010\u008b\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010DR!\u0010\u0091\u0001\u001a\u00030\u008c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0093\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ParkTimeFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "Lcom/disney/wdpro/recommender/core/interfaces/ParkTimeActions;", "<init>", "()V", "", "refreshOperationalDate", "Landroid/view/View;", "view", "detectParkHopperBehavior", "(Landroid/view/View;)V", "", "selectedParkId", "analyticsTimeRange", "parkSelected", "(Ljava/lang/String;Ljava/lang/String;)V", "parkId", "setUIForParkId", "(Ljava/lang/String;)V", "setupViewObserving", "getHoppingHours", "getHoppingHoursNoWDW", "validateParty", "newSelectedParkId", "updateSelectedParkListener", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onCurrentPageActivate", "onCurrentPageDeactivate", "Lcom/disney/wdpro/recommender/core/manager/event/GetParkExperiencesEvent;", "event", "onGetParkExperiencesComplete", "(Lcom/disney/wdpro/recommender/core/manager/event/GetParkExperiencesEvent;)V", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;", "currentParkHeaderData", "launchParkSelectorPeekView", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;)V", "tag", "onErrorBannerDismiss", "onErrorBannerRetry", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "", "hasOnboarded", "Z", "showParkHopToggle", "Lcom/disney/wdpro/recommender/ui/park_time/ParkTimeMainAdapter;", "adapter", "Lcom/disney/wdpro/recommender/ui/park_time/ParkTimeMainAdapter;", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "selectParkAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "getSelectParkAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "setSelectParkAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/JAMAnalytics;", "jamAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/JAMAnalytics;", "getJamAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/JAMAnalytics;", "setJamAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/JAMAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "experiencesAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "getExperiencesAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "setExperiencesAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;", "createPartyAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;", "getCreatePartyAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;", "setCreatePartyAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/recommender/ui/park_time/RecommenderParkTimeViewModel;", "parkTimeViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getParkTimeViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setParkTimeViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "parkTimeViewModel$delegate", "Lkotlin/Lazy;", "getParkTimeViewModel", "()Lcom/disney/wdpro/recommender/ui/park_time/RecommenderParkTimeViewModel;", "parkTimeViewModel", "Ljava/util/Date;", "operationalDate", "Ljava/util/Date;", "waitingForResponse", "awaitingValidatePartyResponse", "Lcom/disney/wdpro/recommender/databinding/FragmentParkTimeBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentParkTimeBinding;", "binding", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkTimeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkTimeFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ParkTimeFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,390:1\n106#2,15:391\n295#3,2:406\n*S KotlinDebug\n*F\n+ 1 ParkTimeFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ParkTimeFragment\n*L\n78#1:391,15\n318#1:406,2\n*E\n"})
public final class ParkTimeFragment extends RecommenderBaseFragment implements ErrorBannerFragment.d, ViewPageActions, ParkTimeActions {

    @Nullable
    private ParkTimeMainAdapter adapter;
    private boolean awaitingValidatePartyResponse;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding;

    @Inject
    public CreatePartyAnalytics createPartyAnalytics;

    @Inject
    public ExperiencesAnalytics experiencesAnalytics;

    @Inject
    public FacilityManager facilityManager;
    private boolean hasOnboarded;

    @Inject
    public JAMAnalytics jamAnalytics;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @Nullable
    private Date operationalDate;

    /* JADX INFO: renamed from: parkTimeViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parkTimeViewModel;

    @Inject
    public MAViewModelFactory<RecommenderParkTimeViewModel> parkTimeViewModelFactory;

    @Inject
    public SelectParkAnalytics selectParkAnalytics;
    private boolean showParkHopToggle = true;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    private boolean waitingForResponse;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ParkTimeFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentParkTimeBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ParkTimeFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/ParkTimeFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ParkTimeFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final ParkTimeFragment newInstance(@Nullable Bundle args) {
            ParkTimeFragment parkTimeFragment = new ParkTimeFragment();
            parkTimeFragment.setArguments(args);
            return parkTimeFragment;
        }

        private Companion() {
        }
    }

    public ParkTimeFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.z2
            public final Object invoke() {
                return this.a.getParkTimeViewModelFactory();
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.wdpro.recommender.core.fragments.ParkTimeFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m129invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<androidx.lifecycle.x1>() { // from class: com.disney.wdpro.recommender.core.fragments.ParkTimeFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.x1 m130invoke() {
                return (androidx.lifecycle.x1) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.parkTimeViewModel = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(RecommenderParkTimeViewModel.class), new Function0<androidx.lifecycle.w1>() { // from class: com.disney.wdpro.recommender.core.fragments.ParkTimeFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.w1 m131invoke() {
                return androidx.fragment.app.s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.recommender.core.fragments.ParkTimeFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function3 = function2;
                if (function3 != null && (aVar = (z5.a) function3.invoke()) != null) {
                    return aVar;
                }
                androidx.lifecycle.s sVarA = androidx.fragment.app.s0.a(lazy);
                androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
                return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
            }
        }, function0);
        this.binding = FragmentViewBindingDelegateKt.viewBinding(this, ParkTimeFragment$binding$2.INSTANCE);
    }

    private final void detectParkHopperBehavior(View view) {
        String name;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release;
        Facility facility;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        RecommenderEntryPoint recommenderEntryPoint = (oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue();
        if (recommenderEntryPoint == null || recommenderEntryPoint != RecommenderEntryPoint.Onboarding_ParkHopper) {
            return;
        }
        SelectParkAnalytics selectParkAnalytics = getSelectParkAnalytics();
        String simpleName = ParkTimeFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (r0VarSelectedPark$recommender_lib_release = oldOnboardingViewModel2.selectedPark$recommender_lib_release()) == null || (facility = (Facility) r0VarSelectedPark$recommender_lib_release.getValue()) == null || (name = facility.getName()) == null) {
            name = "";
        }
        String str = name;
        com.disney.wdpro.commons.x time = getTime();
        Date date = this.operationalDate;
        SelectParkAnalytics.trackParkLoaded$default(selectParkAnalytics, simpleName, str, DateTimeUtilsKt.orTodayTrimedTime(time, date != null ? Long.valueOf(date.getTime()) : null), null, null, 24, null);
        view.setVisibility(0);
        ParkTimeMainAdapter parkTimeMainAdapter = this.adapter;
        if (parkTimeMainAdapter != null) {
            parkTimeMainAdapter.launchParkSelector((ParkHeaderData) null);
        }
    }

    private final FragmentParkTimeBinding getBinding() {
        return (FragmentParkTimeBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final void getHoppingHours() {
        String itineraryDateOrSelectedDateString$recommender_lib_release;
        List<String> listEmptyList;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (((oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) != RecommenderEntryPoint.Onboarding_ParkHopper) {
            getHoppingHoursNoWDW();
            return;
        }
        getBinding().getRoot().setVisibility(4);
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showLoader(getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueLoadingMessage));
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (itineraryDateOrSelectedDateString$recommender_lib_release = oldOnboardingViewModel2.getItineraryDateOrSelectedDateString$recommender_lib_release()) == null) {
            itineraryDateOrSelectedDateString$recommender_lib_release = "";
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 == null || (listEmptyList = oldOnboardingViewModel3.getCurrentGuestIds$recommender_lib_release()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        getParkTimeViewModel().getParkHoppingHours(itineraryDateOrSelectedDateString$recommender_lib_release, listEmptyList);
    }

    private final void getHoppingHoursNoWDW() {
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        ParkTimeMainAdapter parkTimeMainAdapter = this.adapter;
        if (parkTimeMainAdapter != null) {
            parkTimeMainAdapter.updateList();
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (((oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) == RecommenderEntryPoint.Onboarding_ParkHopper) {
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            if ((prePlanningFragment != null ? prePlanningFragment.getCurrentFragment() : null) instanceof ParkTimeFragment) {
                ConstraintLayout root = getBinding().getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                detectParkHopperBehavior(root);
            }
        }
    }

    private final RecommenderParkTimeViewModel getParkTimeViewModel() {
        return (RecommenderParkTimeViewModel) this.parkTimeViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchParkSelectorPeekView$lambda$0(ParkTimeFragment parkTimeFragment, PeekViewSelectParkFragment peekViewSelectParkFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "parkId");
        parkTimeFragment.updateSelectedParkListener(str);
        PrePlanningFragment prePlanningFragment = parkTimeFragment.getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hidePeekView(peekViewSelectParkFragment);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCurrentPageActivate$lambda$0(ParkTimeFragment parkTimeFragment) {
        String name;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release;
        Facility facility;
        View view;
        if (parkTimeFragment.showParkHopToggle && (view = parkTimeFragment.getView()) != null) {
            view.setVisibility(0);
        }
        SelectParkAnalytics selectParkAnalytics = parkTimeFragment.getSelectParkAnalytics();
        String simpleName = ParkTimeFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        OldOnboardingViewModel oldOnboardingViewModel = parkTimeFragment.viewModel;
        if (oldOnboardingViewModel == null || (r0VarSelectedPark$recommender_lib_release = oldOnboardingViewModel.selectedPark$recommender_lib_release()) == null || (facility = (Facility) r0VarSelectedPark$recommender_lib_release.getValue()) == null || (name = facility.getName()) == null) {
            name = "";
        }
        String str = name;
        com.disney.wdpro.commons.x time = parkTimeFragment.getTime();
        Date date = parkTimeFragment.operationalDate;
        SelectParkAnalytics.trackParkLoaded$default(selectParkAnalytics, simpleName, str, DateTimeUtilsKt.orTodayTrimedTime(time, date != null ? Long.valueOf(date.getTime()) : null), null, null, 24, null);
        parkTimeFragment.getHoppingHours();
        ConstraintLayout root = parkTimeFragment.getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        parkTimeFragment.detectParkHopperBehavior(root);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onViewCreated$lambda$0(ParkTimeFragment parkTimeFragment, View view) throws NoWhenBranchMatchedException {
        ParkTimeMainAdapter parkTimeMainAdapter = parkTimeFragment.adapter;
        String selectedParkId = parkTimeMainAdapter != null ? parkTimeMainAdapter.getSelectedParkId() : null;
        ParkTimeMainAdapter parkTimeMainAdapter2 = parkTimeFragment.adapter;
        parkTimeFragment.parkSelected(selectedParkId, parkTimeMainAdapter2 != null ? parkTimeMainAdapter2.analyticsTimeRange() : null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void parkSelected(String selectedParkId, String analyticsTimeRange) throws NoWhenBranchMatchedException {
        Long l;
        Long l2;
        OldOnboardingViewModel oldOnboardingViewModel;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        androidx.lifecycle.r0<String> r0VarInitialParkId$recommender_lib_release;
        String parkName;
        androidx.lifecycle.r0<String> r0VarInitialParkId$recommender_lib_release2;
        if (selectedParkId == null) {
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            selectedParkId = (oldOnboardingViewModel2 == null || (r0VarInitialParkId$recommender_lib_release2 = oldOnboardingViewModel2.initialParkId$recommender_lib_release()) == null) ? null : (String) r0VarInitialParkId$recommender_lib_release2.getValue();
            if (selectedParkId == null) {
                selectedParkId = "";
            }
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 != null) {
            oldOnboardingViewModel3.updateSelectedParkId$recommender_lib_release(selectedParkId);
        }
        ParkTimeMainAdapter parkTimeMainAdapter = this.adapter;
        if (parkTimeMainAdapter != null) {
            Long l3 = (Long) parkTimeMainAdapter.getSelectedParkHours().get("startTime");
            Long l4 = (Long) parkTimeMainAdapter.getSelectedParkHours().get("endTime");
            OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
            if (oldOnboardingViewModel4 != null) {
                oldOnboardingViewModel4.updateSelectedStartAndEndTimes$recommender_lib_release(l3, l4);
            }
            l2 = l4;
            l = l3;
        } else {
            l = null;
            l2 = null;
        }
        ItineraryParkHeaderData itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(StringsKt.substringBefore$default(selectedParkId, ';', (String) null, 2, (Object) null));
        String str = (itineraryParkHeader == null || (parkName = itineraryParkHeader.getParkName()) == null) ? "" : parkName;
        SelectParkAnalytics selectParkAnalytics = getSelectParkAnalytics();
        OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
        String str2 = (oldOnboardingViewModel5 == null || (r0VarInitialParkId$recommender_lib_release = oldOnboardingViewModel5.initialParkId$recommender_lib_release()) == null) ? null : (String) r0VarInitialParkId$recommender_lib_release.getValue();
        ParkTimeMainAdapter parkTimeMainAdapter2 = this.adapter;
        boolean z = !Intrinsics.areEqual(str2, parkTimeMainAdapter2 != null ? parkTimeMainAdapter2.getSelectedParkId() : null);
        String str3 = analyticsTimeRange == null ? "" : analyticsTimeRange;
        com.disney.wdpro.commons.x time = getTime();
        OldOnboardingViewModel oldOnboardingViewModel6 = this.viewModel;
        selectParkAnalytics.trackParkContinue(z, str3, str, DateTimeUtilsKt.orTodayTrimedTime(time, (oldOnboardingViewModel6 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel6.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue()), l, l2);
        OldOnboardingViewModel oldOnboardingViewModel7 = this.viewModel;
        if (((oldOnboardingViewModel7 == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel7.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) == RecommenderEntryPoint.Onboarding_ParkHopper && (oldOnboardingViewModel = this.viewModel) != null) {
            oldOnboardingViewModel.resetLinkedGuests$recommender_lib_release();
        }
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            PrePlanningFragment.onContinuePressed$default(prePlanningFragment, false, 1, null);
        }
    }

    private final void refreshOperationalDate() {
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        this.operationalDate = oldOnboardingViewModel != null ? oldOnboardingViewModel.getItineraryDateOrSelectedDate$recommender_lib_release() : null;
    }

    private final void setUIForParkId(String parkId) {
        androidx.lifecycle.r0<String> r0VarLastOnboardedEndDateTime$recommender_lib_release;
        refreshOperationalDate();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        String str = (oldOnboardingViewModel == null || (r0VarLastOnboardedEndDateTime$recommender_lib_release = oldOnboardingViewModel.lastOnboardedEndDateTime$recommender_lib_release()) == null) ? null : (String) r0VarLastOnboardedEndDateTime$recommender_lib_release.getValue();
        boolean z = parkId == null || StringsKt.isBlank(parkId);
        ParkTimeMainAdapter parkTimeMainAdapter = this.adapter;
        if (parkTimeMainAdapter != null) {
            if (parkId == null) {
                parkId = "";
            }
            parkTimeMainAdapter.updateParkSelection(parkId, str, this.operationalDate, !z);
        }
        getBinding().continueButton.setEnabled(!z);
    }

    private final void setupViewObserving() {
        androidx.lifecycle.r0<Boolean> r0VarShowParkHopToggle$recommender_lib_release;
        androidx.lifecycle.m0<Event<ValidatePartyAttempt>> validatePartyAttempt;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        androidx.lifecycle.r0<Boolean> r0VarHasOnboarded$recommender_lib_release;
        getParkTimeViewModel().getState().observe(getViewLifecycleOwner(), new ParkTimeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.u2
            public final Object invoke(Object obj) {
                return ParkTimeFragment.setupViewObserving$lambda$0(this.a, (ParkTimeResult) obj);
            }
        }));
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarHasOnboarded$recommender_lib_release = oldOnboardingViewModel.hasOnboarded$recommender_lib_release()) != null) {
            r0VarHasOnboarded$recommender_lib_release.observe(getViewLifecycleOwner(), new ParkTimeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.v2
                public final Object invoke(Object obj) {
                    return ParkTimeFragment.setupViewObserving$lambda$1(this.a, (Boolean) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel2.linkedGuests$recommender_lib_release()) != null) {
            r0VarLinkedGuests$recommender_lib_release.observe(getViewLifecycleOwner(), new ParkTimeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.w2
                public final Object invoke(Object obj) {
                    return ParkTimeFragment.setupViewObserving$lambda$2(this.a, (List) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 != null && (validatePartyAttempt = oldOnboardingViewModel3.getValidatePartyAttempt()) != null) {
            validatePartyAttempt.observe(getViewLifecycleOwner(), new ParkTimeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.x2
                public final Object invoke(Object obj) {
                    return ParkTimeFragment.setupViewObserving$lambda$3(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        if (oldOnboardingViewModel4 == null || (r0VarShowParkHopToggle$recommender_lib_release = oldOnboardingViewModel4.showParkHopToggle$recommender_lib_release()) == null) {
            return;
        }
        r0VarShowParkHopToggle$recommender_lib_release.observe(getViewLifecycleOwner(), new ParkTimeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.y2
            public final Object invoke(Object obj) {
                return ParkTimeFragment.setupViewObserving$lambda$4(this.a, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$0(ParkTimeFragment parkTimeFragment, ParkTimeResult parkTimeResult) {
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        if (parkTimeResult instanceof ParkTimeResult.Success) {
            parkTimeFragment.getBinding().getRoot().setVisibility(0);
            PrePlanningFragment prePlanningFragment = parkTimeFragment.getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.hideLoader();
            }
            ParkTimeMainAdapter parkTimeMainAdapter = parkTimeFragment.adapter;
            if (parkTimeMainAdapter != null) {
                parkTimeMainAdapter.setHoppingHours(((ParkTimeResult.Success) parkTimeResult).getHours());
            }
            ParkTimeMainAdapter parkTimeMainAdapter2 = parkTimeFragment.adapter;
            if (parkTimeMainAdapter2 != null) {
                parkTimeMainAdapter2.updateList();
            }
            OldOnboardingViewModel oldOnboardingViewModel = parkTimeFragment.viewModel;
            if (((oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) == RecommenderEntryPoint.Onboarding_ParkHopper) {
                PrePlanningFragment prePlanningFragment2 = parkTimeFragment.getPrePlanningFragment();
                if ((prePlanningFragment2 != null ? prePlanningFragment2.getCurrentFragment() : null) instanceof ParkTimeFragment) {
                    ConstraintLayout root = parkTimeFragment.getBinding().getRoot();
                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                    parkTimeFragment.detectParkHopperBehavior(root);
                }
            }
        } else {
            parkTimeFragment.getHoppingHoursNoWDW();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$1(ParkTimeFragment parkTimeFragment, Boolean bool) {
        androidx.lifecycle.r0<Boolean> r0VarHasOnboarded$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = parkTimeFragment.viewModel;
        boolean zAreEqual = (oldOnboardingViewModel == null || (r0VarHasOnboarded$recommender_lib_release = oldOnboardingViewModel.hasOnboarded$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarHasOnboarded$recommender_lib_release.getValue(), Boolean.TRUE);
        parkTimeFragment.hasOnboarded = zAreEqual;
        ParkTimeMainAdapter parkTimeMainAdapter = parkTimeFragment.adapter;
        if (parkTimeMainAdapter != null) {
            parkTimeMainAdapter.setHasOnboarded(zAreEqual);
        }
        parkTimeFragment.setUIForParkId(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$2(ParkTimeFragment parkTimeFragment, List list) {
        if (parkTimeFragment.waitingForResponse) {
            parkTimeFragment.waitingForResponse = false;
            if (list == null || (list.isEmpty() && parkTimeFragment.getDestinationCode() != DestinationCode.DLR)) {
                parkTimeFragment.showErrorBanner(parkTimeFragment.getRecommenderThemer().getString(MerlinStringType.CreatePartyGetLinkedGuestsErrorMessage), parkTimeFragment.getRecommenderThemer().getString(MerlinStringType.CreatePartyGetLinkedGuestsErrorTitle), null, false, false);
            } else {
                ConstraintLayout root = parkTimeFragment.getBinding().getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                parkTimeFragment.detectParkHopperBehavior(root);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$3(ParkTimeFragment parkTimeFragment, Event event) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release2;
        ValidatePartyAttempt validatePartyAttempt = (ValidatePartyAttempt) event.peekContent();
        PrePlanningFragment prePlanningFragment = parkTimeFragment.getPrePlanningFragment();
        if (prePlanningFragment != null && !prePlanningFragment.isViewPagerOnFragment(parkTimeFragment)) {
            return Unit.INSTANCE;
        }
        Object[] objArr = (Object[]) validatePartyAttempt.getConflicts().getValue();
        List<? extends ILinkedGuest> list2 = null;
        if (objArr != null && objArr.length != 0) {
            PrePlanningFragment prePlanningFragment2 = parkTimeFragment.getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                OldOnboardingViewModel oldOnboardingViewModel = parkTimeFragment.viewModel;
                if (oldOnboardingViewModel != null && (r0VarGuestsInParty$recommender_lib_release2 = oldOnboardingViewModel.guestsInParty$recommender_lib_release()) != null) {
                    list2 = (List) r0VarGuestsInParty$recommender_lib_release2.getValue();
                }
                prePlanningFragment2.showJamFragment(list2, (Conflict[]) validatePartyAttempt.getConflicts().getValue());
            }
            return Unit.INSTANCE;
        }
        PreferenceCategory preferenceCategory = (PreferenceCategory) validatePartyAttempt.getPriorityExperiences().getValue();
        if (preferenceCategory == null || preferenceCategory.getPreferences().isEmpty()) {
            PrePlanningFragment prePlanningFragment3 = parkTimeFragment.getPrePlanningFragment();
            if (prePlanningFragment3 != null) {
                prePlanningFragment3.hideLoader();
            }
            Object[] objArr2 = (Object[]) validatePartyAttempt.getConflicts().getValue();
            if (objArr2 == null || objArr2.length == 0) {
                PrePlanningFragment prePlanningFragment4 = parkTimeFragment.getPrePlanningFragment();
                if (prePlanningFragment4 != null) {
                    PrePlanningFragment.fadeIn$default(prePlanningFragment4, null, 1, null);
                }
                parkTimeFragment.showErrorBanner(parkTimeFragment.getRecommenderThemer().getString(MerlinStringType.ParkTimeValidateParkHopPartyErrorMessage), parkTimeFragment.getRecommenderThemer().getString(MerlinStringType.ParkTimeValidateParkHopPartyErrorTitle), null, false, false);
            }
        } else {
            OldOnboardingViewModel oldOnboardingViewModel2 = parkTimeFragment.viewModel;
            if (((oldOnboardingViewModel2 == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel2.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) != RecommenderEntryPoint.Onboarding_ParkHopper) {
                ExperiencesAnalytics experiencesAnalytics = parkTimeFragment.getExperiencesAnalytics();
                String name = ParkTimeFragment.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                OldOnboardingViewModel oldOnboardingViewModel3 = parkTimeFragment.viewModel;
                experiencesAnalytics.trackLoadingFavoriteExperiences$recommender_lib_release(name, (oldOnboardingViewModel3 == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel3.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) ? 0 : list.size());
            }
            PrePlanningFragment prePlanningFragment5 = parkTimeFragment.getPrePlanningFragment();
            if (prePlanningFragment5 != null) {
                prePlanningFragment5.hideLoader();
            }
            PrePlanningFragment prePlanningFragment6 = parkTimeFragment.getPrePlanningFragment();
            if (prePlanningFragment6 != null) {
                PrePlanningFragment.onContinuePressed$default(prePlanningFragment6, false, 1, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$4(ParkTimeFragment parkTimeFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        parkTimeFragment.showParkHopToggle = bool.booleanValue();
        return Unit.INSTANCE;
    }

    private final void updateSelectedParkListener(String newSelectedParkId) {
        getSelectParkAnalytics().trackParkhoppingPeakChangePark();
        setUIForParkId(newSelectedParkId);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    private final void validateParty() {
        String guestId;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel;
        Object next;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        List<? extends ILinkedGuest> list = (oldOnboardingViewModel2 == null || (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel2.linkedGuests$recommender_lib_release()) == null) ? null : (List) r0VarLinkedGuests$recommender_lib_release.getValue();
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ILinkedGuest) next).isPrimaryGuest(), Boolean.TRUE));
            ILinkedGuest iLinkedGuest = (ILinkedGuest) next;
            if (iLinkedGuest == null || (guestId = iLinkedGuest.getGuestId()) == null) {
                guestId = "";
            }
        } else {
            guestId = "";
        }
        if (list != null) {
            ParkTimeMainAdapter parkTimeMainAdapter = this.adapter;
            if (parkTimeMainAdapter != null && (oldOnboardingViewModel = this.viewModel) != null) {
                oldOnboardingViewModel.updateSelectedStartAndEndTimes$recommender_lib_release((Long) parkTimeMainAdapter.getSelectedParkHours().get("startTime"), (Long) parkTimeMainAdapter.getSelectedParkHours().get("endTime"));
            }
            OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
            if (((oldOnboardingViewModel3 == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel3.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) == RecommenderEntryPoint.Onboarding_ParkHopper) {
                SelectParkAnalytics selectParkAnalytics = getSelectParkAnalytics();
                String simpleName = ParkTimeFragment.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                selectParkAnalytics.trackLoadingPark(simpleName);
            } else {
                SelectParkAnalytics selectParkAnalytics2 = getSelectParkAnalytics();
                String simpleName2 = ParkTimeFragment.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                selectParkAnalytics2.trackLoadingEligibility(simpleName2, list.size());
            }
            this.awaitingValidatePartyResponse = true;
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment != null) {
                PrePlanningFragment.fadeOut$default(prePlanningFragment, null, 1, null);
            }
            PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                prePlanningFragment2.showLoader(getRecommenderThemer().getString(MerlinStringType.ParkTimeTransitionDescription));
            }
            OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
            if (oldOnboardingViewModel4 != null) {
                oldOnboardingViewModel4.validateParty$recommender_lib_release(list, guestId);
            }
        }
    }

    @NotNull
    public final CreatePartyAnalytics getCreatePartyAnalytics() {
        CreatePartyAnalytics createPartyAnalytics = this.createPartyAnalytics;
        if (createPartyAnalytics != null) {
            return createPartyAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("createPartyAnalytics");
        return null;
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
    public final JAMAnalytics getJamAnalytics() {
        JAMAnalytics jAMAnalytics = this.jamAnalytics;
        if (jAMAnalytics != null) {
            return jAMAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("jamAnalytics");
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
    public final MAViewModelFactory<RecommenderParkTimeViewModel> getParkTimeViewModelFactory() {
        MAViewModelFactory<RecommenderParkTimeViewModel> mAViewModelFactory = this.parkTimeViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkTimeViewModelFactory");
        return null;
    }

    @NotNull
    public final SelectParkAnalytics getSelectParkAnalytics() {
        SelectParkAnalytics selectParkAnalytics = this.selectParkAnalytics;
        if (selectParkAnalytics != null) {
            return selectParkAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectParkAnalytics");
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

    @Override // com.disney.wdpro.recommender.core.interfaces.ParkTimeActions
    public void launchParkSelectorPeekView(@Nullable ParkHeaderData currentParkHeaderData) {
        final PeekViewSelectParkFragment peekViewSelectParkFragment = new PeekViewSelectParkFragment();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        peekViewSelectParkFragment.setItineraryDate(oldOnboardingViewModel != null ? oldOnboardingViewModel.getItineraryDateOrSelectedDate$recommender_lib_release() : null);
        peekViewSelectParkFragment.setClickListener(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.r2
            public final Object invoke(Object obj) {
                return ParkTimeFragment.launchParkSelectorPeekView$lambda$0(this.a, peekViewSelectParkFragment, (String) obj);
            }
        });
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showPeekView(peekViewSelectParkFragment);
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
        return inflater.inflate(R.layout.fragment_park_time, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.t2
            public final Object invoke() {
                return ParkTimeFragment.onCurrentPageActivate$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
        View view;
        if (this.showParkHopToggle || (view = getView()) == null) {
            return;
        }
        view.setVisibility(8);
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
    }

    public void onErrorBannerRetry(@Nullable String tag) {
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        validateParty();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Subscribe
    public final void onGetParkExperiencesComplete(@NotNull GetParkExperiencesEvent event) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<ParkExperiencesData> r0VarParkExperiences$recommender_lib_release;
        Intrinsics.checkNotNullParameter(event, "event");
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hideLoader();
        }
        boolean zIsSuccess = event.isSuccess();
        if (!zIsSuccess) {
            if (zIsSuccess) {
                throw new NoWhenBranchMatchedException();
            }
            PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                PrePlanningFragment.fadeIn$default(prePlanningFragment2, null, 1, null);
            }
            showErrorBanner(getRecommenderThemer().getString(MerlinStringType.ParkTimeValidateParkHopPartyErrorMessage), getRecommenderThemer().getString(MerlinStringType.ParkTimeValidateParkHopPartyErrorTitle), null, false, false);
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarParkExperiences$recommender_lib_release = oldOnboardingViewModel.parkExperiences$recommender_lib_release()) != null) {
            r0VarParkExperiences$recommender_lib_release.setValue(event.getPayload());
        }
        PrePlanningFragment prePlanningFragment3 = getPrePlanningFragment();
        if (prePlanningFragment3 != null) {
            PrePlanningFragment.onContinuePressed$default(prePlanningFragment3, false, 1, null);
        }
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViewObserving();
        getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.ParkTimeContinueCta));
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.s2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NoWhenBranchMatchedException {
                ParkTimeFragment.onViewCreated$lambda$0(this.a, view2);
            }
        });
        getBinding().continueButton.setEnabled(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        SnowballItemAnimator defaultItemAnimator = SnowballAnimationUtils.getDefaultItemAnimator(getResources());
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        ParkTimeMainAdapter parkTimeMainAdapter = new ParkTimeMainAdapter(rVarRequireActivity, this);
        this.adapter = parkTimeMainAdapter;
        StickyHeadersItemDecoration stickyHeadersItemDecoration = new StickyHeadersItemDecoration(parkTimeMainAdapter);
        getBinding().rvContent.setItemAnimator(defaultItemAnimator);
        getBinding().rvContent.setLayoutManager(linearLayoutManager);
        getBinding().rvContent.setAdapter(this.adapter);
        getBinding().rvContent.addItemDecoration(stickyHeadersItemDecoration);
        view.setVisibility(8);
        refreshOperationalDate();
        getHoppingHours();
    }

    public final void setCreatePartyAnalytics(@NotNull CreatePartyAnalytics createPartyAnalytics) {
        Intrinsics.checkNotNullParameter(createPartyAnalytics, "<set-?>");
        this.createPartyAnalytics = createPartyAnalytics;
    }

    public final void setExperiencesAnalytics(@NotNull ExperiencesAnalytics experiencesAnalytics) {
        Intrinsics.checkNotNullParameter(experiencesAnalytics, "<set-?>");
        this.experiencesAnalytics = experiencesAnalytics;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setJamAnalytics(@NotNull JAMAnalytics jAMAnalytics) {
        Intrinsics.checkNotNullParameter(jAMAnalytics, "<set-?>");
        this.jamAnalytics = jAMAnalytics;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setParkTimeViewModelFactory(@NotNull MAViewModelFactory<RecommenderParkTimeViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.parkTimeViewModelFactory = mAViewModelFactory;
    }

    public final void setSelectParkAnalytics(@NotNull SelectParkAnalytics selectParkAnalytics) {
        Intrinsics.checkNotNullParameter(selectParkAnalytics, "<set-?>");
        this.selectParkAnalytics = selectParkAnalytics;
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
