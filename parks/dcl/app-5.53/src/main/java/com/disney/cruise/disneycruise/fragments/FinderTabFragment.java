package com.disney.cruise.disneycruise.fragments;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$dimen;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$plurals;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.activities.FinderFilterActivity;
import com.disney.cruise.disneycruise.activities.result.PrepareLaunchListener;
import com.disney.cruise.disneycruise.adapters.FinderActivityAdapter;
import com.disney.cruise.disneycruise.adapters.FinderVenueAdapter;
import com.disney.cruise.disneycruise.adapters.delegates.FinderScheduleDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.FinderVenueElementDelegate;
import com.disney.cruise.disneycruise.analytics.FinderMetricsAnalytics;
import com.disney.cruise.disneycruise.cache.FilterSession;
import com.disney.cruise.disneycruise.di.DclAppComponent;
import com.disney.cruise.disneycruise.di.DclAppComponentProvider;
import com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.model.FinderVenueInfo;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity;
import com.disney.cruise.disneycruise.utils.AccessibilityHelper;
import com.disney.cruise.disneycruise.utils.BottomOffsetDecoration;
import com.disney.cruise.disneycruise.utils.VenueUtils;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModel;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.FinderActivityTabFactory;
import com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel;
import com.disney.cruise.disneycruise.viewmodels.FinderVenueTabFactory;
import com.disney.cruise.disneycruise.viewmodels.FinderVenueTabViewModel;
import com.disney.cruise.disneycruise.views.DeactivatedMinorDialog;
import com.disney.id.android.Guest;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.observer.ActivityResultObserver;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.VersionUtil;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeadersLinearLayoutManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinderTabFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u008f\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u008f\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u0019\u0010\u0017\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0018\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0018\u0010\u0005J)\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020\b2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u001d\u00106\u001a\u00020\b2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\"04H\u0002¢\u0006\u0004\b6\u00107J\u001d\u00109\u001a\u00020\b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020(04H\u0002¢\u0006\u0004\b9\u00107J\u001b\u0010;\u001a\u00020\b2\n\u0010:\u001a\u0006\u0012\u0002\b\u000304H\u0002¢\u0006\u0004\b;\u00107J\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\u0005J\u000f\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0005J\u0017\u0010C\u001a\u00020\b2\u0006\u0010B\u001a\u00020\u0019H\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010F\u001a\u00020\b2\b\u0010E\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\bH\u0002¢\u0006\u0004\bH\u0010\u0005J\u001b\u0010K\u001a\u00020\b2\n\u0010J\u001a\u0006\u0012\u0002\b\u00030IH\u0002¢\u0006\u0004\bK\u0010LJ\u001b\u0010M\u001a\u00020\b2\n\u0010J\u001a\u0006\u0012\u0002\b\u00030IH\u0002¢\u0006\u0004\bM\u0010LJ\u000f\u0010N\u001a\u00020\bH\u0002¢\u0006\u0004\bN\u0010\u0005J\u0017\u0010O\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\bO\u0010DJ\u0017\u0010P\u001a\u00020,2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010ZR\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010h\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010k\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010m\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010o\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010u\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u001e\u0010x\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010}\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0019\u0010\u0080\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0090\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/FinderTabFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "Lcom/disney/cruise/disneycruise/adapters/delegates/FinderScheduleDelegate$OnInteractionListener;", "Lcom/disney/cruise/disneycruise/adapters/delegates/FinderVenueElementDelegate$OnFinderVenueClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onViewStateRestored", "trackState", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/widget/CompoundButton;", "checkbox", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "scheduleElement", "onFavoriteCheckedChange", "(Landroid/widget/CompoundButton;Lcom/disney/cruise/disneycruise/model/ScheduleElement;)V", "onScheduleElementClicked", "(Lcom/disney/cruise/disneycruise/model/ScheduleElement;)V", "Lcom/disney/cruise/disneycruise/model/FinderVenueInfo;", "finderVenueInfo", "onFinderVenueClicked", "(Lcom/disney/cruise/disneycruise/model/FinderVenueInfo;)V", "", "isVisibleToUser", "setUserVisibleHint", "(Z)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "listOfActivities", "setActivityScheduleList", "(Ljava/util/List;)V", "listOfVenues", "setVenueList", "list", "setFilterResults", "clearAllCheckBoxes", "hideFilter", "updateFilterVisibility", "showDeactivatedMinorDialog", "onFavoriteError", "onFavoriteSuccess", "selectedFilterCount", "setFilterTitle", "(I)V", "position", "moveToPosition", "(Ljava/lang/Integer;)V", "startFilterScreen", "", "state", "onFavoriteStateChange", "(Ljava/lang/Enum;)V", "onGuestStateChanged", "authenticateAndFavorite", "validateScheduleOnAuthenticated", "shouldOpenNewFutureCruiseLandingPage", "(Lcom/disney/cruise/disneycruise/model/FinderVenueInfo;)Z", "Lcom/disney/cruise/disneycruise/analytics/FinderMetricsAnalytics;", "finderMetricsAnalytics", "Lcom/disney/cruise/disneycruise/analytics/FinderMetricsAnalytics;", "Lcom/go/disney/disneycruise/widget/adapter/MultiViewTypeAdapter;", "adapter", "Lcom/go/disney/disneycruise/widget/adapter/MultiViewTypeAdapter;", "Landroid/widget/TextView;", "filterResults", "Landroid/widget/TextView;", "filterButton", "Lcom/disney/cruise/disneycruise/viewmodels/FinderActivityTabViewModel;", "finderActivityTabViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/FinderActivityTabViewModel;", "Lcom/disney/cruise/disneycruise/viewmodels/FinderVenueTabViewModel;", "finderVenueTabViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/FinderVenueTabViewModel;", "Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModel;", "authenticationStatusViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModel;", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "shipNetworkViewModel", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "filterContainer", "Landroid/view/View;", "Lcom/disney/cruise/disneycruise/model/Filter;", C4Replicator.REPLICATOR_OPTION_FILTER, "Lcom/disney/cruise/disneycruise/model/Filter;", "checkBoxClicked", "Landroid/widget/CompoundButton;", "scheduleElementToFavorite", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/os/Parcelable;", "recyclerSavedPosition", "Landroid/os/Parcelable;", "Landroidx/lifecycle/Observer;", "focusPositionObservable", "Landroidx/lifecycle/Observer;", "focusReseted", "Z", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "Lcom/go/disney/disneycruise/onboard/di/DclOnBoardCommonsComponent;", "commonsComponent", "Lcom/go/disney/disneycruise/onboard/di/DclOnBoardCommonsComponent;", "Lcom/disney/cruise/disneycruise/activities/result/PrepareLaunchListener;", "prepareLaunchListener", "Lcom/disney/cruise/disneycruise/activities/result/PrepareLaunchListener;", "Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModelFactory;", "authenticationStatusViewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModelFactory;", "getAuthenticationStatusViewModelFactory", "()Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModelFactory;", "setAuthenticationStatusViewModelFactory", "(Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModelFactory;)V", "Landroid/view/View$OnClickListener;", "filterButtonClickListener", "Landroid/view/View$OnClickListener;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FinderTabFragment extends BaseFragment implements FinderScheduleDelegate.OnInteractionListener, FinderVenueElementDelegate.OnFinderVenueClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = FinderTabFragment.class.getSimpleName();
    private MultiViewTypeAdapter adapter;
    private AuthenticationStatusViewModel authenticationStatusViewModel;

    @Inject
    public AuthenticationStatusViewModelFactory authenticationStatusViewModelFactory;
    private CompoundButton checkBoxClicked;
    private DclOnBoardCommonsComponent commonsComponent;
    private Filter filter;
    private TextView filterButton;
    private final View.OnClickListener filterButtonClickListener = new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderTabFragment$$ExternalSyntheticLambda0
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f$0.startFilterScreen();
        }
    };
    private View filterContainer;
    private TextView filterResults;
    private FinderActivityTabViewModel finderActivityTabViewModel;
    private FinderMetricsAnalytics finderMetricsAnalytics;
    private FinderVenueTabViewModel finderVenueTabViewModel;
    private Observer<Integer> focusPositionObservable;
    private boolean focusReseted;
    private GuestData guestData;
    private LinearLayoutManager linearLayoutManager;
    private PrepareLaunchListener prepareLaunchListener;
    private Parcelable recyclerSavedPosition;
    private ScheduleElement scheduleElementToFavorite;
    private ShipNetworkViewModel shipNetworkViewModel;

    private final void onFavoriteSuccess() {
    }

    protected void trackState() {
    }

    public final AuthenticationStatusViewModelFactory getAuthenticationStatusViewModelFactory() {
        AuthenticationStatusViewModelFactory authenticationStatusViewModelFactory = this.authenticationStatusViewModelFactory;
        if (authenticationStatusViewModelFactory != null) {
            return authenticationStatusViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationStatusViewModelFactory");
        return null;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        Serializable serializable = arguments.getSerializable("finder_filter");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.cruise.disneycruise.model.Filter");
        this.filter = (Filter) serializable;
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application).getDclOnBoardAuthenticationComponent().inject(this);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        Application application2 = activity.getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclApplication) application2).getDclOnBoardCommonsComponent();
        this.commonsComponent = dclOnBoardCommonsComponent;
        AuthenticationStatusViewModel authenticationStatusViewModel = null;
        if (dclOnBoardCommonsComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonsComponent");
            dclOnBoardCommonsComponent = null;
        }
        OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper = dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper();
        Intrinsics.checkNotNullExpressionValue(onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper, "provideOnBoardMetricsAnalyticsHelper(...)");
        this.finderMetricsAnalytics = new FinderMetricsAnalytics(onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent2 = this.commonsComponent;
        if (dclOnBoardCommonsComponent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonsComponent");
            dclOnBoardCommonsComponent2 = null;
        }
        this.guestData = dclOnBoardCommonsComponent2.provideGuestData();
        ShipNetworkViewModel.Companion companion = ShipNetworkViewModel.Companion;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ShipNetworkViewModel companion2 = companion.getInstance(fragmentActivityRequireActivity);
        this.shipNetworkViewModel = companion2;
        if (companion2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shipNetworkViewModel");
            companion2 = null;
        }
        companion2.getShipNetworkObserver().observe(this, new FinderTabFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.FinderTabFragment$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return FinderTabFragment.onCreate$lambda$1(this.f$0, ((Boolean) obj).booleanValue());
            }
        }));
        this.focusPositionObservable = new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderTabFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                FinderTabFragment.onCreate$lambda$2(this.f$0, ((Integer) obj).intValue());
            }
        };
        Filter filter = this.filter;
        Intrinsics.checkNotNull(filter);
        if (filter.isActivity()) {
            Context context = getContext();
            GuestData guestData = this.guestData;
            Intrinsics.checkNotNull(guestData);
            this.adapter = new FinderActivityAdapter(context, guestData.isDeactivated(), this);
            GuestData guestData2 = this.guestData;
            Intrinsics.checkNotNull(guestData2);
            guestData2.isDeactivatedLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderTabFragment$$ExternalSyntheticLambda3
                public final void onChanged(Object obj) {
                    FinderTabFragment.onCreate$lambda$3(this.f$0, (Boolean) obj);
                }
            });
        } else {
            this.adapter = new FinderVenueAdapter(this);
        }
        Filter filter2 = this.filter;
        if (filter2 == null || !filter2.isActivity()) {
            return;
        }
        AuthenticationStatusViewModel authenticationStatusViewModel2 = (AuthenticationStatusViewModel) ViewModelProviders.of(this, getAuthenticationStatusViewModelFactory()).get(AuthenticationStatusViewModel.class);
        this.authenticationStatusViewModel = authenticationStatusViewModel2;
        if (authenticationStatusViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationStatusViewModel");
        } else {
            authenticationStatusViewModel = authenticationStatusViewModel2;
        }
        authenticationStatusViewModel.getGuestStateLiveData().observe(this, new FinderTabFragment$onCreate$4$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(FinderTabFragment finderTabFragment, boolean z) {
        if (((BaseFragment) finderTabFragment).wasPaused.booleanValue()) {
            finderTabFragment.resetWasPaused();
            if (z) {
                finderTabFragment.focusReseted = false;
                Filter filter = finderTabFragment.filter;
                Intrinsics.checkNotNull(filter);
                FinderVenueTabViewModel finderVenueTabViewModel = null;
                FinderActivityTabViewModel finderActivityTabViewModel = null;
                if (filter.isActivity()) {
                    FinderActivityTabViewModel finderActivityTabViewModel2 = finderTabFragment.finderActivityTabViewModel;
                    if (finderActivityTabViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("finderActivityTabViewModel");
                    } else {
                        finderActivityTabViewModel = finderActivityTabViewModel2;
                    }
                    finderActivityTabViewModel.refreshFocusPositionMediator();
                } else {
                    FinderVenueTabViewModel finderVenueTabViewModel2 = finderTabFragment.finderVenueTabViewModel;
                    if (finderVenueTabViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("finderVenueTabViewModel");
                    } else {
                        finderVenueTabViewModel = finderVenueTabViewModel2;
                    }
                    finderVenueTabViewModel.refreshFocusPositionMediator();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(FinderTabFragment finderTabFragment, int i) {
        finderTabFragment.moveToPosition(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(FinderTabFragment finderTabFragment, Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        finderTabFragment.clearAllCheckBoxes();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_finder_tab, container, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onViewCreated(View view, Bundle savedInstanceState) {
        LinearLayoutManager stickyHeadersLinearLayoutManager;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.filterContainer = view.findViewById(R$id.filter_container);
        updateFilterVisibility();
        this.filterResults = (TextView) view.findViewById(R$id.filter_results);
        TextView textView = (TextView) view.findViewById(R$id.filter_button);
        this.filterButton = textView;
        Intrinsics.checkNotNull(textView);
        textView.setOnClickListener(this.filterButtonClickListener);
        this.linearLayoutManager = new StickyHeadersLinearLayoutManager(getContext());
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.finder_tab_recycler);
        if (AccessibilityHelper.isAccessibilityEnabled()) {
            stickyHeadersLinearLayoutManager = new LinearLayoutManager(getContext());
        } else {
            stickyHeadersLinearLayoutManager = new StickyHeadersLinearLayoutManager(getContext());
        }
        this.linearLayoutManager = stickyHeadersLinearLayoutManager;
        recyclerViewFindViewById.setLayoutManager(stickyHeadersLinearLayoutManager);
        FinderVenueTabViewModel finderVenueTabViewModel = null;
        FinderActivityTabViewModel finderActivityTabViewModel = null;
        recyclerViewFindViewById.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerViewFindViewById.setAdapter(this.adapter);
        recyclerViewFindViewById.addItemDecoration(new BottomOffsetDecoration((int) getResources().getDimension(R$dimen.finder_recycler_view_bottom)));
        PrepareLaunchListener prepareLaunchListener = this.prepareLaunchListener;
        if (prepareLaunchListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prepareLaunchListener");
            prepareLaunchListener = null;
        }
        prepareLaunchListener.createLaunch(new ActivityResultObserver.IntentListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderTabFragment.onViewCreated.1
            public void onResult(ActivityResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                FinderTabFragment finderTabFragment = FinderTabFragment.this;
                Intent data = result.getData();
                Serializable serializableExtra = data != null ? data.getSerializableExtra("schedule-element") : null;
                finderTabFragment.scheduleElementToFavorite = serializableExtra instanceof ScheduleElement ? (ScheduleElement) serializableExtra : null;
                FinderTabFragment.this.validateScheduleOnAuthenticated(result.getResultCode());
            }
        });
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.di.DclAppComponentProvider");
        DclAppComponent dclAppComponent = ((DclAppComponentProvider) application).getDclAppComponent();
        Filter filter = this.filter;
        Intrinsics.checkNotNull(filter);
        if (filter.isActivity()) {
            Application application2 = requireActivity().getApplication();
            Filter filter2 = this.filter;
            DclOnBoardCommonsComponent dclOnBoardCommonsComponent = this.commonsComponent;
            if (dclOnBoardCommonsComponent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonsComponent");
                dclOnBoardCommonsComponent = null;
            }
            FinderActivityTabViewModel finderActivityTabViewModel2 = ViewModelProviders.of(this, new FinderActivityTabFactory(application2, filter2, dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper(), dclAppComponent.getFinderRepository())).get(FinderActivityTabViewModel.class);
            this.finderActivityTabViewModel = finderActivityTabViewModel2;
            if (finderActivityTabViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderActivityTabViewModel");
                finderActivityTabViewModel2 = null;
            }
            finderActivityTabViewModel2.getFavoriteProcessResultLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderTabFragment$$ExternalSyntheticLambda4
                public final void onChanged(Object obj) {
                    FinderTabFragment.onViewCreated$lambda$5(this.f$0, (Enum) obj);
                }
            });
            FinderActivityTabViewModel finderActivityTabViewModel3 = this.finderActivityTabViewModel;
            if (finderActivityTabViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderActivityTabViewModel");
                finderActivityTabViewModel3 = null;
            }
            finderActivityTabViewModel3.getScheduleListLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderTabFragment$$ExternalSyntheticLambda5
                public final void onChanged(Object obj) {
                    FinderTabFragment.onViewCreated$lambda$6(this.f$0, (List) obj);
                }
            });
            FinderActivityTabViewModel finderActivityTabViewModel4 = this.finderActivityTabViewModel;
            if (finderActivityTabViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderActivityTabViewModel");
                finderActivityTabViewModel4 = null;
            }
            finderActivityTabViewModel4.getFilterCountLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderTabFragment$$ExternalSyntheticLambda6
                public final void onChanged(Object obj) {
                    FinderTabFragment.onViewCreated$lambda$7(this.f$0, (Integer) obj);
                }
            });
            FinderActivityTabViewModel finderActivityTabViewModel5 = this.finderActivityTabViewModel;
            if (finderActivityTabViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderActivityTabViewModel");
            } else {
                finderActivityTabViewModel = finderActivityTabViewModel5;
            }
            MediatorLiveData<Integer> focusPositionMediator = finderActivityTabViewModel.getFocusPositionMediator();
            Observer<Integer> observer = this.focusPositionObservable;
            Intrinsics.checkNotNull(observer);
            focusPositionMediator.observe(this, observer);
            return;
        }
        FinderVenueTabViewModel finderVenueTabViewModel2 = ViewModelProviders.of(this, new FinderVenueTabFactory(requireActivity().getApplication(), this.filter, dclAppComponent.getFinderRepository())).get(FinderVenueTabViewModel.class);
        this.finderVenueTabViewModel = finderVenueTabViewModel2;
        if (finderVenueTabViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderVenueTabViewModel");
            finderVenueTabViewModel2 = null;
        }
        finderVenueTabViewModel2.getFinderVenueInfoLiveDataObservable().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderTabFragment$$ExternalSyntheticLambda7
            public final void onChanged(Object obj) {
                FinderTabFragment.onViewCreated$lambda$8(this.f$0, (List) obj);
            }
        });
        FinderVenueTabViewModel finderVenueTabViewModel3 = this.finderVenueTabViewModel;
        if (finderVenueTabViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderVenueTabViewModel");
        } else {
            finderVenueTabViewModel = finderVenueTabViewModel3;
        }
        MediatorLiveData<Integer> focusPositionMediator2 = finderVenueTabViewModel.getFocusPositionMediator();
        Observer<Integer> observer2 = this.focusPositionObservable;
        Intrinsics.checkNotNull(observer2);
        focusPositionMediator2.observe(this, observer2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5(FinderTabFragment finderTabFragment, Enum r1) {
        Intrinsics.checkNotNull(r1);
        finderTabFragment.onFavoriteStateChange(r1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6(FinderTabFragment finderTabFragment, List list) {
        Intrinsics.checkNotNull(list);
        finderTabFragment.setActivityScheduleList(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$7(FinderTabFragment finderTabFragment, Integer num) {
        Intrinsics.checkNotNull(num);
        finderTabFragment.setFilterTitle(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$8(FinderTabFragment finderTabFragment, List list) {
        Intrinsics.checkNotNull(list);
        finderTabFragment.setVenueList(list);
    }

    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*androidx.fragment.app.Fragment*/.onSaveInstanceState(outState);
        LinearLayoutManager linearLayoutManager = this.linearLayoutManager;
        outState.putParcelable("recyclerPosition", linearLayoutManager != null ? linearLayoutManager.onSaveInstanceState() : null);
        outState.putBoolean("contentRefreshFocus", this.focusReseted);
    }

    public void onViewStateRestored(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            this.recyclerSavedPosition = savedInstanceState.getParcelable("recyclerPosition");
            this.focusReseted = savedInstanceState.getBoolean("contentRefreshFocus");
        }
    }

    private final void setActivityScheduleList(List<? extends ScheduleElement> listOfActivities) {
        if (listOfActivities.isEmpty() && !FilterSession.getInstance().isFilterActive()) {
            hideFilter();
        } else {
            updateFilterVisibility();
        }
        setFilterResults(listOfActivities);
        MultiViewTypeAdapter multiViewTypeAdapter = this.adapter;
        Intrinsics.checkNotNull(multiViewTypeAdapter, "null cannot be cast to non-null type com.disney.cruise.disneycruise.adapters.FinderActivityAdapter");
        Filter filter = this.filter;
        Intrinsics.checkNotNull(filter);
        ((FinderActivityAdapter) multiViewTypeAdapter).setItems(listOfActivities, filter);
    }

    private final void setVenueList(List<? extends FinderVenueInfo> listOfVenues) {
        MultiViewTypeAdapter multiViewTypeAdapter = this.adapter;
        Intrinsics.checkNotNull(multiViewTypeAdapter, "null cannot be cast to non-null type com.disney.cruise.disneycruise.adapters.FinderVenueAdapter");
        Filter filter = this.filter;
        Intrinsics.checkNotNull(filter);
        ((FinderVenueAdapter) multiViewTypeAdapter).setItems(listOfVenues, filter);
    }

    private final void setFilterResults(List<?> list) {
        TextView textView = this.filterResults;
        Intrinsics.checkNotNull(textView);
        textView.setText(getResources().getQuantityString(R$plurals.finder_filter_activities_plural, list.size(), Integer.valueOf(list.size())));
    }

    private final void clearAllCheckBoxes() {
        MultiViewTypeAdapter multiViewTypeAdapter = this.adapter;
        Intrinsics.checkNotNull(multiViewTypeAdapter, "null cannot be cast to non-null type com.disney.cruise.disneycruise.adapters.FinderActivityAdapter");
        ((FinderActivityAdapter) multiViewTypeAdapter).clearAllCheckBoxes();
    }

    private final void hideFilter() {
        View view = this.filterContainer;
        Intrinsics.checkNotNull(view);
        view.setVisibility(8);
    }

    private final void updateFilterVisibility() {
        Filter filter = this.filter;
        Intrinsics.checkNotNull(filter);
        String id = filter.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        if (id.contentEquals("onboard-fun;type=filter")) {
            View view = this.filterContainer;
            Intrinsics.checkNotNull(view);
            view.setVisibility(0);
        } else {
            View view2 = this.filterContainer;
            Intrinsics.checkNotNull(view2);
            view2.setVisibility(8);
        }
    }

    private final void showDeactivatedMinorDialog() {
        CompoundButton compoundButton = this.checkBoxClicked;
        if (compoundButton != null) {
            compoundButton.setClickable(true);
        }
        DeactivatedMinorDialog.show(getContext());
    }

    private final void onFavoriteError() {
        CompoundButton compoundButton = this.checkBoxClicked;
        if (compoundButton != null) {
            compoundButton.setClickable(true);
            compoundButton.toggle();
        }
    }

    private final void setFilterTitle(int selectedFilterCount) {
        if (selectedFilterCount <= 0) {
            TextView textView = this.filterButton;
            Intrinsics.checkNotNull(textView);
            textView.setText(getString(R$string.finder_filter_title));
            TextView textView2 = this.filterButton;
            Intrinsics.checkNotNull(textView2);
            textView2.setContentDescription(getString(R$string.finder_filter_title));
            return;
        }
        TextView textView3 = this.filterButton;
        Intrinsics.checkNotNull(textView3);
        textView3.setText(getResources().getQuantityString(R$plurals.finder_filter_title_count, selectedFilterCount, Integer.valueOf(selectedFilterCount)));
        TextView textView4 = this.filterButton;
        Intrinsics.checkNotNull(textView4);
        textView4.setContentDescription(getResources().getQuantityString(R$plurals.finder_filter_title_count_accessibility, selectedFilterCount, Integer.valueOf(selectedFilterCount)));
    }

    private final void moveToPosition(Integer position) {
        if (!this.focusReseted) {
            LinearLayoutManager linearLayoutManager = this.linearLayoutManager;
            Intrinsics.checkNotNull(linearLayoutManager);
            Intrinsics.checkNotNull(position);
            linearLayoutManager.scrollToPositionWithOffset(position.intValue(), 0);
            this.focusReseted = true;
            return;
        }
        if (this.recyclerSavedPosition != null) {
            LinearLayoutManager linearLayoutManager2 = this.linearLayoutManager;
            Intrinsics.checkNotNull(linearLayoutManager2);
            linearLayoutManager2.onRestoreInstanceState(this.recyclerSavedPosition);
            this.recyclerSavedPosition = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startFilterScreen() {
        Bundle bundle = new Bundle();
        Filter filter = this.filter;
        Intrinsics.checkNotNull(filter);
        bundle.putStringArrayList("finderTabTypes", new ArrayList<>(filter.getRules().getTypes()));
        Intent intent = new Intent((Context) getActivity(), (Class<?>) FinderFilterActivity.class);
        intent.putExtras(bundle);
        startSecondLevelActivityForResult(intent, 200);
        FinderActivityTabViewModel finderActivityTabViewModel = this.finderActivityTabViewModel;
        FinderMetricsAnalytics finderMetricsAnalytics = null;
        if (finderActivityTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderActivityTabViewModel");
            finderActivityTabViewModel = null;
        }
        Filter filter2 = this.filter;
        Intrinsics.checkNotNull(filter2);
        finderActivityTabViewModel.trackFiltersOpenedAction(filter2.getName());
        FinderMetricsAnalytics finderMetricsAnalytics2 = this.finderMetricsAnalytics;
        if (finderMetricsAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderMetricsAnalytics");
        } else {
            finderMetricsAnalytics = finderMetricsAnalytics2;
        }
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Filter filter3 = this.filter;
        Intrinsics.checkNotNull(filter3);
        String name = filter3.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        finderMetricsAnalytics.trackFiltersOpenedAction(str, name);
    }

    private final void onFavoriteStateChange(Enum<?> state) {
        if (state == FinderActivityTabViewModel.State.FAVORITE_ERROR) {
            onFavoriteError();
        } else if (state == FinderActivityTabViewModel.State.FAVORITE_SUCCESS) {
            onFavoriteSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGuestStateChanged(Enum<?> state) {
        if (state == AuthenticationStatusViewModel.UserAuthenticationState.MINOR_DEACTIVATED) {
            showDeactivatedMinorDialog();
            onFavoriteError();
            return;
        }
        if (state == AuthenticationStatusViewModel.UserAuthenticationState.USER_NOT_AUTHENTICATED) {
            authenticateAndFavorite();
            return;
        }
        if (state != AuthenticationStatusViewModel.UserAuthenticationState.USER_AUTHENTICATED || this.checkBoxClicked == null || this.scheduleElementToFavorite == null) {
            return;
        }
        FinderActivityTabViewModel finderActivityTabViewModel = this.finderActivityTabViewModel;
        if (finderActivityTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderActivityTabViewModel");
            finderActivityTabViewModel = null;
        }
        CompoundButton compoundButton = this.checkBoxClicked;
        Intrinsics.checkNotNull(compoundButton);
        boolean zIsChecked = compoundButton.isChecked();
        ScheduleElement scheduleElement = this.scheduleElementToFavorite;
        Intrinsics.checkNotNull(scheduleElement);
        finderActivityTabViewModel.favoriteIfNeeded(zIsChecked, scheduleElement);
    }

    private final void authenticateAndFavorite() {
        CompoundButton compoundButton = this.checkBoxClicked;
        if (compoundButton != null) {
            compoundButton.setClickable(true);
        }
        Intent intent = new Intent((Context) getActivity(), (Class<?>) AuthenticationActivity.class);
        intent.putExtra("schedule-element", this.scheduleElementToFavorite);
        intent.putExtra("level2Flag", true);
        startSecondLevelActivityForResult(intent, 100);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100) {
            Serializable serializableExtra = data != null ? data.getSerializableExtra("schedule-element") : null;
            this.scheduleElementToFavorite = serializableExtra instanceof ScheduleElement ? (ScheduleElement) serializableExtra : null;
            validateScheduleOnAuthenticated(resultCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateScheduleOnAuthenticated(int resultCode) {
        ScheduleElement scheduleElement = this.scheduleElementToFavorite;
        if (scheduleElement != null) {
            FinderActivityTabViewModel finderActivityTabViewModel = this.finderActivityTabViewModel;
            if (finderActivityTabViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderActivityTabViewModel");
                finderActivityTabViewModel = null;
            }
            finderActivityTabViewModel.onAuthenticateActivityResult(resultCode == -1, scheduleElement);
        }
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.FinderScheduleDelegate.OnInteractionListener
    public void onFavoriteCheckedChange(CompoundButton checkbox, ScheduleElement scheduleElement) {
        Intrinsics.checkNotNullParameter(checkbox, "checkbox");
        Intrinsics.checkNotNullParameter(scheduleElement, "scheduleElement");
        this.checkBoxClicked = checkbox;
        this.scheduleElementToFavorite = scheduleElement;
        if (scheduleElement.getEndDate().before(OnBoardDateUtils.getCurrentDate())) {
            MultiViewTypeAdapter multiViewTypeAdapter = this.adapter;
            Intrinsics.checkNotNull(multiViewTypeAdapter);
            multiViewTypeAdapter.notifyDataSetChanged();
            showServiceErrorBanner(R$string.finder_activity_lapsed_toast_message);
        } else {
            CompoundButton compoundButton = this.checkBoxClicked;
            if (compoundButton != null) {
                compoundButton.setClickable(false);
            }
            AuthenticationStatusViewModel authenticationStatusViewModel = this.authenticationStatusViewModel;
            if (authenticationStatusViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authenticationStatusViewModel");
                authenticationStatusViewModel = null;
            }
            authenticationStatusViewModel.refreshGuestState();
        }
        AuthenticationStatusViewModel authenticationStatusViewModel2 = this.authenticationStatusViewModel;
        if (authenticationStatusViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationStatusViewModel");
            authenticationStatusViewModel2 = null;
        }
        if (authenticationStatusViewModel2.getGuestStateLiveData().getValue() == AuthenticationStatusViewModel.UserAuthenticationState.USER_NOT_AUTHENTICATED) {
            ((DclFragment) this).foundationListener.stepToTheRight(FinderFragment.INSTANCE.newInstance(null, false, this.scheduleElementToFavorite));
        }
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.FinderScheduleDelegate.OnInteractionListener
    public void onScheduleElementClicked(ScheduleElement scheduleElement) {
        Intrinsics.checkNotNullParameter(scheduleElement, "scheduleElement");
        Bundle bundle = new Bundle();
        Filter filter = this.filter;
        Intrinsics.checkNotNull(filter);
        bundle.putSerializable("finderListItemInfo", new FinderListItemInfo(scheduleElement, filter.getName()));
        DclFoundationActivityType dclFoundationActivityType = ((DclFragment) this).foundationListener;
        FinderDetailsFragment finderDetailsFragmentNewInstance = FinderDetailsFragment.newInstance(bundle);
        Intrinsics.checkNotNullExpressionValue(finderDetailsFragmentNewInstance, "newInstance(...)");
        dclFoundationActivityType.stepToTheRight(finderDetailsFragmentNewInstance);
        FinderActivityTabViewModel finderActivityTabViewModel = this.finderActivityTabViewModel;
        FinderMetricsAnalytics finderMetricsAnalytics = null;
        if (finderActivityTabViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderActivityTabViewModel");
            finderActivityTabViewModel = null;
        }
        Filter filter2 = this.filter;
        Intrinsics.checkNotNull(filter2);
        finderActivityTabViewModel.trackScheduleElementSelectedAction(scheduleElement, filter2.getName());
        FinderMetricsAnalytics finderMetricsAnalytics2 = this.finderMetricsAnalytics;
        if (finderMetricsAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderMetricsAnalytics");
        } else {
            finderMetricsAnalytics = finderMetricsAnalytics2;
        }
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Filter filter3 = this.filter;
        Intrinsics.checkNotNull(filter3);
        String name = filter3.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        finderMetricsAnalytics.trackScheduleElementSelectedAction(str, scheduleElement, name);
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.FinderVenueElementDelegate.OnFinderVenueClickListener
    public void onFinderVenueClicked(FinderVenueInfo finderVenueInfo) {
        Intrinsics.checkNotNullParameter(finderVenueInfo, "finderVenueInfo");
        if (shouldOpenNewFutureCruiseLandingPage(finderVenueInfo)) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("finderListItemInfo", new FinderListItemInfo(finderVenueInfo, (String) null));
            DclFoundationActivityType dclFoundationActivityType = ((DclFragment) this).foundationListener;
            VacationPlanningFragment vacationPlanningFragmentNewInstance = VacationPlanningFragment.newInstance(bundle);
            Intrinsics.checkNotNullExpressionValue(vacationPlanningFragmentNewInstance, "newInstance(...)");
            dclFoundationActivityType.stepToTheRight(vacationPlanningFragmentNewInstance);
            return;
        }
        Bundle bundle2 = new Bundle();
        Filter filter = this.filter;
        Intrinsics.checkNotNull(filter);
        bundle2.putSerializable("finderListItemInfo", new FinderListItemInfo(finderVenueInfo, filter.getName()));
        DclFoundationActivityType dclFoundationActivityType2 = ((DclFragment) this).foundationListener;
        FinderDetailsFragment finderDetailsFragmentNewInstance = FinderDetailsFragment.newInstance(bundle2);
        Intrinsics.checkNotNullExpressionValue(finderDetailsFragmentNewInstance, "newInstance(...)");
        dclFoundationActivityType2.stepToTheRight(finderDetailsFragmentNewInstance);
    }

    private final boolean shouldOpenNewFutureCruiseLandingPage(FinderVenueInfo finderVenueInfo) {
        return VenueUtils.isVacationPlanningDeskVenue(finderVenueInfo.getVenueId()) && !TextUtils.isEmpty(RemoteConfig.getInstance().getFutureCruiseLandingPageMinVersion()) && VersionUtil.compareVersion("5.53.0", RemoteConfig.getInstance().getFutureCruiseLandingPageMinVersion()) <= 0 && RemoteConfig.getInstance().isFutureCruiseLandingPageEnabled();
    }

    public void setUserVisibleHint(boolean isVisibleToUser) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(isVisibleToUser);
        MultiViewTypeAdapter multiViewTypeAdapter = this.adapter;
        if (multiViewTypeAdapter != null) {
            Intrinsics.checkNotNull(multiViewTypeAdapter);
            if (multiViewTypeAdapter.getItemCount() > 0) {
                Filter filter = this.filter;
                Intrinsics.checkNotNull(filter);
                if (filter.isActivity()) {
                    MultiViewTypeAdapter multiViewTypeAdapter2 = this.adapter;
                    Intrinsics.checkNotNull(multiViewTypeAdapter2);
                    multiViewTypeAdapter2.notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
        if (!(context instanceof DclFoundationBaseActivity)) {
            throw new RuntimeException("Foundation fragments need to implement DclFoundationBaseActivity");
        }
        if (context instanceof PrepareLaunchListener) {
            this.prepareLaunchListener = (PrepareLaunchListener) context;
            return;
        }
        throw new RuntimeException("FinderTabFragment need to implement PrepareLaunchListener");
    }

    /* JADX INFO: compiled from: FinderTabFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/FinderTabFragment$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "ARGS_KEY_RECYCLER_POSITION", "ARGS_KEY_FILTER", "ID_ONBOARD_FUN", "ARGS_CONTENT_REFRESH_FOCUS", "ARGS_KEY_SCHEDULE_ELEMENT", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/FinderTabFragment;", C4Replicator.REPLICATOR_OPTION_FILTER, "Lcom/disney/cruise/disneycruise/model/Filter;", "scheduleElement", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FinderTabFragment newInstance(Filter filter, ScheduleElement scheduleElement) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("schedule-element", scheduleElement);
            bundle.putSerializable("finder_filter", filter);
            FinderTabFragment finderTabFragment = new FinderTabFragment();
            finderTabFragment.setArguments(bundle);
            return finderTabFragment;
        }
    }
}
