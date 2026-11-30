package com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.ConfirmationMyPhotosCTAPresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ConfirmationMyPhotosCTAModuleView implements ConfirmationBaseView<ConfirmationMyPhotosCTAPresenter> {
    private Button myPhotosButton;
    private ConfirmationMyPhotosCTAPresenter presenter;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$inflate$0(View view) {
        this.presenter.myPhotosCTAClicked();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void inflate(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.module_view_photo_pass_my_photos_cta, viewGroup, false);
        viewGroup.addView(viewInflate);
        Button button = (Button) viewInflate.findViewById(R.id.button_photo_pass_my_photos_cta);
        this.myPhotosButton = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: zl.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$inflate$0(view);
            }
        });
        this.presenter.onViewInflated();
    }

    public void setButtonText(String str) {
        this.myPhotosButton.setText(str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void init(ConfirmationMyPhotosCTAPresenter confirmationMyPhotosCTAPresenter, CheckoutResourceManager checkoutResourceManager) {
        this.presenter = confirmationMyPhotosCTAPresenter;
    }
}
