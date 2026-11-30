package com.disney.wdpro.popup.di;

import com.disney.wdpro.focus.IPopup;
import com.disney.wdpro.focus.SensorPopupImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PopupModule {
    public final IPopup providerPopup() {
        return new SensorPopupImpl();
    }
}
