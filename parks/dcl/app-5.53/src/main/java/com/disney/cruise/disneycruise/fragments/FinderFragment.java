package com.disney.cruise.disneycruise.fragments;

import android.app.Application;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.adapters.FinderTabPagerAdapter;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.analytics.FinderMetricsAnalytics;
import com.disney.cruise.disneycruise.cache.FilterSession;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.onboard.deckplans.ui.DeckPlansFragment;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import com.disney.cruise.disneycruise.utils.AccessibilityHelper;
import com.disney.cruise.disneycruise.utils.BusEventHelper;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModel;
import com.disney.cruise.disneycruise.viewmodels.FinderFilterViewModel;
import com.disney.cruise.disneycruise.viewmodels.FinderFilterViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.FinderViewModel;
import com.disney.cruise.disneycruise.viewmodels.FinderViewModelFactory;
import com.disney.cruise.disneycruise.views.DeactivatedMinorDialog;
import com.disney.cruise.disneycruise.views.VoyageDayImageView;
import com.disney.cruise.disneycruise.widget.HomeToolbarView;
import com.disney.id.android.Guest;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.DaySelectorActivity;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponent;
import com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponentProvider;
import com.go.disney.disneycruise.onboard.eservices.ui.RoomServiceTakeoverActivity;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FinderFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000÷\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0003}\u0080\u0001\u0018\u0000 \u0090\u00012\u00020\u0001:\u0004\u0090\u0001\u0091\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u001d\u0010\u0015\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010\u0003J\u001b\u0010,\u001a\u00020\u00042\n\u0010+\u001a\u0006\u0012\u0002\b\u00030*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010\u0003J\u0019\u00101\u001a\u00020\u00042\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J-\u00108\u001a\u0004\u0018\u0001072\u0006\u00104\u001a\u0002032\b\u00106\u001a\u0004\u0018\u0001052\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b8\u00109J!\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u0002072\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u0010\u0003J\u000f\u0010>\u001a\u00020\u0004H\u0016¢\u0006\u0004\b>\u0010\u0003J\u000f\u0010?\u001a\u00020\u0004H\u0016¢\u0006\u0004\b?\u0010\u0003J\u000f\u0010@\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010\u0003J\u000f\u0010A\u001a\u00020\u0004H\u0014¢\u0006\u0004\bA\u0010\u0003J)\u0010F\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u0004¢\u0006\u0004\bH\u0010\u0003J\u0017\u0010K\u001a\u00020\u00042\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082D¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\"\u0010`\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010Z\u001a\u0004\ba\u0010b\"\u0004\bc\u0010#R\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010ZR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010o\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010u\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010x\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010{\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010~\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008a\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u008f\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010Z¨\u0006\u0092\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/FinderFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "<init>", "()V", "", "initChatFlow", "", "messagesCount", "setChatUnreadMessagesCount", "(I)V", "", "dayPort", "setDayPort", "(Ljava/lang/String;)V", "dayPortTime", "setDayPortTime", "dayImageURL", "setDayImage", "", "Lcom/disney/cruise/disneycruise/model/Filter;", "filters", "setFinderTabsCategories", "(Ljava/util/List;)V", "showLoader", "loadDeckPlans", "loadDaySelect", "loadChat", "loadTakeoverCoveCafe", "loadAuthentication", "onFinderSearchBarClicked", "trackActionGoToDeckPlans", "trackActionGoToChat", "", "clickable", "toggleChatIconClickable", "(Z)V", "loading", "refreshData", "clearPagerAdapter", "setAccessibilityTabContent", "setNotCollapseAppBarLayoutForAccessibility", "checkSearchBarVisibility", "", "state", "onGuestStateChanged", "(Ljava/lang/Enum;)V", "showTakeoverCoveCafe", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "onStart", "trackState", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "setDeckPlanTextAccessibilityFocus", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "REQUEST_ACCESSIBILITY_FOCUS_DELAY_MILLIS", "J", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "Lcom/disney/cruise/disneycruise/analytics/FinderAnalytics;", "finderAnalytics", "Lcom/disney/cruise/disneycruise/analytics/FinderAnalytics;", "Lcom/disney/cruise/disneycruise/analytics/FinderMetricsAnalytics;", "finderMetricsAnalytics", "Lcom/disney/cruise/disneycruise/analytics/FinderMetricsAnalytics;", "fromDeepLink", "Z", "cmp", "Ljava/lang/String;", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "scheduleElement", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "callTrackState", "getCallTrackState", "()Z", "setCallTrackState", "Lcom/disney/cruise/disneycruise/fragments/FinderFragment$FinderContextDelegate;", "contextDelegate", "Lcom/disney/cruise/disneycruise/fragments/FinderFragment$FinderContextDelegate;", "isDashboardStateOpen", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "collapsingToolbarLayout", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "Lcom/disney/cruise/disneycruise/adapters/FinderTabPagerAdapter;", "finderTabPagerAdapter", "Lcom/disney/cruise/disneycruise/adapters/FinderTabPagerAdapter;", "Lcom/disney/cruise/disneycruise/views/VoyageDayImageView;", "voyageDayImageView", "Lcom/disney/cruise/disneycruise/views/VoyageDayImageView;", "Landroid/widget/Button;", "finderSearchBar", "Landroid/widget/Button;", "Lcom/disney/cruise/disneycruise/viewmodels/FinderViewModel;", "finderViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/FinderViewModel;", "Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModel;", "authenticationStatusViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModel;", "Lcom/disney/cruise/disneycruise/widget/HomeToolbarView;", "homeToolbarView", "Lcom/disney/cruise/disneycruise/widget/HomeToolbarView;", "com/disney/cruise/disneycruise/fragments/FinderFragment$homeToolbarClickListener$1", "homeToolbarClickListener", "Lcom/disney/cruise/disneycruise/fragments/FinderFragment$homeToolbarClickListener$1;", "com/disney/cruise/disneycruise/fragments/FinderFragment$finderTabsPageListener$1", "finderTabsPageListener", "Lcom/disney/cruise/disneycruise/fragments/FinderFragment$finderTabsPageListener$1;", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "loaderDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "dayIconLinearLayout", "Landroid/view/View;", "finderAlphaBackground", "Lcom/google/android/material/tabs/TabLayout;", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "recreated", "Companion", "FinderContextDelegate", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nFinderFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderFragment.kt\ncom/disney/cruise/disneycruise/fragments/FinderFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,559:1\n1#2:560\n*E\n"})
public final class FinderFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = FinderFragment.class.getSimpleName();
    private AppBarLayout appBarLayout;
    private AuthenticationStatusViewModel authenticationStatusViewModel;
    private String cmp;
    private CollapsingToolbarLayout collapsingToolbarLayout;
    private FinderContextDelegate contextDelegate;
    private View dayIconLinearLayout;
    private View finderAlphaBackground;
    private FinderAnalytics finderAnalytics;
    private FinderMetricsAnalytics finderMetricsAnalytics;
    private Button finderSearchBar;
    private FinderTabPagerAdapter finderTabPagerAdapter;
    private FinderViewModel finderViewModel;
    private boolean fromDeepLink;
    private HomeToolbarView homeToolbarView;
    private boolean isDashboardStateOpen;
    private ContentLoadingDialog loaderDialog;
    private boolean recreated;
    private ScheduleElement scheduleElement;
    private TabLayout tabLayout;
    private ViewPager viewPager;
    private VoyageDayImageView voyageDayImageView;
    private final long REQUEST_ACCESSIBILITY_FOCUS_DELAY_MILLIS = 500;
    private boolean callTrackState = true;
    private final FinderFragment$homeToolbarClickListener$1 homeToolbarClickListener = new HomeToolbarView.OnButtonClickListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$homeToolbarClickListener$1
        @Override // com.disney.cruise.disneycruise.widget.HomeToolbarView.OnButtonClickListener
        public void onDeckPlansButtonClick() {
            this.this$0.loadDeckPlans();
        }

        @Override // com.disney.cruise.disneycruise.widget.HomeToolbarView.OnButtonClickListener
        public void onDaySelectButtonClick() {
            this.this$0.loadDaySelect();
        }

        @Override // com.disney.cruise.disneycruise.widget.HomeToolbarView.OnButtonClickListener
        public void onChatButtonClick() {
            this.this$0.toggleChatIconClickable(false);
            AuthenticationStatusViewModel authenticationStatusViewModel = this.this$0.authenticationStatusViewModel;
            Intrinsics.checkNotNull(authenticationStatusViewModel);
            authenticationStatusViewModel.refreshGuestState();
        }
    };
    private final FinderFragment$finderTabsPageListener$1 finderTabsPageListener = new ViewPager.OnPageChangeListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$finderTabsPageListener$1
        public void onPageScrollStateChanged(int position) {
        }

        public void onPageScrolled(int position, float p1, int p2) {
        }

        public void onPageSelected(int position) {
            FinderTabPagerAdapter finderTabPagerAdapter = this.this$0.finderTabPagerAdapter;
            Intrinsics.checkNotNull(finderTabPagerAdapter);
            String strValueOf = String.valueOf(finderTabPagerAdapter.getPageTitle(position));
            FinderViewModel finderViewModel = this.this$0.finderViewModel;
            if (finderViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderViewModel = null;
            }
            finderViewModel.trackFinderTabState(strValueOf);
        }
    };

    /* JADX INFO: compiled from: FinderFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/FinderFragment$FinderContextDelegate;", "", "addOrShowFinderSearch", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface FinderContextDelegate {
        void addOrShowFinderSearch();
    }

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry() {
        return INSTANCE.getNavigationEntry();
    }

    public final void setCallTrackState(boolean z) {
        this.callTrackState = z;
    }

    public void onCreate(Bundle savedInstanceState) {
        FinderAnalytics finderAnalytics;
        super.onCreate(savedInstanceState);
        ((DclFragment) this).isFragmentViewCreated = false;
        this.recreated = savedInstanceState != null;
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclApplication) application).getDclOnBoardCommonsComponent();
        RemoteConfig remoteConfigProvideRemoteConfig = dclOnBoardCommonsComponent.provideRemoteConfig();
        DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper = dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper();
        Intrinsics.checkNotNullExpressionValue(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper, "provideDclOnBoardAnalyticsHelper(...)");
        this.finderAnalytics = new FinderAnalytics(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper);
        OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper = dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper();
        Intrinsics.checkNotNullExpressionValue(onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper, "provideOnBoardMetricsAnalyticsHelper(...)");
        this.finderMetricsAnalytics = new FinderMetricsAnalytics(onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper);
        FinderViewModel finderViewModel = null;
        if (getArguments() != null) {
            Serializable serializable = requireArguments().getSerializable("schedule-element");
            this.scheduleElement = serializable instanceof ScheduleElement ? (ScheduleElement) serializable : null;
        }
        this.finderTabPagerAdapter = new FinderTabPagerAdapter(getChildFragmentManager(), this.scheduleElement);
        DclOnboardEServicesComponentProvider application2 = requireActivity().getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponentProvider");
        DclOnboardEServicesComponent dclOnboardEServicesComponent = application2.getDclOnboardEServicesComponent();
        OnBoardDclRouter onBoardDclRouterProvideOnBoardDclRouter = dclOnBoardCommonsComponent.provideOnBoardDclRouter();
        Application application3 = requireActivity().getApplication();
        RoomServiceRepository roomServiceRepositoryProvideRoomServiceRepository = dclOnboardEServicesComponent.provideRoomServiceRepository();
        FinderAnalytics finderAnalytics2 = this.finderAnalytics;
        if (finderAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderAnalytics");
            finderAnalytics = null;
        } else {
            finderAnalytics = finderAnalytics2;
        }
        Application application4 = requireActivity().getApplication();
        Intrinsics.checkNotNull(application4, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        FinderViewModel finderViewModel2 = ViewModelProviders.of(this, new FinderViewModelFactory(application3, roomServiceRepositoryProvideRoomServiceRepository, finderAnalytics, ((DclApplication) application4).getDclAppComponent().getFinderRepository(), remoteConfigProvideRemoteConfig, onBoardDclRouterProvideOnBoardDclRouter)).get(FinderViewModel.class);
        this.finderViewModel = finderViewModel2;
        if (finderViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel2 = null;
        }
        finderViewModel2.getDayImageURL().observe(this, new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return FinderFragment.onCreate$lambda$0(this.f$0, (String) obj);
            }
        }));
        FinderViewModel finderViewModel3 = this.finderViewModel;
        if (finderViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel3 = null;
        }
        finderViewModel3.getDaySelectText().observe(this, new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return FinderFragment.onCreate$lambda$1(this.f$0, (String) obj);
            }
        }));
        FinderViewModel finderViewModel4 = this.finderViewModel;
        if (finderViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel4 = null;
        }
        finderViewModel4.getDayPort().observe(this, new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return FinderFragment.onCreate$lambda$2(this.f$0, (String) obj);
            }
        }));
        FinderViewModel finderViewModel5 = this.finderViewModel;
        if (finderViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel5 = null;
        }
        finderViewModel5.getDayPortTime().observe(this, new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return FinderFragment.onCreate$lambda$3(this.f$0, (String) obj);
            }
        }));
        FinderViewModel finderViewModel6 = this.finderViewModel;
        if (finderViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            finderViewModel = finderViewModel6;
        }
        finderViewModel.getContentRefreshLiveData().observe(this, new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return FinderFragment.onCreate$lambda$4(this.f$0, (Boolean) obj);
            }
        }));
        Application application5 = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application5, "getApplication(...)");
        ViewModelProviders.of(this, new FinderFilterViewModelFactory(application5, new FinderRepository(Dispatchers.getIO()))).get(FinderFilterViewModel.class).getSelectedFilters().observe(this, new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return FinderFragment.onCreate$lambda$5(this.f$0, (List) obj);
            }
        }));
        ViewModelProviders.of(requireActivity(), getDclCommonsComponent().provideViewModelFactory()).get(ShipNetworkViewModel.class).getShipNetworkObserver().observe(this, new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return FinderFragment.onCreate$lambda$6(this.f$0, ((Boolean) obj).booleanValue());
            }
        }));
        ComponentCallbacks2 application6 = requireActivity().getApplication();
        Intrinsics.checkNotNull(application6, "null cannot be cast to non-null type com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider");
        AuthenticationStatusViewModel authenticationStatusViewModel = (AuthenticationStatusViewModel) ViewModelProviders.of(this, ((DclOnBoardAuthenticationComponentProvider) application6).getDclOnBoardAuthenticationComponent().provideMinorStatusViewModelFactory()).get(AuthenticationStatusViewModel.class);
        this.authenticationStatusViewModel = authenticationStatusViewModel;
        Intrinsics.checkNotNull(authenticationStatusViewModel);
        authenticationStatusViewModel.getGuestStateLiveData().observe(this, new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return FinderFragment.onCreate$lambda$8(this.f$0, (AuthenticationStatusViewModel.UserAuthenticationState) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(FinderFragment finderFragment, String str) {
        finderFragment.setDayImage(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(FinderFragment finderFragment, String str) {
        HomeToolbarView homeToolbarView = finderFragment.homeToolbarView;
        Intrinsics.checkNotNull(homeToolbarView);
        homeToolbarView.setDaySelectText(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(FinderFragment finderFragment, String str) {
        finderFragment.setDayPort(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3(FinderFragment finderFragment, String str) {
        finderFragment.setDayPortTime(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4(FinderFragment finderFragment, Boolean bool) {
        if (bool.booleanValue()) {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(finderFragment), (CoroutineContext) null, (CoroutineStart) null, new FinderFragment$onCreate$5$1(finderFragment, null), 3, (Object) null);
            finderFragment.refreshData(true);
        } else {
            finderFragment.refreshData(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$5(FinderFragment finderFragment, List list) {
        AppBarLayout appBarLayout = finderFragment.appBarLayout;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.setExpanded(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6(FinderFragment finderFragment, boolean z) {
        if (((BaseFragment) finderFragment).wasPaused.booleanValue()) {
            finderFragment.resetWasPaused();
            if (z && !Intrinsics.areEqual(UserDataSession.getInstance().getDaySelectDate(), OnBoardDateUtils.getCurrentDateNoTime())) {
                UserDataSession.getInstance().setDaySelectDate(OnBoardDateUtils.getCurrentDateNoTime());
                UserDataSession.getInstance().setDaySelectDay("");
                FinderViewModel finderViewModel = finderFragment.finderViewModel;
                FinderViewModel finderViewModel2 = null;
                if (finderViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                    finderViewModel = null;
                }
                finderViewModel.refreshDaySelectText();
                FinderViewModel finderViewModel3 = finderFragment.finderViewModel;
                if (finderViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                    finderViewModel3 = null;
                }
                finderViewModel3.updateSelectedVoyageDay();
                FinderViewModel finderViewModel4 = finderFragment.finderViewModel;
                if (finderViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                } else {
                    finderViewModel2 = finderViewModel4;
                }
                finderViewModel2.selectedVoyageDayChanged();
                finderFragment.clearPagerAdapter();
                FilterSession.getInstance().clearActiveFilters();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$8(FinderFragment finderFragment, AuthenticationStatusViewModel.UserAuthenticationState userAuthenticationState) {
        Intrinsics.checkNotNull(userAuthenticationState);
        finderFragment.onGuestStateChanged(userAuthenticationState);
        return Unit.INSTANCE;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_finder_rework, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        ViewCompat.requestApplyInsets(view);
        this.appBarLayout = view.findViewById(R$id.appBarLayout);
        DclFoundationBaseActivity activity = getActivity();
        DclFoundationBaseActivity dclFoundationBaseActivity = activity instanceof DclFoundationBaseActivity ? activity : null;
        if (dclFoundationBaseActivity != null) {
            View view2 = this.appBarLayout;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                view2 = null;
            }
            dclFoundationBaseActivity.applyTopInsetAsMargin(view2);
        }
        this.collapsingToolbarLayout = view.findViewById(R$id.collapsingToolbarLayout);
        this.voyageDayImageView = (VoyageDayImageView) view.findViewById(R$id.voyage_day_header);
        Button button = (Button) view.findViewById(R$id.finder_search_bar);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f$0.onFinderSearchBarClicked();
            }
        });
        this.finderSearchBar = button;
        this.dayIconLinearLayout = view.findViewById(R$id.day_select_button);
        this.finderAlphaBackground = view.findViewById(R$id.finder_alpha_background);
        HomeToolbarView homeToolbarView = (HomeToolbarView) view.findViewById(R$id.finder_toolbar);
        this.homeToolbarView = homeToolbarView;
        Intrinsics.checkNotNull(homeToolbarView);
        homeToolbarView.setOnButtonClickListener(this.homeToolbarClickListener);
        this.viewPager = view.findViewById(R$id.viewpager);
        this.tabLayout = view.findViewById(R$id.finder_tabs);
        ViewPager viewPager = this.viewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setAdapter(this.finderTabPagerAdapter);
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        tabLayout.setupWithViewPager(viewPager2);
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(getContext());
        this.loaderDialog = contentLoadingDialog;
        contentLoadingDialog.setMessage(R$string.loading);
        ContentLoadingDialog contentLoadingDialog2 = this.loaderDialog;
        if (contentLoadingDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderDialog");
            contentLoadingDialog2 = null;
        }
        contentLoadingDialog2.setPosition(ContentLoadingDialog.Position.CENTER);
        setAccessibilityTabContent();
        FinderViewModel finderViewModel = this.finderViewModel;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        finderViewModel.getFilterTabLiveData().observe(getViewLifecycleOwner(), new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return FinderFragment.onViewCreated$lambda$11(this.f$0, (List) obj);
            }
        }));
        if (getArguments() != null) {
            this.fromDeepLink = requireArguments().getBoolean("from_deep_link");
            this.cmp = requireArguments().getString("cmp");
        }
        if (this.fromDeepLink) {
            FinderViewModel finderViewModel2 = this.finderViewModel;
            if (finderViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderViewModel2 = null;
            }
            finderViewModel2.trackExploreActivitiesCampaignAppLaunchAction();
        }
        FragmentActivity activity2 = getActivity();
        this.contextDelegate = activity2 instanceof FinderContextDelegate ? (FinderContextDelegate) activity2 : null;
        checkSearchBarVisibility();
        initChatFlow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$11(FinderFragment finderFragment, List list) {
        if (list.isEmpty()) {
            finderFragment.showLoader();
            refreshData$default(finderFragment, false, 1, null);
        } else {
            Intrinsics.checkNotNull(list);
            finderFragment.setFinderTabsCategories(list);
        }
        return Unit.INSTANCE;
    }

    public void onResume() {
        super.onResume();
        showTakeoverCoveCafe();
        BusEventHelper.getInstance().register(this);
        if (((DclFragment) this).isFragmentViewCreated) {
            HomeToolbarView homeToolbarView = this.homeToolbarView;
            if (homeToolbarView != null) {
                focusOnViewForAccessibility(homeToolbarView.getDeckPlansButton(), Long.valueOf(this.REQUEST_ACCESSIBILITY_FOCUS_DELAY_MILLIS));
                return;
            }
            return;
        }
        ((DclFragment) this).isFragmentViewCreated = true;
    }

    public void onPause() {
        super.onPause();
        BusEventHelper.getInstance().unregister(this);
    }

    private final void initChatFlow() {
        DclFoundationParentActivity dclFoundationParentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(dclFoundationParentActivityRequireActivity, "null cannot be cast to non-null type com.disney.cruise.disneycruise.activities.DclFoundationParentActivity");
        dclFoundationParentActivityRequireActivity.getChatViewModel().getChatNotificationCounterLiveData().observe(getViewLifecycleOwner(), new FinderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment$$ExternalSyntheticLambda10
            public final Object invoke(Object obj) {
                return FinderFragment.initChatFlow$lambda$13(this.f$0, (Integer) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initChatFlow$lambda$13(FinderFragment finderFragment, Integer num) {
        if (num != null) {
            finderFragment.setChatUnreadMessagesCount(num.intValue());
        }
        return Unit.INSTANCE;
    }

    public void onDestroy() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onDestroy();
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            if (contentLoadingDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loaderDialog");
                contentLoadingDialog = null;
            }
            contentLoadingDialog.instantDismiss();
        }
        ((DclFragment) this).isFragmentViewCreated = false;
    }

    private final void setChatUnreadMessagesCount(int messagesCount) {
        HomeToolbarView homeToolbarView = this.homeToolbarView;
        Intrinsics.checkNotNull(homeToolbarView);
        homeToolbarView.setChatIconCounter(messagesCount);
    }

    private final void setDayPort(String dayPort) {
        if (TextUtils.isEmpty(dayPort)) {
            return;
        }
        VoyageDayImageView voyageDayImageView = this.voyageDayImageView;
        Intrinsics.checkNotNull(voyageDayImageView);
        Intrinsics.checkNotNull(dayPort);
        voyageDayImageView.setTitle(dayPort);
    }

    private final void setDayPortTime(String dayPortTime) {
        VoyageDayImageView voyageDayImageView = this.voyageDayImageView;
        Intrinsics.checkNotNull(voyageDayImageView);
        if (dayPortTime == null) {
            dayPortTime = "";
        }
        voyageDayImageView.setDescription(dayPortTime);
    }

    private final void setDayImage(String dayImageURL) {
        VoyageDayImageView voyageDayImageView = this.voyageDayImageView;
        Intrinsics.checkNotNull(voyageDayImageView);
        voyageDayImageView.setPortImageUrl(dayImageURL);
    }

    private final void setFinderTabsCategories(List<? extends Filter> filters) {
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        ViewPager viewPager = null;
        if (contentLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderDialog");
            contentLoadingDialog = null;
        }
        contentLoadingDialog.instantDismiss();
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager = viewPager2;
        }
        viewPager.addOnPageChangeListener(this.finderTabsPageListener);
        FinderTabPagerAdapter finderTabPagerAdapter = this.finderTabPagerAdapter;
        if (finderTabPagerAdapter != null) {
            finderTabPagerAdapter.setFilters(filters);
        }
        setAccessibilityTabContent();
    }

    private final void showLoader() {
        Dialog dialog = this.loaderDialog;
        ContentLoadingDialog contentLoadingDialog = null;
        if (dialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderDialog");
            dialog = null;
        }
        if (dialog.isShowing()) {
            return;
        }
        ContentLoadingDialog contentLoadingDialog2 = this.loaderDialog;
        if (contentLoadingDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderDialog");
        } else {
            contentLoadingDialog = contentLoadingDialog2;
        }
        contentLoadingDialog.show();
    }

    public void onStart() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStart();
        setNotCollapseAppBarLayoutForAccessibility();
    }

    protected void trackState() {
        if (this.callTrackState) {
            FinderViewModel finderViewModel = this.finderViewModel;
            if (finderViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderViewModel = null;
            }
            finderViewModel.trackFinderState(this.cmp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadDeckPlans() {
        trackActionGoToDeckPlans();
        DclFoundationActivityType dclFoundationActivityType = ((DclFragment) this).foundationListener;
        DeckPlansFragment deckPlansFragmentNewInstance = DeckPlansFragment.newInstance();
        Intrinsics.checkNotNullExpressionValue(deckPlansFragmentNewInstance, "newInstance(...)");
        dclFoundationActivityType.stepToTheRight(deckPlansFragmentNewInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadDaySelect() {
        Intent intent = new Intent((Context) getActivity(), (Class<?>) DaySelectorActivity.class);
        FinderViewModel finderViewModel = this.finderViewModel;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        finderViewModel.trackFinderTapItineraryDayChangerAction();
        startSecondLevelActivityForResult(intent, 10010);
    }

    private final void loadChat() {
        trackActionGoToChat();
        startSecondLevelActivity(new Intent((Context) getActivity(), (Class<?>) ChatInboxActivity.class));
    }

    private final void loadTakeoverCoveCafe() {
        Intent intent = new Intent((Context) getActivity(), (Class<?>) RoomServiceTakeoverActivity.class);
        intent.putExtra("level2Flag", true);
        startActivityForResult(intent, -1);
        requireActivity().overridePendingTransition(R$anim.pull_up_from_bottom, R$anim.do_nothing);
    }

    private final void loadAuthentication() {
        startSecondLevelActivityForResult(new Intent((Context) getActivity(), (Class<?>) AuthenticationActivity.class), 100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFinderSearchBarClicked() {
        FinderViewModel finderViewModel = this.finderViewModel;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        finderViewModel.trackFinderTapSearchEntryAction();
        FinderContextDelegate finderContextDelegate = this.contextDelegate;
        if (finderContextDelegate != null) {
            finderContextDelegate.addOrShowFinderSearch();
        }
    }

    private final void trackActionGoToDeckPlans() {
        FinderViewModel finderViewModel = this.finderViewModel;
        FinderMetricsAnalytics finderMetricsAnalytics = null;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        finderViewModel.trackFinderTapDeckPlansCtaAction();
        FinderMetricsAnalytics finderMetricsAnalytics2 = this.finderMetricsAnalytics;
        if (finderMetricsAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderMetricsAnalytics");
        } else {
            finderMetricsAnalytics = finderMetricsAnalytics2;
        }
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        finderMetricsAnalytics.trackFinderTapDeckPlansCtaAction(str);
    }

    private final void trackActionGoToChat() {
        FinderViewModel finderViewModel = this.finderViewModel;
        FinderMetricsAnalytics finderMetricsAnalytics = null;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        finderViewModel.trackFinderTapChatCtaAction();
        FinderMetricsAnalytics finderMetricsAnalytics2 = this.finderMetricsAnalytics;
        if (finderMetricsAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderMetricsAnalytics");
        } else {
            finderMetricsAnalytics = finderMetricsAnalytics2;
        }
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        finderMetricsAnalytics.trackFinderTapChatCtaAction(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleChatIconClickable(boolean clickable) {
        HomeToolbarView homeToolbarView = this.homeToolbarView;
        Intrinsics.checkNotNull(homeToolbarView);
        homeToolbarView.toggleChatIconClickable(clickable);
    }

    static /* synthetic */ void refreshData$default(FinderFragment finderFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        finderFragment.refreshData(z);
    }

    private final void refreshData(boolean loading) {
        if (!this.recreated) {
            if (loading) {
                showLoader();
            }
            AppBarLayout appBarLayout = this.appBarLayout;
            if (appBarLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
                appBarLayout = null;
            }
            appBarLayout.setExpanded(true);
            FilterSession.getInstance().clearActiveFilters();
            clearPagerAdapter();
            return;
        }
        this.recreated = false;
    }

    private final void clearPagerAdapter() {
        ViewPager viewPager = this.viewPager;
        View view = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        final int currentItem = viewPager.getCurrentItem();
        this.finderTabPagerAdapter = new FinderTabPagerAdapter(getChildFragmentManager(), this.scheduleElement);
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setAdapter(this.finderTabPagerAdapter);
        View view2 = this.viewPager;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            view = view2;
        }
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderFragment.clearPagerAdapter.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                Intrinsics.checkNotNullParameter(v, "v");
                ViewGroup viewGroup = FinderFragment.this.viewPager;
                View view3 = null;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewGroup = null;
                }
                if (viewGroup.getChildCount() > 0) {
                    FinderTabPagerAdapter finderTabPagerAdapter = FinderFragment.this.finderTabPagerAdapter;
                    Intrinsics.checkNotNull(finderTabPagerAdapter);
                    if (finderTabPagerAdapter.getCount() < currentItem) {
                        ViewPager viewPager3 = FinderFragment.this.viewPager;
                        if (viewPager3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                            viewPager3 = null;
                        }
                        viewPager3.setCurrentItem(0);
                    } else {
                        ViewPager viewPager4 = FinderFragment.this.viewPager;
                        if (viewPager4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                            viewPager4 = null;
                        }
                        viewPager4.setCurrentItem(currentItem, false);
                    }
                    View view4 = FinderFragment.this.viewPager;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    } else {
                        view3 = view4;
                    }
                    view3.removeOnLayoutChangeListener(this);
                }
            }
        });
    }

    private final void setAccessibilityTabContent() {
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout = null;
        }
        int tabCount = tabLayout.getTabCount();
        int i = 0;
        while (i < tabCount) {
            TabLayout tabLayout2 = this.tabLayout;
            if (tabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                tabLayout2 = null;
            }
            TabLayout.Tab tabAt = tabLayout2.getTabAt(i);
            Intrinsics.checkNotNull(tabAt);
            i++;
            tabAt.setContentDescription(getString(R$string.accessibility_tabs_content_description, new Object[]{tabAt.getText(), Integer.valueOf(i), Integer.valueOf(tabCount)}));
        }
        setDeckPlanTextAccessibilityFocus();
    }

    private final void setNotCollapseAppBarLayoutForAccessibility() {
        CollapsingToolbarLayout collapsingToolbarLayout = this.collapsingToolbarLayout;
        Intrinsics.checkNotNull(collapsingToolbarLayout);
        AppBarLayout.LayoutParams layoutParams = collapsingToolbarLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = layoutParams;
        if (AccessibilityHelper.isAccessibilityEnabled()) {
            layoutParams2.setScrollFlags(0);
        } else {
            layoutParams2.setScrollFlags(13);
        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100) {
            if (resultCode == -1) {
                loadChat();
                return;
            }
            return;
        }
        if (requestCode == 10010 && resultCode == -1) {
            Intrinsics.checkNotNull(data);
            Bundle extras = data.getExtras();
            Intrinsics.checkNotNull(extras);
            if (extras.containsKey("selectedDayDate") && extras.containsKey("selectedDayDay")) {
                UserDataSession userDataSession = UserDataSession.getInstance();
                Bundle extras2 = data.getExtras();
                Intrinsics.checkNotNull(extras2);
                Object obj = extras2.get("selectedDayDate");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.Date");
                userDataSession.setDaySelectDate((Date) obj);
                UserDataSession.getInstance().setDaySelectDay(Integer.toString(data.getIntExtra("selectedDayDay", -1)));
                FinderViewModel finderViewModel = this.finderViewModel;
                if (finderViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                    finderViewModel = null;
                }
                finderViewModel.selectedVoyageDayChanged();
            }
            clearPagerAdapter();
            FilterSession.getInstance().clearActiveFilters();
        }
    }

    private final void checkSearchBarVisibility() {
        Button button = this.finderSearchBar;
        if (button != null) {
            FinderViewModel finderViewModel = this.finderViewModel;
            if (finderViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderViewModel = null;
            }
            button.setVisibility(finderViewModel.isFinderSearchEnabled() ? 0 : 8);
        }
    }

    private final void onGuestStateChanged(Enum<?> state) {
        toggleChatIconClickable(true);
        checkSearchBarVisibility();
        if (state == AuthenticationStatusViewModel.UserAuthenticationState.USER_NOT_AUTHENTICATED) {
            loadAuthentication();
        } else if (state == AuthenticationStatusViewModel.UserAuthenticationState.USER_AUTHENTICATED) {
            loadChat();
        } else {
            DeactivatedMinorDialog.show(getContext());
        }
    }

    private final void showTakeoverCoveCafe() {
        FinderViewModel finderViewModel = this.finderViewModel;
        if (finderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderViewModel = null;
        }
        if (!finderViewModel.shouldShowCoveCafeTakeover() || this.isDashboardStateOpen) {
            return;
        }
        loadTakeoverCoveCafe();
    }

    public final void setDeckPlanTextAccessibilityFocus() {
        HomeToolbarView homeToolbarView = this.homeToolbarView;
        if (homeToolbarView == null || homeToolbarView.getDeckPlansButton().isAccessibilityFocused()) {
            return;
        }
        AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
        TextView deckPlansButton = homeToolbarView.getDeckPlansButton();
        Intrinsics.checkNotNullExpressionValue(deckPlansButton, "getDeckPlansButton(...)");
        accessibilityUtils.setAccessibilityFocus(deckPlansButton, this.REQUEST_ACCESSIBILITY_FOCUS_DELAY_MILLIS, true);
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
        if (!(context instanceof DclFoundationBaseActivity)) {
            throw new RuntimeException("Foundation fragments need to implement DclFoundationBaseActivity");
        }
    }

    /* JADX INFO: compiled from: FinderFragment.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\f\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/FinderFragment$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "SELECT_DAY_REQUEST_CODE", "", "FROM_DEEP_LINK", "KEY_CMP", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/FinderFragment;", "cmp", "isFromDeepLink", "", "scheduleElement", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FinderFragment newInstance(String cmp, boolean isFromDeepLink, ScheduleElement scheduleElement) {
            Bundle bundle = new Bundle();
            bundle.putString("cmp", cmp);
            bundle.putBoolean("from_deep_link", isFromDeepLink);
            bundle.putSerializable("schedule-element", scheduleElement);
            FinderFragment finderFragment = new FinderFragment();
            finderFragment.setArguments(bundle);
            return finderFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry() {
            NavigationEntry<Fragment> navigationEntryBuild2 = new FragmentNavigationEntry.Builder(new FinderFragment()).withContainerId(R.id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left)).build2();
            Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "build(...)");
            return navigationEntryBuild2;
        }
    }
}
