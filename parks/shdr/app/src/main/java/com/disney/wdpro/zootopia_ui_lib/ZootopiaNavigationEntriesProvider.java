package com.disney.wdpro.zootopia_ui_lib;

import com.disney.wdpro.aligator.IntentNavigationEntry;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface ZootopiaNavigationEntriesProvider {
    IntentNavigationEntry getBirthdaySettingNavigationEntry();

    IntentNavigationEntry getDeepLinkNavigationEntry(String str);

    IntentNavigationEntry getHybridWebViewNavigationEntry(String str);

    IntentNavigationEntry getHybridWebViewNavigationEntry(String str, boolean z);

    IntentNavigationEntry getScanEntry();

    IntentNavigationEntry getZootopiaHomeNavigationEntry();

    IntentNavigationEntry getZootopiaVirtualSpaceNavigationEntry();
}
