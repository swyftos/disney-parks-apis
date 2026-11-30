package com.disney.wdpro.apcommerce.ui.fragments;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.couchbase.CommerceGlobal;
import com.disney.wdpro.apcommerce.di.APCommerceUIComponentProvider;
import com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.support.util.o;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceBaseDownFragment extends SalesBaseFragment {
    protected SalesDownActions actionListener;

    @Inject
    protected APCommerceConfiguration apCommerceConfiguration;
    protected TextView buttonText;
    protected TextView buyTicketsMessage;

    @Inject
    protected j commonsEnvironment;
    protected TextView downMessage;
    protected FrameLayout goToUrlButton;
    protected TextView iconAlert;

    public interface SalesDownActions extends CommonFragmentActions {
        String getMobileWebTicketsUrlAP();

        void goToBrowserAP(Uri uri);
    }

    protected abstract void displayDownUI();

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        displayDownUI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ((APCommerceUIComponentProvider) activity.getApplication()).getAPCommerceComponent().inject(this);
        try {
            this.actionListener = (SalesDownActions) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement SalesDownActions");
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_down, viewGroup, false);
        this.goToUrlButton = (FrameLayout) viewInflate.findViewById(R.id.btn_go_to_url);
        this.downMessage = (TextView) viewInflate.findViewById(R.id.ticket_sales_down_message);
        this.buttonText = (TextView) viewInflate.findViewById(R.id.btn_go_to_url_text);
        this.buyTicketsMessage = (TextView) viewInflate.findViewById(R.id.buy_tickets_message);
        this.iconAlert = (TextView) viewInflate.findViewById(R.id.icon_alert);
        return viewInflate;
    }

    public void setDownDetails(CommerceGlobal.DfmSection dfmSection) {
        this.downMessage.setText(dfmSection.getMessage());
        this.buttonText.setText(dfmSection.getButtonText());
        this.iconAlert.setText(o.a(dfmSection.getIcon()));
    }
}
