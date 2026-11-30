package com.disney.wdpro.commons.utils;

import androidx.fragment.app.FragmentManager;

/* JADX INFO: loaded from: classes35.dex */
public final class c {
    public static boolean a(androidx.appcompat.app.d dVar) {
        FragmentManager supportFragmentManager = dVar.getSupportFragmentManager();
        boolean zOnBackPressed = false;
        if (supportFragmentManager.F0() != null) {
            for (bn.a aVar : supportFragmentManager.F0()) {
                if ((aVar instanceof bn.a) && aVar.isResumed()) {
                    zOnBackPressed = aVar.onBackPressed();
                }
            }
        }
        return zOnBackPressed;
    }
}
