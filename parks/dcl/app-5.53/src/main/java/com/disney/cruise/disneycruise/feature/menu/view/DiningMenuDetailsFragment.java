package com.disney.cruise.disneycruise.feature.menu.view;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$dimen;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.R$style;
import com.disney.cruise.disneycruise.adapters.DiningMenuAdapter;
import com.disney.cruise.disneycruise.adapters.delegates.DiningMenuElementDelegate;
import com.disney.cruise.disneycruise.analytics.MyPlansAnalytics;
import com.disney.cruise.disneycruise.feature.menu.model.MenuDetails;
import com.disney.cruise.disneycruise.feature.menu.model.MenuDetailsModel;
import com.disney.cruise.disneycruise.feature.menu.model.MenuDetailsViewState;
import com.disney.cruise.disneycruise.feature.menu.model.MenuListItem;
import com.disney.cruise.disneycruise.feature.menu.model.MenuTypeModel;
import com.disney.cruise.disneycruise.feature.menu.scroll.DiningMenuDetailsLinearSmoothScroller;
import com.disney.cruise.disneycruise.feature.menu.scroll.DiningMenuDetailsOnCategoryDetectedListener;
import com.disney.cruise.disneycruise.feature.menu.scroll.DiningMenuDetailsOnScrollListener;
import com.disney.cruise.disneycruise.feature.menu.viewmodel.DiningMenuDetailsViewModel;
import com.disney.cruise.disneycruise.feature.menu.viewmodel.DiningMenuDetailsViewModelFactory;
import com.disney.cruise.disneycruise.model.DiningMenu;
import com.disney.cruise.disneycruise.model.MenuGroup;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.utils.Utils;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.common.ext.ViewModelExtensionsKt;
import com.go.disney.disneycruise.common.model.CarouselTabModel;
import com.go.disney.disneycruise.common.view.CarouselTabsView;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.widget.HeaderLayout;
import com.go.disney.disneycruise.widget.HeaderView;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DiningMenuDetailsFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 [2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001[B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u00102\u001a\u00020/H\u0002J\u0012\u00103\u001a\u00020/2\b\u00104\u001a\u0004\u0018\u000105H\u0002J&\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u001a\u0010<\u001a\u00020/2\u0006\u0010=\u001a\u0002072\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u0012\u0010>\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u0010?\u001a\u00020/H\u0002J\b\u0010@\u001a\u00020/H\u0002J\u0012\u0010A\u001a\u00020/2\b\u0010B\u001a\u0004\u0018\u00010CH\u0002J\u0012\u0010D\u001a\u00020/2\b\u0010B\u001a\u0004\u0018\u00010CH\u0002J\b\u0010E\u001a\u00020/H\u0016J\u0010\u0010F\u001a\u00020/2\u0006\u0010G\u001a\u00020\u0019H\u0016J\b\u0010H\u001a\u00020/H\u0014J\b\u0010I\u001a\u00020/H\u0002J\u0010\u0010J\u001a\u00020/2\u0006\u0010K\u001a\u00020LH\u0002J\b\u0010M\u001a\u00020/H\u0016J\b\u0010N\u001a\u00020/H\u0016J\u0018\u0010O\u001a\u00020/2\u0006\u0010P\u001a\u00020L2\u0006\u0010Q\u001a\u00020LH\u0016J\u0018\u0010R\u001a\u00020/2\u0006\u0010S\u001a\u00020L2\u0006\u0010T\u001a\u00020\u0016H\u0016J\u0010\u0010U\u001a\u00020/2\u0006\u0010T\u001a\u00020\u0016H\u0002J\u0010\u0010V\u001a\u00020/2\u0006\u0010T\u001a\u00020\u0016H\u0016J\u0010\u0010W\u001a\u00020/2\u0006\u0010X\u001a\u00020LH\u0016J\u0010\u0010Y\u001a\u00020/2\u0006\u0010Z\u001a\u00020LH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/view/DiningMenuDetailsFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnCategoryDetectedListener$MenuCategoryListener;", "Lcom/go/disney/disneycruise/common/view/CarouselTabsView$CarouselTabsListener;", "Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsLinearSmoothScroller$SmoothScrollerStopListener;", "<init>", "()V", "viewModel", "Lcom/disney/cruise/disneycruise/feature/menu/viewmodel/DiningMenuDetailsViewModel;", "shipNetworkViewModel", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "diningMenuAdapter", "Lcom/disney/cruise/disneycruise/adapters/DiningMenuAdapter;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "categoryDetectionListenerDining", "Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsOnCategoryDetectedListener;", "detailsLinearSmoothScrollerDining", "Lcom/disney/cruise/disneycruise/feature/menu/scroll/DiningMenuDetailsLinearSmoothScroller;", "myPlansAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;", "menuType", "", "scheduleId", "isRoomService", "", "Ljava/lang/Boolean;", "menuTypes", "", "mealPeriodType", "titleFromMenuList", "titleFromPreviousMenu", "voyageDay", "isDeeplink", "venueId", "eventName", "currentShipDate", "eventCategory", "menuListOnTouchListener", "Landroid/view/View$OnTouchListener;", "dining_menu_details_recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "dining_menu_details_tab_list", "Lcom/go/disney/disneycruise/common/view/CarouselTabsView;", "dining_details_header_view", "Lcom/go/disney/disneycruise/widget/HeaderLayout;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "subscribeUIPlans", "onPlanLoaded", "plan", "Lcom/disney/cruise/disneycruise/model/Plan;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onActivityCreated", "initUI", "subscribeUI", "onDetailsStateChanged", "state", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuDetailsViewState;", "onMenuTypeStateChanged", "onStart", "setUserVisibleHint", "isVisibleToUser", "trackState", "disableThresholdDetection", "scrollMenuListToCategory", "categoryTabPosition", "", "onCategoryReveal", "onCategoryLeave", "onCategoryChange", "prevCategoryTabPosition", "newCategoryTabPosition", "onTabClicked", "categoryPosition", "categoryName", "trackDiningMenuDetailsTabActionTap", "onCategoryScrolledChanged", "onSmoothScrollStops", "targetedPosition", "transferAccessibilityFocusToMenuItem", "menuPosition", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDiningMenuDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiningMenuDetailsFragment.kt\ncom/disney/cruise/disneycruise/feature/menu/view/DiningMenuDetailsFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n*L\n1#1,380:1\n1#2:381\n39#3,2:382\n27#3:384\n41#3:385\n39#3,2:386\n27#3:388\n41#3:389\n39#3,2:390\n27#3:392\n41#3:393\n*S KotlinDebug\n*F\n+ 1 DiningMenuDetailsFragment.kt\ncom/disney/cruise/disneycruise/feature/menu/view/DiningMenuDetailsFragment\n*L\n118#1:382,2\n118#1:384\n118#1:385\n184#1:386,2\n184#1:388\n184#1:389\n185#1:390,2\n185#1:392\n185#1:393\n*E\n"})
public final class DiningMenuDetailsFragment extends BaseFragment implements DiningMenuDetailsOnCategoryDetectedListener.MenuCategoryListener, CarouselTabsView.CarouselTabsListener, DiningMenuDetailsLinearSmoothScroller.SmoothScrollerStopListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DiningMenuDetailsOnCategoryDetectedListener categoryDetectionListenerDining;
    private String currentShipDate;
    private DiningMenuDetailsLinearSmoothScroller detailsLinearSmoothScrollerDining;
    private DiningMenuAdapter diningMenuAdapter;
    private HeaderLayout dining_details_header_view;
    private RecyclerView dining_menu_details_recyclerView;
    private CarouselTabsView dining_menu_details_tab_list;
    private String eventCategory;
    private String eventName;
    private boolean isDeeplink;
    private Boolean isRoomService;
    private LinearLayoutManager linearLayoutManager;
    private String mealPeriodType;
    private final View.OnTouchListener menuListOnTouchListener = new View.OnTouchListener() { // from class: com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment$$ExternalSyntheticLambda1
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return DiningMenuDetailsFragment.menuListOnTouchListener$lambda$0(this.f$0, view, motionEvent);
        }
    };
    private String menuType;
    private List<String> menuTypes;
    private MyPlansAnalytics myPlansAnalytics;
    private String scheduleId;
    private ShipNetworkViewModel shipNetworkViewModel;
    private String titleFromMenuList;
    private String titleFromPreviousMenu;
    private String venueId;
    private DiningMenuDetailsViewModel viewModel;
    private String voyageDay;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry(String str, String str2, String str3) {
        return INSTANCE.getNavigationEntry(str, str2, str3);
    }

    @JvmStatic
    public static final DiningMenuDetailsFragment newInstance(Bundle bundle) {
        return INSTANCE.newInstance(bundle);
    }

    public void onCategoryScrolledChanged(String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean menuListOnTouchListener$lambda$0(DiningMenuDetailsFragment diningMenuDetailsFragment, View view, MotionEvent motionEvent) {
        DiningMenuDetailsOnCategoryDetectedListener diningMenuDetailsOnCategoryDetectedListener = diningMenuDetailsFragment.categoryDetectionListenerDining;
        if (diningMenuDetailsOnCategoryDetectedListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryDetectionListenerDining");
            diningMenuDetailsOnCategoryDetectedListener = null;
        }
        diningMenuDetailsOnCategoryDetectedListener.enableDetection();
        RecyclerView recyclerView = diningMenuDetailsFragment.dining_menu_details_recyclerView;
        if (recyclerView == null) {
            return false;
        }
        recyclerView.setOnTouchListener(null);
        return false;
    }

    public void onCreate(Bundle savedInstanceState) {
        ArrayList<String> stringArrayList;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.isDeeplink = arguments.getBoolean("isDeepLink");
        }
        if (this.isDeeplink) {
            this.viewModel = (DiningMenuDetailsViewModel) new ViewModelProvider(this, new DiningMenuDetailsViewModelFactory(new MenuDetails(this.menuType, this.scheduleId, this.menuTypes))).get(DiningMenuDetailsViewModel.class);
            subscribeUIPlans();
            Bundle arguments2 = getArguments();
            this.venueId = arguments2 != null ? arguments2.getString("venueTimeInformationId") : null;
            Bundle arguments3 = getArguments();
            this.eventName = arguments3 != null ? arguments3.getString("eventName") : null;
            Bundle arguments4 = getArguments();
            this.eventCategory = arguments4 != null ? arguments4.getString("eventCategory") : null;
            ShipNetworkViewModel.Companion companion = ShipNetworkViewModel.Companion;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ShipNetworkViewModel companion2 = companion.getInstance(fragmentActivityRequireActivity);
            this.shipNetworkViewModel = companion2;
            if (companion2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shipNetworkViewModel");
                companion2 = null;
            }
            LocalDateTime localDateTimeCalculateShipTimeFromTimeStamp = companion2.calculateShipTimeFromTimeStamp();
            this.currentShipDate = String.valueOf(localDateTimeCalculateShipTimeFromTimeStamp != null ? localDateTimeCalculateShipTimeFromTimeStamp.toLocalDate() : null);
            DiningMenuDetailsViewModel diningMenuDetailsViewModel = this.viewModel;
            if (diningMenuDetailsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                diningMenuDetailsViewModel = null;
            }
            diningMenuDetailsViewModel.getPlansData(this.venueId, this.eventName, this.currentShipDate);
        } else {
            Bundle arguments5 = getArguments();
            this.scheduleId = arguments5 != null ? arguments5.getString("scheduleId") : null;
            Bundle arguments6 = getArguments();
            this.isRoomService = arguments6 != null ? Boolean.valueOf(arguments6.getBoolean("isRoomService")) : null;
            Bundle arguments7 = getArguments();
            this.menuType = arguments7 != null ? arguments7.getString("title") : null;
            Bundle arguments8 = getArguments();
            this.menuTypes = (arguments8 == null || (stringArrayList = arguments8.getStringArrayList("menuType")) == null) ? null : CollectionsKt.toList(stringArrayList);
            Bundle arguments9 = getArguments();
            this.mealPeriodType = arguments9 != null ? arguments9.getString("mealPeriodType") : null;
            Bundle arguments10 = getArguments();
            this.titleFromMenuList = arguments10 != null ? arguments10.getString("titleFromMenuList") : null;
            Bundle arguments11 = getArguments();
            this.titleFromPreviousMenu = arguments11 != null ? arguments11.getString("titleFromPreviousMenu") : null;
            Bundle arguments12 = getArguments();
            this.voyageDay = arguments12 != null ? arguments12.getString("day") : null;
            if (this.titleFromPreviousMenu == null) {
                this.titleFromPreviousMenu = this.menuType;
            }
        }
        FragmentActivity activity = getActivity();
        Application application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper = ((DclOnBoardCommonsComponentProvider) application).getDclOnBoardCommonsComponent().provideDclOnBoardAnalyticsHelper();
        Intrinsics.checkNotNullExpressionValue(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper, "provideDclOnBoardAnalyticsHelper(...)");
        this.myPlansAnalytics = new MyPlansAnalytics(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper);
    }

    private final void subscribeUIPlans() {
        DiningMenuDetailsViewModel diningMenuDetailsViewModel = this.viewModel;
        if (diningMenuDetailsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            diningMenuDetailsViewModel = null;
        }
        MediatorLiveData<Plan> planListMediator = diningMenuDetailsViewModel.getPlanListMediator();
        ViewModelExtensionsKt.unObserve(this, planListMediator);
        planListMediator.observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment$subscribeUIPlans$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onPlanLoaded((Plan) t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPlanLoaded(Plan plan) {
        ScheduleTime scheduleTime;
        List<String> menus;
        ScheduleTime scheduleTime2;
        this.scheduleId = plan != null ? plan.scheduleId : null;
        this.isRoomService = (plan == null || (scheduleTime2 = plan.getScheduleTime()) == null) ? null : scheduleTime2.isRoomService();
        this.menuType = plan != null ? plan.getVenueNameOrTitle() : null;
        this.menuTypes = (plan == null || (scheduleTime = plan.getScheduleTime()) == null || (menus = scheduleTime.getMenus()) == null) ? null : CollectionsKt.toList(menus);
        this.mealPeriodType = plan != null ? plan.mealPeriodType : null;
        this.voyageDay = Utils.getVoyageDay(plan);
        if (this.titleFromPreviousMenu == null) {
            this.titleFromPreviousMenu = this.menuType;
        }
        initUI();
        subscribeUI();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.dining_menu_details_fragment, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.dining_menu_details_recyclerView = view.findViewById(R$id.dining_menu_details_recyclerView);
        this.dining_menu_details_tab_list = view.findViewById(R$id.dining_menu_details_tab_list);
        this.dining_details_header_view = view.findViewById(R$id.dining_details_header_view);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("isDeepLink")) {
            this.viewModel = (DiningMenuDetailsViewModel) new ViewModelProvider(this, new DiningMenuDetailsViewModelFactory(new MenuDetails(this.menuType, this.scheduleId, this.menuTypes))).get(DiningMenuDetailsViewModel.class);
            initUI();
            subscribeUI();
        }
    }

    private final void initUI() {
        ViewTreeObserver viewTreeObserver;
        HeaderView headerView;
        TextView titleTextView;
        this.diningMenuAdapter = new DiningMenuAdapter();
        HeaderLayout headerLayout = this.dining_details_header_view;
        if (headerLayout != null && (headerView = headerLayout.getHeaderView()) != null && (titleTextView = headerView.getTitleTextView()) != null) {
            titleTextView.setTextAppearance(R$style.DiningMenuBarText);
        }
        RecyclerView recyclerView = this.dining_menu_details_recyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.linearLayoutManager = linearLayoutManager;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        DiningMenuDetailsOnCategoryDetectedListener diningMenuDetailsOnCategoryDetectedListener = null;
        if (recyclerView != null) {
            RecyclerView.Adapter adapter = this.diningMenuAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diningMenuAdapter");
                adapter = null;
            }
            recyclerView.setAdapter(adapter);
        }
        DiningMenuAdapter diningMenuAdapter = this.diningMenuAdapter;
        if (diningMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningMenuAdapter");
            diningMenuAdapter = null;
        }
        this.categoryDetectionListenerDining = new DiningMenuDetailsOnCategoryDetectedListener(diningMenuAdapter, this);
        RecyclerView recyclerView2 = this.dining_menu_details_recyclerView;
        if (recyclerView2 != null) {
            LinearLayoutManager linearLayoutManager2 = this.linearLayoutManager;
            if (linearLayoutManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
                linearLayoutManager2 = null;
            }
            DiningMenuDetailsOnCategoryDetectedListener diningMenuDetailsOnCategoryDetectedListener2 = this.categoryDetectionListenerDining;
            if (diningMenuDetailsOnCategoryDetectedListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoryDetectionListenerDining");
            } else {
                diningMenuDetailsOnCategoryDetectedListener = diningMenuDetailsOnCategoryDetectedListener2;
            }
            recyclerView2.addOnScrollListener(new DiningMenuDetailsOnScrollListener(linearLayoutManager2, diningMenuDetailsOnCategoryDetectedListener));
        }
        CarouselTabsView carouselTabsView = this.dining_menu_details_tab_list;
        if (carouselTabsView != null) {
            carouselTabsView.setMenuTabsListener(this);
        }
        CarouselTabsView carouselTabsView2 = this.dining_menu_details_tab_list;
        if (carouselTabsView2 == null || (viewTreeObserver = carouselTabsView2.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment.initUI.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver2;
                CarouselTabsView carouselTabsView3 = DiningMenuDetailsFragment.this.dining_menu_details_tab_list;
                Intrinsics.checkNotNull(carouselTabsView3);
                if (carouselTabsView3.getMeasuredHeight() > 0) {
                    CarouselTabsView carouselTabsView4 = DiningMenuDetailsFragment.this.dining_menu_details_tab_list;
                    if (carouselTabsView4 != null && (viewTreeObserver2 = carouselTabsView4.getViewTreeObserver()) != null) {
                        viewTreeObserver2.removeOnGlobalLayoutListener(this);
                    }
                    DiningMenuDetailsFragment diningMenuDetailsFragment = DiningMenuDetailsFragment.this;
                    int dimensionPixelOffset = diningMenuDetailsFragment.getResources().getDimensionPixelOffset(R$dimen.snowball_header_height);
                    Context context = DiningMenuDetailsFragment.this.getContext();
                    Intrinsics.checkNotNull(context);
                    diningMenuDetailsFragment.detailsLinearSmoothScrollerDining = new DiningMenuDetailsLinearSmoothScroller(dimensionPixelOffset, context, DiningMenuDetailsFragment.this);
                }
            }
        });
    }

    private final void subscribeUI() {
        DiningMenuDetailsViewModel diningMenuDetailsViewModel = this.viewModel;
        DiningMenuDetailsViewModel diningMenuDetailsViewModel2 = null;
        if (diningMenuDetailsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            diningMenuDetailsViewModel = null;
        }
        LiveData<MenuDetailsViewState> detailsLiveData$disney_dcl_release = diningMenuDetailsViewModel.getDetailsLiveData$disney_dcl_release();
        ViewModelExtensionsKt.unObserve(this, detailsLiveData$disney_dcl_release);
        detailsLiveData$disney_dcl_release.observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment$subscribeUI$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onDetailsStateChanged((MenuDetailsViewState) t);
            }
        });
        DiningMenuDetailsViewModel diningMenuDetailsViewModel3 = this.viewModel;
        if (diningMenuDetailsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            diningMenuDetailsViewModel2 = diningMenuDetailsViewModel3;
        }
        LiveData<MenuDetailsViewState> menuType$disney_dcl_release = diningMenuDetailsViewModel2.getMenuType$disney_dcl_release();
        ViewModelExtensionsKt.unObserve(this, menuType$disney_dcl_release);
        menuType$disney_dcl_release.observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment$subscribeUI$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onMenuTypeStateChanged((MenuDetailsViewState) t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDetailsStateChanged(MenuDetailsViewState state) {
        Boolean bool;
        List<MenuGroup> menuGroupList;
        String string;
        String string2;
        if (!(state instanceof MenuDetailsModel) || (bool = this.isRoomService) == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        HeaderLayout headerLayout = this.dining_details_header_view;
        if (headerLayout != null) {
            Context context = getContext();
            if (zBooleanValue) {
                string2 = getString(R$string.view_menu_Room_Service_type);
            } else {
                string2 = this.titleFromMenuList;
                if (string2 == null) {
                    string2 = this.menuType;
                }
            }
            headerLayout.setHeaderText(Utils.getMenuTitle(context, string2));
        }
        String str = this.menuType;
        if (str != null && (string = this.titleFromMenuList) != null) {
            MenuListItem.Companion companion = MenuListItem.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (zBooleanValue) {
                string = getString(R$string.view_menu_Room_Service_type);
            }
            Intrinsics.checkNotNull(string);
            Integer accessibilityId = companion.getAccessibilityId(contextRequireContext, str, string);
            if (accessibilityId != null) {
                int iIntValue = accessibilityId.intValue();
                HeaderLayout headerLayout2 = this.dining_details_header_view;
                if (headerLayout2 != null) {
                    headerLayout2.setHeaderId(Integer.valueOf(iIntValue));
                }
            }
        }
        MenuDetailsModel menuDetailsModel = (MenuDetailsModel) state;
        DiningMenu data = menuDetailsModel.getData();
        if (data != null && (menuGroupList = data.getMenuGroupList()) != null) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (MenuGroup menuGroup : menuGroupList) {
                int i2 = i + 1;
                if (i == 0) {
                    String name = menuGroup.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    arrayList.add(new CarouselTabModel(name, false, com.disney.wdpro.R$dimen.margin_small, com.disney.wdpro.R$dimen.zero_dimen, 0, 0, 0, 0, 0, 496, (DefaultConstructorMarker) null));
                } else if (i == menuGroupList.size() - 1) {
                    String name2 = menuGroup.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    arrayList.add(new CarouselTabModel(name2, false, com.disney.wdpro.R$dimen.zero_dimen, com.disney.wdpro.R$dimen.margin_small, 0, 0, 0, 0, 0, 496, (DefaultConstructorMarker) null));
                } else {
                    String name3 = menuGroup.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    arrayList.add(new CarouselTabModel(name3, false, 0, 0, 0, 0, 0, 0, 0, 510, (DefaultConstructorMarker) null));
                }
                i = i2;
            }
            CarouselTabsView carouselTabsView = this.dining_menu_details_tab_list;
            if (carouselTabsView != null) {
                carouselTabsView.setTabs(arrayList, Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.carousel_tab_offset)));
            }
        }
        DiningMenuAdapter diningMenuAdapter = this.diningMenuAdapter;
        if (diningMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningMenuAdapter");
            diningMenuAdapter = null;
        }
        diningMenuAdapter.setMenu(menuDetailsModel.getData(), zBooleanValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMenuTypeStateChanged(MenuDetailsViewState state) {
        if (state instanceof MenuTypeModel) {
            MenuTypeModel menuTypeModel = (MenuTypeModel) state;
            this.menuType = menuTypeModel.getType();
            this.titleFromMenuList = menuTypeModel.getDisplayName();
            DiningMenuDetailsViewModel diningMenuDetailsViewModel = this.viewModel;
            if (diningMenuDetailsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                diningMenuDetailsViewModel = null;
            }
            diningMenuDetailsViewModel.loadInformation(this.menuType, this.scheduleId, this.menuTypes);
        }
    }

    public void onStart() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStart();
        if (this.isDeeplink) {
            return;
        }
        DiningMenuDetailsViewModel diningMenuDetailsViewModel = this.viewModel;
        if (diningMenuDetailsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            diningMenuDetailsViewModel = null;
        }
        diningMenuDetailsViewModel.onStart();
    }

    public void setUserVisibleHint(boolean isVisibleToUser) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            DiningMenuAdapter diningMenuAdapter = this.diningMenuAdapter;
            LinearLayoutManager linearLayoutManager = null;
            if (diningMenuAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diningMenuAdapter");
                diningMenuAdapter = null;
            }
            if (diningMenuAdapter.getItemCount() > 1) {
                LinearLayoutManager linearLayoutManager2 = this.linearLayoutManager;
                if (linearLayoutManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
                } else {
                    linearLayoutManager = linearLayoutManager2;
                }
                linearLayoutManager.scrollToPosition(0);
            }
        }
    }

    protected void trackState() {
        String str;
        String str2 = this.titleFromPreviousMenu;
        if (str2 == null || (str = this.mealPeriodType) == null) {
            return;
        }
        MyPlansAnalytics myPlansAnalytics = this.myPlansAnalytics;
        if (myPlansAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansAnalytics");
            myPlansAnalytics = null;
        }
        myPlansAnalytics.trackDiningMenuDetailsState(str2, str, this.voyageDay);
    }

    /* JADX INFO: compiled from: DiningMenuDetailsFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J&\u0010\u0014\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0007J*\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001c2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/view/DiningMenuDetailsFragment$Companion;", "", "<init>", "()V", "ARGS_KEY_TITLE", "", "ARGS_KEY_SCHEDULE_ID", "ARGS_KEY_IS_ROOM_SERVICE", "ARGS_KEY_MEAL_PERIOD_TYPE", "ARGS_KEY_MEAL_PERIOD", "ARGS_KEY_MENU_TYPE", "ARGS_FROM_FINDER", "ARGS_SELECTED_DATE", "ARGS_VOYAGE_DAY", "ARGS_TITLE_FROM_MENU_LIST", "ARGS_TITLE_FROM_PREVIOUS_MENU", "EXTRA_IS_DEEPLINK", "EXTRA_VENUE_TIME_INFORMATION_ID", "EXTRA_EVENT_NAME", "EXTRA_EVENT_CATEGORY", "newInstance", "Lcom/disney/cruise/disneycruise/feature/menu/view/DiningMenuDetailsFragment;", "bundle", "Landroid/os/Bundle;", "venueTimeInformation", "eventName", "eventCategory", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final DiningMenuDetailsFragment newInstance(Bundle bundle) {
            DiningMenuDetailsFragment diningMenuDetailsFragment = new DiningMenuDetailsFragment();
            diningMenuDetailsFragment.setArguments(bundle);
            return diningMenuDetailsFragment;
        }

        @JvmStatic
        public final DiningMenuDetailsFragment newInstance(String venueTimeInformation, String eventName, String eventCategory) {
            DiningMenuDetailsFragment diningMenuDetailsFragment = new DiningMenuDetailsFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isDeepLink", true);
            bundle.putString("venueTimeInformationId", venueTimeInformation);
            bundle.putString("eventName", eventName);
            bundle.putString("eventCategory", eventCategory);
            diningMenuDetailsFragment.setArguments(bundle);
            return diningMenuDetailsFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(String venueTimeInformation, String eventName, String eventCategory) {
            NavigationEntry<Fragment> navigationEntryBuild2 = new FragmentNavigationEntry.Builder(newInstance(venueTimeInformation, eventName, eventCategory)).withContainerId(R.id.fragment_container).withLoginCheck().withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
            Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "build(...)");
            return navigationEntryBuild2;
        }
    }

    private final void disableThresholdDetection() {
        if (this.categoryDetectionListenerDining == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryDetectionListenerDining");
        }
        DiningMenuDetailsOnCategoryDetectedListener diningMenuDetailsOnCategoryDetectedListener = this.categoryDetectionListenerDining;
        if (diningMenuDetailsOnCategoryDetectedListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryDetectionListenerDining");
            diningMenuDetailsOnCategoryDetectedListener = null;
        }
        diningMenuDetailsOnCategoryDetectedListener.disableDetection();
        RecyclerView recyclerView = this.dining_menu_details_recyclerView;
        if (recyclerView != null) {
            recyclerView.setOnTouchListener(this.menuListOnTouchListener);
        }
    }

    private final void scrollMenuListToCategory(int categoryTabPosition) {
        DiningMenuAdapter diningMenuAdapter = this.diningMenuAdapter;
        RecyclerView.SmoothScroller smoothScroller = null;
        if (diningMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningMenuAdapter");
            diningMenuAdapter = null;
        }
        int adapterPositionByCategoryTabPosition = diningMenuAdapter.getAdapterPositionByCategoryTabPosition(categoryTabPosition);
        if (adapterPositionByCategoryTabPosition == -1) {
            return;
        }
        if (this.detailsLinearSmoothScrollerDining == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsLinearSmoothScrollerDining");
        }
        RecyclerView.SmoothScroller smoothScroller2 = this.detailsLinearSmoothScrollerDining;
        if (smoothScroller2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsLinearSmoothScrollerDining");
            smoothScroller2 = null;
        }
        smoothScroller2.setTargetPosition(adapterPositionByCategoryTabPosition);
        RecyclerView.LayoutManager layoutManager = this.linearLayoutManager;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
            layoutManager = null;
        }
        RecyclerView.SmoothScroller smoothScroller3 = this.detailsLinearSmoothScrollerDining;
        if (smoothScroller3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsLinearSmoothScrollerDining");
        } else {
            smoothScroller = smoothScroller3;
        }
        layoutManager.startSmoothScroll(smoothScroller);
    }

    @Override // com.disney.cruise.disneycruise.feature.menu.scroll.DiningMenuDetailsOnCategoryDetectedListener.MenuCategoryListener
    public void onCategoryReveal() {
        CarouselTabsView carouselTabsView = this.dining_menu_details_tab_list;
        if (carouselTabsView != null) {
            carouselTabsView.revealTabs();
        }
    }

    @Override // com.disney.cruise.disneycruise.feature.menu.scroll.DiningMenuDetailsOnCategoryDetectedListener.MenuCategoryListener
    public void onCategoryLeave() {
        CarouselTabsView carouselTabsView = this.dining_menu_details_tab_list;
        if (carouselTabsView != null) {
            carouselTabsView.hideTabs();
        }
    }

    @Override // com.disney.cruise.disneycruise.feature.menu.scroll.DiningMenuDetailsOnCategoryDetectedListener.MenuCategoryListener
    public void onCategoryChange(int prevCategoryTabPosition, int newCategoryTabPosition) {
        CarouselTabsView carouselTabsView = this.dining_menu_details_tab_list;
        if (carouselTabsView != null) {
            carouselTabsView.changeSelectedCategory(prevCategoryTabPosition, newCategoryTabPosition);
        }
    }

    public void onTabClicked(int categoryPosition, String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        disableThresholdDetection();
        onCategoryChange(-1, categoryPosition);
        scrollMenuListToCategory(categoryPosition);
        trackDiningMenuDetailsTabActionTap(categoryName);
    }

    private final void trackDiningMenuDetailsTabActionTap(String categoryName) {
        String str;
        String str2 = this.titleFromPreviousMenu;
        if (str2 == null || (str = this.mealPeriodType) == null) {
            return;
        }
        MyPlansAnalytics myPlansAnalytics = this.myPlansAnalytics;
        if (myPlansAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansAnalytics");
            myPlansAnalytics = null;
        }
        myPlansAnalytics.trackDiningMenuDetailsTabActionTap(str2, categoryName, str, this.voyageDay);
    }

    @Override // com.disney.cruise.disneycruise.feature.menu.scroll.DiningMenuDetailsLinearSmoothScroller.SmoothScrollerStopListener
    public void onSmoothScrollStops(int targetedPosition) {
        transferAccessibilityFocusToMenuItem(targetedPosition);
    }

    private final void transferAccessibilityFocusToMenuItem(int menuPosition) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        RecyclerView recyclerView = this.dining_menu_details_recyclerView;
        if (recyclerView == null || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(menuPosition)) == null) {
            return;
        }
        final DiningMenuElementDelegate.ViewHolder viewHolder = viewHolderFindViewHolderForAdapterPosition instanceof DiningMenuElementDelegate.ViewHolder ? (DiningMenuElementDelegate.ViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
        if (viewHolder != null) {
            viewHolder.titleTextView.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DiningMenuDetailsFragment.transferAccessibilityFocusToMenuItem$lambda$17$lambda$16$lambda$15(viewHolder);
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void transferAccessibilityFocusToMenuItem$lambda$17$lambda$16$lambda$15(DiningMenuElementDelegate.ViewHolder viewHolder) {
        viewHolder.titleTextView.sendAccessibilityEvent(8);
    }
}
