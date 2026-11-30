package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.support.util.p;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceGlobal;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.ui.util.TextUtils;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes28.dex */
public class TicketCommerceDownFragment extends TicketCommerceBaseFragment {
    protected SalesDownActions actionListener;
    protected TextView alertIcon;
    protected TextView buttonText;
    protected TextView downMessage;
    protected FrameLayout goToUrlButton;
    protected String linkCategory;

    public interface SalesDownActions {
        void goToBrowser(Uri uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDownDetails$0(String str, View view) {
        this.actionListener.goToBrowser(Uri.parse(str));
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
            ((TicketCommerceComponentProvider) getActivity().getApplication()).getTicketCommerceComponent().inject(this);
        }
        try {
            this.actionListener = (SalesDownActions) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement SalesDownActions");
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ticket_sales_down, viewGroup, false);
        this.goToUrlButton = (FrameLayout) viewInflate.findViewById(R.id.btn_go_to_url);
        this.downMessage = (TextView) viewInflate.findViewById(R.id.ticket_sales_down_message);
        this.buttonText = (TextView) viewInflate.findViewById(R.id.btn_go_to_url_text);
        this.alertIcon = (TextView) viewInflate.findViewById(R.id.ticket_sales_down_icon);
        return viewInflate;
    }

    public void setDownDetails(CommerceGlobal.DfmSection dfmSection) {
        this.downMessage.setText(dfmSection.getMessage());
        this.alertIcon.setText(p.a(dfmSection.getIcon()));
        String buttonText = dfmSection.getButtonText();
        if (y.b(buttonText)) {
            this.goToUrlButton.setVisibility(8);
        } else {
            this.buttonText.setText(buttonText);
            this.goToUrlButton.setVisibility(0);
            com.disney.wdpro.support.util.b.h(this.goToUrlButton, buttonText);
        }
        String url = dfmSection.getUrl();
        if (y.b(url)) {
            return;
        }
        final String strAddBaseUrlToLink = TextUtils.addBaseUrlToLink(url, this.commonsEnvironment.getWebBaseUrl());
        this.goToUrlButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setDownDetails$0(strAddBaseUrlToLink, view);
            }
        });
    }
}
