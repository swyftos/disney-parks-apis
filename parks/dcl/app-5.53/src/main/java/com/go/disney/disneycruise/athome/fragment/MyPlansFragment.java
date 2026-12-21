package com.go.disney.disneycruise.athome.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.actionsheet.ActionSheetFragment;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.DclWebViewActivity;
import com.go.disney.disneycruise.athome.adapter.MyPlanAdapter;
import com.go.disney.disneycruise.athome.data.AnalyticsModel;
import com.go.disney.disneycruise.athome.data.ViewModelProviderFactory;
import com.go.disney.disneycruise.athome.manager.AlertDialogListener;
import com.go.disney.disneycruise.athome.manager.MyPlanItemCallbacks;
import com.go.disney.disneycruise.athome.model.myplans.MyPlans;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.ContentLoadingDialogBuilder;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.viewmodel.MyPlansViewModel;
import com.go.disney.disneycruise.athome.views.DynamicDividerDecorator;
import com.go.disney.disneycruise.athome.views.ScrollableHeaderLayout;
import com.go.disney.disneycruise.athome.views.StickyHeadersLayoutManager;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.google.common.collect.Maps;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class MyPlansFragment extends AtHomeBaseFragment implements MyPlanItemCallbacks {
    private static final String ACTION_SHEET_TAG = "my_plans_action_sheets";
    public static final String CONFIRMATION_NO = "confirmationNo";
    public static final String IS_ADULT = "isAdult";
    public static final String IS_CLOSED = "isClosed";
    public static final String ITEM_REASON = "itemReason";
    public static final String SHIP_NAME = "shipName";
    public static final String SWID_ID = "swidId";
    public static final String TAG = "my_plans_fragment";
    private ActionSheetFragment actionSheetFragment;
    private int cancelItemClickedPosition = -1;
    private String cancellingActivityEventName = null;
    private String confirmationNo;
    private String date;
    private ScrollableHeaderLayout headerLayout;
    private boolean isAddActivityBookingCta;
    private boolean isAdult;
    private boolean isClosed;
    private ContentLoadingDialog loadingDialog;
    private MyPlanAdapter myPlanAdapter;
    private MyPlansViewModel myPlanModel;
    private MyPlans myPlans;
    private String portCode;
    private String reason;
    private RecyclerView recyclerView;
    private String shipCode;
    private String shipName;
    private String swidId;

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected boolean autoUpdate() {
        return true;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static MyPlansFragment newInstance(String reason, String shipName, String swidId, String confirmationNo, boolean isAdult, boolean isClosed) {
        MyPlansFragment myPlansFragment = new MyPlansFragment();
        Bundle bundle = new Bundle();
        bundle.putString("swidId", swidId);
        bundle.putString(CONFIRMATION_NO, confirmationNo);
        bundle.putString(ITEM_REASON, reason);
        bundle.putString("shipName", shipName);
        bundle.putBoolean(IS_ADULT, isAdult);
        bundle.putBoolean(IS_CLOSED, isClosed);
        myPlansFragment.setArguments(bundle);
        return myPlansFragment;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MyPlansViewModel myPlansViewModel = (MyPlansViewModel) ViewModelProviders.of(this, new ViewModelProviderFactory(new MyPlansViewModel(((AtHomeComponentProvider) requireActivity().getApplication()).getAtHomeComponent().getAPIRepo(), this.appMetricsHelper))).get(MyPlansViewModel.class);
        this.myPlanModel = myPlansViewModel;
        myPlansViewModel.getMyPlans().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.onMyPlans((MyPlans) obj);
            }
        });
        this.myPlanModel.getProgressDialog().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.onProgressDialog(((Boolean) obj).booleanValue());
            }
        });
        this.myPlanModel.getErrorMsg().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$0((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(String str) {
        if (Constants.MY_PLAN_CANCEL_ACTIVITY.equalsIgnoreCase(str)) {
            showCancelError();
        } else {
            showError();
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.ENTITY_TYPE, "My Plans").trackState(AnalyticsConstants.MY_PLANS_STATE);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (getArguments() != null) {
            this.confirmationNo = getArguments().getString(CONFIRMATION_NO);
            this.swidId = getArguments().getString("swidId");
            this.reason = getArguments().getString(ITEM_REASON);
            this.shipName = getArguments().getString("shipName");
            this.isAdult = getArguments().getBoolean(IS_ADULT);
            this.isClosed = getArguments().getBoolean(IS_CLOSED);
        }
        return inflater.inflate(R.layout.fragment_my_plan, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ScrollableHeaderLayout scrollableHeaderLayout = (ScrollableHeaderLayout) view.findViewById(R.id.headerLayout);
        this.headerLayout = scrollableHeaderLayout;
        scrollableHeaderLayout.setHeaderText(R.string.my_plans_title);
        this.recyclerView = view.findViewById(R.id.my_plans_rv);
        if (this.myPlanAdapter == null) {
            this.myPlanAdapter = new MyPlanAdapter(this, this.atHomeAnalytics);
        }
        this.recyclerView.addItemDecoration(new DynamicDividerDecorator.Builder(getContext(), this.atHomeAnalytics).top(com.disney.wdpro.R.dimen.zero_dimen).bottom(R$dimen.margin32).start(com.disney.wdpro.R.dimen.zero_dimen).divider(com.disney.wdpro.R.dimen.zero_dimen).end(com.disney.wdpro.R.dimen.zero_dimen).viewType(26, R$dimen.margin12).build());
        this.recyclerView.setLayoutManager(new StickyHeadersLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.myPlanAdapter);
        getReservationViewModel().getReservationData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$1((Item) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(Item item) {
        if (item != null) {
            this.reason = item.getBookActivities().getReason();
            this.isClosed = item.isClosed();
            refreshUI();
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        if (this.myPlans != null || this.myPlanModel.isMyPlansFetchingData || !isVisible() || getIsServiceErrorBannerShowing() || TextUtils.isEmpty(this.swidId) || TextUtils.isEmpty(this.confirmationNo)) {
            return;
        }
        dismissActionSheetDialog();
        hideErrorBanner();
        this.myPlanModel.makeMyPlansRequest(this.swidId, this.confirmationNo);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onStop() {
        super.onStop();
        if (this.athomeConfigPreference.isInLowTrustMode()) {
            this.myPlans = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProgressDialog(boolean show) {
        if (this.loadingDialog == null) {
            this.loadingDialog = new ContentLoadingDialogBuilder(getContext()).setMessage(R$string.loading_ellipsis).setTextColor(R$color.snowball_blue_native).setSpinnerColor(R.color.lux_lite_blue).create();
        }
        if (show && !this.loadingDialog.isShowing()) {
            this.loadingDialog.show();
        } else {
            if (show || !this.loadingDialog.isShowing()) {
                return;
            }
            this.loadingDialog.dismiss();
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroy() {
        super.onDestroy();
        this.loadingDialog = null;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        hideErrorBanner();
        if (hidden || this.myPlanModel.isMyPlansFetchingData || TextUtils.isEmpty(this.swidId) || TextUtils.isEmpty(this.confirmationNo)) {
            return;
        }
        dismissActionSheetDialog();
        this.myPlanModel.makeMyPlansRequest(this.swidId, this.confirmationNo);
    }

    @Override // com.go.disney.disneycruise.athome.manager.MyPlanItemCallbacks
    public void onCancelActivity(String response) {
        if (response == null) {
            if (this.cancellingActivityEventName != null) {
                this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext(this.cancellingActivityEventName, null, AnalyticsConstants.CANCEL_ACTIVITY, AnalyticsConstants.SELF_SERVICE_COMPLETED, Integer.toString(1))).trackAction(AnalyticsConstants.ACTIVITY_CANCELLED);
                this.cancellingActivityEventName = null;
            }
            int i = this.cancelItemClickedPosition;
            if (i != -1) {
                this.myPlanAdapter.removeItem(i);
                this.cancelItemClickedPosition = -1;
            }
        }
    }

    @Override // com.go.disney.disneycruise.athome.manager.MyPlanItemCallbacks
    public void onAddOrExploreActivitiesClicked(ArrayList<ActionItem> actionItems, String date, String shipCode, String portCode, int label, String portName, boolean isAddActivityBookingCta) {
        if (getFragmentManager() != null) {
            ActionSheetFragment actionSheetFragmentNewInstance = ActionSheetFragment.newInstance(actionItems);
            this.actionSheetFragment = actionSheetFragmentNewInstance;
            actionSheetFragmentNewInstance.show(getFragmentManager(), ACTION_SHEET_TAG);
            this.date = date;
            this.shipCode = shipCode;
            this.portCode = portCode;
            this.isAddActivityBookingCta = isAddActivityBookingCta;
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(Maps.immutableEntry("link.category=", AnalyticsModel.filterAlphaNumericLowercase(portName))).trackAction(AnalyticsModel.filterAlphaNumericLowercase(getString(label)));
        }
    }

    @Override // com.go.disney.disneycruise.athome.manager.MyPlanItemCallbacks
    public void onCancelActivityClicked(String eventId, int itemPosition, String name) {
        dismissActionSheetDialog();
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext(name, null, AnalyticsConstants.CANCEL_ACTIVITY, AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsConstants.CANCEL_ACTIVITY);
        this.cancellingActivityEventName = name;
        this.cancelItemClickedPosition = itemPosition;
        cancelConfirmationDialog(eventId);
    }

    @Override // com.go.disney.disneycruise.athome.manager.MyPlanItemCallbacks
    public void cancelConfirmationDialog(final String eventId) {
        Utils.getAlertDialog(requireContext(), R.string.are_you_sure_cancel_activity, new int[]{R.string.button_text, R.string.keep_activity}, new AlertDialogListener() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansFragment$$ExternalSyntheticLambda0
            @Override // com.go.disney.disneycruise.athome.manager.AlertDialogListener
            public final void onPositiveButtonClick() {
                this.f$0.lambda$cancelConfirmationDialog$2(eventId);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelConfirmationDialog$2(String str) {
        if (!this.myPlanModel.getCancelActivityResponse().hasObservers()) {
            this.myPlanModel.getCancelActivityResponse().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.MyPlansFragment$$ExternalSyntheticLambda5
                public final void onChanged(Object obj) {
                    this.f$0.onCancelActivity((String) obj);
                }
            });
        }
        this.myPlanModel.makeCancelActivityRequest(this.confirmationNo, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMyPlans(MyPlans myPlans) {
        this.myPlans = myPlans;
        this.myPlanAdapter.setMyPlanData(myPlans, this.reason, this.shipName, this.isAdult, this.isClosed);
    }

    private void showError() {
        showErrorBannerWithRetry(getView(), getString(R.string.error_body_reservation_list), getString(R.string.error_title_reservation_list), Constants.MY_PLANS_SERVICE_LAST_WORD_END_POINT);
    }

    private void showCancelError() {
        showErrorBanner(getView(), getString(R.string.error_body_reservation_list), getString(R.string.error_title_reservation_list));
    }

    public void actionSheetItemClicked(String actionItemTitle) {
        if (TextUtils.isEmpty(this.confirmationNo) || TextUtils.isEmpty(actionItemTitle) || Utils.getActivityType(actionItemTitle) == 0 || TextUtils.isEmpty(this.date) || TextUtils.isEmpty(this.shipCode)) {
            return;
        }
        this.childNavigator.to(DclWebViewActivity.INSTANCE.createIntent(requireContext(), this.confirmationNo, getString(Utils.getActivityType(actionItemTitle)), this.date, this.shipCode, this.portCode, WebConstants.ENTRY_POINT_ID_ADD_ACTIVITIES)).withRequestCode(WebConstants.WEB_REQUEST).navigate();
    }

    public void makeMyPlansApiCall() {
        if (TextUtils.isEmpty(this.swidId) || TextUtils.isEmpty(this.confirmationNo)) {
            return;
        }
        dismissActionSheetDialog();
        hideErrorBanner();
        this.headerLayout.setExpandScrollableHeaderLayout(true);
        this.myPlanModel.makeMyPlansRequest(this.swidId, this.confirmationNo);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        super.onErrorBannerRetry();
        makeMyPlansApiCall();
    }

    private void dismissActionSheetDialog() {
        ActionSheetFragment actionSheetFragment = this.actionSheetFragment;
        if (actionSheetFragment == null || !actionSheetFragment.getShowsDialog()) {
            return;
        }
        this.actionSheetFragment.dismissAllowingStateLoss();
    }

    public void trackActionSheetAnalytics(String actionString) {
        if (this.isAddActivityBookingCta) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext(AnalyticsConstants.ACTION_PLANS_MENU, actionString, getActivitySelfServiceType(actionString), AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsModel.filterAlphaNumericLowercase(actionString));
        } else {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.MY_PLANS_ACTION_SHEET).trackAction(AnalyticsModel.filterAlphaNumericLowercase(actionString));
        }
    }

    private String getActivitySelfServiceType(String activityTitle) {
        if (activityTitle.equals(getString(R.string.act_port_adventures))) {
            return AnalyticsConstants.PORT_ADVENTYRE_SELFSERVICE_TYPE;
        }
        if (activityTitle.equalsIgnoreCase(getString(R.string.act_premium_dining))) {
            return AnalyticsConstants.ADULT_DINING_SELFSERVICE_TYPE;
        }
        if (activityTitle.equalsIgnoreCase(getString(R.string.act_onboard_fun))) {
            return AnalyticsConstants.ONBOARD_FUN_SELFSERVICE_TYPE;
        }
        if (activityTitle.equalsIgnoreCase(getString(R.string.act_spa_fitness))) {
            return AnalyticsConstants.SPA_AND_FITNESS_SELFSERVICE_TYPE;
        }
        if (activityTitle.equalsIgnoreCase(getString(R.string.act_nursery))) {
            return AnalyticsConstants.NURSERY_SELFSERVICE_TYPE;
        }
        return "";
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void refreshUIData() {
        getReservationViewModel().getReservationDataByConfirmation(this.confirmationNo);
    }

    private void refreshUI() {
        if (this.myPlans == null || this.myPlanModel.isMyPlansFetchingData || !isVisible() || getIsServiceErrorBannerShowing()) {
            return;
        }
        dismissActionSheetDialog();
        hideErrorBanner();
        this.myPlanAdapter.setMyPlanData(this.myPlans, this.reason, this.shipName, this.isAdult, this.isClosed);
    }
}
