package com.disney.cruise.disneycruise.viewmodels;

import android.content.Context;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.BottomNavigationAnalytics;
import com.disney.cruise.disneycruise.manager.BookableDataProvider;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.cruise.disneycruise.viewmodels.viewstate.OnBoardFoundationViewState;
import com.disney.id.android.Guest;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.app.navigation.TabValue;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.biometrics.BiometricsManager;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.models.XControlRegisterDeviceResponse;
import com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepository;
import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.VersionUtil;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: OnBoardFoundationActivityViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u0018J\u0010\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020#H\u0002J\u0010\u0010+\u001a\u00020&2\u0006\u0010*\u001a\u00020#H\u0002J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000-H\u0002J\u0006\u00101\u001a\u00020&J\u0006\u00102\u001a\u00020&J\u0012\u00103\u001a\u0004\u0018\u0001042\u0006\u0010'\u001a\u00020#H\u0002J\u0006\u00105\u001a\u00020&J\u0006\u00106\u001a\u00020\u0018J\u0006\u00107\u001a\u00020&J\u000e\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020:J\u0006\u0010;\u001a\u00020\u0018J\u0006\u0010<\u001a\u00020\u0018J\u0006\u0010=\u001a\u00020>J\u0006\u0010?\u001a\u00020&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001c¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u000e\u0010!\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "bottomNavigationAnalytics", "Lcom/disney/cruise/disneycruise/analytics/BottomNavigationAnalytics;", "bookableDataProvider", "Lcom/disney/cruise/disneycruise/manager/BookableDataProvider;", "onBoardBookableSettings", "Lcom/go/disney/disneycruise/onboard/settings/OnBoardBookableSettings;", "atHomeToOnboardEmbarking", "Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;", "biometricsManager", "Lcom/go/disney/disneycruise/biometrics/BiometricsManager;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "repository", "Lcom/go/disney/disneycruise/onboard/remote/xcontrol/repository/XControlRepository;", "oneTrustHelper", "Lcom/go/disney/disneycruise/util/OneTrustHelper;", "<init>", "(Lcom/go/disney/disneycruise/cache/GuestData;Lcom/disney/cruise/disneycruise/analytics/BottomNavigationAnalytics;Lcom/disney/cruise/disneycruise/manager/BookableDataProvider;Lcom/go/disney/disneycruise/onboard/settings/OnBoardBookableSettings;Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;Lcom/go/disney/disneycruise/biometrics/BiometricsManager;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/onboard/remote/xcontrol/repository/XControlRepository;Lcom/go/disney/disneycruise/util/OneTrustHelper;)V", "guestDeactivatedLiveData", "Landroidx/lifecycle/MediatorLiveData;", "", "getGuestDeactivatedLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "onBoardFoundationState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState;", "getOnBoardFoundationState", "()Landroidx/lifecycle/MutableLiveData;", "isRegisteredDevice", "guestDeactivated", "currentTab", "", "previousTab", "onTabItemTapped", "", "tabId", "navButtonTapped", "createAddMyPlansState", "previousTabId", "errorAddMyPlansState", "getActionItems", "", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "tiles", "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile;", "onGuestAuthenticated", "onGuestDeactivated", "getTabValueFromTabId", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", "onResume", "validateIfShouldShowPrePopulatedLogin", "setPrePopulatedLoginShowed", "hasBiometricOrDeviceCredentialsToAuth", "context", "Landroid/content/Context;", "isGuestAuthenticated", "isContextualDashboard", "getAuthenticationToken", "", "registerDevice", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOnBoardFoundationActivityViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBoardFoundationActivityViewModel.kt\ncom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,214:1\n1557#2:215\n1628#2,3:216\n*S KotlinDebug\n*F\n+ 1 OnBoardFoundationActivityViewModel.kt\ncom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModel\n*L\n140#1:215\n140#1:216,3\n*E\n"})
public final class OnBoardFoundationActivityViewModel extends ViewModel {
    private final AtHomeToOnboardEmbarking atHomeToOnboardEmbarking;
    private final BiometricsManager biometricsManager;
    private final BookableDataProvider bookableDataProvider;
    private final BottomNavigationAnalytics bottomNavigationAnalytics;
    private int currentTab;
    private final GuestData guestData;
    private boolean guestDeactivated;
    private final MediatorLiveData<Boolean> guestDeactivatedLiveData;
    private final MutableLiveData<Boolean> isRegisteredDevice;
    private final OnBoardBookableSettings onBoardBookableSettings;
    private final MutableLiveData<OnBoardFoundationViewState> onBoardFoundationState;
    private final OneTrustHelper oneTrustHelper;
    private int previousTab;
    private final RemoteConfig remoteConfig;
    private final XControlRepository repository;

    /* JADX INFO: compiled from: OnBoardFoundationActivityViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TabValue.values().length];
            try {
                iArr[TabValue.DASHBOARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TabValue.EXPLORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TabValue.ADD_PLANS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TabValue.MY_PLANS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TabValue.MORE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OnBoardFoundationActivityViewModel(GuestData guestData, BottomNavigationAnalytics bottomNavigationAnalytics, BookableDataProvider bookableDataProvider, OnBoardBookableSettings onBoardBookableSettings, AtHomeToOnboardEmbarking atHomeToOnboardEmbarking, BiometricsManager biometricsManager, RemoteConfig remoteConfig, XControlRepository xControlRepository, OneTrustHelper oneTrustHelper) {
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(bottomNavigationAnalytics, "bottomNavigationAnalytics");
        Intrinsics.checkNotNullParameter(bookableDataProvider, "bookableDataProvider");
        Intrinsics.checkNotNullParameter(onBoardBookableSettings, "onBoardBookableSettings");
        Intrinsics.checkNotNullParameter(atHomeToOnboardEmbarking, "atHomeToOnboardEmbarking");
        Intrinsics.checkNotNullParameter(biometricsManager, "biometricsManager");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(xControlRepository, "repository");
        Intrinsics.checkNotNullParameter(oneTrustHelper, "oneTrustHelper");
        this.guestData = guestData;
        this.bottomNavigationAnalytics = bottomNavigationAnalytics;
        this.bookableDataProvider = bookableDataProvider;
        this.onBoardBookableSettings = onBoardBookableSettings;
        this.atHomeToOnboardEmbarking = atHomeToOnboardEmbarking;
        this.biometricsManager = biometricsManager;
        this.remoteConfig = remoteConfig;
        this.repository = xControlRepository;
        this.oneTrustHelper = oneTrustHelper;
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.guestDeactivatedLiveData = mediatorLiveData;
        this.onBoardFoundationState = new MutableLiveData<>();
        this.isRegisteredDevice = new MutableLiveData<>();
        mediatorLiveData.addSource(guestData.isDeactivatedLiveData(), new OnBoardFoundationActivityViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return OnBoardFoundationActivityViewModel._init_$lambda$0(this.f$0, (Boolean) obj);
            }
        }));
    }

    public final MediatorLiveData<Boolean> getGuestDeactivatedLiveData() {
        return this.guestDeactivatedLiveData;
    }

    public final MutableLiveData<OnBoardFoundationViewState> getOnBoardFoundationState() {
        return this.onBoardFoundationState;
    }

    public final MutableLiveData<Boolean> isRegisteredDevice() {
        return this.isRegisteredDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel, Boolean bool) {
        onBoardFoundationActivityViewModel.guestDeactivatedLiveData.setValue(bool);
        if (bool != null) {
            onBoardFoundationActivityViewModel.guestDeactivated = bool.booleanValue();
        }
        return Unit.INSTANCE;
    }

    public final void onTabItemTapped(int tabId, boolean navButtonTapped) {
        this.currentTab = tabId;
        TabValue tabValueFromTabId = getTabValueFromTabId(tabId);
        if (tabValueFromTabId != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[tabValueFromTabId.ordinal()];
            if (i == 1) {
                if (navButtonTapped) {
                    this.bottomNavigationAnalytics.trackNavDashboardAction();
                }
                if (this.guestData.isAuthenticated() && !this.guestDeactivated) {
                    this.onBoardFoundationState.setValue(OnBoardFoundationViewState.DashboardTabState.INSTANCE);
                } else {
                    this.onBoardFoundationState.setValue(new OnBoardFoundationViewState.LinkReservation(tabValueFromTabId));
                }
            } else if (i == 2) {
                if (navButtonTapped) {
                    this.bottomNavigationAnalytics.trackNavExploreAction();
                }
                this.onBoardFoundationState.setValue(OnBoardFoundationViewState.ExploreTabState.INSTANCE);
            } else if (i == 3) {
                if (navButtonTapped) {
                    this.bottomNavigationAnalytics.trackAddPlansAction();
                }
                int i2 = this.previousTab;
                this.currentTab = i2;
                createAddMyPlansState(i2);
            } else if (i == 4) {
                if (navButtonTapped) {
                    this.bottomNavigationAnalytics.trackNavMyPlansAction();
                }
                if (this.guestData.isAuthenticated() && !this.guestDeactivated) {
                    this.onBoardFoundationState.setValue(OnBoardFoundationViewState.MyPlansTabState.INSTANCE);
                } else {
                    this.onBoardFoundationState.setValue(new OnBoardFoundationViewState.LinkReservation(tabValueFromTabId));
                }
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (navButtonTapped) {
                    this.bottomNavigationAnalytics.trackNavMoreAction();
                }
                this.onBoardFoundationState.setValue(OnBoardFoundationViewState.MoreTabState.INSTANCE);
            }
        }
        this.previousTab = this.currentTab;
    }

    private final void createAddMyPlansState(final int previousTabId) {
        this.bookableDataProvider.executeTransaction(new DatabaseCallback<HomeScreenContent.Bookables>() { // from class: com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModel.createAddMyPlansState.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                OnBoardFoundationActivityViewModel.this.errorAddMyPlansState(previousTabId);
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(HomeScreenContent.Bookables data) {
                List arrayList;
                Intrinsics.checkNotNullParameter(data, Guest.DATA);
                HomeScreenContent.Bookables.Section section = (HomeScreenContent.Bookables.Section) CollectionsKt.firstOrNull(data.getSections());
                if (section == null || (arrayList = section.getTiles()) == null) {
                    arrayList = new ArrayList();
                }
                if (CollectionsUtils.isNullOrEmpty(arrayList)) {
                    OnBoardFoundationActivityViewModel.this.errorAddMyPlansState(previousTabId);
                    return;
                }
                OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = OnBoardFoundationActivityViewModel.this;
                List validTiles = HomeScreenContent.Bookables.Section.Tile.Companion.getValidTiles(arrayList);
                if (validTiles == null) {
                    validTiles = new ArrayList();
                }
                List actionItems = onBoardFoundationActivityViewModel.getActionItems(validTiles);
                Intrinsics.checkNotNull(actionItems, "null cannot be cast to non-null type java.util.ArrayList<com.go.disney.disneycruise.actionsheet.model.ActionItem>");
                OnBoardFoundationActivityViewModel.this.getOnBoardFoundationState().setValue(new OnBoardFoundationViewState.AddPlansTabState(previousTabId, (ArrayList) actionItems, new Analytics((String) null, "trackAction", "AddPlansHalfstack_Close", MapsKt.mapOf(new Pair("link.category=", "MyStuff")), 1, (DefaultConstructorMarker) null)));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void errorAddMyPlansState(int previousTabId) {
        this.onBoardFoundationState.setValue(new OnBoardFoundationViewState.AddPlansTabState(previousTabId, null, null, 6, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ActionItem> getActionItems(List<HomeScreenContent.Bookables.Section.Tile> tiles) {
        List<HomeScreenContent.Bookables.Section.Tile> list = tiles;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (HomeScreenContent.Bookables.Section.Tile tile : list) {
            arrayList.add(new ActionItem(tile.getLabel(), tile.getIcon(), tile.getAction(), tile.getLabel(), new Analytics((String) null, "trackAction", "AddPlansHalfstack_" + StringUtils.removeSpaces(tile.getLabel()), MapsKt.mapOf(new Pair[]{new Pair("link.category=", "MyStuff"), new Pair("selfservice.initiated=", "1"), new Pair("selfservice.type=", AnalyticsConstants.ENTITY_TYPES_TO_SELFSERVICE_TYPES.getOrDefault(tile.getLabel(), "unknown"))}), 1, (DefaultConstructorMarker) null)));
        }
        return arrayList;
    }

    public final void onGuestAuthenticated() {
        this.guestDeactivated = false;
        this.guestData.activate();
        if (this.remoteConfig.isDoNotSellMyPersonalInformation()) {
            this.oneTrustHelper.clearData();
            this.oneTrustHelper.startSdkWithRegion(this.guestData.getRegion());
        }
    }

    public final void onGuestDeactivated() {
        onTabItemTapped(this.currentTab, false);
    }

    private final TabValue getTabValueFromTabId(int tabId) {
        for (TabValue tabValue : TabValue.values()) {
            if (tabValue.getTabId() == tabId) {
                return tabValue;
            }
        }
        return null;
    }

    public final void onResume() {
        this.onBoardFoundationState.setValue(new OnBoardFoundationViewState.TabBarState(this.guestData.isAuthenticated() && this.onBoardBookableSettings.isBookableEnabled()));
    }

    public final boolean validateIfShouldShowPrePopulatedLogin() {
        return !this.guestData.isAuthenticated() && this.atHomeToOnboardEmbarking.shouldShowPrePopulatedLoginAtFirst();
    }

    public final void setPrePopulatedLoginShowed() {
        this.atHomeToOnboardEmbarking.setPrePopulatedLoginAtFirstShowed();
    }

    public final boolean hasBiometricOrDeviceCredentialsToAuth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.biometricsManager.canAuthenticate(context, 33023);
    }

    public final boolean isGuestAuthenticated() {
        return this.guestData.isAuthenticated() && !this.guestDeactivated;
    }

    public final boolean isContextualDashboard() {
        return VersionUtil.compareVersion("5.53.0", this.remoteConfig.getContextualDashboardMinVersion()) != 1 && this.remoteConfig.getContextualDashboardFlag().booleanValue();
    }

    public final String getAuthenticationToken() {
        String token = this.guestData.getToken();
        Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
        return token;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModel$registerDevice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnBoardFoundationActivityViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModel$registerDevice$1", f = "OnBoardFoundationActivityViewModel.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    static final class C03121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C03121(Continuation<? super C03121> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnBoardFoundationActivityViewModel.this.new C03121(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                XControlRepository xControlRepository = OnBoardFoundationActivityViewModel.this.repository;
                this.label = 1;
                obj = xControlRepository.registerDevice(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            XControlRegisterDeviceResponse xControlRegisterDeviceResponse = (XControlRegisterDeviceResponse) obj;
            if (xControlRegisterDeviceResponse.getCode() != 401) {
                OnBoardFoundationActivityViewModel.this.isRegisteredDevice().setValue(Boxing.boxBoolean(xControlRegisterDeviceResponse.getSuccess()));
            }
            return Unit.INSTANCE;
        }
    }

    public final void registerDevice() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03121(null), 3, (Object) null);
    }
}
