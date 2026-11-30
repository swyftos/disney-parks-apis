package com.disney.wdpro.secommerce.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Error;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.secommerce.analytics.TrackActions;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.di.SpecialEventCommerceComponentProvider;
import com.disney.wdpro.secommerce.mvp.presenters.SpecialEventsListingPresenter;
import com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView;
import com.disney.wdpro.secommerce.ui.adapters.SpecialEventsListingAdapter;
import com.disney.wdpro.secommerce.ui.fragments.providers.ChatInformationProvider;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.model.AuthenticationCTAItem;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.LoaderReportModel;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoaderModel;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoaderTextModel;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.views.loading.LoadingView;
import com.squareup.otto.Subscribe;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SpecialEventTicketsListingFragment extends SpecialEventCommerceBaseFragment implements SpecialEventsListingView, ChatInformationProvider {
    private static final String TAG = "SpecialEventTicketsListingFragment";
    private SpecialEventsListingAdapter adapter;
    private SpecialEventsListingAdapter.SpecialEventListingListener adapterListener = new SpecialEventsListingAdapter.SpecialEventListingListener() { // from class: com.disney.wdpro.secommerce.ui.fragments.SpecialEventTicketsListingFragment.2
        @Override // com.disney.wdpro.secommerce.ui.adapters.SpecialEventsListingAdapter.SpecialEventListingListener
        public void onAuthenticationCTASelected() {
            ((f) SpecialEventTicketsListingFragment.this).analyticsHelper.b(TrackActions.SEE_ADDITIONAL_PRICES_ACTION, new i(false).d(AnalyticsContextData.LINK_CATEGORY_SPECIAL_EVENTS_LIST).f());
            ((f) SpecialEventTicketsListingFragment.this).childNavigator.o(LightBoxNavigationEntry.getBuilderForSecondarySignIn(this).build());
        }

        @Override // com.disney.wdpro.secommerce.ui.adapters.SpecialEventsListingAdapter.SpecialEventListingListener
        public void onBrickPositionClicked(BrickItem brickItem, int i) {
            SpecialEventTicketsListingFragment.this.presenter.onBrickSelected(brickItem, i);
        }
    };

    @Inject
    protected CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    private Context context;
    private LinearLayout loader;
    private NavigationListener navigationListener;

    @Inject
    protected SpecialEventsListingPresenter presenter;
    private RecyclerView recyclerView;
    private SpecialEventCommerceResourceProvider resourceProvider;
    private Error salesChatErrorInformation;

    @Inject
    protected UniversalCheckoutDataManager universalCheckoutDataManager;
    private VistaRadialLoader vistaRadialLoader;

    public interface NavigationListener {
        void navigateToConfigureTicketsPage(BrickItem brickItem, int i);

        void navigateToFinderDetailPage(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void fetchData() throws NoWhenBranchMatchedException {
        this.presenter.setShouldFetchAffiliationList();
        setLoaderVisibility(0);
        this.presenter.attachView(this);
        this.presenter.fetchAllowedAffiliationsList();
    }

    private String getHeaderTitle() {
        return this.cbCommerceSpecialEventsManager.getLandingString(CBSpecialEventsConstants.TITLE);
    }

    public static SpecialEventTicketsListingFragment newInstance() {
        return new SpecialEventTicketsListingFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void setLoaderVisibility(int i) throws NoWhenBranchMatchedException {
        this.loader.setVisibility(i);
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader != null) {
            if (i == 0) {
                vistaRadialLoader.u();
            } else {
                vistaRadialLoader.stop();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private void setupVistaRadialLoader() throws NoWhenBranchMatchedException {
        this.vistaRadialLoader.i(new VistaRadialLoaderModel(VistaRadialLoaderModel.DEFAULT_LOTTIE_PATH, new VistaRadialLoaderTextModel(this.cbCommerceSpecialEventsManager.getLoadingString(CBSpecialEventsConstants.LOADING_SPECIAL_EVENTS), "", null), h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, d.LOTTIE, null, null), new LoaderReportModel(LoadingView.DEFAULT_TRACKING_TAG, getClass().getSimpleName(), t.c.COMMERCE, t.b.FULL, Collections.EMPTY_MAP));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView
    public void addSpecialEventTicketList(List<BrickItem> list, boolean z, List<String> list2) throws NoWhenBranchMatchedException {
        this.adapter.clearItemsAndNotify();
        this.presenter.displayAuthenticationCTA();
        this.adapter.addBrickItemList(list, z, list2);
        setLoaderVisibility(8);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView
    public void displayAuthenticationCTA(AuthenticationCTAItem authenticationCTAItem) {
        this.adapter.displayAuthenticationCTA(authenticationCTAItem);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView
    public void displayDividingLine() {
        this.adapter.addDividingLine();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView
    public void displayErrorLoader() {
        if (this.context != null) {
            this.adapter.addErrorLoader(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.SPECIAL_EVENTS_ERROR));
        }
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView
    public void displayFooter() {
        this.adapter.addFooter(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.FOOTER_LABEL));
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.secommerce.ui.fragments.providers.ChatInformationProvider
    public Error getSalesChatErrorInformation() {
        return this.salesChatErrorInformation;
    }

    @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventCommerceBaseFragment
    public String getScreenContentDescription() {
        return getHeaderTitle();
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        this.presenter.attachView(this);
        this.presenter.init();
        this.presenter.trackStateLanding(this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEventsMobileSalesChat", String.class), false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.context = context;
            this.navigationListener = (NavigationListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement NavigationListener");
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getActivity() != null) {
            this.context = getActivity();
            SpecialEventCommerceComponentProvider specialEventCommerceComponentProvider = (SpecialEventCommerceComponentProvider) getActivity().getApplication();
            specialEventCommerceComponentProvider.getSpecialEventCommerceComponent().inject(this);
            this.resourceProvider = specialEventCommerceComponentProvider.getSpecialEventCommerceComponent().getSpecialEventCommerceResourceProvider();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws NoWhenBranchMatchedException {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_special_event_tickets_listing, viewGroup, false);
        this.adapter = new SpecialEventsListingAdapter(this.adapterListener, this.configuration, this.cbCommerceSpecialEventsManager, this.resourceProvider, this.presenter.getUserAffiliationList());
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.special_event_tickets_listing_recycler_view);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.adapter);
        this.loader = (LinearLayout) viewInflate.findViewById(R.id.loader);
        this.vistaRadialLoader = (VistaRadialLoader) viewInflate.findViewById(R.id.vista_radial_loader);
        setupVistaRadialLoader();
        return viewInflate;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        this.navigationListener = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Subscribe
    public void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) throws NoWhenBranchMatchedException {
        if (!loginDataEvent.isSuccess()) {
            showErrorBanner(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
            return;
        }
        fetchData();
        this.universalCheckoutDataManager.setJwt((String) null);
        this.universalCheckoutDataManager.fetchJwtToken();
    }

    public void onPause() {
        super.onPause();
        this.presenter.detachView();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onResume() throws NoWhenBranchMatchedException {
        super.onResume();
        if (this.recyclerView.getAdapter().getItemCount() == 0) {
            fetchData();
        } else {
            this.presenter.attachView(this);
        }
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView
    public void openConfigureTicketsPage(BrickItem brickItem, int i) {
        hideErrorBanner();
        this.navigationListener.navigateToConfigureTicketsPage(brickItem, i);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView
    public void openFinderDetailPage(String str) {
        this.navigationListener.navigateToFinderDetailPage(str);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView
    public void removeErrorLoader() {
        this.adapter.removeErrorLoader();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView
    public void removeProductTypes() {
        this.adapter.removeProductTypeList();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView
    public void setSpecialEventListingScreenTitle(String str) {
        setScreenTitle(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.secommerce.mvp.views.SpecialEventsListingView
    public void showErrorBanner(Throwable th) throws NoWhenBranchMatchedException {
        if (isErrorBannerDismissed()) {
            setLoaderVisibility(8);
            super.showErrorBanner(TAG, th, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.secommerce.ui.fragments.SpecialEventTicketsListingFragment.1
                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
                public void onErrorBannerDismiss(String str) {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
                public void onErrorBannerRetry(String str) throws NoWhenBranchMatchedException {
                    SpecialEventTicketsListingFragment.this.removeErrorLoader();
                    SpecialEventTicketsListingFragment.this.setLoaderVisibility(0);
                    SpecialEventTicketsListingFragment.this.fetchData();
                }
            });
            this.salesChatErrorInformation = new Error(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.SPECIAL_EVENTS_ERROR));
        }
    }
}
