package com.disney.cruise.disneycruise.feature.menu.view;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$drawable;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.R$style;
import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.adapters.DiningMenuListAdapter;
import com.disney.cruise.disneycruise.analytics.MyPlansAnalytics;
import com.disney.cruise.disneycruise.feature.menu.model.MenuListItem;
import com.disney.cruise.disneycruise.feature.menu.model.MenuListViewState;
import com.disney.cruise.disneycruise.feature.menu.viewmodel.DiningMenuListViewModel;
import com.disney.cruise.disneycruise.feature.menu.viewmodel.DiningMenuListViewModelFactory;
import com.disney.cruise.disneycruise.model.Menu;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.repositories.DiningMenuListRepository;
import com.disney.cruise.disneycruise.utils.DividerDecorator;
import com.disney.cruise.disneycruise.utils.Utils;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.common.ext.ViewModelExtensionsKt;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.widget.HeaderView;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DiningMenuListFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 i2\u00020\u0001:\u0001iB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00042\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0014¢\u0006\u0004\b(\u0010\u0003R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010N\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010P\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001e\u0010U\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010OR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010OR\u0018\u0010[\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010OR\u0018\u0010]\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010`\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010e\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010OR\u0018\u0010f\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010OR\u0018\u0010g\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010OR\u0018\u0010h\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010O¨\u0006j"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/view/DiningMenuListFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "<init>", "()V", "", "initWinePackage", "initUI", "subscribeUI", "subscribeUIPlans", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListViewState;", "state", "onMenuStateChanged", "(Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListViewState;)V", "", "Lcom/disney/cruise/disneycruise/model/Menu;", "menuList", "onAllMenuLoaded", "(Ljava/util/List;)V", "Lcom/disney/cruise/disneycruise/model/Plan;", "plan", "onPlanLoaded", "(Lcom/disney/cruise/disneycruise/model/Plan;)V", "initData", "", DestinationInfoFragment.ARGS_KEY_VOYAGE_DAY, "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "trackState", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "getRemoteConfig", "()Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "setRemoteConfig", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;", "myPlansAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;", "getMyPlansAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;", "setMyPlansAnalytics", "(Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;)V", "Lcom/disney/cruise/disneycruise/repositories/DiningMenuListRepository;", "repository", "Lcom/disney/cruise/disneycruise/repositories/DiningMenuListRepository;", "getRepository", "()Lcom/disney/cruise/disneycruise/repositories/DiningMenuListRepository;", "setRepository", "(Lcom/disney/cruise/disneycruise/repositories/DiningMenuListRepository;)V", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "setAppMetricsHelper", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "Lcom/disney/cruise/disneycruise/feature/menu/viewmodel/DiningMenuListViewModel;", "viewModel", "Lcom/disney/cruise/disneycruise/feature/menu/viewmodel/DiningMenuListViewModel;", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "shipNetworkViewModel", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "Lcom/disney/cruise/disneycruise/adapters/DiningMenuListAdapter;", "menuAdapter", "Lcom/disney/cruise/disneycruise/adapters/DiningMenuListAdapter;", "mealPeriodType", "Ljava/lang/String;", "title", "scheduleId", "", "isRoomService", "Ljava/lang/Boolean;", OnBoardMetricsAnalyticsConstants.MENUS, "Ljava/util/List;", "fromFinder", "Z", "selectedDate", "voyageDays", "mealPeriod", "Landroidx/recyclerview/widget/RecyclerView;", "recycler_view", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/go/disney/disneycruise/widget/HeaderView;", "dining_header_view", "Lcom/go/disney/disneycruise/widget/HeaderView;", "Landroidx/appcompat/widget/AppCompatTextView;", "dining_name_textview", "Landroidx/appcompat/widget/AppCompatTextView;", "venueId", "eventName", "currentShipDate", "eventCategory", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDiningMenuListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiningMenuListFragment.kt\ncom/disney/cruise/disneycruise/feature/menu/view/DiningMenuListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n*L\n1#1,316:1\n1#2:317\n39#3,2:318\n27#3:320\n41#3:321\n39#3,2:322\n27#3:324\n41#3:325\n39#3,2:326\n27#3:328\n41#3:329\n*S KotlinDebug\n*F\n+ 1 DiningMenuListFragment.kt\ncom/disney/cruise/disneycruise/feature/menu/view/DiningMenuListFragment\n*L\n150#1:318,2\n150#1:320\n150#1:321\n151#1:322,2\n151#1:324\n151#1:325\n155#1:326,2\n155#1:328\n155#1:329\n*E\n"})
public final class DiningMenuListFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public AppMetricsHelper appMetricsHelper;
    private String currentShipDate;
    private HeaderView dining_header_view;
    private AppCompatTextView dining_name_textview;
    private String eventCategory;
    private String eventName;
    private boolean fromFinder;
    private Boolean isRoomService = Boolean.FALSE;
    private String mealPeriod;
    private String mealPeriodType;
    private DiningMenuListAdapter menuAdapter;
    private List<String> menus;

    @Inject
    public MyPlansAnalytics myPlansAnalytics;
    private RecyclerView recycler_view;

    @Inject
    public RemoteConfig remoteConfig;

    @Inject
    public DiningMenuListRepository repository;
    private String scheduleId;
    private String selectedDate;
    private ShipNetworkViewModel shipNetworkViewModel;
    private String title;
    private String venueId;
    private DiningMenuListViewModel viewModel;
    private String voyageDays;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry(String str, String str2, String str3) {
        return INSTANCE.getNavigationEntry(str, str2, str3);
    }

    @JvmStatic
    public static final DiningMenuListFragment newInstance(Bundle bundle) {
        return INSTANCE.newInstance(bundle);
    }

    public final RemoteConfig getRemoteConfig() {
        RemoteConfig remoteConfig = this.remoteConfig;
        if (remoteConfig != null) {
            return remoteConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfig");
        return null;
    }

    public final MyPlansAnalytics getMyPlansAnalytics() {
        MyPlansAnalytics myPlansAnalytics = this.myPlansAnalytics;
        if (myPlansAnalytics != null) {
            return myPlansAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlansAnalytics");
        return null;
    }

    public final DiningMenuListRepository getRepository() {
        DiningMenuListRepository diningMenuListRepository = this.repository;
        if (diningMenuListRepository != null) {
            return diningMenuListRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repository");
        return null;
    }

    public final AppMetricsHelper getAppMetricsHelper() {
        AppMetricsHelper appMetricsHelper = this.appMetricsHelper;
        if (appMetricsHelper != null) {
            return appMetricsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appMetricsHelper");
        return null;
    }

    public final void setAppMetricsHelper(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "<set-?>");
        this.appMetricsHelper = appMetricsHelper;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.dining_menus_fragment, container, false);
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        DclApplication dclApplication = (DclApplication) application;
        dclApplication.getDclOnBoardAuthenticationComponent().inject(this);
        setAppMetricsHelper(dclApplication.getDclCommonsComponent().provideAppMetricsHelper());
        ShipNetworkViewModel.Companion companion = ShipNetworkViewModel.INSTANCE;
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
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.recycler_view = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.dining_header_view = (HeaderView) view.findViewById(R$id.dining_header_view);
        this.dining_name_textview = (AppCompatTextView) view.findViewById(R$id.dining_name_textview);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("isDeepLink")) {
            this.viewModel = (DiningMenuListViewModel) new ViewModelProvider(this, new DiningMenuListViewModelFactory(this.menus, getRepository(), getAppMetricsHelper())).get(DiningMenuListViewModel.class);
            subscribeUIPlans();
            Bundle arguments2 = getArguments();
            DiningMenuListViewModel diningMenuListViewModel = null;
            this.venueId = arguments2 != null ? arguments2.getString("venueTimeInformationId") : null;
            Bundle arguments3 = getArguments();
            this.eventName = arguments3 != null ? arguments3.getString("eventName") : null;
            Bundle arguments4 = getArguments();
            this.eventCategory = arguments4 != null ? arguments4.getString("eventCategory") : null;
            DiningMenuListViewModel diningMenuListViewModel2 = this.viewModel;
            if (diningMenuListViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                diningMenuListViewModel = diningMenuListViewModel2;
            }
            diningMenuListViewModel.getPlansData(this.venueId, this.eventName, this.currentShipDate);
            return;
        }
        initData();
        this.viewModel = (DiningMenuListViewModel) new ViewModelProvider(this, new DiningMenuListViewModelFactory(this.menus, getRepository(), getAppMetricsHelper())).get(DiningMenuListViewModel.class);
        initUI();
        subscribeUI();
        initWinePackage();
    }

    private final void initWinePackage() {
        String str = this.mealPeriodType;
        if (str != null) {
            DiningMenuListViewModel diningMenuListViewModel = this.viewModel;
            if (diningMenuListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                diningMenuListViewModel = null;
            }
            diningMenuListViewModel.initWinePackage(str, this.mealPeriod);
        }
    }

    private final void initUI() {
        RecyclerView recyclerView = this.recycler_view;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = this.recycler_view;
        if (recyclerView2 != null) {
            Context context = getContext();
            recyclerView2.addItemDecoration(new DividerDecorator(context != null ? context.getDrawable(R$drawable.recyclerview_divider) : null));
        }
        RecyclerView recyclerView3 = this.recycler_view;
        if (recyclerView3 != null) {
            DiningMenuListAdapter diningMenuListAdapter = this.menuAdapter;
            if (diningMenuListAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                diningMenuListAdapter = null;
            }
            recyclerView3.setAdapter(diningMenuListAdapter);
        }
        HeaderView headerView = this.dining_header_view;
        if (headerView != null) {
            headerView.setRightActionButtonEnable(8);
            headerView.setUpNavigationButtonEnabled(false);
            if (this.fromFinder) {
                TextView titleTextView = headerView.getTitleTextView();
                int i = R$string.dining_menu_title_header;
                String strVoyageDay = voyageDay();
                String str = this.mealPeriodType;
                titleTextView.setText(getString(i, strVoyageDay, str != null ? StringsKt.capitalize(str) : null));
            } else if (Intrinsics.areEqual(OnBoardDateUtils.formatCurrentLocalDate(), this.selectedDate)) {
                TextView titleTextView2 = headerView.getTitleTextView();
                int i2 = R$string.dining_menu_title_header;
                String string = getString(R$string.dining_menu_today_date);
                String str2 = this.mealPeriodType;
                titleTextView2.setText(getString(i2, string, str2 != null ? StringsKt.capitalize(str2) : null));
            } else {
                TextView titleTextView3 = headerView.getTitleTextView();
                int i3 = R$string.dining_menu_title_header;
                int i4 = R$string.dining_menu_date;
                String daySelectDay = this.voyageDays;
                if (daySelectDay == null) {
                    daySelectDay = UserDataSession.getInstance().getDaySelectDay();
                }
                String string2 = getString(i4, daySelectDay);
                String str3 = this.mealPeriodType;
                titleTextView3.setText(getString(i3, string2, str3 != null ? StringsKt.capitalize(str3) : null));
            }
            headerView.getTitleTextView().setTextAppearance(R$style.DiningMenuBarText);
        }
        AppCompatTextView appCompatTextView = this.dining_name_textview;
        if (appCompatTextView != null) {
            appCompatTextView.setText(this.title);
        }
    }

    private final void subscribeUI() {
        DiningMenuListViewModel diningMenuListViewModel = this.viewModel;
        DiningMenuListViewModel diningMenuListViewModel2 = null;
        if (diningMenuListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            diningMenuListViewModel = null;
        }
        LiveData<MenuListViewState> menus = diningMenuListViewModel.getMenus();
        ViewModelExtensionsKt.unObserve(this, menus);
        menus.observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment$subscribeUI$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.$receiver$inlined.onMenuStateChanged((MenuListViewState) t);
            }
        });
        DiningMenuListViewModel diningMenuListViewModel3 = this.viewModel;
        if (diningMenuListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            diningMenuListViewModel2 = diningMenuListViewModel3;
        }
        LiveData<List<Menu>> allMenu = diningMenuListViewModel2.getAllMenu();
        ViewModelExtensionsKt.unObserve(this, allMenu);
        allMenu.observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment$subscribeUI$$inlined$reObserve$2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.$receiver$inlined.onAllMenuLoaded((List) t);
            }
        });
    }

    private final void subscribeUIPlans() {
        DiningMenuListViewModel diningMenuListViewModel = this.viewModel;
        if (diningMenuListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            diningMenuListViewModel = null;
        }
        MediatorLiveData<Plan> planListMediator = diningMenuListViewModel.getPlanListMediator();
        ViewModelExtensionsKt.unObserve(this, planListMediator);
        planListMediator.observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment$subscribeUIPlans$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.$receiver$inlined.onPlanLoaded((Plan) t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMenuStateChanged(MenuListViewState state) {
        if (state instanceof MenuListViewState.MenuListModel) {
            DiningMenuListAdapter diningMenuListAdapter = this.menuAdapter;
            if (diningMenuListAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                diningMenuListAdapter = null;
            }
            diningMenuListAdapter.updateMenus(((MenuListViewState.MenuListModel) state).getMenus());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAllMenuLoaded(List<? extends Menu> menuList) {
        if (menuList != null) {
            DiningMenuListViewModel diningMenuListViewModel = this.viewModel;
            if (diningMenuListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                diningMenuListViewModel = null;
            }
            diningMenuListViewModel.loadMenus(menuList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPlanLoaded(Plan plan) {
        ScheduleTime scheduleTime;
        ScheduleTime scheduleTime2;
        this.mealPeriodType = plan != null ? plan.mealPeriodType : null;
        this.title = plan != null ? plan.getVenueNameOrTitle() : null;
        this.scheduleId = plan != null ? plan.scheduleId : null;
        this.isRoomService = (plan == null || (scheduleTime2 = plan.getScheduleTime()) == null) ? null : scheduleTime2.isRoomService();
        this.menus = (plan == null || (scheduleTime = plan.getScheduleTime()) == null) ? null : scheduleTime.getMenus();
        Bundle arguments = getArguments();
        this.fromFinder = arguments != null ? arguments.getBoolean("finder") : false;
        this.selectedDate = plan != null ? plan.getDate() : null;
        this.voyageDays = Utils.getVoyageDay(plan);
        this.mealPeriod = plan != null ? plan.getMealPeriod() : null;
        this.menuAdapter = new DiningMenuListAdapter(new DiningMenuListAdapter.OnDiningMenuListAdapterListener() { // from class: com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment.onPlanLoaded.1
            @Override // com.disney.cruise.disneycruise.adapters.DiningMenuListAdapter.OnDiningMenuListAdapterListener
            public void onItemListSelected(MenuListItem menuListItem) {
                Intrinsics.checkNotNullParameter(menuListItem, "menuListItem");
                if (!Intrinsics.areEqual(Utils.getMenuTitle(DiningMenuListFragment.this.getContext(), menuListItem.getDisplayName()), DiningMenuListFragment.this.getString(R$string.wine_packages))) {
                    Boolean bool = DiningMenuListFragment.this.isRoomService;
                    if (bool != null) {
                        DiningMenuListFragment diningMenuListFragment = DiningMenuListFragment.this;
                        boolean zBooleanValue = bool.booleanValue();
                        Bundle bundle = new Bundle();
                        bundle.putString("title", menuListItem.getType());
                        bundle.putString("titleFromMenuList", menuListItem.getDisplayName());
                        bundle.putString("titleFromPreviousMenu", diningMenuListFragment.title);
                        bundle.putString("mealPeriodType", diningMenuListFragment.mealPeriodType);
                        bundle.putString("scheduleId", diningMenuListFragment.scheduleId);
                        bundle.putBoolean("isRoomService", zBooleanValue);
                        ArrayList<String> arrayList = new ArrayList<>();
                        arrayList.add(menuListItem.getMenuId());
                        Unit unit = Unit.INSTANCE;
                        bundle.putStringArrayList("menuType", arrayList);
                        bundle.putString("day", diningMenuListFragment.voyageDays);
                        if (((DclFragment) diningMenuListFragment).foundationListener != null) {
                            ((DclFragment) diningMenuListFragment).foundationListener.stepToTheRight(DiningMenuDetailsFragment.INSTANCE.newInstance(bundle));
                        } else {
                            ((DclFragment) diningMenuListFragment).stackListener.stepToTheRight(DiningMenuDetailsFragment.INSTANCE.newInstance(bundle));
                        }
                    }
                } else {
                    DiningMenuListFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(DiningMenuListFragment.this.getRemoteConfig().getWinePackageUrl())));
                }
                String str = DiningMenuListFragment.this.title;
                if (str != null) {
                    DiningMenuListFragment diningMenuListFragment2 = DiningMenuListFragment.this;
                    String str2 = diningMenuListFragment2.mealPeriodType;
                    if (str2 != null) {
                        MyPlansAnalytics myPlansAnalytics = diningMenuListFragment2.getMyPlansAnalytics();
                        String menuTitle = Utils.getMenuTitle(diningMenuListFragment2.getContext(), menuListItem.getDisplayName());
                        Intrinsics.checkNotNullExpressionValue(menuTitle, "getMenuTitle(...)");
                        myPlansAnalytics.trackMenuSelectionTap(str, menuTitle, str2, diningMenuListFragment2.voyageDays);
                    }
                }
            }
        });
        initUI();
        initWinePackage();
        subscribeUI();
    }

    private final void initData() {
        ArrayList<String> stringArrayList;
        Bundle arguments = getArguments();
        this.mealPeriodType = arguments != null ? arguments.getString("mealPeriodType") : null;
        Bundle arguments2 = getArguments();
        this.title = arguments2 != null ? arguments2.getString("title") : null;
        Bundle arguments3 = getArguments();
        this.scheduleId = arguments3 != null ? arguments3.getString("scheduleId") : null;
        Bundle arguments4 = getArguments();
        this.isRoomService = arguments4 != null ? Boolean.valueOf(arguments4.getBoolean("isRoomService")) : null;
        Bundle arguments5 = getArguments();
        this.menus = (arguments5 == null || (stringArrayList = arguments5.getStringArrayList("menuType")) == null) ? null : CollectionsKt.toList(stringArrayList);
        Bundle arguments6 = getArguments();
        this.fromFinder = arguments6 != null ? arguments6.getBoolean("finder") : false;
        Bundle arguments7 = getArguments();
        this.selectedDate = arguments7 != null ? arguments7.getString("selectedDate") : null;
        Bundle arguments8 = getArguments();
        this.voyageDays = arguments8 != null ? arguments8.getString("day") : null;
        Bundle arguments9 = getArguments();
        this.mealPeriod = arguments9 != null ? arguments9.getString("mealPeriod") : null;
        this.menuAdapter = new DiningMenuListAdapter(new DiningMenuListAdapter.OnDiningMenuListAdapterListener() { // from class: com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment.initData.1
            @Override // com.disney.cruise.disneycruise.adapters.DiningMenuListAdapter.OnDiningMenuListAdapterListener
            public void onItemListSelected(MenuListItem menuListItem) {
                Intrinsics.checkNotNullParameter(menuListItem, "menuListItem");
                if (!Intrinsics.areEqual(Utils.getMenuTitle(DiningMenuListFragment.this.getContext(), menuListItem.getDisplayName()), DiningMenuListFragment.this.getString(R$string.wine_packages))) {
                    Boolean bool = DiningMenuListFragment.this.isRoomService;
                    if (bool != null) {
                        DiningMenuListFragment diningMenuListFragment = DiningMenuListFragment.this;
                        boolean zBooleanValue = bool.booleanValue();
                        Bundle bundle = new Bundle();
                        bundle.putString("title", menuListItem.getType());
                        bundle.putString("titleFromMenuList", menuListItem.getDisplayName());
                        bundle.putString("titleFromPreviousMenu", diningMenuListFragment.title);
                        bundle.putString("mealPeriodType", diningMenuListFragment.mealPeriodType);
                        bundle.putString("scheduleId", diningMenuListFragment.scheduleId);
                        bundle.putBoolean("isRoomService", zBooleanValue);
                        ArrayList<String> arrayList = new ArrayList<>();
                        arrayList.add(menuListItem.getMenuId());
                        Unit unit = Unit.INSTANCE;
                        bundle.putStringArrayList("menuType", arrayList);
                        bundle.putString("day", diningMenuListFragment.voyageDays);
                        if (((DclFragment) diningMenuListFragment).foundationListener != null) {
                            ((DclFragment) diningMenuListFragment).foundationListener.stepToTheRight(DiningMenuDetailsFragment.INSTANCE.newInstance(bundle));
                        } else {
                            ((DclFragment) diningMenuListFragment).stackListener.stepToTheRight(DiningMenuDetailsFragment.INSTANCE.newInstance(bundle));
                        }
                    }
                } else {
                    DiningMenuListFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(DiningMenuListFragment.this.getRemoteConfig().getWinePackageUrl())));
                }
                String str = DiningMenuListFragment.this.title;
                if (str != null) {
                    DiningMenuListFragment diningMenuListFragment2 = DiningMenuListFragment.this;
                    String str2 = diningMenuListFragment2.mealPeriodType;
                    if (str2 != null) {
                        MyPlansAnalytics myPlansAnalytics = diningMenuListFragment2.getMyPlansAnalytics();
                        String menuTitle = Utils.getMenuTitle(diningMenuListFragment2.getContext(), menuListItem.getDisplayName());
                        Intrinsics.checkNotNullExpressionValue(menuTitle, "getMenuTitle(...)");
                        myPlansAnalytics.trackMenuSelectionTap(str, menuTitle, str2, diningMenuListFragment2.voyageDays);
                    }
                }
            }
        });
    }

    private final String voyageDay() {
        String string;
        if (OnBoardDateUtils.isToday(UserDataSession.getInstance().getDaySelectDate())) {
            string = getString(R$string.dining_menu_today_date);
        } else {
            string = getString(R$string.dining_menu_date, UserDataSession.getInstance().getDaySelectDay());
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
        String str;
        String str2 = this.title;
        if (str2 == null || (str = this.mealPeriodType) == null) {
            return;
        }
        getMyPlansAnalytics().trackDiningMenuListState(str2, str, this.voyageDays);
    }

    /* JADX INFO: compiled from: DiningMenuListFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J&\u0010\t\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007J*\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/view/DiningMenuListFragment$Companion;", "", "<init>", "()V", "EXTRA_IS_DEEPLINK", "", "EXTRA_VENUE_TIME_INFORMATION_ID", "EXTRA_EVENT_NAME", "EXTRA_EVENT_CATEGORY", "newInstance", "Lcom/disney/cruise/disneycruise/feature/menu/view/DiningMenuListFragment;", "bundle", "Landroid/os/Bundle;", "venueTimeInformation", "eventName", "eventCategory", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final DiningMenuListFragment newInstance(Bundle bundle) {
            DiningMenuListFragment diningMenuListFragment = new DiningMenuListFragment();
            diningMenuListFragment.setArguments(bundle);
            return diningMenuListFragment;
        }

        @JvmStatic
        public final DiningMenuListFragment newInstance(String venueTimeInformation, String eventName, String eventCategory) {
            DiningMenuListFragment diningMenuListFragment = new DiningMenuListFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isDeepLink", true);
            bundle.putString("venueTimeInformationId", venueTimeInformation);
            bundle.putString("eventName", eventName);
            bundle.putString("eventCategory", eventCategory);
            diningMenuListFragment.setArguments(bundle);
            return diningMenuListFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(String venueTimeInformation, String eventName, String eventCategory) {
            NavigationEntry<Fragment> navigationEntryBuild2 = new FragmentNavigationEntry.Builder(newInstance(venueTimeInformation, eventName, eventCategory)).withContainerId(com.go.disney.disneycruise.R$id.fragment_container).withLoginCheck().withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
            Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "build(...)");
            return navigationEntryBuild2;
        }
    }
}
