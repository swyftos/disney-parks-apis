package com.disney.wdpro.commons.utils;

import androidx.fragment.app.FragmentManager;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c {
    public static boolean a(androidx.appcompat.app.d dVar) {
        FragmentManager supportFragmentManager = dVar.getSupportFragmentManager();
        boolean zOnBackPressed = false;
        if (supportFragmentManager.E0() != null) {
            for (im.a aVar : supportFragmentManager.E0()) {
                if ((aVar instanceof im.a) && aVar.isResumed()) {
                    zOnBackPressed = aVar.onBackPressed();
                }
            }
        }
        return zOnBackPressed;
    }
}
