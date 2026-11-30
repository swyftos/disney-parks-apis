package com.disney.wdpro.dlr.fastpass_lib.common;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.dlr.fastpass_lib.MyPlanNavigationType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface DLRFastPassNavigationEntriesProvider {
    IntentNavigationEntry getDpaNavigationEntry();

    IntentNavigationEntry getMallNavigationEntry(String str);

    IntentNavigationEntry getMyPlanNavigationEntry(MyPlanNavigationType myPlanNavigationType);
}
