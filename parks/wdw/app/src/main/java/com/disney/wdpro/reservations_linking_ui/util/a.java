package com.disney.wdpro.reservations_linking_ui.util;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;

/* JADX INFO: loaded from: classes26.dex */
public class a {
    public static final String TAG_ALERT_DIALOG = "alert_dialog";
    FragmentManager fragmentManager;

    public a(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    public androidx.fragment.app.l a(androidx.fragment.app.l lVar) {
        n0 n0VarR = this.fragmentManager.r();
        n0VarR.f(lVar, TAG_ALERT_DIALOG);
        n0VarR.l();
        return lVar;
    }
}
