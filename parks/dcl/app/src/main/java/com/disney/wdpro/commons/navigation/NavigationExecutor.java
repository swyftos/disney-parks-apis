package com.disney.wdpro.commons.navigation;

import com.disney.wdpro.aligator.NavigationEntry;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface NavigationExecutor {
    default void navigate(String str) {
    }

    void navigate(String str, NavigationEntry<?> navigationEntry);
}
