package com.disney.wdpro.commons.utils;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.commons.navigation.BackPressHandler;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class BackPressedUtils {
    private BackPressedUtils() {
    }

    public static boolean isFragmentBackKeyHandled(AppCompatActivity appCompatActivity) {
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        boolean zOnBackPressed = false;
        if (supportFragmentManager.getFragments() != null) {
            for (BackPressHandler backPressHandler : supportFragmentManager.getFragments()) {
                if ((backPressHandler instanceof BackPressHandler) && backPressHandler.isResumed()) {
                    zOnBackPressed = backPressHandler.onBackPressed();
                }
            }
        }
        return zOnBackPressed;
    }
}
