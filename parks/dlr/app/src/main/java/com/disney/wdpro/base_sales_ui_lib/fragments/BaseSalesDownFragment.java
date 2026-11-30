package com.disney.wdpro.base_sales_ui_lib.fragments;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.TicketSalesConstants;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class BaseSalesDownFragment extends SalesBaseFragment {
    protected static final String DOWN_SCREEN_REASONS_KEY = "DOWN_SCREEN_REASONS_KEY";
    protected SalesDownActions actionListener;
    protected String analyticsPageName;
    protected TextView buttonText;
    protected TextView buyTicketsMessage;
    protected TextView downMessage;
    private SalesBaseFragment.DownScreenReasons downScreenReasons;
    protected FrameLayout goToUrlButton;
    private ProductCategoryDetails productCategoryDetails;
    private WebStoreId webStoreId;

    /* JADX INFO: renamed from: com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$base_sales_ui_lib$fragments$SalesBaseFragment$DownScreenReasons;

        static {
            int[] iArr = new int[SalesBaseFragment.DownScreenReasons.values().length];
            $SwitchMap$com$disney$wdpro$base_sales_ui_lib$fragments$SalesBaseFragment$DownScreenReasons = iArr;
            try {
                iArr[SalesBaseFragment.DownScreenReasons.FORCE_UPGRADE_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_sales_ui_lib$fragments$SalesBaseFragment$DownScreenReasons[SalesBaseFragment.DownScreenReasons.TICKET_SALES_DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface SalesDownActions extends CommonFragmentActions {
        int getButtonTextResourceIdForMobileWebUrl();

        String getMobileWebTicketsUrl();

        void goToBrowser(Uri uri);

        void goToMarket();
    }

    protected abstract void displayDownUI();

    protected abstract void displayUpgradeUI();

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$base_sales_ui_lib$fragments$SalesBaseFragment$DownScreenReasons[this.downScreenReasons.ordinal()];
        if (i == 1) {
            displayUpgradeUI();
        } else {
            if (i != 2) {
                return;
            }
            displayDownUI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.actionListener = (SalesDownActions) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement SalesDownActions");
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onCreate(Bundle bundle) {
        WebStoreId webStoreId;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.downScreenReasons = SalesBaseFragment.DownScreenReasons.valueOf(bundle.getString(DOWN_SCREEN_REASONS_KEY));
            this.webStoreId = bundle.getSerializable(TicketSalesConstants.KEY_ARG_WEB_STORE_ID);
            this.productCategoryDetails = bundle.getSerializable(TicketSalesConstants.KEY_ARG_PRODUCT_CATEGORY_DETAILS);
        } else if (arguments != null) {
            this.downScreenReasons = SalesBaseFragment.DownScreenReasons.valueOf(arguments.getString(DOWN_SCREEN_REASONS_KEY));
            this.webStoreId = arguments.getSerializable(TicketSalesConstants.KEY_ARG_WEB_STORE_ID);
            this.productCategoryDetails = arguments.getSerializable(TicketSalesConstants.KEY_ARG_PRODUCT_CATEGORY_DETAILS);
        }
        if (this.downScreenReasons == null || (webStoreId = this.webStoreId) == null || this.productCategoryDetails == null) {
            throw new IllegalArgumentException("SalesDownFragment launched without arguments. Please use newInstance() method.");
        }
        this.ticketSalesAnalyticsHelper.initHelper(webStoreId);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ticket_sales_fragment_down, viewGroup, false);
        this.goToUrlButton = (FrameLayout) viewInflate.findViewById(R.id.btn_go_to_url);
        this.downMessage = (TextView) viewInflate.findViewById(R.id.ticket_sales_down_message);
        this.buttonText = (TextView) viewInflate.findViewById(R.id.btn_go_to_url_text);
        this.buyTicketsMessage = (TextView) viewInflate.findViewById(R.id.buy_tickets_message);
        return viewInflate;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onResume() {
        super.onResume();
        trackStateDownScreen();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(DOWN_SCREEN_REASONS_KEY, this.downScreenReasons.name());
        bundle.putSerializable(TicketSalesConstants.KEY_ARG_WEB_STORE_ID, this.webStoreId);
        bundle.putSerializable(TicketSalesConstants.KEY_ARG_PRODUCT_CATEGORY_DETAILS, this.productCategoryDetails);
    }

    protected void sendButtonAnalyticsAction(String str) {
        Map<String, String> defaultContext = this.ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", this.productCategoryDetails.getProductCategoryType().getAnalyticsLinkCategory());
        this.ticketSalesAnalyticsHelper.trackAction(str, defaultContext);
    }

    protected void trackStateDownScreen() {
        this.ticketSalesAnalyticsHelper.trackStateWithSTEM(getAnalyticsPageName(), getClass().getSimpleName(), this.ticketSalesAnalyticsHelper.getDefaultContext());
    }
}
