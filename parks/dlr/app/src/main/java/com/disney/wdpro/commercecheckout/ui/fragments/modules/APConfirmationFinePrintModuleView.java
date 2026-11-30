package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.APConfirmationFinePrintPresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class APConfirmationFinePrintModuleView implements ConfirmationBaseView<APConfirmationFinePrintPresenter> {
    private APConfirmationFinePrintPresenter presenter;
    private View view;

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void inflate(ViewGroup viewGroup) {
        this.view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ap_confirmation_fine_print_layout, viewGroup, true).findViewById(R.id.fine_print_layout);
        this.presenter.onViewInflated();
    }

    public void setFinePrintText(String str) {
        ((TextView) this.view.findViewById(R.id.fine_print_text)).setText(Html.fromHtml(str));
    }

    public void setViewVisibility(boolean z) {
        this.view.setVisibility(z ? 0 : 8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void init(APConfirmationFinePrintPresenter aPConfirmationFinePrintPresenter, CheckoutResourceManager checkoutResourceManager) {
        this.presenter = aPConfirmationFinePrintPresenter;
    }
}
