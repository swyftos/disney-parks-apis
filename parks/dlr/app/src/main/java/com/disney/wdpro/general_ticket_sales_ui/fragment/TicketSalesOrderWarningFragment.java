package com.disney.wdpro.general_ticket_sales_ui.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.EntitlementType;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlementManager;
import com.disney.wdpro.base_sales_ui_lib.ui.models.OrderWarning;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.google.common.base.s;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class TicketSalesOrderWarningFragment extends SalesBaseFragment {
    private static final String KEY_ORDER_WARNING = "orderWarning";
    private static final String KEY_PRODUCT_CATEGORY_DETAILS = "product_category_details";
    private static final String KEY_SESSION_ID = "session_id";
    private OrderWarningFragmentActions actionListener;
    private OrderWarning orderWarning;
    private ProductCategoryType productCategoryType;
    private String sessionId;
    private WebStoreId webStoreId;

    private static class ArgumentBuilder {
        private OrderWarning orderWarning;
        private ProductCategoryType productCategoryType;
        private String sessionId;
        private WebStoreId webStoreId;

        protected Bundle build() {
            Bundle bundle = new Bundle();
            bundle.putString(TicketSalesOrderWarningFragment.KEY_SESSION_ID, this.sessionId);
            bundle.putSerializable("key_web_store_id", this.webStoreId);
            bundle.putSerializable(TicketSalesOrderWarningFragment.KEY_PRODUCT_CATEGORY_DETAILS, this.productCategoryType);
            bundle.putSerializable(TicketSalesOrderWarningFragment.KEY_ORDER_WARNING, this.orderWarning);
            return bundle;
        }

        ArgumentBuilder withOrderWarning(OrderWarning orderWarning) {
            this.orderWarning = orderWarning;
            return this;
        }

        ArgumentBuilder withProductCategoryType(ProductCategoryType productCategoryType) {
            this.productCategoryType = productCategoryType;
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

    public interface OrderWarningFragmentActions extends BaseSalesActions {
        void proceedToNextActionAfterOrderWarning(String str);
    }

    public static TicketSalesOrderWarningFragment newInstance(OrderWarning orderWarning, String str, WebStoreId webStoreId, ProductCategoryType productCategoryType) {
        s.t(orderWarning, "orderWarning == null");
        s.t(productCategoryType, "productCategoryType == null");
        s.t(webStoreId, "webStoreId == null");
        TicketSalesOrderWarningFragment ticketSalesOrderWarningFragment = new TicketSalesOrderWarningFragment();
        ArgumentBuilder argumentBuilder = new ArgumentBuilder();
        argumentBuilder.withSessionId(str).withWebStoreId(webStoreId).withProductCategoryType(productCategoryType).withOrderWarning(orderWarning);
        ticketSalesOrderWarningFragment.setArguments(argumentBuilder.build());
        return ticketSalesOrderWarningFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackNoButton() {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", this.productCategoryType.getAnalyticsLinkCategory());
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction("NoGoBack", defaultContext);
    }

    private void trackOrderWarningState() {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        TicketUpgradeEntitlementManager ticketUpgradeEntitlementManager = this.actionListener.getTicketUpgradeEntitlementManager();
        String analyticsDefaultProductString = TicketSalesAnalyticsUtil.getAnalyticsDefaultProductString(ticketUpgradeEntitlementManager.getChosenForUpgradeEntitlements().size());
        defaultContext.put("store", "Consumer");
        defaultContext.put("party.size", String.valueOf(this.actionListener.getTicketUpgradeEntitlementManager().getAllEntitlements().size()));
        if (!ticketUpgradeEntitlementManager.getEntitlementTypeToEntitlementMap().isEmpty()) {
            defaultContext.put("total.passes", String.valueOf(((ArrayList) ticketUpgradeEntitlementManager.getEntitlementTypeToEntitlementMap().get(EntitlementType.ANNUAL_PASS)).size()));
            defaultContext.put("total.tickets", String.valueOf(((ArrayList) ticketUpgradeEntitlementManager.getEntitlementTypeToEntitlementMap().get(EntitlementType.THEME_PARK_TICKET)).size()));
        }
        defaultContext.put("&&products", analyticsDefaultProductString);
        defaultContext.put("alert.message", "PartyOver15");
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackStateWithSTEM("commerce/digitalbundle/purchasebundle/notsofast", getClass().getSimpleName(), defaultContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackYesButton() {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", this.productCategoryType.getAnalyticsLinkCategory());
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction("YesProceed", defaultContext);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected CharSequence getTitle() {
        return this.orderWarning.getScreenHeader();
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        trackOrderWarningState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.actionListener = (OrderWarningFragmentActions) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement OrderWarningFragmentActions");
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.orderWarning = bundle.getSerializable(KEY_ORDER_WARNING);
            this.sessionId = bundle.getString(KEY_SESSION_ID, this.sessionId);
            this.webStoreId = bundle.getSerializable("key_web_store_id");
            this.productCategoryType = bundle.getSerializable(KEY_PRODUCT_CATEGORY_DETAILS);
        } else if (arguments != null) {
            this.orderWarning = arguments.getSerializable(KEY_ORDER_WARNING);
            this.sessionId = arguments.getString(KEY_SESSION_ID, this.sessionId);
            this.webStoreId = arguments.getSerializable("key_web_store_id");
            this.productCategoryType = arguments.getSerializable(KEY_PRODUCT_CATEGORY_DETAILS);
        }
        if (this.orderWarning == null) {
            throw new IllegalArgumentException("TicketSalesOrderWarningFragment launched without arguments. Please use TicketSalesOrderWarningFragment.newInstance() method.");
        }
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.initHelper(this.webStoreId);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ticket_sales_fragment_order_warning, viewGroup, false);
        ((TextView) viewInflate.findViewById(R.id.order_warning_title_text_view)).setText(this.orderWarning.getTitle());
        ((TextView) viewInflate.findViewById(R.id.order_warning_content_text_view)).setText(this.orderWarning.getContent());
        TextView textView = (TextView) viewInflate.findViewById(R.id.order_warning_button_yes);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.order_warning_button_no);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderWarningFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TicketSalesOrderWarningFragment.this.actionListener.proceedToNextActionAfterOrderWarning(TicketSalesOrderWarningFragment.this.sessionId);
                TicketSalesOrderWarningFragment.this.trackYesButton();
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderWarningFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TicketSalesOrderWarningFragment.this.actionListener.navigateOneStepBack();
                TicketSalesOrderWarningFragment.this.trackNoButton();
            }
        });
        textView.setContentDescription(getString(R.string.ticket_sales_cd_button_postfix, new Object[]{getString(R.string.ticket_sales_yes_proceed)}));
        textView2.setContentDescription(getString(R.string.ticket_sales_cd_button_postfix, new Object[]{getString(R.string.ticket_sales_go_back)}));
        return viewInflate;
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(KEY_ORDER_WARNING, this.orderWarning);
        bundle.putString(KEY_SESSION_ID, this.sessionId);
        bundle.putSerializable(KEY_PRODUCT_CATEGORY_DETAILS, this.productCategoryType);
        bundle.putSerializable("key_web_store_id", this.webStoreId);
    }
}
