package com.disney.wdpro.glimmer.di;

import com.disney.wdpro.aligator.IntentNavigationEntry;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface GlimmerNavigationEntriesProvider {
    IntentNavigationEntry getHybridLoginNavigationEntry(String str);

    IntentNavigationEntry getHybridNavigationEntry(String str, boolean z);
}
