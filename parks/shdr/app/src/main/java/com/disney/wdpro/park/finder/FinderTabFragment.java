package com.disney.wdpro.park.finder;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.CommonsMapConfiguration;
import com.disney.wdpro.commons.incognitomode.IncognitoModeApiClient;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.commons.navigation.BackPressHandler;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.fragments.FinderFragment;
import com.disney.wdpro.facilityui.model.FinderMapType;
import com.disney.wdpro.hybrid_framework.ui.fragment.HybridCommonFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment;
import com.disney.wdpro.myplanrevamp.model.MyPlanDeepLinkEvent;
import com.disney.wdpro.myplanrevamp.model.MyPlanType;
import com.disney.wdpro.myplanrevamp.model.TicketAndPassEntryType;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.park.ParkLibModule;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.databinding.BaymaxFragmentTabBinding;
import com.disney.wdpro.park.fragments.MyCenterFragment;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.park.home.HomePageFragment;
import com.disney.wdpro.park.tangram.CommonDynamicFragment;
import com.disney.wdpro.popup.events.TabSelectedEvent;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.GreyscaleModeSetting;
import com.disney.wdpro.support.bottombar.BottomBarViewModel;
import com.disney.wdpro.support.bottombar.BottomNavigationTabLayout;
import com.disney.wdpro.support.bottombar.BottomTabBarItem;
import com.disney.wdpro.support.bottombar.GeneralBottomTabBarItem;
import com.disney.wdpro.support.bottombar.LoadDrawableRequest;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.dialog.TncDialog;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.LocationManager;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.disney.wdpro.tangram.TangramBuilder;
import com.disney.wdpro.tangram.TangramEngine;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RouteData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.TabBean;
import com.disney.wdpro.tangram.config.viewModel.JobResult;
import com.disney.wdpro.tangram.config.viewModel.JobStatus;
import com.disney.wdpro.tangram.config.viewModel.TangramViewModel;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram.util.TangramEngineHelperKt;
import com.disney.wdpro.tangram.util.coroutines.HelperKt;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u0092\u00012\u00020\u00012\u00020\u0002:\u0004\u0091\u0001\u0092\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010O\u001a\u00020H2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J$\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\u001a\u0010X\u001a\u00020H2\u0006\u0010Y\u001a\u00020S2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\b\u0010Z\u001a\u00020HH\u0002J\u0010\u0010[\u001a\u00020H2\u0006\u0010\\\u001a\u00020JH\u0002J\b\u0010]\u001a\u00020HH\u0002J\b\u0010^\u001a\u00020HH\u0002J\b\u0010_\u001a\u00020HH\u0002J\u0010\u0010`\u001a\u00020H2\u0006\u0010a\u001a\u00020LH\u0002J\u0010\u0010b\u001a\u00020H2\u0006\u0010c\u001a\u00020QH\u0016J\u0006\u0010d\u001a\u00020HJ\u000e\u0010e\u001a\u00020H2\u0006\u0010a\u001a\u00020LJ\u000e\u0010f\u001a\u00020H2\u0006\u0010g\u001a\u00020?J\u0010\u0010h\u001a\u00020H2\u0006\u0010i\u001a\u00020LH\u0002J\u0010\u0010j\u001a\u0002012\u0006\u0010k\u001a\u00020LH\u0002J\u0018\u0010l\u001a\u0002012\u0006\u0010m\u001a\u00020n2\u0006\u0010k\u001a\u00020LH\u0002J\b\u0010o\u001a\u00020JH\u0016J\b\u0010p\u001a\u00020qH\u0016J\b\u0010r\u001a\u00020HH\u0016J\"\u0010s\u001a\u00020H2\n\b\u0002\u0010t\u001a\u0004\u0018\u00010q2\u0006\u0010u\u001a\u00020v2\u0006\u0010w\u001a\u00020qJ\u000e\u0010x\u001a\u00020H2\u0006\u0010y\u001a\u00020zJ\u0006\u0010{\u001a\u00020HJ\u0006\u0010|\u001a\u00020HJ\u0006\u0010}\u001a\u00020JJT\u0010~\u001a\u00020H2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u00012\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010q2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010J2\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0006\u0010y\u001a\u00020z2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010q¢\u0006\u0003\u0010\u0088\u0001J\u0010\u0010\u0089\u0001\u001a\u00020HH\u0082@¢\u0006\u0003\u0010\u008a\u0001J\t\u0010\u008b\u0001\u001a\u00020HH\u0002J\u0011\u0010\u008c\u0001\u001a\u00020H2\u0006\u0010k\u001a\u00020LH\u0002J\u0014\u0010\u008d\u0001\u001a\u00020q2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010qH\u0002J\u0013\u0010\u008f\u0001\u001a\u0004\u0018\u00010q2\u0006\u0010k\u001a\u00020LH\u0002J\t\u0010\u0090\u0001\u001a\u00020JH\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020100X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010A\u001a\u0004\u0018\u0001012\b\u0010@\u001a\u0004\u0018\u000101@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0014\u0010D\u001a\b\u0012\u0004\u0012\u00020E00X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020H0GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020LX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020LX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0093\u0001"}, d2 = {"Lcom/disney/wdpro/park/finder/FinderTabFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "Lcom/disney/wdpro/commons/navigation/BackPressHandler;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory$park_lib_release", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory$park_lib_release", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "geoLocationUtil", "Lcom/disney/shdr/geo_location/GeoLocationUtil;", "getGeoLocationUtil", "()Lcom/disney/shdr/geo_location/GeoLocationUtil;", "setGeoLocationUtil", "(Lcom/disney/shdr/geo_location/GeoLocationUtil;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "mapConfiguration", "Lcom/disney/wdpro/commons/CommonsMapConfiguration;", "getMapConfiguration", "()Lcom/disney/wdpro/commons/CommonsMapConfiguration;", "setMapConfiguration", "(Lcom/disney/wdpro/commons/CommonsMapConfiguration;)V", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/LocationMonitor;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/LocationMonitor;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/LocationMonitor;)V", "trackEventsSupport", "Lcom/disney/wdpro/tangram/support/TrackEventsSupport;", "getTrackEventsSupport", "()Lcom/disney/wdpro/tangram/support/TrackEventsSupport;", "setTrackEventsSupport", "(Lcom/disney/wdpro/tangram/support/TrackEventsSupport;)V", "incognitoModeApiClient", "Lcom/disney/wdpro/commons/incognitomode/IncognitoModeApiClient;", "getIncognitoModeApiClient", "()Lcom/disney/wdpro/commons/incognitomode/IncognitoModeApiClient;", "setIncognitoModeApiClient", "(Lcom/disney/wdpro/commons/incognitomode/IncognitoModeApiClient;)V", "tabFragmentList", "", "Landroidx/fragment/app/Fragment;", "engine", "Lcom/disney/wdpro/tangram/TangramEngine;", "tangramViewModel", "Lcom/disney/wdpro/tangram/config/viewModel/TangramViewModel;", "tabViewModel", "Lcom/disney/wdpro/park/finder/BaymaxTabViewModel;", "bottomBarViewModel", "Lcom/disney/wdpro/support/bottombar/BottomBarViewModel;", "viewBinding", "Lcom/disney/wdpro/park/databinding/BaymaxFragmentTabBinding;", "isUserClicked", "Ljava/util/concurrent/atomic/AtomicBoolean;", "tabClickListener", "Lcom/disney/wdpro/park/finder/FinderTabFragment$OnTabClickListener;", UIProperty.action_value, "currentFragment", "getCurrentFragment", "()Landroidx/fragment/app/Fragment;", "tabItemList", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "tabsReady", "Lkotlinx/coroutines/CompletableDeferred;", "", "isShowFindFromDeepLink", "", "homePageIndex", "", "firstInitMap", "currentPosition", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "addTabObserver", "resetTabBarStatus", MapBundleKey.MapObjKey.OBJ_SL_VISI, "loadFromCache", "refreshData", "refreshTabs", "showTncPopup", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onSaveInstanceState", "outState", "showHomePage", "select", "setTabClickListener", "listener", "switchContent", "newPosition", "getFragmentByIndex", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "getFragmentByRoute", "routeData", "Lcom/disney/wdpro/tangram/config/model/RouteData;", "onBackPressed", "getAnalyticsPageName", "", "onDestroy", "selectDeepLinkCategoryInFinder", "locationId", "mapType", "Lcom/disney/wdpro/facilityui/model/FinderMapType;", "category", "showTabScreenByUri", "deepLinkUri", "Landroid/net/Uri;", "hide", "show", "showStated", "selectDeepLinkInMyPlan", "myPlanType", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;", "ticketAndPassEntry", "Lcom/disney/wdpro/myplanrevamp/model/TicketAndPassEntryType;", "ticketAndPassVid", "isShowFacialPassEntry", "deepLinkEvent", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;", "deepLink", "(Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;Lcom/disney/wdpro/myplanrevamp/model/TicketAndPassEntryType;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;Landroid/net/Uri;Ljava/lang/String;)V", "waitForNonEmptyTabItemList", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetFinderMode", "trackTabSelect", "getPageCategoryValue", "path", "getTagByIndex", "isInPark", "OnTabClickListener", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderTabFragment extends BaseFragment implements BackPressHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String STATE_VIEW_MODEL = "viewmodel";
    public static final int TAB_DEFAULT = 0;
    public static final String TAG = "FinderTabFragment:";

    @Inject
    public ACPUtils acpUtils;
    private BottomBarViewModel bottomBarViewModel;
    private Fragment currentFragment;
    private TangramEngine engine;

    @Inject
    public GeoLocationUtil geoLocationUtil;
    private int homePageIndex;

    @Inject
    public IncognitoModeApiClient incognitoModeApiClient;
    private boolean isShowFindFromDeepLink;

    @Inject
    public LocationMonitor locationMonitor;

    @Inject
    public CommonsMapConfiguration mapConfiguration;
    private OnTabClickListener tabClickListener;
    private BaymaxTabViewModel tabViewModel;
    private TangramViewModel tangramViewModel;

    @Inject
    public TrackEventsSupport trackEventsSupport;
    private BaymaxFragmentTabBinding viewBinding;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private final List<Fragment> tabFragmentList = new ArrayList();
    private AtomicBoolean isUserClicked = new AtomicBoolean(false);
    private final List<BaseData> tabItemList = new ArrayList();
    private CompletableDeferred tabsReady = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    private boolean firstInitMap = true;
    private int currentPosition = -1;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/park/finder/FinderTabFragment$Companion;", "", "<init>", "()V", "TAG", "", "TAB_DEFAULT", "", "STATE_VIEW_MODEL", "newInstance", "Lcom/disney/wdpro/park/finder/FinderTabFragment;", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FinderTabFragment newInstance() {
            return new FinderTabFragment();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/park/finder/FinderTabFragment$OnTabClickListener;", "", "onTabClick", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnTabClickListener {
        void onTabClick(int position);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JobStatus.values().length];
            try {
                iArr[JobStatus.FAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JobStatus.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.finder.FinderTabFragment$loadFromCache$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.finder.FinderTabFragment$loadFromCache$1", f = "FinderTabFragment.kt", l = {225}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderTabFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TangramEngine tangramEngine = FinderTabFragment.this.engine;
                if (tangramEngine == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("engine");
                    tangramEngine = null;
                }
                this.label = 1;
                if (tangramEngine.loadFromCache(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.finder.FinderTabFragment$resetFinderMode$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.finder.FinderTabFragment$resetFinderMode$1", f = "FinderTabFragment.kt", l = {577}, m = "invokeSuspend")
    static final class C04201 extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentTransaction $transaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04201(FragmentTransaction fragmentTransaction, Continuation continuation) {
            super(2, continuation);
            this.$transaction = fragmentTransaction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderTabFragment.this.new C04201(this.$transaction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (FinderTabFragment.this.firstInitMap) {
                    this.label = 1;
                    if (DelayKt.delay(300L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                FinderTabFragment.this.hide();
                Fragment currentFragment = FinderTabFragment.this.getCurrentFragment();
                Intrinsics.checkNotNull(currentFragment, "null cannot be cast to non-null type com.disney.wdpro.facilityui.fragments.FinderFragment");
                ((FinderFragment) currentFragment).showFinderMapType(FinderMapType.IMMERSE);
                FragmentTransaction fragmentTransaction = this.$transaction;
                Fragment currentFragment2 = FinderTabFragment.this.getCurrentFragment();
                Intrinsics.checkNotNull(currentFragment2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.fragments.FinderFragment");
                fragmentTransaction.show((FinderFragment) currentFragment2).commit();
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FinderTabFragment.this.firstInitMap = false;
            FinderTabFragment.this.hide();
            Fragment currentFragment3 = FinderTabFragment.this.getCurrentFragment();
            Intrinsics.checkNotNull(currentFragment3, "null cannot be cast to non-null type com.disney.wdpro.facilityui.fragments.FinderFragment");
            ((FinderFragment) currentFragment3).showFinderMapType(FinderMapType.IMMERSE);
            FragmentTransaction fragmentTransaction2 = this.$transaction;
            Fragment currentFragment4 = FinderTabFragment.this.getCurrentFragment();
            Intrinsics.checkNotNull(currentFragment4, "null cannot be cast to non-null type com.disney.wdpro.facilityui.fragments.FinderFragment");
            fragmentTransaction2.show((FinderFragment) currentFragment4).commit();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.finder.FinderTabFragment$selectDeepLinkCategoryInFinder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.finder.FinderTabFragment$selectDeepLinkCategoryInFinder$1", f = "FinderTabFragment.kt", l = {476}, m = "invokeSuspend")
    static final class C04211 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $category;
        final /* synthetic */ String $locationId;
        final /* synthetic */ FinderMapType $mapType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04211(String str, FinderMapType finderMapType, String str2, Continuation continuation) {
            super(2, continuation);
            this.$locationId = str;
            this.$mapType = finderMapType;
            this.$category = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderTabFragment.this.new C04211(this.$locationId, this.$mapType, this.$category, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            RouteData router;
            String path;
            String path2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FinderTabFragment finderTabFragment = FinderTabFragment.this;
                this.label = 1;
                if (finderTabFragment.waitForNonEmptyTabItemList(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (FinderTabFragment.this.tabItemList.isEmpty()) {
                return Unit.INSTANCE;
            }
            Iterator it = FinderTabFragment.this.tabItemList.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                BaseData baseData = (BaseData) it.next();
                RouteData router2 = baseData.getRouter();
                if ((router2 != null && (path2 = router2.getPath()) != null && path2.equals(BaymaxDeepLinkHandler.DeepLinkPath.DeepLinkType.BottomBarType.SHDR_FINDER.getPath())) || ((router = baseData.getRouter()) != null && (path = router.getPath()) != null && path.equals(BaymaxDeepLinkHandler.DeepLinkPath.DeepLinkType.BottomBarType.FINDER_PATH.getPath()))) {
                    break;
                }
                i2++;
            }
            if (i2 < 0) {
                return Unit.INSTANCE;
            }
            BaymaxTabViewModel baymaxTabViewModel = FinderTabFragment.this.tabViewModel;
            if (baymaxTabViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
                baymaxTabViewModel = null;
            }
            baymaxTabViewModel.select(i2, new BaymaxTabViewModel.Arguments.FinderCategoryDeepLink(this.$locationId, this.$mapType, this.$category));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.finder.FinderTabFragment$selectDeepLinkInMyPlan$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.finder.FinderTabFragment$selectDeepLinkInMyPlan$1", f = "FinderTabFragment.kt", l = {535, 545}, m = "invokeSuspend")
    static final class C04221 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $deepLink;
        final /* synthetic */ MyPlanDeepLinkEvent $deepLinkEvent;
        final /* synthetic */ Uri $deepLinkUri;
        final /* synthetic */ Boolean $isShowFacialPassEntry;
        final /* synthetic */ MyPlanType $myPlanType;
        final /* synthetic */ TicketAndPassEntryType $ticketAndPassEntry;
        final /* synthetic */ String $ticketAndPassVid;
        int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04221(String str, MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntryType, String str2, Boolean bool, MyPlanDeepLinkEvent myPlanDeepLinkEvent, Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$deepLink = str;
            this.$myPlanType = myPlanType;
            this.$ticketAndPassEntry = ticketAndPassEntryType;
            this.$ticketAndPassVid = str2;
            this.$isShowFacialPassEntry = bool;
            this.$deepLinkEvent = myPlanDeepLinkEvent;
            this.$deepLinkUri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderTabFragment.this.new C04221(this.$deepLink, this.$myPlanType, this.$ticketAndPassEntry, this.$ticketAndPassVid, this.$isShowFacialPassEntry, this.$deepLinkEvent, this.$deepLinkUri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04221) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:49:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i;
            String str;
            int i2;
            String path;
            BaymaxTabViewModel baymaxTabViewModel;
            BottomBarViewModel bottomBarViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            BottomBarViewModel bottomBarViewModel2 = null;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                FinderTabFragment finderTabFragment = FinderTabFragment.this;
                this.label = 1;
                if (finderTabFragment.waitForNonEmptyTabItemList(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = this.I$0;
                ResultKt.throwOnFailure(obj);
            }
            i = i2;
            baymaxTabViewModel = FinderTabFragment.this.tabViewModel;
            if (baymaxTabViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
                baymaxTabViewModel = null;
            }
            baymaxTabViewModel.select(i, new BaymaxTabViewModel.Arguments.MyPlanCategory(this.$myPlanType, this.$ticketAndPassEntry, this.$ticketAndPassVid, this.$deepLink, this.$isShowFacialPassEntry, this.$deepLinkEvent));
            bottomBarViewModel = FinderTabFragment.this.bottomBarViewModel;
            if (bottomBarViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            } else {
                bottomBarViewModel2 = bottomBarViewModel;
            }
            bottomBarViewModel2.show();
            return Unit.INSTANCE;
            if (FinderTabFragment.this.tabItemList.isEmpty()) {
                return Unit.INSTANCE;
            }
            List list = FinderTabFragment.this.tabItemList;
            Uri uri = this.$deepLinkUri;
            Iterator it = list.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                BaseData baseData = (BaseData) it.next();
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                RouteData router = baseData.getRouter();
                if (router == null || (path = router.getPath()) == null) {
                    path = "WRONG PATH";
                }
                if (StringsKt.contains$default((CharSequence) string, (CharSequence) path, false, 2, (Object) null)) {
                    i = i4;
                    break;
                }
                i4++;
            }
            if (i < 0) {
                return Unit.INSTANCE;
            }
            if (!MyPlanRevampFragment.INSTANCE.getSlideHasInited() && (str = this.$deepLink) != null && str.length() > 0) {
                this.I$0 = i;
                this.label = 2;
                if (DelayKt.delay(200L, this) != coroutine_suspended) {
                    i2 = i;
                    i = i2;
                }
                return coroutine_suspended;
            }
            baymaxTabViewModel = FinderTabFragment.this.tabViewModel;
            if (baymaxTabViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
                baymaxTabViewModel = null;
            }
            baymaxTabViewModel.select(i, new BaymaxTabViewModel.Arguments.MyPlanCategory(this.$myPlanType, this.$ticketAndPassEntry, this.$ticketAndPassVid, this.$deepLink, this.$isShowFacialPassEntry, this.$deepLinkEvent));
            bottomBarViewModel = FinderTabFragment.this.bottomBarViewModel;
            if (bottomBarViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            } else {
                bottomBarViewModel2 = bottomBarViewModel;
            }
            bottomBarViewModel2.show();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.finder.FinderTabFragment$showTabScreenByUri$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.finder.FinderTabFragment$showTabScreenByUri$1", f = "FinderTabFragment.kt", l = {493}, m = "invokeSuspend")
    static final class C04231 extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $deepLinkUri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04231(Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$deepLinkUri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderTabFragment.this.new C04231(this.$deepLinkUri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x006e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        /* JADX WARN: Code duplicated, block: B:33:0x008b A[LOOP:0: B:16:0x0043->B:33:0x008b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:49:0x008f A[EDGE_INSN: B:49:0x008f->B:35:0x008f BREAK  A[LOOP:0: B:16:0x0043->B:33:0x008b], SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            BaymaxTabViewModel baymaxTabViewModel;
            String string;
            RouteData router;
            String path;
            String path2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FinderTabFragment finderTabFragment = FinderTabFragment.this;
                this.label = 1;
                if (finderTabFragment.waitForNonEmptyTabItemList(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (FinderTabFragment.this.tabItemList.isEmpty()) {
                return Unit.INSTANCE;
            }
            List list = FinderTabFragment.this.tabItemList;
            Uri uri = this.$deepLinkUri;
            Iterator it = list.iterator();
            int i2 = 0;
            while (true) {
                baymaxTabViewModel = null;
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                BaseData baseData = (BaseData) it.next();
                RouteData router2 = baseData.getRouter();
                if (router2 == null || (path2 = router2.getPath()) == null) {
                    string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    router = baseData.getRouter();
                    if (router != null || (path = router.getPath()) == null) {
                        path = "WRONG PATH";
                    }
                    if (StringsKt.contains$default((CharSequence) string, (CharSequence) path, false, 2, (Object) null)) {
                        break;
                    }
                    i2++;
                } else {
                    String string2 = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    if (StringsKt.contains$default((CharSequence) path2, (CharSequence) string2, false, 2, (Object) null)) {
                        break;
                    }
                    string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    router = baseData.getRouter();
                    if (router != null) {
                        path = "WRONG PATH";
                    } else {
                        path = "WRONG PATH";
                    }
                    if (StringsKt.contains$default((CharSequence) string, (CharSequence) path, false, 2, (Object) null)) {
                        break;
                        break;
                    }
                    i2++;
                }
            }
            int i3 = i2 >= 0 ? i2 : 0;
            String queryParameter = this.$deepLinkUri.getQueryParameter(BaymaxDeepLinkHandler.MAIN_DEEP_PARAMETER);
            if (queryParameter == null) {
                queryParameter = "";
            }
            BaymaxTabViewModel baymaxTabViewModel2 = FinderTabFragment.this.tabViewModel;
            if (baymaxTabViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
            } else {
                baymaxTabViewModel = baymaxTabViewModel2;
            }
            baymaxTabViewModel.select(i3, new BaymaxTabViewModel.Arguments.CommonCategory(this.$deepLinkUri, queryParameter));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.finder.FinderTabFragment$waitForNonEmptyTabItemList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.finder.FinderTabFragment", f = "FinderTabFragment.kt", l = {566}, m = "waitForNonEmptyTabItemList")
    static final class C04261 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C04261(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FinderTabFragment.this.waitForNonEmptyTabItemList(this);
        }
    }

    private final void addTabObserver() {
        BaymaxTabViewModel baymaxTabViewModel = this.tabViewModel;
        BottomBarViewModel bottomBarViewModel = null;
        if (baymaxTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
            baymaxTabViewModel = null;
        }
        baymaxTabViewModel.getTabSelected().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.park.finder.FinderTabFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderTabFragment.addTabObserver$lambda$3(this.f$0, (BaymaxTabViewModel.TabSelectionEvent) obj);
            }
        });
        BaymaxTabViewModel baymaxTabViewModel2 = this.tabViewModel;
        if (baymaxTabViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
            baymaxTabViewModel2 = null;
        }
        baymaxTabViewModel2.getShowStated().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.park.finder.FinderTabFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderTabFragment.addTabObserver$lambda$4(this.f$0, (Boolean) obj);
            }
        });
        BottomBarViewModel bottomBarViewModel2 = this.bottomBarViewModel;
        if (bottomBarViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
        } else {
            bottomBarViewModel = bottomBarViewModel2;
        }
        bottomBarViewModel.getShowStated().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.park.finder.FinderTabFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderTabFragment.addTabObserver$lambda$5(this.f$0, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void addTabObserver$lambda$3(FinderTabFragment finderTabFragment, BaymaxTabViewModel.TabSelectionEvent tabSelectionEvent) {
        BaymaxTabViewModel.Arguments.CommonCategory commonCategory;
        String parameter;
        if (tabSelectionEvent == null) {
            return;
        }
        int newPosition = tabSelectionEvent.getNewPosition();
        if (finderTabFragment.currentFragment == null) {
            finderTabFragment.currentPosition = -1;
        }
        int i = finderTabFragment.currentPosition;
        if (i >= 0) {
            finderTabFragment.switchContent(i);
        }
        Object[] objArr = tabSelectionEvent.getArguments() != null;
        if (finderTabFragment.isUserClicked.compareAndSet(false, false) || objArr != false) {
            BaymaxFragmentTabBinding baymaxFragmentTabBinding = finderTabFragment.viewBinding;
            if (baymaxFragmentTabBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                baymaxFragmentTabBinding = null;
            }
            baymaxFragmentTabBinding.bottomTabBar.setSelect(newPosition);
        }
        BaymaxTabViewModel.Arguments arguments = tabSelectionEvent.getArguments();
        if (arguments != null) {
            if (arguments instanceof BaymaxTabViewModel.Arguments.FinderCategoryDeepLink) {
                if (AccessibilityUtil.getInstance(finderTabFragment.requireContext()).isAccessibilityService()) {
                    BottomBarViewModel bottomBarViewModel = finderTabFragment.bottomBarViewModel;
                    if (bottomBarViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
                        bottomBarViewModel = null;
                    }
                    bottomBarViewModel.show();
                } else {
                    BottomBarViewModel bottomBarViewModel2 = finderTabFragment.bottomBarViewModel;
                    if (bottomBarViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
                        bottomBarViewModel2 = null;
                    }
                    bottomBarViewModel2.hide();
                }
                Fragment fragment = finderTabFragment.currentFragment;
                FinderFragment finderFragment = fragment instanceof FinderFragment ? (FinderFragment) fragment : null;
                if (finderFragment != null) {
                    BaymaxTabViewModel.Arguments.FinderCategoryDeepLink finderCategoryDeepLink = (BaymaxTabViewModel.Arguments.FinderCategoryDeepLink) arguments;
                    finderFragment.showFinderFromDeepLink(finderCategoryDeepLink.getLocationId(), finderCategoryDeepLink.getMapType(), finderCategoryDeepLink.getCategory());
                    return;
                }
                return;
            }
            if (arguments instanceof BaymaxTabViewModel.Arguments.MyPlanCategory) {
                Fragment fragment2 = finderTabFragment.currentFragment;
                if (fragment2 instanceof MyPlanRevampFragment) {
                    MyPlanRevampFragment myPlanRevampFragment = fragment2 instanceof MyPlanRevampFragment ? (MyPlanRevampFragment) fragment2 : null;
                    if (myPlanRevampFragment != null) {
                        myPlanRevampFragment.loadForDeepLink(((BaymaxTabViewModel.Arguments.MyPlanCategory) arguments).getDeepLink());
                        return;
                    }
                    return;
                }
                return;
            }
            if (!(arguments instanceof BaymaxTabViewModel.Arguments.CommonCategory)) {
                throw new NoWhenBranchMatchedException();
            }
            if ((finderTabFragment.currentFragment instanceof HybridCommonFragment) && (parameter = (commonCategory = (BaymaxTabViewModel.Arguments.CommonCategory) arguments).getParameter()) != null && (!StringsKt.isBlank(parameter))) {
                Fragment fragment3 = finderTabFragment.currentFragment;
                HybridCommonFragment hybridCommonFragment = fragment3 instanceof HybridCommonFragment ? (HybridCommonFragment) fragment3 : null;
                if (hybridCommonFragment != null) {
                    hybridCommonFragment.setParameterFromOther(commonCategory.getParameter());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTabObserver$lambda$4(FinderTabFragment finderTabFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        finderTabFragment.resetTabBarStatus(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTabObserver$lambda$5(FinderTabFragment finderTabFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        finderTabFragment.resetTabBarStatus(bool.booleanValue());
    }

    private final Fragment getFragmentByIndex(int index) {
        BaseData baseData = (BaseData) CollectionsKt.getOrNull(this.tabItemList, index);
        if (baseData == null) {
            throw new RuntimeException("not find the fragment");
        }
        RouteData router = baseData.getRouter();
        if (router != null) {
            return getFragmentByRoute(router, index);
        }
        throw new RuntimeException("not find the fragment");
    }

    private final Fragment getFragmentByRoute(RouteData routeData, int index) {
        if (!Intrinsics.areEqual("tab", routeData.getMethod())) {
            throw new RuntimeException(" routeData type =  " + routeData.getMethod() + "  not support");
        }
        String path = routeData.getPath();
        if (path == null) {
            path = "";
        }
        if (StringsKt.startsWith(path, BaymaxDeepLinkHandler.DeepLinkPath.DeepLinkType.BottomBarType.MY_CENTER.getPath(), true)) {
            return MyCenterFragment.INSTANCE.newInstance(getPageCategoryValue(path));
        }
        if (StringsKt.startsWith(path, BaymaxDeepLinkHandler.DeepLinkPath.DeepLinkType.BottomBarType.HOME_PAGE.getPath(), true)) {
            this.homePageIndex = index;
            String pageCategoryValue = getPageCategoryValue(path);
            return StringsKt.contains((CharSequence) path, (CharSequence) "Second Floor", false) ? HomePageFragment.INSTANCE.newInstance(pageCategoryValue) : CommonDynamicFragment.INSTANCE.newInstance(pageCategoryValue);
        }
        if (StringsKt.startsWith(path, BaymaxDeepLinkHandler.DeepLinkPath.DeepLinkType.BottomBarType.DYNAMIC_TYPE.getPath(), true)) {
            String queryParameter = Uri.parse(path).getQueryParameter("pageCategory");
            return CommonDynamicFragment.INSTANCE.newInstance(queryParameter != null ? queryParameter : "");
        }
        if (StringsKt.startsWith(path, BaymaxDeepLinkHandler.DeepLinkPath.DeepLinkType.BottomBarType.HYBRID_TYPE.getPath(), true)) {
            String queryParameter2 = Uri.parse(path).getQueryParameter("url");
            return HybridCommonFragment.INSTANCE.newInstance(queryParameter2 != null ? queryParameter2 : "", true);
        }
        if (!StringsKt.startsWith(path, BaymaxDeepLinkHandler.DeepLinkPath.DeepLinkType.BottomBarType.FINDER_PATH.getPath(), true) && !Intrinsics.areEqual(path, BaymaxDeepLinkHandler.DeepLinkPath.DeepLinkType.BottomBarType.SHDR_FINDER.getPath())) {
            return Intrinsics.areEqual(path, BaymaxDeepLinkHandler.DeepLinkPath.DeepLinkType.BottomBarType.MY_PLAN.getPath()) ? MyPlanRevampFragment.INSTANCE.newInstance() : CommonDynamicFragment.INSTANCE.newInstance(getPageCategoryValue(path));
        }
        return FinderFragment.INSTANCE.newInstance();
    }

    private final String getPageCategoryValue(String path) {
        if (path == null || path.length() == 0) {
            return "";
        }
        String strSubstring = path.substring(StringsKt.indexOf$default((CharSequence) path, "dynamicPage?pageCategory=", 0, false, 6, (Object) null) + 25);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final String getTagByIndex(int index) {
        String id;
        BaseData baseData = (BaseData) CollectionsKt.getOrNull(this.tabItemList, index);
        if (baseData != null && (id = baseData.getId()) != null) {
            return id;
        }
        BaseData baseData2 = (BaseData) CollectionsKt.getOrNull(this.tabItemList, index);
        if (baseData2 != null) {
            return baseData2.getTitle();
        }
        return null;
    }

    private final boolean isInPark() {
        return false;
    }

    private final void loadFromCache() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), HelperKt.getDefaultExceptionHandler(), null, new AnonymousClass1(null), 2, null);
    }

    private final void refreshData() {
        TangramEngine tangramEngine = null;
        Job.DefaultImpls.cancel$default(this.tabsReady, null, 1, null);
        this.tabsReady = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        TangramViewModel tangramViewModel = this.tangramViewModel;
        if (tangramViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramViewModel");
            tangramViewModel = null;
        }
        TangramEngine tangramEngine2 = this.engine;
        if (tangramEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
        } else {
            tangramEngine = tangramEngine2;
        }
        Pair pair = TuplesKt.to("isInPark", String.valueOf(LocationManager.INSTANCE.getInstance().getInPark()));
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        tangramViewModel.refreshPageAsync(TangramViewModel.REFRESH_ALL_PAGE_KEY, MapsKt.mutableMapOf(pair, TuplesKt.to("swid", userSwid)), tangramEngine).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.park.finder.FinderTabFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderTabFragment.refreshData$lambda$6(this.f$0, (JobResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshData$lambda$6(FinderTabFragment finderTabFragment, JobResult jobResult) {
        if (jobResult == null) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[jobResult.getJobStatus().ordinal()];
        if (i == 1 || i == 2) {
            finderTabFragment.loadFromCache();
            finderTabFragment.refreshTabs();
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    private final void refreshTabs() {
        List listEmptyList;
        SegmentBean segmentBean;
        List<BaseData> items;
        SegmentBean segmentBean2;
        List<BaseData> items2;
        TangramEngine tangramEngine = this.engine;
        BaymaxFragmentTabBinding baymaxFragmentTabBinding = null;
        if (tangramEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
            tangramEngine = null;
        }
        TabBean tabs = TangramEngineHelperKt.getTabs(tangramEngine);
        List<SegmentBean> segmentsList = tabs.getSegmentsList();
        int iCoerceAtMost = RangesKt.coerceAtMost(5, (segmentsList == null || (segmentBean2 = (SegmentBean) CollectionsKt.firstOrNull((List) segmentsList)) == null || (items2 = segmentBean2.getItems()) == null) ? 0 : items2.size());
        List<SegmentBean> segmentsList2 = tabs.getSegmentsList();
        List<BaseData> listSubList = (segmentsList2 == null || (segmentBean = (SegmentBean) CollectionsKt.firstOrNull((List) segmentsList2)) == null || (items = segmentBean.getItems()) == null) ? null : items.subList(0, iCoerceAtMost);
        this.tabItemList.clear();
        if (listSubList != null) {
            List<BaseData> list = listSubList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (BaseData baseData : list) {
                this.tabItemList.add(baseData);
                RouteData router = baseData.getRouter();
                if (router != null) {
                    router.getPath();
                }
                int i2 = i + 1;
                Provider<NavigationEntry> providerEntryForTab = ParkLibModule.entryForTab(requireContext(), i);
                Intrinsics.checkNotNullExpressionValue(providerEntryForTab, "entryForTab(...)");
                String title = baseData.getTitle();
                if (title == null) {
                    title = "";
                }
                GeneralBottomTabBarItem.TabItem tabItem = new GeneralBottomTabBarItem.TabItem(title, null);
                String iconStr = StructuralCellHelperKt.parseIconStr(baseData.getImage());
                String background = baseData.getBackground();
                arrayList.add(new GeneralBottomTabBarItem(providerEntryForTab, tabItem, new LoadDrawableRequest(0, iconStr, background == null ? "" : background, 1, null)));
                i = i2;
            }
            listEmptyList = CollectionsKt.toList(arrayList);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i3 = 0;
        for (Object obj : listEmptyList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            GeneralBottomTabBarItem generalBottomTabBarItem = (GeneralBottomTabBarItem) obj;
            LoadDrawableRequest iconLoadRequest = generalBottomTabBarItem.getIconLoadRequest();
            Intrinsics.checkNotNull(iconLoadRequest);
            arrayList2.add(iconLoadRequest);
            arrayList3.add(generalBottomTabBarItem.getTabItem().getTxt().toString());
            i3 = i4;
        }
        switchContent(0);
        BaymaxFragmentTabBinding baymaxFragmentTabBinding2 = this.viewBinding;
        if (baymaxFragmentTabBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            baymaxFragmentTabBinding2 = null;
        }
        baymaxFragmentTabBinding2.bottomTabBar.setOnBottomNavigationTabLayoutSelectListener(new BottomNavigationTabLayout.OnBottomNavigationTabLayoutSelectListener() { // from class: com.disney.wdpro.park.finder.FinderTabFragment.refreshTabs.2
            @Override // com.disney.wdpro.support.bottombar.BottomNavigationTabLayout.OnBottomNavigationTabLayoutSelectListener
            public void onBottomNavigationTabLayoutClick(int position) {
                FinderTabFragment.this.trackTabSelect(position);
            }

            @Override // com.disney.wdpro.support.bottombar.BottomNavigationTabLayout.OnBottomNavigationTabLayoutSelectListener
            public boolean onBottomNavigationTabLayoutSelect(final int position) {
                String routerPath;
                String routerPath2;
                BaseData baseData2 = (BaseData) CollectionsKt.getOrNull(FinderTabFragment.this.tabItemList, position);
                boolean z = SharedPreferenceUtility.getBoolean(FinderTabFragment.this.getContext(), Utils.PRIVACY_POLICY, false);
                boolean z2 = SharedPreferenceUtility.getBoolean(FinderTabFragment.this.requireContext(), MyPlanRevampFragment.EDIT_PLAN_HAS_CHANGE, false);
                if (!(FinderTabFragment.this.getCurrentFragment() instanceof MyPlanRevampFragment) || !z2) {
                    if (baseData2 == null || (routerPath = baseData2.getRouterPath()) == null || !StringsKt.startsWith(routerPath, BaymaxDeepLinkHandler.DeepLinkPath.DeepLinkType.BottomBarType.SHDR_FINDER.getPath(), true) || z) {
                        FinderTabFragment.this.switchContent(position);
                    } else {
                        FinderTabFragment.this.showTncPopup(position);
                    }
                    return false;
                }
                if (baseData2 != null && (routerPath2 = baseData2.getRouterPath()) != null && !StringsKt.startsWith(routerPath2, BaymaxDeepLinkHandler.DeepLinkPath.DeepLinkType.BottomBarType.MY_PLAN.getPath(), true)) {
                    Fragment currentFragment = FinderTabFragment.this.getCurrentFragment();
                    Intrinsics.checkNotNull(currentFragment, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment");
                    ((MyPlanRevampFragment) currentFragment).showExitEditModePopup();
                    Fragment currentFragment2 = FinderTabFragment.this.getCurrentFragment();
                    Intrinsics.checkNotNull(currentFragment2, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment");
                    final FinderTabFragment finderTabFragment = FinderTabFragment.this;
                    ((MyPlanRevampFragment) currentFragment2).setOnPopupButtonClickListener(new MyPlanRevampFragment.OnPopupButtonClickListener() { // from class: com.disney.wdpro.park.finder.FinderTabFragment$refreshTabs$2$onBottomNavigationTabLayoutSelect$1
                        @Override // com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.OnPopupButtonClickListener
                        public void onConfirmExitButtonClick() {
                            BaymaxFragmentTabBinding baymaxFragmentTabBinding3 = finderTabFragment.viewBinding;
                            if (baymaxFragmentTabBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                                baymaxFragmentTabBinding3 = null;
                            }
                            baymaxFragmentTabBinding3.bottomTabBar.setSelect(position);
                        }
                    });
                }
                return true;
            }
        });
        BottomBarViewModel bottomBarViewModel = this.bottomBarViewModel;
        if (bottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            bottomBarViewModel = null;
        }
        manage(bottomBarViewModel.navigateToSelectedItem()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.park.finder.FinderTabFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj2) {
                FinderTabFragment.refreshTabs$lambda$10(this.f$0, (Pair) obj2);
            }
        });
        BaymaxFragmentTabBinding baymaxFragmentTabBinding3 = this.viewBinding;
        if (baymaxFragmentTabBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            baymaxFragmentTabBinding3 = null;
        }
        baymaxFragmentTabBinding3.bottomTabBar.setTabListData(arrayList2, arrayList3);
        GreyscaleModeSetting greyscaleModeSetting = getAcpUtils().getGreyscaleModeSetting();
        if (greyscaleModeSetting != null && greyscaleModeSetting.tabBarShowGrey()) {
            BaymaxFragmentTabBinding baymaxFragmentTabBinding4 = this.viewBinding;
            if (baymaxFragmentTabBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                baymaxFragmentTabBinding = baymaxFragmentTabBinding4;
            }
            ViewExtensionKt.setViewGreyscaleMode(baymaxFragmentTabBinding.bottomTabBar);
        }
        if (this.tabsReady.isCompleted()) {
            return;
        }
        this.tabsReady.complete(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshTabs$lambda$10(FinderTabFragment finderTabFragment, Pair pair) {
        int iIntValue = ((Number) pair.getFirst()).intValue();
        NavigationEntry navigation = ((BottomTabBarItem) pair.getSecond()).getNavigation();
        if (navigation instanceof IntentNavigationEntry) {
            Object target = ((IntentNavigationEntry) navigation).getTarget();
            Intrinsics.checkNotNull(target, "null cannot be cast to non-null type android.content.Intent");
            ((Intent) target).putExtra("TAB_POSITION", iIntValue);
        }
        ComponentActivity activity = finderTabFragment.getActivity();
        NavigationExecutor navigationExecutor = activity instanceof NavigationExecutor ? (NavigationExecutor) activity : null;
        if (navigationExecutor != null) {
            navigationExecutor.navigate(null, navigation);
        }
    }

    private final void resetFinderMode() {
        if (!(this.currentFragment instanceof FinderFragment) || this.isShowFindFromDeepLink) {
            this.isShowFindFromDeepLink = false;
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04201(fragmentTransactionBeginTransaction, null), 3, null);
    }

    private final void resetTabBarStatus(boolean visible) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        BaymaxFragmentTabBinding baymaxFragmentTabBinding = null;
        if (visible) {
            BaymaxFragmentTabBinding baymaxFragmentTabBinding2 = this.viewBinding;
            if (baymaxFragmentTabBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                baymaxFragmentTabBinding2 = null;
            }
            baymaxFragmentTabBinding2.bottomTabBar.setVisibility(0);
            layoutParams.bottomMargin = (int) getResources().getDimension(R.dimen.page_bottom_margin);
        } else {
            layoutParams.bottomMargin = (int) getResources().getDimension(com.disney.wdpro.support.R.dimen.zero_dimen);
            BaymaxFragmentTabBinding baymaxFragmentTabBinding3 = this.viewBinding;
            if (baymaxFragmentTabBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                baymaxFragmentTabBinding3 = null;
            }
            baymaxFragmentTabBinding3.bottomTabBar.setVisibility(8);
        }
        BaymaxFragmentTabBinding baymaxFragmentTabBinding4 = this.viewBinding;
        if (baymaxFragmentTabBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            baymaxFragmentTabBinding = baymaxFragmentTabBinding4;
        }
        baymaxFragmentTabBinding.fragmentContainer.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void selectDeepLinkCategoryInFinder$default(FinderTabFragment finderTabFragment, String str, FinderMapType finderMapType, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        finderTabFragment.selectDeepLinkCategoryInFinder(str, finderMapType, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTncPopup(final int position) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        TncDialog.showTncPopupDialogUtil$default(contextRequireContext, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.park.finder.FinderTabFragment.showTncPopup.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                FinderTabFragment.this.switchContent(position);
            }
        }, new MulanStyleDialog.ClickLinkListener() { // from class: com.disney.wdpro.park.finder.FinderTabFragment.showTncPopup.2
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickLinkListener
            public void onLinkClick(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                ViewUtils viewUtils = ViewUtils.INSTANCE;
                Context contextRequireContext2 = FinderTabFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                ViewUtils.navigateToTncHybridWebpage$default(viewUtils, contextRequireContext2, url, false, 4, null);
            }
        }, null, TncDialog.getAcpTncVersion(getAcpUtils()), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchContent(int newPosition) {
        Fragment fragment;
        String tagByIndex = getTagByIndex(newPosition);
        BaymaxTabViewModel baymaxTabViewModel = this.tabViewModel;
        BaymaxTabViewModel baymaxTabViewModel2 = null;
        if (baymaxTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
            baymaxTabViewModel = null;
        }
        BaseData baseData = (BaseData) baymaxTabViewModel.getCurrentSelectTabBean().getValue();
        if (Intrinsics.areEqual(tagByIndex, baseData != null ? baseData.getId() : null)) {
            getTagByIndex(newPosition);
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(getTagByIndex(newPosition));
        if (fragmentFindFragmentByTag != null) {
            String tag = fragmentFindFragmentByTag.getTag();
            Fragment fragment2 = this.currentFragment;
            if (Intrinsics.areEqual(tag, fragment2 != null ? fragment2.getTag() : null)) {
                return;
            }
        }
        if (this.currentPosition >= 0 && (fragment = this.currentFragment) != null) {
            fragmentTransactionBeginTransaction.hide(fragment);
        }
        if (fragmentFindFragmentByTag != null) {
            getTagByIndex(newPosition);
            fragmentTransactionBeginTransaction.show(fragmentFindFragmentByTag);
        } else {
            getTagByIndex(newPosition);
            fragmentFindFragmentByTag = getFragmentByIndex(newPosition);
            this.tabFragmentList.add(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.add(R.id.fragmentContainer, fragmentFindFragmentByTag, getTagByIndex(newPosition));
        }
        this.bus.post(new TabSelectedEvent(this.currentPosition, newPosition));
        this.currentFragment = fragmentFindFragmentByTag;
        BaymaxTabViewModel baymaxTabViewModel3 = this.tabViewModel;
        if (baymaxTabViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
            baymaxTabViewModel3 = null;
        }
        baymaxTabViewModel3.setCurrentSelectTabIndex(newPosition);
        BaymaxTabViewModel baymaxTabViewModel4 = this.tabViewModel;
        if (baymaxTabViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
        } else {
            baymaxTabViewModel2 = baymaxTabViewModel4;
        }
        baymaxTabViewModel2.setCurrentSelectTabBean(this.tabItemList.get(newPosition));
        fragmentTransactionBeginTransaction.commit();
        resetFinderMode();
        this.currentPosition = newPosition;
        OnTabClickListener onTabClickListener = this.tabClickListener;
        if (onTabClickListener != null) {
            onTabClickListener.onTabClick(newPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackTabSelect(int index) {
        BaseData baseData = (BaseData) CollectionsKt.getOrNull(this.tabItemList, index);
        BaymaxFragmentTabBinding baymaxFragmentTabBinding = null;
        if (baseData != null) {
            BaseData baseData2 = (BaseData) CollectionsKt.getOrNull(this.tabItemList, this.currentPosition);
            baseData.setCurrentPageName(baseData2 != null ? baseData2.getName() : null);
        }
        TrackEventsSupport trackEventsSupport = getTrackEventsSupport();
        BaymaxFragmentTabBinding baymaxFragmentTabBinding2 = this.viewBinding;
        if (baymaxFragmentTabBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            baymaxFragmentTabBinding = baymaxFragmentTabBinding2;
        }
        trackEventsSupport.onTracking(baymaxFragmentTabBinding.bottomTabBar, baseData, TrackEventsSupport.TrackType.ACTION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object waitForNonEmptyTabItemList(Continuation continuation) throws Throwable {
        C04261 c04261;
        if (continuation instanceof C04261) {
            c04261 = (C04261) continuation;
            int i = c04261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04261.label = i - Integer.MIN_VALUE;
            } else {
                c04261 = new C04261(continuation);
            }
        } else {
            c04261 = new C04261(continuation);
        }
        Object obj = c04261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c04261.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.tabItemList.isEmpty()) {
                    return Unit.INSTANCE;
                }
                CompletableDeferred completableDeferred = this.tabsReady;
                c04261.label = 1;
                if (completableDeferred.await(c04261) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final Fragment getCurrentFragment() {
        return this.currentFragment;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final GeoLocationUtil getGeoLocationUtil() {
        GeoLocationUtil geoLocationUtil = this.geoLocationUtil;
        if (geoLocationUtil != null) {
            return geoLocationUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("geoLocationUtil");
        return null;
    }

    public final IncognitoModeApiClient getIncognitoModeApiClient() {
        IncognitoModeApiClient incognitoModeApiClient = this.incognitoModeApiClient;
        if (incognitoModeApiClient != null) {
            return incognitoModeApiClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("incognitoModeApiClient");
        return null;
    }

    public final LocationMonitor getLocationMonitor() {
        LocationMonitor locationMonitor = this.locationMonitor;
        if (locationMonitor != null) {
            return locationMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    public final CommonsMapConfiguration getMapConfiguration() {
        CommonsMapConfiguration commonsMapConfiguration = this.mapConfiguration;
        if (commonsMapConfiguration != null) {
            return commonsMapConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapConfiguration");
        return null;
    }

    public final TrackEventsSupport getTrackEventsSupport() {
        TrackEventsSupport trackEventsSupport = this.trackEventsSupport;
        if (trackEventsSupport != null) {
            return trackEventsSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("trackEventsSupport");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory$park_lib_release() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void hide() {
        if (AccessibilityUtil.getInstance(requireContext()).isAccessibilityService()) {
            show();
            return;
        }
        BaymaxTabViewModel baymaxTabViewModel = this.tabViewModel;
        if (baymaxTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
            baymaxTabViewModel = null;
        }
        baymaxTabViewModel.hide();
    }

    @Override // com.disney.wdpro.commons.navigation.BackPressHandler
    public boolean onBackPressed() {
        LifecycleOwner lifecycleOwner = this.currentFragment;
        BackPressHandler backPressHandler = lifecycleOwner instanceof BackPressHandler ? (BackPressHandler) lifecycleOwner : null;
        return backPressHandler != null && backPressHandler.onBackPressed();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Bundle bundle;
        super.onCreate(savedInstanceState);
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.park.ParkLibComponentProvider");
        ((ParkLibComponentProvider) applicationContext).getParkLibComponent().inject(this);
        this.tabViewModel = (BaymaxTabViewModel) ViewModelProviders.of(this, getViewModelFactory$park_lib_release()).get(BaymaxTabViewModel.class);
        this.tangramViewModel = (TangramViewModel) ViewModelProviders.of(this, getViewModelFactory$park_lib_release()).get(TangramViewModel.class);
        this.bottomBarViewModel = (BottomBarViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory$park_lib_release()).get(BottomBarViewModel.class);
        this.engine = TangramBuilder.newInnerBuilder(requireContext()).build();
        if (savedInstanceState == null || (bundle = savedInstanceState.getBundle(STATE_VIEW_MODEL)) == null) {
            return;
        }
        BaymaxTabViewModel baymaxTabViewModel = this.tabViewModel;
        if (baymaxTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
            baymaxTabViewModel = null;
        }
        baymaxTabViewModel.restore(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        BaymaxFragmentTabBinding baymaxFragmentTabBindingInflate = BaymaxFragmentTabBinding.inflate(inflater, container, false);
        this.viewBinding = baymaxFragmentTabBindingInflate;
        if (baymaxFragmentTabBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            baymaxFragmentTabBindingInflate = null;
        }
        RelativeLayout root = baymaxFragmentTabBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.tabItemList.clear();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        BaymaxTabViewModel baymaxTabViewModel = this.tabViewModel;
        if (baymaxTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
            baymaxTabViewModel = null;
        }
        outState.putBundle(STATE_VIEW_MODEL, baymaxTabViewModel.save());
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        addTabObserver();
        refreshData();
    }

    public final void select(int position) {
        BaymaxTabViewModel baymaxTabViewModel = this.tabViewModel;
        if (baymaxTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
            baymaxTabViewModel = null;
        }
        BaymaxTabViewModel.select$default(baymaxTabViewModel, position, null, 2, null);
    }

    public final void selectDeepLinkCategoryInFinder(String locationId, FinderMapType mapType, String category) {
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        Intrinsics.checkNotNullParameter(category, "category");
        this.isShowFindFromDeepLink = true;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04211(locationId, mapType, category, null), 3, null);
    }

    public final void selectDeepLinkInMyPlan(MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntry, String ticketAndPassVid, Boolean isShowFacialPassEntry, MyPlanDeepLinkEvent deepLinkEvent, Uri deepLinkUri, String deepLink) {
        Intrinsics.checkNotNullParameter(myPlanType, "myPlanType");
        Intrinsics.checkNotNullParameter(deepLinkEvent, "deepLinkEvent");
        Intrinsics.checkNotNullParameter(deepLinkUri, "deepLinkUri");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04221(deepLink, myPlanType, ticketAndPassEntry, ticketAndPassVid, isShowFacialPassEntry, deepLinkEvent, deepLinkUri, null), 3, null);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setGeoLocationUtil(GeoLocationUtil geoLocationUtil) {
        Intrinsics.checkNotNullParameter(geoLocationUtil, "<set-?>");
        this.geoLocationUtil = geoLocationUtil;
    }

    public final void setIncognitoModeApiClient(IncognitoModeApiClient incognitoModeApiClient) {
        Intrinsics.checkNotNullParameter(incognitoModeApiClient, "<set-?>");
        this.incognitoModeApiClient = incognitoModeApiClient;
    }

    public final void setLocationMonitor(LocationMonitor locationMonitor) {
        Intrinsics.checkNotNullParameter(locationMonitor, "<set-?>");
        this.locationMonitor = locationMonitor;
    }

    public final void setMapConfiguration(CommonsMapConfiguration commonsMapConfiguration) {
        Intrinsics.checkNotNullParameter(commonsMapConfiguration, "<set-?>");
        this.mapConfiguration = commonsMapConfiguration;
    }

    public final void setTabClickListener(OnTabClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.tabClickListener = listener;
    }

    public final void setTrackEventsSupport(TrackEventsSupport trackEventsSupport) {
        Intrinsics.checkNotNullParameter(trackEventsSupport, "<set-?>");
        this.trackEventsSupport = trackEventsSupport;
    }

    public final void setViewModelFactory$park_lib_release(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    public final void show() {
        BaymaxTabViewModel baymaxTabViewModel = this.tabViewModel;
        if (baymaxTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
            baymaxTabViewModel = null;
        }
        baymaxTabViewModel.show();
    }

    public final void showHomePage() {
        BaymaxTabViewModel baymaxTabViewModel = this.tabViewModel;
        BaymaxFragmentTabBinding baymaxFragmentTabBinding = null;
        if (baymaxTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabViewModel");
            baymaxTabViewModel = null;
        }
        BaymaxTabViewModel.select$default(baymaxTabViewModel, this.homePageIndex, null, 2, null);
        BaymaxFragmentTabBinding baymaxFragmentTabBinding2 = this.viewBinding;
        if (baymaxFragmentTabBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            baymaxFragmentTabBinding = baymaxFragmentTabBinding2;
        }
        baymaxFragmentTabBinding.bottomTabBar.setSelect(this.homePageIndex);
    }

    public final boolean showStated() {
        BaymaxFragmentTabBinding baymaxFragmentTabBinding = this.viewBinding;
        if (baymaxFragmentTabBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            baymaxFragmentTabBinding = null;
        }
        return baymaxFragmentTabBinding.bottomTabBar.getVisibility() == 0;
    }

    public final void showTabScreenByUri(Uri deepLinkUri) {
        Intrinsics.checkNotNullParameter(deepLinkUri, "deepLinkUri");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04231(deepLinkUri, null), 3, null);
    }
}
