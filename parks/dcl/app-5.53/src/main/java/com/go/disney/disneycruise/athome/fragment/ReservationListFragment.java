package com.go.disney.disneycruise.athome.fragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.OneTimeWorkRequest;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.support.widget.CircleImageView;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity;
import com.go.disney.disneycruise.athome.activity.UserProfileActivity;
import com.go.disney.disneycruise.athome.adapter.ReservationListAdapter;
import com.go.disney.disneycruise.athome.data.AnalyticsModel;
import com.go.disney.disneycruise.athome.manager.GuestJourneyListener;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.ContentLoadingDialogBuilder;
import com.go.disney.disneycruise.athome.utils.CustomLinearLayoutManager;
import com.go.disney.disneycruise.athome.utils.DCLPresentationDelegate;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import com.go.disney.disneycruise.athome.utils.UserReservations;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticWorker;
import com.go.disney.disneycruise.util.AtHomeStateEngine;
import com.go.disney.disneycruise.util.VersionUtil;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.squareup.picasso.Picasso;
import java.util.Arrays;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ReservationListFragment extends AtHomeBaseFragment implements AtHomeBaseFragment.ReservationListAPIListener {
    private static final String KEY_LIST_STATE = "KEY_LIST_STATE";
    private static final String KEY_OVERALL_VERTICAL_SCROLL = "KEY_OVERALL_VERTICAL_SCROLL";
    public static final String TAG = "reservation_list_fragment";
    private ParkAppConfiguration appConfiguration;
    private View background;

    @Inject
    DCLPresentationDelegate dclPresentationDelegate;
    private View footerImage;
    private View gjeLayoutError;
    private GuestJourneyListener guestJourneyListener;
    private LottieAnimationView guestJourneyLoader;
    private Toolbar headerToolbar;
    private CircleImageView imgAvatar;
    private View layoutAvatar;
    private View layoutError;
    private ContentLoadingDialog loadingDialog;
    private OnAvoidCheckHighTrustCalled onAvoidCheckHighTrustCalled;
    private Parcelable recyclerViewState;
    private boolean refreshUI;
    private ReservationListAdapter reservationListAdapter;
    private ReservationDataClass reservationResponse;
    private View rootLayout;
    public RecyclerView rvReservations;
    private String swidId;
    private Boolean vendomaticCalled = Boolean.FALSE;
    private BroadcastReceiver vendomaticReceiver = new BroadcastReceiver() { // from class: com.go.disney.disneycruise.athome.fragment.ReservationListFragment.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getBooleanExtra(VendomaticWorker.VENDOMATIC_FETCH_EXECUTED, false)) {
                ReservationListFragment reservationListFragment = ReservationListFragment.this;
                reservationListFragment.makeReservationListAPIRequest(reservationListFragment.swidId);
            }
        }
    };
    private boolean isFooterImageAdded = false;
    private final ViewTreeObserver.OnGlobalLayoutListener rvReservationListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.go.disney.disneycruise.athome.fragment.ReservationListFragment.2
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ReservationListFragment.this.isFooterImageAdded || ReservationListFragment.this.rvReservations.getVisibility() != 0 || ReservationListFragment.this.rvReservations.computeVerticalScrollExtent() <= 0 || ReservationListFragment.this.footerImage.getHeight() <= 0) {
                return;
            }
            if (ReservationListFragment.this.rootLayout.getHeight() - ReservationListFragment.this.rvReservations.computeVerticalScrollExtent() >= ReservationListFragment.this.footerImage.getHeight()) {
                ReservationListFragment.this.footerImage.setVisibility(0);
            } else {
                ReservationListFragment.this.footerImage.setVisibility(4);
                ReservationListFragment.this.reservationListAdapter.addFooterImage();
            }
            ReservationListFragment.this.isFooterImageAdded = true;
        }
    };

    public interface OnAvoidCheckHighTrustCalled {
        void onAvoidCheckHighTrust(boolean highTrustCheck);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected boolean autoUpdate() {
        return true;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public void setRefreshingUI(boolean refresh) {
        this.refreshUI = refresh;
    }

    public static ReservationListFragment newInstance(String swidId) {
        Bundle bundle = new Bundle();
        bundle.putString(Constants.SWID_ID, swidId);
        ReservationListFragment reservationListFragment = new ReservationListFragment();
        reservationListFragment.setArguments(bundle);
        return reservationListFragment;
    }

    public static FragmentNavigationEntry getNavigationEntry(String swidId) {
        return new FragmentNavigationEntry.Builder(newInstance(swidId)).withContainerId(R.id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(com.disney.wdpro.R.anim.slide_in_from_left, com.disney.wdpro.R.anim.slide_out_to_right, com.disney.wdpro.R.anim.slide_in_from_right, com.disney.wdpro.R.anim.slide_out_to_left)).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onAttach(Context context) {
        this.onAvoidCheckHighTrustCalled = (OnAvoidCheckHighTrustCalled) context;
        super.onAttach(context);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        trackState(null);
    }

    private void trackState(ReservationDataClass reservationDataClass) {
        if (this.atHomeAnalytics.getPageVariant() == null || this.atHomeAnalytics.getPageVariant().length() <= 0) {
            return;
        }
        if (AnalyticsConstants.NO_RESERVATION_PAGE_VARIANT != this.atHomeAnalytics.getPageVariant()) {
            if (reservationDataClass != null) {
                AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.atHomeAnalytics.createMultiReservationBaseAnalytics(reservationDataClass).addContextData(AnalyticsConstants.ENTITY_TYPE, AnalyticsConstants.RESERVATION_LIST);
                AtHomeAnalytics atHomeAnalytics = this.atHomeAnalytics;
                analyticsBuilderAddContextData.addContextData(atHomeAnalytics.createPageVariantContext(atHomeAnalytics.getPageVariant())).trackState(AnalyticsConstants.RESERVATION_LIST_STATE);
                return;
            }
            return;
        }
        if (reservationDataClass != null && reservationDataClass.getPastVoyageItems() != null && !reservationDataClass.getPastVoyageItems().isEmpty()) {
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData2 = this.atHomeAnalytics.createMultiReservationBaseAnalytics(reservationDataClass).addContextData(AnalyticsConstants.ENTITY_TYPE, AnalyticsConstants.RESERVATION_LIST);
            AtHomeAnalytics atHomeAnalytics2 = this.atHomeAnalytics;
            analyticsBuilderAddContextData2.addContextData(atHomeAnalytics2.createPageVariantContext(atHomeAnalytics2.getPageVariant())).trackState(AnalyticsConstants.RESERVATION_LIST_STATE);
        } else {
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData3 = this.atHomeAnalytics.createBasicAnalytics().addContextData(AnalyticsConstants.ENTITY_TYPE, AnalyticsConstants.RESERVATION_LIST);
            AtHomeAnalytics atHomeAnalytics3 = this.atHomeAnalytics;
            analyticsBuilderAddContextData3.addContextData(atHomeAnalytics3.createPageVariantContext(atHomeAnalytics3.getPageVariant())).trackState(AnalyticsConstants.RESERVATION_LIST_STATE);
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((AtHomeComponentProvider) requireActivity().getApplication()).getAtHomeComponent().inject(this);
        if (savedInstanceState != null) {
            this.recyclerViewState = savedInstanceState.getParcelable(KEY_LIST_STATE);
        }
        this.reservationListAdapter = new ReservationListAdapter(this.atHomeAnalytics);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_reservation_list, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.rootLayout = view.findViewById(R.id.stateroom_nested_Layout);
        this.layoutAvatar = view.findViewById(R.id.layoutAvatar);
        this.imgAvatar = view.findViewById(R.id.imgAvatar);
        this.swidId = getArguments().getString(Constants.SWID_ID);
        this.rvReservations = view.findViewById(R.id.reservationList);
        this.layoutError = view.findViewById(R.id.error_layout);
        this.headerToolbar = view.findViewById(R.id.header_toolbar);
        this.background = view.findViewById(R.id.background_reservation_selector);
        this.footerImage = view.findViewById(R.id.reservation_image);
        this.gjeLayoutError = view.findViewById(R.id.gje_error_layout);
        this.guestJourneyLoader = view.findViewById(R.id.mickey_loader);
        this.appConfiguration = getDclCommonsComponent().provideApplicationConfiguration();
        this.guestJourneyListener = (GuestJourneyListener) requireContext();
        this.dclPresentationDelegate.setViewModel(getReservationViewModel());
        this.dclPresentationDelegate.setLiveData(getReservationViewModel().getReservationsData());
        this.dclPresentationDelegate.setReservationListFragment(this);
        fetchAvatarImage();
        setAvatarViewContentDescription();
        setupReservationsList();
        this.layoutAvatar.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.ReservationListFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$0(view2);
            }
        });
        if (getReservationViewModel().isGJEEnabled()) {
            this.background.setVisibility(0);
            this.headerToolbar.setVisibility(0);
            this.footerImage.setVisibility(0);
        }
        this.rvReservations.setVisibility(0);
        AtHomeStateEngine atHomeStateEngine = this.atHomeGuestData.getAtHomeStateEngine();
        Objects.requireNonNull(atHomeStateEngine);
        if (atHomeStateEngine.getState().equals("Post-Voyage")) {
            return;
        }
        this.atHomeAnalytics.setVoyageAttributes("N/A", "N/A");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        if (getReservationViewModel().get_reservationsServiceExecuting() || !getReservationViewModel().get_isReservationServicesAlreadyExecuted() || this.layoutAvatar.getAlpha() <= 0.0f) {
            return;
        }
        if (getReservationViewModel().isGJEEnabled()) {
            getReservationViewModel().trackProfileIcon();
        } else {
            this.atHomeAnalytics.createBasicAnalytics().addContextData(AnalyticsConstants.DASHBOARD_LINK_CATEGORY_CONTEXT).trackAction("profile");
        }
        navigateToUserProfile();
    }

    private void setFooterReservationSelectorImage() {
        this.rvReservations.getViewTreeObserver().addOnGlobalLayoutListener(this.rvReservationListener);
    }

    private void navigateToUserProfile() {
        IntentNavigationEntry.Builder builder = getNavigator().to(UserProfileActivity.createIntent(requireActivity()));
        int i = com.disney.wdpro.R.anim.do_nothing;
        builder.withAnimations(new NavigationEntry.CustomAnimations(i, i)).singleTop().navigate();
    }

    private void setupReservationsList() {
        this.atHomeGuestData.resetAtHomeStateEngine();
        this.rvReservations.setLayoutManager(new CustomLinearLayoutManager(getActivity(), 1, false));
        this.rvReservations.setAdapter(this.reservationListAdapter);
        setupAvatarFadeInOutBehavior();
        getReservationViewModel().getReservationsData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.ReservationListFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                this.f$0.lambda$setupReservationsList$1((ReservationDataClass) obj);
            }
        });
        if (this.rvReservations.getLayoutManager() != null) {
            this.rvReservations.getLayoutManager().onRestoreInstanceState(this.recyclerViewState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupReservationsList$1(ReservationDataClass reservationDataClass) {
        if (!this.refreshUI) {
            this.reservationResponse = reservationDataClass;
            validateRequiredFieldsAndShow(reservationDataClass);
        } else {
            this.refreshUI = false;
            makeReservationListAPIRequest(this.swidId);
        }
    }

    private void setupAvatarFadeInOutBehavior() {
        this.rvReservations.clearOnScrollListeners();
        this.rvReservations.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.go.disney.disneycruise.athome.fragment.ReservationListFragment.3
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                ReservationListFragment reservationListFragment = ReservationListFragment.this;
                ReservationListFragment.this.layoutAvatar.setAlpha(reservationListFragment.calculateVisibilityPercentage(recyclerView, reservationListFragment.layoutAvatar));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float calculateVisibilityPercentage(RecyclerView recyclerView, View itemView) {
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        int height = itemView.getHeight();
        if (iComputeVerticalScrollOffset <= 0) {
            return 1.0f;
        }
        if (iComputeVerticalScrollOffset >= height) {
            return 0.0f;
        }
        return 1.0f - (iComputeVerticalScrollOffset / height);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        if (isUpgradeRequired()) {
            showKillSwitchAlert();
        }
        LocalBroadcastManager.getInstance(requireContext()).registerReceiver(this.vendomaticReceiver, new IntentFilter(VendomaticWorker.VENDOMATIC_FETCH_EXECUTED));
        if (!this.vendomaticCalled.booleanValue()) {
            this.workManager.enqueue(OneTimeWorkRequest.from(VendomaticWorker.class));
            getReservationViewModel().showProgressDialog();
            this.vendomaticCalled = Boolean.TRUE;
        } else if ((getReservationViewModel().getErrorMsg().getValue() != null && !getIsServiceErrorBannerShowing()) || this.dclPresentationDelegate.getShouldLoading()) {
            makeReservationListAPIRequest(this.swidId);
        }
        if (UserReservations.getInstance().hasReservationCallFailed() && !getIsServiceErrorBannerShowing()) {
            displayErrorScreen();
        }
        getReservationViewModel().setNoSelectedReservations();
        this.atHomeAnalytics.setMultipleReservationIds();
    }

    private boolean isUpgradeRequired() {
        return VersionUtil.compareVersion(this.appConfiguration.getAppVersionName(), getDclCommonsComponent().provideGtmConfig().getAppMinSupportedVersionName()) == 1;
    }

    private void showKillSwitchAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        builder.setCancelable(false);
        builder.setTitle(R.string.kill_switch_alert_title);
        builder.setMessage(R.string.kill_switch_alert_body_message);
        builder.setPositiveButton(R.string.kill_switch_alert_cta, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.ReservationListFragment$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showKillSwitchAlert$2(dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showKillSwitchAlert$2(DialogInterface dialogInterface, int i) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(getDclCommonsComponent().provideGtmConfig().getAppPlayStoreUrl())));
    }

    private void sendReservationListAnalyticsData() {
        getReservationViewModel().trackAtHomeUserSettingsAnalytics(this.atHomeAnalytics, getBatteryLevel(), AnalyticsModel.getAffiliationList(), this.reservationResponse);
    }

    private int getBatteryLevel() {
        return ((BatteryManager) requireContext().getSystemService("batterymanager")).getIntProperty(4);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onPause() {
        super.onPause();
        if (getReservationViewModel().isGJEEnabled()) {
            this.isFooterImageAdded = false;
            this.rvReservations.getViewTreeObserver().removeOnGlobalLayoutListener(this.rvReservationListener);
        }
        LocalBroadcastManager.getInstance(requireContext()).unregisterReceiver(this.vendomaticReceiver);
    }

    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        RecyclerView recyclerView = this.rvReservations;
        if (recyclerView == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        outState.putParcelable(KEY_LIST_STATE, this.rvReservations.getLayoutManager().onSaveInstanceState());
    }

    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            this.recyclerViewState = savedInstanceState.getParcelable(KEY_LIST_STATE);
        }
    }

    private void fetchAvatarImage() {
        UserData userData = this.atHomeGuestData.getUserData();
        if (userData != null && userData.getAvatar() != null) {
            Picasso.get().load(TextUtils.isEmpty(userData.getAvatar().getImageAvatar()) ? null : userData.getAvatar().getImageAvatar()).placeholder(com.disney.wdpro.R.drawable.default_avatar_square).into(this.imgAvatar);
        } else {
            Picasso.get().load(com.disney.wdpro.R.drawable.default_avatar_square).into(this.imgAvatar);
        }
    }

    private void setAvatarViewContentDescription() {
        this.layoutAvatar.setContentDescription(getString(R.string.accessibility_my_account));
    }

    public void makeReservationListAPIRequest(String swidId) {
        Constants.lastVisibleValue = 2.0f;
        requireActivity().runOnUiThread(new Runnable() { // from class: com.go.disney.disneycruise.athome.fragment.ReservationListFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$makeReservationListAPIRequest$3();
            }
        });
        hideErrorBanner();
        getReservationViewModel().makeReservationsListAPIRequest(swidId);
        if (swidId.equals(this.swidId)) {
            return;
        }
        this.swidId = swidId;
        getArguments().putString(Constants.SWID_ID, swidId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$makeReservationListAPIRequest$3() {
        this.layoutError.setVisibility(8);
        this.gjeLayoutError.setVisibility(8);
        this.rvReservations.setVisibility(8);
        if (getReservationViewModel().isGJEEnabled()) {
            this.footerImage.setVisibility(0);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onStop() {
        super.onStop();
        Constants.stateRoomLastVisibleValue = 3.0f;
        Constants.initialReservationCall = true;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        super.onErrorBannerRetry();
        this.atHomeAnalytics.createBasicAnalytics().addContextData(AnalyticsConstants.RESERVATION_LIST_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.ERROR_REFRESH_ACTION);
        this.layoutError.setVisibility(8);
        this.gjeLayoutError.setVisibility(8);
        this.reservationResponse = null;
        if (requireActivity() instanceof AtHomeFoundationBaseActivity) {
            requireActivity().performHighTrustCheck(new Function0() { // from class: com.go.disney.disneycruise.athome.fragment.ReservationListFragment$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return this.f$0.lambda$onErrorBannerRetry$4();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onErrorBannerRetry$4() {
        makeReservationListAPIRequest(this.swidId);
        return null;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment.ReservationListAPIListener
    public void progressDialog(boolean show) {
        if (getReservationViewModel().isGJEEnabled()) {
            guestJourneyLoader(show);
        } else {
            atHomeLoader(show);
        }
    }

    private void guestJourneyLoader(boolean show) {
        if ((show && this.guestJourneyLoader.getVisibility() == 8) || this.dclPresentationDelegate.getShouldLoading()) {
            this.guestJourneyLoader.setVisibility(0);
            this.footerImage.setVisibility(0);
        }
        if ((!show && this.guestJourneyLoader.getVisibility() == 0) || this.dclPresentationDelegate.getIsPendingMessage() || this.dclPresentationDelegate.getIsPendingError()) {
            this.guestJourneyLoader.setVisibility(8);
        }
    }

    private void atHomeLoader(boolean show) {
        if (this.loadingDialog == null) {
            this.loadingDialog = new ContentLoadingDialogBuilder(getContext()).setSpinnerColor(com.disney.wdpro.R.color.white).setMessage(R.string.loading_reservation_list).setTextColor(com.disney.wdpro.R.color.white).setTransparent().setCancelable(false).create();
        }
        if ((show && !this.loadingDialog.isShowing()) || this.dclPresentationDelegate.getShouldLoading()) {
            this.loadingDialog.show();
        }
        if ((!show && this.loadingDialog.isShowing()) || this.dclPresentationDelegate.getIsPendingMessage() || this.dclPresentationDelegate.getIsPendingError()) {
            this.loadingDialog.instantDismiss();
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment.ReservationListAPIListener
    public void reservationResponseSuccess(ReservationDataClass reservationResponse) {
        this.reservationResponse = reservationResponse;
        Constants.initialReservationCall = false;
        this.onAvoidCheckHighTrustCalled.onAvoidCheckHighTrust(false);
        this.atHomeAnalytics.setMultipleReservationIds();
        this.dclPresentationDelegate.setShouldLoading(false);
        if (reservationResponse == null || reservationResponse.getItems() == null) {
            return;
        }
        this.atHomeAnalytics.setPageVariant(ReservationUtils.calculatePageVariant(reservationResponse.getItems()));
        trackState(reservationResponse);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment.ReservationListAPIListener
    public void reservationResponseError(String msg) {
        this.dclPresentationDelegate.setShouldLoading(false);
        this.dclPresentationDelegate.setPendingError(true);
        if (this.dclPresentationDelegate.getIsPendingError()) {
            return;
        }
        displayErrorScreen();
    }

    public void displayErrorScreen() {
        String string;
        String string2;
        this.rvReservations.setVisibility(8);
        if (Constants.backClicked) {
            return;
        }
        if (getReservationViewModel().isGJEEnabled()) {
            this.gjeLayoutError.setVisibility(0);
            this.layoutError.setVisibility(8);
        } else {
            this.layoutError.setVisibility(0);
            this.gjeLayoutError.setVisibility(8);
        }
        if (!this.dclPresentationDelegate.getIsPendingMessage()) {
            onErrorWithRetry(getString(R.string.error_title_reservation_list), getString(R.string.error_body_reservation_list));
        } else {
            this.dclPresentationDelegate.setPendingError(true);
        }
        if (this.bannerHelper.getErrorBanner() != null) {
            string = ((TextView) this.bannerHelper.getErrorBanner().getView().findViewById(com.disney.wdpro.R.id.banner_title)).getText().toString();
            string2 = ((TextView) this.bannerHelper.getErrorBanner().getView().findViewById(com.disney.wdpro.R.id.banner_message)).getText().toString();
        } else {
            string = null;
            string2 = null;
        }
        this.atHomeAnalytics.createBasicAnalytics().addContextData("alert.message", string2).addContextData("alert.title", string).trackAction(AnalyticsConstants.USER_ALERT_ACTION);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void refreshUIData() {
        if (getIsServiceErrorBannerShowing()) {
            loadReservations();
        }
        hideErrorBanner();
    }

    private void loadReservations() {
        this.layoutError.setVisibility(8);
        this.rvReservations.setVisibility(8);
        getReservationViewModel().loadReservations();
    }

    private void validateRequiredFieldsAndShow(ReservationDataClass reservationResponse) {
        if (ReservationUtils.getIfRequiredFieldsValid(reservationResponse.getItems(), Arrays.asList(reservationResponse.getProfiles()), this.atHomeAnalytics)) {
            displayReservationList(reservationResponse);
        } else {
            displayErrorScreen();
        }
    }

    private void displayReservationList(ReservationDataClass reservationResponse) {
        this.layoutError.setVisibility(8);
        this.gjeLayoutError.setVisibility(8);
        this.rvReservations.setVisibility(0);
        if (getReservationViewModel().isGJEEnabled()) {
            if (reservationResponse.getItems().isEmpty() && reservationResponse.getPastVoyageItems().isEmpty()) {
                this.atHomeGuestData.saveAtHomeState(AtHomeStateEngine.NO_RESERVATION);
                this.guestJourneyListener.showJourneyDashboard();
            } else {
                this.footerImage.setVisibility(4);
                this.isFooterImageAdded = false;
                setFooterReservationSelectorImage();
                this.reservationListAdapter.setGuestJourneyItems(reservationResponse);
            }
        } else {
            this.reservationListAdapter.setItems(reservationResponse);
        }
        this.athomeConfigPreference.saveFlutterUrls(ReservationUtils.getJourneyUrls(reservationResponse.getLinks()));
    }

    private Navigator getNavigator() {
        return getActivity().getNavigator();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void onErrorWithRetry(String title, String msg) {
        if (getView() != null) {
            this.rvReservations.setVisibility(8);
            if (getReservationViewModel().isGJEEnabled()) {
                this.gjeLayoutError.setVisibility(0);
                this.layoutError.setVisibility(8);
            } else {
                this.layoutError.setVisibility(0);
                this.gjeLayoutError.setVisibility(8);
            }
            showErrorBannerWithRetry(getView(), msg, title);
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment.ReservationListAPIListener
    public boolean isInitialReservationListCall() {
        return Constants.initialReservationCall;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void updateProfileUi() {
        fetchAvatarImage();
    }
}
