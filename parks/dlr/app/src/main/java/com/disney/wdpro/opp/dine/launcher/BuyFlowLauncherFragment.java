package com.disney.wdpro.opp.dine.launcher;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.fnb.commons.analytics.FnbCommonsAnalyticsModel;
import com.disney.wdpro.fnb.commons.geolocation.LocationValidatorActivity;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.MooGeolocationCoordinates;
import com.disney.wdpro.opp.dine.launcher.adapter.BuyFlowLauncherAdapter;
import com.disney.wdpro.opp.dine.launcher.adapter.MenuErrorMessageDA;
import com.disney.wdpro.opp.dine.launcher.adapter.TutorialInterstitialDA;
import com.disney.wdpro.opp.dine.launcher.di.BuyFlowLauncherSubComponent;
import com.disney.wdpro.opp.dine.launcher.model.BuyFlowLauncherParams;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.ui.adapter.OppGatingDA;
import com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeBrickViewHolder;
import com.disney.wdpro.opp.dine.ui.arrival_window.adapter.ArrivalWindowErrorStateDA;
import com.disney.wdpro.opp.dine.ui.model.ArrivalWindowsViewRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OpenGatingRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.SimpleMessageRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.TutorialInterstitialRecyclerModel;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.google.common.base.y;
import h.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import kotlin.jvm.functions.Function0;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class BuyFlowLauncherFragment extends BuyFlowBaseFragment<BuyFlowLauncherPresenter> implements BuyFlowLauncherView, MenuErrorMessageDA.MenuErrorMessageActions, TutorialInterstitialDA.TutorialActions, OppGatingDA.Actions, ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions {
    private static final String ARG_ATW_OFFER_ID = "arg_atwOfferId";
    private static final String ARG_FACILITY = "arg_facility";
    private static final String ARG_FACILITY_ID = "arg_facilityId";
    private static final String ARG_OPP_FEATURE_GATING_PASSED = "arg_opp_feature_gating_passed";
    private static final String BANNER_TAG = "BuyFlowLauncherFragmentErrorBannerTag";
    private static final String EXTRA_ARGS_AUTO_SELECT_ARRIVAL_WINDOW = "EXTRA_ARGS_AUTO_SELECT_ARRIVAL_WINDOW";
    private static final String EXTRA_ARGS_COMPLETION_DEEPLINK = "COMPLETION_DEEPLINK";
    private static final String EXTRA_ARGS_IS_DEEPLINK = "IS_DEEPLINK";
    private static final String EXTRA_ARGS_IS_QR_CODE = "IS_QR_CODE";
    private static final String EXTRA_NOW_BRICK_SELECTED = "now_brick_selected";
    private static final String EXTRA_PARENT_CLASS = "arg_parent_class";
    private static final int LOCATION_VALIDATOR_INVALID_RESULT = -1;
    private BuyFlowLauncherAdapter adapter;
    private Listener listener;
    private VistaRadialLoader loaderView;
    private final g.c<Intent> locationValidatorResult = registerForActivityResult(new i(), new g.a() { // from class: com.disney.wdpro.opp.dine.launcher.a
        public final void a(Object obj) {
            this.a.lambda$new$0((ActivityResult) obj);
        }
    });
    private RecyclerView recyclerView;

    public interface Listener {
        void blockBackAction(boolean z);

        BuyFlowLauncherSubComponent getDinePlanTutorialSubComponent();

        void goToFindAnotherRestaurantFromLauncher();

        void goToMenuScreenFromLauncher();

        void goToMenuScreenFromTutorial();

        void navigateToOrdersLimitReachedScreenAndCleanStack();

        void navigateToRecommendArrivalWindow(ArrivalWindowErrorModel arrivalWindowErrorModel, boolean z);

        void performNavigation(NavigationEntry navigationEntry);
    }

    public static /* synthetic */ Coordinates S(MooGeolocationCoordinates mooGeolocationCoordinates) {
        return new Coordinates(mooGeolocationCoordinates.getLat().doubleValue(), mooGeolocationCoordinates.getLong().doubleValue());
    }

    private void announceLoaderForAccessibility() {
        this.loaderView.requestFocus();
        this.loaderView.announceForAccessibility(getString(R.string.opp_dine_menu_loader_accessibility_text));
    }

    private void configureLauncherLoader() {
        this.loaderView.i(new g("genie_loader.json", (com.disney.wdpro.support.radial_spinner.i) null, h.LARGE, f.STACKED, d.LOTTIE, (Function0) null, (Function0) null), new com.disney.wdpro.support.radial_spinner.a("MobileOrder_BuildYourOrder", BuyFlowLauncherFragment.class.getName(), t.c.MOBILE_ORDER, t.b.FULL, Collections.EMPTY_MAP));
    }

    private static Fragment createFragmentWithArg(String str, x xVar, boolean z, boolean z2, String str2, boolean z3, boolean z4, Class cls, boolean z5, String str3) {
        Bundle bundle = new Bundle();
        if (xVar != null) {
            bundle.putSerializable(ARG_FACILITY, xVar);
            bundle.putString(ARG_FACILITY_ID, xVar.getId());
        }
        if (!y.b(str)) {
            bundle.putString(ARG_FACILITY_ID, str);
        }
        bundle.putString(ARG_ATW_OFFER_ID, str2);
        bundle.putBoolean(ARG_OPP_FEATURE_GATING_PASSED, z);
        bundle.putBoolean(EXTRA_NOW_BRICK_SELECTED, z2);
        bundle.putBoolean(EXTRA_ARGS_IS_QR_CODE, z3);
        bundle.putBoolean(EXTRA_ARGS_IS_DEEPLINK, z4);
        bundle.putSerializable(EXTRA_PARENT_CLASS, cls);
        bundle.putBoolean(EXTRA_ARGS_AUTO_SELECT_ARRIVAL_WINDOW, z5);
        bundle.putString(EXTRA_ARGS_COMPLETION_DEEPLINK, str3);
        BuyFlowLauncherFragment buyFlowLauncherFragment = new BuyFlowLauncherFragment();
        buyFlowLauncherFragment.setArguments(bundle);
        return buyFlowLauncherFragment;
    }

    public static FragmentNavigationEntry createNavigationEntry(String str, boolean z, boolean z2, String str2, boolean z3, boolean z4, Class cls, boolean z5, String str3) {
        return new FragmentNavigationEntry.b(createFragmentWithArg(str, null, z, z2, str2, z3, z4, cls, z5, str3)).m().withLoginCheck().k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ActivityResult activityResult) {
        int i = -1;
        if (activityResult.b() == -1) {
            cq.b bVar = cq.b.Dismiss;
            Intent intentA = activityResult.a();
            if (intentA != null) {
                int intExtra = intentA.getIntExtra("LOCATION_VALIDATOR_REQUEST_CODE", -1);
                int intExtra2 = intentA.getIntExtra("LOCATION_VALIDATION_RESULT", -1);
                if (intExtra2 != -1) {
                    bVar = cq.b.values()[intExtra2];
                }
                i = intExtra;
            }
            ((BuyFlowLauncherPresenter) getPresenter()).onLocationValidationResult(bVar, i);
        }
    }

    private void setMenuHeaderTitle(String str) {
        this.activityActions.setHeaderTitle(str);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void displayArrivalWindowsState(FacilityDetailRecyclerModel facilityDetailRecyclerModel, ArrivalWindowsViewRecyclerModel arrivalWindowsViewRecyclerModel, SimpleMessageRecyclerModel simpleMessageRecyclerModel, String str) {
        setMenuHeaderTitle(str);
        this.adapter.showArrivalTimeWindowView(facilityDetailRecyclerModel, arrivalWindowsViewRecyclerModel, simpleMessageRecyclerModel);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void displayErrorMessage(MenuErrorRecyclerModel menuErrorRecyclerModel, String str) {
        this.adapter.displayError(menuErrorRecyclerModel);
        setMenuHeaderTitle(str);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void displayGeolocationValidator(List<MooGeolocationCoordinates> list, int i, Coordinates coordinates, List<ContentModel> list2, List<FnbCommonsAnalyticsModel> list3, Coordinates coordinates2, String str, int i2) {
        if (getActivity() == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) list.stream().map(new Function() { // from class: com.disney.wdpro.opp.dine.launcher.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return BuyFlowLauncherFragment.S((MooGeolocationCoordinates) obj);
            }
        }).collect(Collectors.toCollection(new com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.c()));
        if (coordinates != null) {
            arrayList.add(arrayList.size(), coordinates);
        }
        this.locationValidatorResult.a(LocationValidatorActivity.Companion.a(getActivity(), new LocationValidatorParams(coordinates2, arrayList, list2, i, str, true, cq.c.LOCATION_VALIDATOR, list3, i2)));
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    protected int getContentViewResId() {
        return R.layout.opp_dine_launcher_fragment;
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void hideLoader() {
        this.listener.blockBackAction(false);
        this.loaderView.stop();
        this.loaderView.setVisibility(8);
        this.recyclerView.setVisibility(0);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void navigateToArrivalWindowErrorScreen(ArrivalWindowErrorModel arrivalWindowErrorModel, boolean z) {
        this.listener.blockBackAction(false);
        this.listener.navigateToRecommendArrivalWindow(arrivalWindowErrorModel, z);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void navigateToFindAnotherRestaurant() {
        this.listener.goToFindAnotherRestaurantFromLauncher();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void navigateToMenu() {
        this.listener.goToMenuScreenFromLauncher();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void navigateToMenuFromTutorial() {
        this.listener.goToMenuScreenFromTutorial();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void navigateToOrdersLimitReached() {
        this.listener.navigateToOrdersLimitReachedScreenAndCleanStack();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void navigateToReserveDining(NavigationEntry navigationEntry) {
        this.listener.performNavigation(navigationEntry);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void notifyArrivalWindowSelectionChanged(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        this.adapter.setSelectedArrivalWindow(mobileOrderArrivalWindowTimeBrickModel);
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.activityActions.showHideHeader(false);
        Bundle arguments = getArguments();
        if (arguments == null || y.b(arguments.getString(ARG_FACILITY_ID))) {
            throw new IllegalStateException("No Facility ID passed to the fragment.");
        }
        String string = arguments.getString(ARG_FACILITY_ID);
        String string2 = arguments.getString(ARG_ATW_OFFER_ID);
        ((BuyFlowLauncherPresenter) getPresenter()).startInitialization(string, this.buyFlowActions.getSession(), arguments.getSerializable(ARG_FACILITY), arguments.getBoolean(ARG_OPP_FEATURE_GATING_PASSED), arguments.getBoolean(EXTRA_NOW_BRICK_SELECTED), string2, (Class) arguments.getSerializable(EXTRA_PARENT_CLASS), new BuyFlowLauncherParams(arguments.getBoolean(EXTRA_ARGS_IS_QR_CODE, false), arguments.getBoolean(EXTRA_ARGS_IS_DEEPLINK, false), this.activityActions.recommendedArrivalWindowSelected(), arguments.getBoolean(EXTRA_ARGS_AUTO_SELECT_ARRIVAL_WINDOW, false), arguments.getString(EXTRA_ARGS_COMPLETION_DEEPLINK, "")));
    }

    public void onArrivalWindowSelected(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        ((BuyFlowLauncherPresenter) getPresenter()).onArrivalWindowSelected(mobileOrderArrivalWindowTimeBrickModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment, com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (!(context instanceof Listener)) {
            throw new IllegalStateException("Activity must implement BuyFlowLauncherFragment.Listener to be able to use it");
        }
        this.listener = (Listener) context;
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.adapter = new BuyFlowLauncherAdapter(this, this, this, this);
    }

    public void onDestroyView() {
        VistaRadialLoader vistaRadialLoader = this.loaderView;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        this.loaderView = null;
        super.onDestroyView();
    }

    public void onDetach() {
        this.listener.blockBackAction(false);
        super.onDetach();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.adapter.MenuErrorMessageDA.MenuErrorMessageActions
    public void onErrorAction(int i) {
        ((BuyFlowLauncherPresenter) getPresenter()).trackActionMenuError(i);
        if (i == 4) {
            ((BuyFlowLauncherPresenter) getPresenter()).initializeFetchMenu();
        } else {
            ((BuyFlowLauncherPresenter) getPresenter()).onClickSelectAnotherLocation();
        }
    }

    public void onReserveDiningCTAClicked() {
        ((BuyFlowLauncherPresenter) getPresenter()).onReserveDiningCTAClicked();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.adapter.TutorialInterstitialDA.TutorialActions
    public void onStartOrderClick() {
        ((BuyFlowLauncherPresenter) getPresenter()).onStartOrderClick();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.launcher_recycler);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setAdapter(this.adapter);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.loaderView = view.findViewById(R.id.launcher_loader);
        configureLauncherLoader();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void setMenuHeader(String str) {
        setMenuHeaderTitle(str);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void showArrivalWindowErrorBanner(String str) {
        this.activityActions.showErrorBanner(str, null, BANNER_TAG, com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR, true, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherFragment.1
            public void onErrorBannerDismiss(String str2) {
            }

            public void onErrorBannerRetry(String str2) {
                ((BuyFlowLauncherPresenter) BuyFlowLauncherFragment.this.getPresenter()).refreshArrivalWindows();
            }
        });
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void showLoader() {
        this.listener.blockBackAction(true);
        this.loaderView.setVisibility(0);
        this.loaderView.u();
        this.recyclerView.setVisibility(8);
        announceLoaderForAccessibility();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void showNotAvailableTimeView(ArrivalWindowErrorStateDA.ArrivalWindowErrorStateModel arrivalWindowErrorStateModel) {
        this.adapter.showErrorMessage(arrivalWindowErrorStateModel);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void showOppGatingView(String str, OpenGatingRecyclerModel openGatingRecyclerModel) {
        setMenuHeaderTitle(str);
        this.adapter.displayOppGatingView(openGatingRecyclerModel);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherView
    public void showTutorial(String str, TutorialInterstitialRecyclerModel tutorialInterstitialRecyclerModel) {
        this.activityActions.setHeaderTitle(str);
        this.adapter.displayTutorial(tutorialInterstitialRecyclerModel);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public BuyFlowLauncherPresenter createPresenter() {
        return this.listener.getDinePlanTutorialSubComponent().getBuyFlowLauncherPresenter();
    }

    public static FragmentNavigationEntry createNavigationEntry(x xVar, boolean z, boolean z2, String str, boolean z3, boolean z4, Class cls, boolean z5, String str2) {
        return new FragmentNavigationEntry.b(createFragmentWithArg(null, xVar, z, z2, str, z3, z4, cls, z5, str2)).m().withLoginCheck().k();
    }
}
