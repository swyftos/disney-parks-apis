package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment;
import com.disney.wdpro.facilityui.model.FinderItem;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FinderListener extends FinderInfoWindowDialogFragment.FinderInfoWindowDialogListener {
    boolean isMaskViewVisible();

    void onFacilitiesRequested(FinderChildFragment finderChildFragment);

    void onGuestOnProperty(boolean z);

    void onHideControls();

    @Override // com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment.FinderInfoWindowDialogListener
    void onNavigateToDetails(FinderItem finderItem);

    void onNavigateToDetails(FinderItem finderItem, int i);

    @Override // com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment.FinderInfoWindowDialogListener
    void onShowControls();

    void setMapVisibility(boolean z);
}
