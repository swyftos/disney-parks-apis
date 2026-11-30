package com.disney.wdpro.popup.di;

import com.disney.wdpro.focus.IPopup;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class PopupModule_ProviderPopupFactory implements Factory {
    public static IPopup proxyProviderPopup(PopupModule popupModule) {
        return (IPopup) Preconditions.checkNotNull(popupModule.providerPopup(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
