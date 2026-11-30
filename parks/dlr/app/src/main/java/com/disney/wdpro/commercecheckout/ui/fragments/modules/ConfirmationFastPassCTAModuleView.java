package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.ConfirmationFastPassCTAModulePresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ConfirmationFastPassCTAModuleView implements ConfirmationBaseView<ConfirmationFastPassCTAModulePresenter> {
    private Button buttonExitCTA;
    private ConfirmationFastPassCTAModulePresenter presenter;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$inflate$0(View view) {
        this.presenter.onExitCTAClicked();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void inflate(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.module_view_fast_pass_my_plans_cta, viewGroup, false);
        viewGroup.addView(viewInflate);
        Button button = (Button) viewInflate.findViewById(R.id.button_fast_pass_my_plans_cta);
        this.buttonExitCTA = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$inflate$0(view);
            }
        });
        this.presenter.onViewInflated();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void init(ConfirmationFastPassCTAModulePresenter confirmationFastPassCTAModulePresenter, CheckoutResourceManager checkoutResourceManager) {
        this.presenter = confirmationFastPassCTAModulePresenter;
    }
}
