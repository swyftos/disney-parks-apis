package com.disney.wdpro.eservices_ui.olci.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.SetPinSection;
import com.disney.wdpro.eservices_ui.olci.databinding.ItemPinEstablishedBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.PinInnerItem;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class PinEstablishedSection extends PinBaseSection {
    private final ItemPinEstablishedBinding binding;

    public PinEstablishedSection(Context context) {
        this(context, null);
        this.context = context;
    }

    private void setupPinEstablished() {
        loadPersonInfo();
        this.binding.txtResetPin.setEnabled(this.item.getIsGuestEnabled());
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.views.PinBaseSection
    public void setData(PinInnerItem pinInnerItem) {
        super.setData(pinInnerItem);
    }

    public void setPinContent(SetPinSection setPinSection) {
        this.binding.txtPinSet.setText(setPinSection.getAlreadyPinSet());
        this.binding.txtResetPin.setText(setPinSection.getDisableMessage());
        setupPinEstablished();
    }

    public PinEstablishedSection(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ItemPinEstablishedBinding itemPinEstablishedBindingInflate = ItemPinEstablishedBinding.inflate(LayoutInflater.from(context), this, true);
        this.binding = itemPinEstablishedBindingInflate;
        this.txtName = itemPinEstablishedBindingInflate.txtPinName;
        this.txtSet = itemPinEstablishedBindingInflate.txtPinSet;
        this.imgProfilePicture = itemPinEstablishedBindingInflate.imgPinProfilePic;
    }
}
