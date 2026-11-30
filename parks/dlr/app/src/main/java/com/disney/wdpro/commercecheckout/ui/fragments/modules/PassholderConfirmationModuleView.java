package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.PassholderConfirmationModulePresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class PassholderConfirmationModuleView implements ConfirmationBaseView<PassholderConfirmationModulePresenter> {
    private ImageView orderConfirmationImage;
    private PassholderConfirmationModulePresenter passholderConfirmationModulePresenter;
    private TextView thankYouTextView;
    private View ticketBrickView;
    private TextView welcomeTextView;

    public void hide() {
        this.ticketBrickView.setVisibility(8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void inflate(ViewGroup viewGroup) {
        View viewFindViewById = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ap_commerce_confirmation_layout, viewGroup, true).findViewById(R.id.passholder_confirmation_layout);
        this.ticketBrickView = viewFindViewById;
        this.orderConfirmationImage = (ImageView) viewFindViewById.findViewById(R.id.order_confirmation_image);
        this.thankYouTextView = (TextView) this.ticketBrickView.findViewById(R.id.confirmation_thank_you_text_view);
        this.welcomeTextView = (TextView) this.ticketBrickView.findViewById(R.id.confirmation_welcome_text_view);
        this.passholderConfirmationModulePresenter.onViewInflated();
    }

    public void loadImage(String str) {
        if (com.google.common.base.y.b(str)) {
            this.orderConfirmationImage.setVisibility(8);
        } else {
            this.orderConfirmationImage.setVisibility(0);
            com.disney.wdpro.support.util.r.g(this.orderConfirmationImage.getContext(), str, this.orderConfirmationImage);
        }
    }

    public void setThankYouTextView(String str) {
        this.thankYouTextView.setText(str);
    }

    public void setWelcomeTextView(String str) {
        this.welcomeTextView.setText(str);
    }

    public void showWelcomeText(boolean z) {
        this.welcomeTextView.setVisibility(z ? 0 : 8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void init(PassholderConfirmationModulePresenter passholderConfirmationModulePresenter, CheckoutResourceManager checkoutResourceManager) {
        this.passholderConfirmationModulePresenter = passholderConfirmationModulePresenter;
    }
}
