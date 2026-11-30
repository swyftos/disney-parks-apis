package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelKt;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.VoyageDayPort;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.content.data.local.SelectedVoyageDayDataSource;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.DateChangedLiveData;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.VersionUtil;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: FinderViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020 ¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020 ¢\u0006\u0004\b$\u0010\"J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u001c¢\u0006\u0004\b'\u0010\u001eJ\r\u0010(\u001a\u00020\u001c¢\u0006\u0004\b(\u0010\u001eJ\r\u0010)\u001a\u00020\u001c¢\u0006\u0004\b)\u0010\u001eJ\u0017\u0010+\u001a\u00020 2\b\u0010*\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020 ¢\u0006\u0004\b-\u0010\"J\r\u0010.\u001a\u00020 ¢\u0006\u0004\b.\u0010\"J\r\u0010/\u001a\u00020 ¢\u0006\u0004\b/\u0010\"J\r\u00100\u001a\u00020 ¢\u0006\u0004\b0\u0010\"J\u0015\u00102\u001a\u00020 2\u0006\u00101\u001a\u00020\u0010¢\u0006\u0004\b2\u0010,J\r\u00103\u001a\u00020 ¢\u0006\u0004\b3\u0010\"J\r\u00104\u001a\u00020 ¢\u0006\u0004\b4\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00108R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00109R\u0017\u0010;\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001e\u0010G\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030F0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR!\u0010I\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030F0\u00128\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010&R(\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00100L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR(\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00100L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010N\u001a\u0004\bT\u0010P\"\u0004\bU\u0010RR(\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010J\u001a\u0004\bW\u0010&\"\u0004\bX\u0010YR(\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010J\u001a\u0004\b[\u0010&\"\u0004\b\\\u0010YR \u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0]0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010NR\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020\u001c0E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010HR\u001d\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0]0\u00128F¢\u0006\u0006\u001a\u0004\b`\u0010&¨\u0006b"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/FinderViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "Lcom/go/disney/disneycruise/onboard/eservices/data/RoomServiceRepository;", "roomServiceRepository", "Lcom/disney/cruise/disneycruise/analytics/FinderAnalytics;", "finderAnalytics", "Lcom/disney/cruise/disneycruise/repositories/FinderRepository;", "finderRepository", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "router", "<init>", "(Landroid/app/Application;Lcom/go/disney/disneycruise/onboard/eservices/data/RoomServiceRepository;Lcom/disney/cruise/disneycruise/analytics/FinderAnalytics;Lcom/disney/cruise/disneycruise/repositories/FinderRepository;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;)V", "", "newVoyageDay", "Landroidx/lifecycle/LiveData;", "Lcom/disney/cruise/disneycruise/model/VoyageDayPort;", "loadVoyageDay", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "voyageDaySelected", "getDayImageURLFromVoyageDayPort", "(Lcom/disney/cruise/disneycruise/model/VoyageDayPort;)Ljava/lang/String;", "getPortName", "getPort", "getPortTime", "", "isAdultAndAuthenticatedUser", "()Z", "isRoomServiceConfigActive", "", "loadFilterTab", "()V", "refreshDaySelectText", "updateSelectedVoyageDay", "getContentRefreshLiveData", "()Landroidx/lifecycle/LiveData;", "shouldShowCoveCafeTakeover", "isFinderSearchEnabled", "isAtLeastSecondDayOfVoyageAndIsValid", AnalyticsConstants.CAMPAIGN_ID, "trackFinderState", "(Ljava/lang/String;)V", "trackExploreActivitiesCampaignAppLaunchAction", "trackFinderTapDeckPlansCtaAction", "trackFinderTapChatCtaAction", "trackFinderTapItineraryDayChangerAction", com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants.ANALYTICS_REQUEST_PAGE_NAME_KEY, "trackFinderTabState", "selectedVoyageDayChanged", "trackFinderTapSearchEntryAction", "Lcom/go/disney/disneycruise/onboard/eservices/data/RoomServiceRepository;", "Lcom/disney/cruise/disneycruise/analytics/FinderAnalytics;", "Lcom/disney/cruise/disneycruise/repositories/FinderRepository;", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "", "MIN_TAKEOVER_ELAPSED_TIME_MILLIS", "J", "getMIN_TAKEOVER_ELAPSED_TIME_MILLIS", "()J", "Lcom/go/disney/disneycruise/onboard/content/data/local/SelectedVoyageDayDataSource;", "selectedVoyageDayDataSource", "Lcom/go/disney/disneycruise/onboard/content/data/local/SelectedVoyageDayDataSource;", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "_navigationStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "navigationStateLiveData", "Landroidx/lifecycle/LiveData;", "getNavigationStateLiveData", "Landroidx/lifecycle/MediatorLiveData;", "daySelectText", "Landroidx/lifecycle/MediatorLiveData;", "getDaySelectText", "()Landroidx/lifecycle/MediatorLiveData;", "setDaySelectText", "(Landroidx/lifecycle/MediatorLiveData;)V", "dayImageURL", "getDayImageURL", "setDayImageURL", "dayPort", "getDayPort", "setDayPort", "(Landroidx/lifecycle/LiveData;)V", "dayPortTime", "getDayPortTime", "setDayPortTime", "", "Lcom/disney/cruise/disneycruise/model/Filter;", "_filterTabLiveData", "getFilterTabLiveData", "filterTabLiveData", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FinderViewModel extends AndroidViewModel {
    private final long MIN_TAKEOVER_ELAPSED_TIME_MILLIS;
    private final MediatorLiveData<List<Filter>> _filterTabLiveData;
    private final MutableLiveData<NavigationEntry<?>> _navigationStateLiveData;
    private MediatorLiveData<String> dayImageURL;
    private LiveData<String> dayPort;
    private LiveData<String> dayPortTime;
    private MediatorLiveData<String> daySelectText;
    private final FinderAnalytics finderAnalytics;
    private final FinderRepository finderRepository;
    private GuestData guestData;
    private final LiveData<NavigationEntry<?>> navigationStateLiveData;
    private final RemoteConfig remoteConfig;
    private final RoomServiceRepository roomServiceRepository;
    private OnBoardDclRouter router;
    private MutableLiveData<Boolean> selectedVoyageDayChanged;
    private SelectedVoyageDayDataSource selectedVoyageDayDataSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FinderViewModel(Application application, RoomServiceRepository roomServiceRepository, FinderAnalytics finderAnalytics, FinderRepository finderRepository, RemoteConfig remoteConfig, OnBoardDclRouter router) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(roomServiceRepository, "roomServiceRepository");
        Intrinsics.checkNotNullParameter(finderAnalytics, "finderAnalytics");
        Intrinsics.checkNotNullParameter(finderRepository, "finderRepository");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(router, "router");
        this.roomServiceRepository = roomServiceRepository;
        this.finderAnalytics = finderAnalytics;
        this.finderRepository = finderRepository;
        this.remoteConfig = remoteConfig;
        this.router = router;
        this.MIN_TAKEOVER_ELAPSED_TIME_MILLIS = TimeUnit.HOURS.toMillis(2L);
        MutableLiveData<NavigationEntry<?>> mutableLiveData = new MutableLiveData<>();
        this._navigationStateLiveData = mutableLiveData;
        this.navigationStateLiveData = mutableLiveData;
        this._filterTabLiveData = new MediatorLiveData<>(CollectionsKt.emptyList());
        DclOnBoardContentComponent dclOnBoardContentComponent = ((DclOnBoardContentComponentProvider) application).getDclOnBoardContentComponent();
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclOnBoardCommonsComponentProvider) application).getDclOnBoardCommonsComponent();
        this.selectedVoyageDayDataSource = dclOnBoardContentComponent.provideSelectedVoyageDayDataSource();
        this.guestData = dclOnBoardCommonsComponent.provideGuestData();
        final RefreshSchedulerLiveData refreshSchedulerLiveDataProvideRefreshSchedulerLiveData = dclOnBoardCommonsComponent.provideRefreshSchedulerLiveData();
        DateChangedLiveData dateChangedLiveDataProvideDateChangedLiveData = dclOnBoardCommonsComponent.provideDateChangedLiveData();
        LiveData liveDataSwitchMap = Transformations.switchMap(finderRepository.getVoyageDateSelectedLiveData(), new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel._init_$lambda$0(this.f$0, (String) obj);
            }
        });
        this.router = dclOnBoardCommonsComponent.provideOnBoardDclRouter();
        MediatorLiveData<String> mediatorLiveData = new MediatorLiveData<>();
        this.daySelectText = mediatorLiveData;
        mediatorLiveData.addSource(refreshSchedulerLiveDataProvideRefreshSchedulerLiveData, new FinderViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel._init_$lambda$1(this.f$0, (Boolean) obj);
            }
        }));
        this.daySelectText.addSource(dateChangedLiveDataProvideDateChangedLiveData, new FinderViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel._init_$lambda$2(this.f$0, refreshSchedulerLiveDataProvideRefreshSchedulerLiveData, (Boolean) obj);
            }
        }));
        this.selectedVoyageDayChanged = new MutableLiveData<>();
        MediatorLiveData<String> mediatorLiveData2 = new MediatorLiveData<>();
        this.dayImageURL = mediatorLiveData2;
        mediatorLiveData2.addSource(this.selectedVoyageDayChanged, new FinderViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel._init_$lambda$3(this.f$0, (Boolean) obj);
            }
        }));
        this.dayImageURL.addSource(liveDataSwitchMap, new FinderViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel._init_$lambda$4(this.f$0, (VoyageDayPort) obj);
            }
        }));
        this.dayPort = Transformations.map(liveDataSwitchMap, new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel._init_$lambda$5(this.f$0, (VoyageDayPort) obj);
            }
        });
        this.dayPort = Transformations.map(liveDataSwitchMap, new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel._init_$lambda$6(this.f$0, (VoyageDayPort) obj);
            }
        });
        this.dayPortTime = Transformations.map(liveDataSwitchMap, new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderViewModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.getPortTime((VoyageDayPort) obj);
            }
        });
        loadFilterTab();
    }

    public final MediatorLiveData<String> getDaySelectText() {
        return this.daySelectText;
    }

    public final MediatorLiveData<String> getDayImageURL() {
        return this.dayImageURL;
    }

    public final LiveData<String> getDayPort() {
        return this.dayPort;
    }

    public final LiveData<String> getDayPortTime() {
        return this.dayPortTime;
    }

    public final LiveData<List<Filter>> getFilterTabLiveData() {
        return this._filterTabLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData _init_$lambda$0(FinderViewModel finderViewModel, String newVoyageDay) {
        Intrinsics.checkNotNullParameter(newVoyageDay, "newVoyageDay");
        return CoroutineLiveDataKt.liveData$default(null, 0L, new FinderViewModel$voyageDay$1$1(finderViewModel, newVoyageDay, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(FinderViewModel finderViewModel, Boolean bool) {
        finderViewModel.refreshDaySelectText();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(FinderViewModel finderViewModel, RefreshSchedulerLiveData refreshSchedulerLiveData, Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            finderViewModel.selectedVoyageDayDataSource.clearSelection();
            refreshSchedulerLiveData.refreshNow();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(FinderViewModel finderViewModel, Boolean bool) {
        finderViewModel.updateSelectedVoyageDay();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$4(FinderViewModel finderViewModel, VoyageDayPort voyageDayPort) {
        finderViewModel.dayImageURL.setValue(finderViewModel.getDayImageURLFromVoyageDayPort(voyageDayPort));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$5(FinderViewModel finderViewModel, VoyageDayPort it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(finderViewModel.getPort(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$6(FinderViewModel finderViewModel, VoyageDayPort voyageDayPort) {
        return String.valueOf(finderViewModel.getPort(voyageDayPort));
    }

    public final void loadFilterTab() {
        this._filterTabLiveData.removeSource(this.finderRepository.getVoyageDateSelectedLiveData());
        this._filterTabLiveData.addSource(this.finderRepository.getVoyageDateSelectedLiveData(), new FinderViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel.loadFilterTab$lambda$8(this.f$0, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadFilterTab$lambda$8(FinderViewModel finderViewModel, String str) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(finderViewModel), null, null, new FinderViewModel$loadFilterTab$1$1(finderViewModel, null), 3, null);
        return Unit.INSTANCE;
    }

    public final void refreshDaySelectText() {
        String string;
        Context applicationContext = getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Date daySelectDate = UserDataSession.getInstance().getDaySelectDate();
        String displayDateShort = DateUtils.formatDisplayDateShort(daySelectDate);
        if (OnBoardDateUtils.isToday(daySelectDate)) {
            string = applicationContext.getString(R$string.toolbar_date_today, displayDateShort);
        } else {
            string = applicationContext.getString(R$string.toolbar_date, UserDataSession.getInstance().getDaySelectDay(), displayDateShort);
        }
        this.daySelectText.setValue(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadVoyageDay(String str, Continuation<? super LiveData<VoyageDayPort>> continuation) {
        return this.finderRepository.getVoyageByDate(str, continuation);
    }

    private final String getDayImageURLFromVoyageDayPort(VoyageDayPort voyageDaySelected) {
        if ((voyageDaySelected != null ? voyageDaySelected.port : null) == null) {
            return "";
        }
        String heroImageUrl = voyageDaySelected.port.getHeroImageUrl();
        Intrinsics.checkNotNullExpressionValue(heroImageUrl, "getHeroImageUrl(...)");
        return heroImageUrl;
    }

    private final String getPortName(VoyageDayPort voyageDaySelected) {
        if ((voyageDaySelected != null ? voyageDaySelected.port : null) == null) {
            return null;
        }
        return voyageDaySelected.port.getName();
    }

    private final String getPort(VoyageDayPort voyageDaySelected) {
        if (voyageDaySelected == null) {
            return "";
        }
        UserDataSession.getInstance().setDaySelectDay(voyageDaySelected.voyageDay.getDay());
        return getPortName(voyageDaySelected);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPortTime(VoyageDayPort voyageDaySelected) {
        if (voyageDaySelected == null) {
            return "";
        }
        String allAboardTimeStr = voyageDaySelected.voyageDay.getAllAboardTimeStr();
        String allAshoreTimeStr = voyageDaySelected.voyageDay.getAllAshoreTimeStr();
        if (TextUtils.isEmpty(allAshoreTimeStr) && TextUtils.isEmpty(allAboardTimeStr)) {
            return "";
        }
        Context applicationContext = getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (!TextUtils.isEmpty(allAshoreTimeStr) && !TextUtils.isEmpty(allAboardTimeStr)) {
            String str = DateUtils.format12HourTime(DateUtils.parseLocalTime(allAboardTimeStr));
            String string = applicationContext.getString(R$string.day_ashore_aboard_concat, DateUtils.format12HourTime(DateUtils.parseLocalTime(allAshoreTimeStr)), str);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (!TextUtils.isEmpty(allAshoreTimeStr)) {
            String string2 = applicationContext.getString(R$string.day_ashore, DateUtils.format12HourTime(DateUtils.parseLocalTime(allAshoreTimeStr)));
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        String string3 = applicationContext.getString(R$string.day_aboard, DateUtils.format12HourTime(DateUtils.parseLocalTime(allAboardTimeStr)));
        Intrinsics.checkNotNull(string3);
        return string3;
    }

    public final void updateSelectedVoyageDay() {
        this.finderRepository.setSelectedDay();
    }

    public final LiveData<Boolean> getContentRefreshLiveData() {
        return this.finderRepository.getRefreshManagerLiveData();
    }

    private final boolean isAdultAndAuthenticatedUser() {
        return this.guestData.isAuthenticated() && this.guestData.isAdult();
    }

    public final boolean shouldShowCoveCafeTakeover() {
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        return !((DclApplication) application).getDclOnboardEServicesComponent().provideRoomServicesCache().isInfoAcknowledged() && isAdultAndAuthenticatedUser() && isAtLeastSecondDayOfVoyageAndIsValid() && isRoomServiceConfigActive();
    }

    public final boolean isFinderSearchEnabled() {
        return this.guestData.isAuthenticated() && this.remoteConfig.isFinderSearchEnabled();
    }

    private final boolean isRoomServiceConfigActive() {
        return !TextUtils.isEmpty(this.roomServiceRepository.getCoveCafeMinVersion()) && VersionUtil.compareVersion("5.51.0", this.roomServiceRepository.getCoveCafeMinVersion()) <= 0 && this.roomServiceRepository.isCoveCafeServiceEnabled();
    }

    public final boolean isAtLeastSecondDayOfVoyageAndIsValid() {
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        VoyageShipData voyageShipDataProvideVoyageShipData = ((DclApplication) application).getDclOnBoardCommonsComponent().provideVoyageShipData();
        Date embarkationDate = voyageShipDataProvideVoyageShipData.getEmbarkationDate();
        Calendar currentCalendar = OnBoardDateUtils.getCurrentCalendar();
        currentCalendar.setTime(embarkationDate);
        OnBoardDateUtils.removeCalendarTime(currentCalendar);
        Date time = currentCalendar.getTime();
        Date currentDate = OnBoardDateUtils.getCurrentDate();
        Calendar currentCalendar2 = OnBoardDateUtils.getCurrentCalendar();
        currentCalendar2.setTime(currentDate);
        OnBoardDateUtils.removeCalendarTime(currentCalendar2);
        currentCalendar2.add(5, -1);
        return currentCalendar2.getTime().compareTo(time) >= 0 && OnBoardDateUtils.isValid(voyageShipDataProvideVoyageShipData.getEmbarkationDate(), voyageShipDataProvideVoyageShipData.getDebarkationDate());
    }

    public final void trackFinderState(String cmp) {
        this.finderAnalytics.trackFinderState(cmp);
    }

    public final void trackExploreActivitiesCampaignAppLaunchAction() {
        this.finderAnalytics.trackExploreActivitiesCampaignAppLaunchAction();
    }

    public final void trackFinderTapDeckPlansCtaAction() {
        this.finderAnalytics.trackFinderTapDeckPlansCtaAction(String.valueOf(this.remoteConfig.getDefaultDeckPlanNumber()));
    }

    public final void trackFinderTapChatCtaAction() {
        this.finderAnalytics.trackFinderTapChatCtaAction();
    }

    public final void trackFinderTapItineraryDayChangerAction() {
        this.finderAnalytics.trackFinderTapItineraryDayChangerAction();
    }

    public final void trackFinderTabState(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.finderAnalytics.trackFinderTabState(pageName);
    }

    public final void selectedVoyageDayChanged() {
        this.selectedVoyageDayChanged.setValue(Boolean.TRUE);
    }

    public final void trackFinderTapSearchEntryAction() {
        this.finderAnalytics.trackFinderTapSearchEntryAction();
    }
}
