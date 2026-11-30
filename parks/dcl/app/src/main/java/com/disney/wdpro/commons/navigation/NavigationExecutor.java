package com.disney.wdpro.commons.navigation;

import com.disney.wdpro.aligator.NavigationEntry;

/* JADX INFO: loaded from: classes3.dex */
public interface NavigationExecutor {
    default void navigate(String str) {
    }

    void navigate(String str, NavigationEntry<?> navigationEntry);
}
