package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponent;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;

/* JADX INFO: loaded from: classes28.dex */
public class TicketCommerceUpdateFragment extends TicketCommerceBaseFragment {
    protected SalesUpdateActions actionListener;
    protected TextView changeTicketsButton;
    protected FrameLayout goToUrlButton;
    protected String linkCategory;
    protected TextView screenTitle;
    protected TicketCommerceResourceProvider ticketCommerceResourceProvider;
    protected TextView updateMessageText;

    public interface SalesUpdateActions {
        void goToBrowser(Uri uri);
    }

    public String getAnalyticsLinkCategory() {
        return this.linkCategory;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public String getScreenTitle() {
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getActivity() != null && getActivity().getApplication() != null && ((TicketCommerceComponentProvider) getActivity().getApplication()).getTicketCommerceComponent() != null) {
            TicketCommerceComponent ticketCommerceComponent = ((TicketCommerceComponentProvider) getActivity().getApplication()).getTicketCommerceComponent();
            ticketCommerceComponent.inject(this);
            this.ticketCommerceResourceProvider = ticketCommerceComponent.getTicketCommerceResourceProvider();
        }
        try {
            this.actionListener = (SalesUpdateActions) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement SalesDownActions");
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ticket_commerce_update_fragment, viewGroup, false);
        this.screenTitle = (TextView) viewInflate.findViewById(R.id.txt_screen_name);
        this.updateMessageText = (TextView) viewInflate.findViewById(R.id.ticket_commerce_update_message);
        this.goToUrlButton = (FrameLayout) viewInflate.findViewById(R.id.update_app_button_layout);
        this.changeTicketsButton = (TextView) viewInflate.findViewById(R.id.change_ticket_button);
        return viewInflate;
    }
}
