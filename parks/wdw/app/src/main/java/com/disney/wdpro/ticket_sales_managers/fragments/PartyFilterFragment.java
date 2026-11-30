package com.disney.wdpro.ticket_sales_managers.fragments;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.base_sales_ui_lib.EntitlementType;
import com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlementManager;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import com.disney.wdpro.ticket_sales_managers.MaxPassManager;
import com.disney.wdpro.ticket_sales_managers.R;
import com.disney.wdpro.ticket_sales_managers.adapters.PartyFilterAdapter;
import com.disney.wdpro.ticket_sales_managers.di.TicketSalesManagersProvider;
import com.disney.wdpro.ticket_sales_managers.models.MaxPassProductGroup;
import com.google.common.collect.q1;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Map;
import javax.inject.Inject;
import l4.h;

/* JADX INFO: loaded from: classes13.dex */
public class PartyFilterFragment extends SalesBaseFragment implements TicketUpgradeEntitlementManager.UpgradeEntitlementManagerUpdateListener {
    private static final String AFFILIATION_TYPE = "affiliation_type";
    private static final String DESTINATION_ID = "destination_id";
    private static final String PRODUCT_CATEGORY_DETAILS = "product_category_details";
    private static final String SELLABLE_ON_DATE = "sellable_on_date";
    private static final String SESSION_ID = "session_id";
    private static final String TAG = "PartyFilterFragment";
    private PartyFilterFragmentActions actionListener;
    private AffiliationType affiliationType;
    private TextView btnContinue;
    private CheckBox chooseAll;
    private CompoundButton.OnCheckedChangeListener chooseAllCheckChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.ticket_sales_managers.fragments.PartyFilterFragment.1
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                PartyFilterFragment.this.partyFilterAdapter.chooseAllPartyMembers(z);
                PartyFilterFragment.this.trackChooseAllAction(z);
            }
        }
    };
    private DestinationId destinationId;
    private CommonFragmentActions headerActionListener;
    private TextView learnMore;
    private View loaderLayout;

    @Inject
    MaxPassManager maxPassManager;
    private PartyFilterAdapter partyFilterAdapter;
    private ProductCategoryDetails productCategoryDetails;
    private Profile profile;
    private RecyclerView recyclerView;

    @Inject
    RemoteConfiguration remoteConfiguration;
    private TextView seeFastPassAvailability;
    private Calendar sellableOnDate;
    private String sessionId;
    private TicketUpgradeEntitlementManager upgradeEntitlementManager;
    private WebStoreId webStoreId;

    private static class ArgumentBuilder {
        private AffiliationType affiliationType;
        private DestinationId destinationId;
        private ProductCategoryDetails productCategoryDetails;
        private Calendar sellableOnDate;
        private String sessionId;
        private WebStoreId webStoreId;

        protected Bundle build() {
            Bundle bundle = new Bundle();
            bundle.putString(PartyFilterFragment.SESSION_ID, this.sessionId);
            bundle.putSerializable("key_web_store_id", this.webStoreId);
            bundle.putSerializable(PartyFilterFragment.PRODUCT_CATEGORY_DETAILS, this.productCategoryDetails);
            bundle.putSerializable(PartyFilterFragment.DESTINATION_ID, this.destinationId);
            bundle.putSerializable(PartyFilterFragment.AFFILIATION_TYPE, this.affiliationType);
            bundle.putSerializable(PartyFilterFragment.SELLABLE_ON_DATE, this.sellableOnDate);
            return bundle;
        }

        ArgumentBuilder withAffiliationType(AffiliationType affiliationType) {
            this.affiliationType = affiliationType;
            return this;
        }

        ArgumentBuilder withDestinationId(DestinationId destinationId) {
            this.destinationId = destinationId;
            return this;
        }

        ArgumentBuilder withProductCategoryDetails(ProductCategoryDetails productCategoryDetails) {
            this.productCategoryDetails = productCategoryDetails;
            return this;
        }

        ArgumentBuilder withSellableOnDate(Calendar calendar) {
            this.sellableOnDate = calendar;
            return this;
        }

        ArgumentBuilder withSessionId(String str) {
            this.sessionId = str;
            return this;
        }

        ArgumentBuilder withWebStoreId(WebStoreId webStoreId) {
            this.webStoreId = webStoreId;
            return this;
        }

        private ArgumentBuilder() {
        }
    }

    public interface PartyFilterFragmentActions extends BaseSalesActions {
        int getMaxNumberOfTicketsSupported();

        void navigateToCommerceCheckout(MaxPassProductGroup maxPassProductGroup);

        void navigateToOrderSummaryFragment(String str);

        void navigateToTicketSalesOrderWarning(String str);

        void showFastPassAvailabilityList();

        void showMaxPassLearnMoreScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchMaxPassProductsAndNavigateToCheckout() {
        this.loaderLayout.setVisibility(0);
        this.maxPassManager.fetchMaxPassProducts(this.productCategoryDetails.getProductCategoryType(), this.destinationId, this.webStoreId, q1.l(new String[]{this.affiliationType.getId()}), this.sessionId, this.sellableOnDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        showNextScreenAfterPartyFilter(this.sessionId);
        trackContinueAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        this.actionListener.showMaxPassLearnMoreScreen();
        trackLearnMore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$2(View view) {
        this.actionListener.showFastPassAvailabilityList();
    }

    private void loadProfile() {
        Profile aggregatedProfile = ((SalesBaseFragment) this).originalProfileManager.getAggregatedProfile();
        this.profile = aggregatedProfile;
        if (aggregatedProfile == null) {
            navigateToCheckoutFlow(this.sessionId);
        } else if (aggregatedProfile == null || aggregatedProfile.isAdult()) {
            navigateToCheckoutFlow(this.sessionId);
        } else {
            showUnderAgeErrorBanner();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ticket_sales_managers.fragments.PartyFilterFragment] */
    public static PartyFilterFragment newInstance(String str, WebStoreId webStoreId, ProductCategoryDetails productCategoryDetails, DestinationId destinationId, AffiliationType affiliationType, Calendar calendar) {
        ?? partyFilterFragment = new PartyFilterFragment();
        ArgumentBuilder argumentBuilder = new ArgumentBuilder();
        argumentBuilder.withSessionId(str).withWebStoreId(webStoreId).withProductCategoryDetails(productCategoryDetails).withDestinationId(destinationId).withAffiliationType(affiliationType).withSellableOnDate(calendar);
        partyFilterFragment.setArguments(argumentBuilder.build());
        return partyFilterFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showErrorBanner() {
        p.d dVar = new p.d() { // from class: com.disney.wdpro.ticket_sales_managers.fragments.PartyFilterFragment.2
            public void onErrorBannerDismiss(String str) {
            }

            public void onErrorBannerRetry(String str) {
                PartyFilterFragment.this.fetchMaxPassProductsAndNavigateToCheckout();
            }
        };
        String string = getString(R.string.checkout_out_of_time_error_message);
        Banner.from(string, getActivity()).C(getString(R.string.checkout_out_of_time_error_title)).B().z().v().c(dVar).f().show(getChildFragmentManager(), TAG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showUnderAgeErrorBanner() {
        Banner.from(getString(R.string.max_pass_error_not_adult_message), getActivity()).C(getString(R.string.max_pass_error_not_adult_title)).g().c(new p.d() { // from class: com.disney.wdpro.ticket_sales_managers.fragments.PartyFilterFragment.3
            public void onErrorBannerDismiss(String str) {
            }

            public void onErrorBannerRetry(String str) {
            }
        }).f().show(getChildFragmentManager(), TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackChooseAllAction(boolean z) {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", this.productCategoryDetails.getProductCategoryType().getAnalyticsLinkCategory());
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction(z ? "SelectAll" : "UnselectAll", defaultContext);
    }

    private void trackContinueAction() {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        int size = this.upgradeEntitlementManager.getChosenForUpgradeEntitlements().size();
        String analyticsDefaultProductString = TicketSalesAnalyticsUtil.getAnalyticsDefaultProductString(size);
        defaultContext.put("store", "Consumer");
        defaultContext.put("link.category", this.productCategoryDetails.getProductCategoryType().getAnalyticsLinkCategory());
        defaultContext.put("search.partysize", String.valueOf(size));
        defaultContext.put("party.size", String.valueOf(this.actionListener.getTicketUpgradeEntitlementManager().getAllEntitlements().size()));
        defaultContext.put("total.passes", String.valueOf(((ArrayList) this.upgradeEntitlementManager.getEntitlementTypeToEntitlementMap().get(EntitlementType.ANNUAL_PASS)).size()));
        defaultContext.put("total.tickets", String.valueOf(((ArrayList) this.upgradeEntitlementManager.getEntitlementTypeToEntitlementMap().get(EntitlementType.THEME_PARK_TICKET)).size()));
        defaultContext.put(f.KEY_PRODUCTS, analyticsDefaultProductString);
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction("Continue", defaultContext);
    }

    private void trackLearnMore() {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", this.productCategoryDetails.getProductCategoryType().getAnalyticsLinkCategory());
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction("LearnMore", defaultContext);
    }

    private void trackPartyFilterState() {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        String analyticsDefaultProductString = TicketSalesAnalyticsUtil.getAnalyticsDefaultProductString(this.upgradeEntitlementManager.getChosenForUpgradeEntitlements().size());
        defaultContext.put("store", "Consumer");
        defaultContext.put("party.size", String.valueOf(this.actionListener.getTicketUpgradeEntitlementManager().getAllEntitlements().size()));
        if (!this.upgradeEntitlementManager.getEntitlementTypeToEntitlementMap().isEmpty()) {
            defaultContext.put("total.passes", String.valueOf(((ArrayList) this.upgradeEntitlementManager.getEntitlementTypeToEntitlementMap().get(EntitlementType.ANNUAL_PASS)).size()));
            defaultContext.put("total.tickets", String.valueOf(((ArrayList) this.upgradeEntitlementManager.getEntitlementTypeToEntitlementMap().get(EntitlementType.THEME_PARK_TICKET)).size()));
        }
        defaultContext.put(f.KEY_PRODUCTS, analyticsDefaultProductString);
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackStateWithSTEM("commerce/digitalbundle/purchasebundle", getClass().getSimpleName(), defaultContext);
    }

    private void updateViewState() {
        this.chooseAll.setChecked(this.upgradeEntitlementManager.getNotChosenForUpgradeEntitlements().isEmpty());
        this.btnContinue.setEnabled(!this.upgradeEntitlementManager.getChosenForUpgradeEntitlements().isEmpty());
    }

    public String getAnalyticsPageName() {
        return k.IGNORE;
    }

    protected CharSequence getTitle() {
        return null;
    }

    public void navigateToCheckoutFlow(String str) {
        fetchMaxPassProductsAndNavigateToCheckout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.upgradeEntitlementManager = this.actionListener.getTicketUpgradeEntitlementManager();
        this.partyFilterAdapter = new PartyFilterAdapter(getContext(), this.upgradeEntitlementManager);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.recyclerView.getContext()));
        this.recyclerView.setAdapter(this.partyFilterAdapter);
        updateViewState();
        trackPartyFilterState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.actionListener = (PartyFilterFragmentActions) activity;
            this.headerActionListener = (CommonFragmentActions) activity;
            ((TicketSalesManagersProvider) getActivity().getApplication()).getTicketSalesManagersComponent().inject(this);
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement PartyFilterFragmentActions and CommonFragmentActions");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.sessionId = bundle.getString(SESSION_ID);
            this.webStoreId = bundle.getSerializable("key_web_store_id");
            this.productCategoryDetails = bundle.getSerializable(PRODUCT_CATEGORY_DETAILS);
            this.destinationId = bundle.getSerializable(DESTINATION_ID);
            this.affiliationType = bundle.getSerializable(AFFILIATION_TYPE);
            this.sellableOnDate = (Calendar) bundle.getSerializable(SELLABLE_ON_DATE);
        } else if (arguments != null) {
            this.sessionId = arguments.getString(SESSION_ID);
            this.webStoreId = arguments.getSerializable("key_web_store_id");
            this.productCategoryDetails = arguments.getSerializable(PRODUCT_CATEGORY_DETAILS);
            this.destinationId = arguments.getSerializable(DESTINATION_ID);
            this.affiliationType = arguments.getSerializable(AFFILIATION_TYPE);
            this.sellableOnDate = (Calendar) arguments.getSerializable(SELLABLE_ON_DATE);
        }
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.initHelper(this.webStoreId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ticket_sales_party_filter_fragment, viewGroup, false);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.check_choose_all);
        this.chooseAll = checkBox;
        checkBox.setOnCheckedChangeListener(this.chooseAllCheckChangeListener);
        View view = this.loaderLayout;
        int visibility = view != null ? view.getVisibility() : 8;
        View viewFindViewById = viewInflate.findViewById(R.id.loadingLayout);
        this.loaderLayout = viewFindViewById;
        viewFindViewById.setVisibility(visibility);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.party_filter_recycler_view);
        this.recyclerView = recyclerView;
        recyclerView.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.btn_continue);
        this.btnContinue = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticket_sales_managers.fragments.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.lambda$onCreateView$0(view2);
            }
        });
        Typeface typefaceH = h.h(getContext(), com.disney.wdpro.commercecheckout.R.font.peptasia);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.learn_more_icon);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.see_availability_list_icon);
        textView2.setTypeface(typefaceH);
        textView3.setTypeface(typefaceH);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.learn_more_about_mp);
        this.learnMore = textView4;
        textView4.setText(R.string.ticket_sales_see_important_details_label);
        this.learnMore.setContentDescription(getString(R.string.ticket_sales_learn_more_about_digital_bundle).concat(getString(R.string.accessibility_label_separator)).concat(getString(R.string.accessibility_button_suffix)));
        this.learnMore.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticket_sales_managers.fragments.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.lambda$onCreateView$1(view2);
            }
        });
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.see_fast_pass_availability);
        this.seeFastPassAvailability = textView5;
        textView5.setContentDescription(getString(R.string.ticket_sales_see_fast_pass_availability_content_description).concat(getString(R.string.accessibility_label_separator)).concat(getString(R.string.accessibility_button_suffix)));
        this.seeFastPassAvailability.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticket_sales_managers.fragments.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.lambda$onCreateView$2(view2);
            }
        });
        return viewInflate;
    }

    @Subscribe
    public void onMaxPassProducts(MaxPassManager.MaxPassProductEvent maxPassProductEvent) {
        this.loaderLayout.setVisibility(8);
        if (!maxPassProductEvent.isSuccess()) {
            showErrorBanner();
        } else {
            this.actionListener.navigateToCommerceCheckout((MaxPassProductGroup) maxPassProductEvent.getPayload());
        }
    }

    public void onPause() {
        super.onPause();
        this.upgradeEntitlementManager.unregisterListener(this);
    }

    public void onResume() {
        super.onResume();
        this.headerActionListener.hideHeaderTitle();
        this.upgradeEntitlementManager.registerUpdateListener(this);
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(SESSION_ID, this.sessionId);
        bundle.putSerializable("key_web_store_id", this.webStoreId);
        bundle.putSerializable(PRODUCT_CATEGORY_DETAILS, this.productCategoryDetails);
        bundle.putSerializable(DESTINATION_ID, this.destinationId);
        bundle.putSerializable(AFFILIATION_TYPE, this.affiliationType);
        bundle.putSerializable(SELLABLE_ON_DATE, this.sellableOnDate);
    }

    public void onStop() {
        this.headerActionListener.showHeaderTitle();
        super/*com.disney.wdpro.commons.f*/.onStop();
    }

    public void onUpgradeEntitlementStateUpdated() {
        updateViewState();
    }

    public void showNextScreenAfterPartyFilter(String str) {
        if (this.actionListener.getTicketUpgradeEntitlementManager().getChosenForUpgradeEntitlements().size() > this.actionListener.getMaxNumberOfTicketsSupported()) {
            this.actionListener.navigateToTicketSalesOrderWarning(str);
        } else {
            loadProfile();
        }
    }
}
