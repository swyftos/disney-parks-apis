package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class b implements b0 {
    public final /* synthetic */ r a;
    public final /* synthetic */ String b;
    public final /* synthetic */ com.google.android.material.bottomsheet.b c;

    public b(r rVar, com.google.android.material.bottomsheet.b bVar, String str) {
        this.a = rVar;
        this.b = str;
        this.c = bVar;
    }

    public final void onStateChanged(e0 e0Var, u.a aVar) {
        if (aVar.compareTo(u.a.ON_RESUME) != 0) {
            return;
        }
        try {
            try {
                if (!this.a.isDestroyed() && !this.a.isFinishing()) {
                    FragmentManager supportFragmentManager = this.a.getSupportFragmentManager();
                    if (supportFragmentManager.R0()) {
                        OTLogger.a("OneTrust", 6, "showUIOnForeground, onResume : FragmentManager is destroyed - ".concat(this.b));
                        return;
                    } else {
                        this.c.show(supportFragmentManager, this.b);
                        return;
                    }
                }
                OTLogger.a("OneTrust", 6, "showUIOnForeground, onResume : Activity is destroyed - ".concat(this.b));
            } catch (IllegalStateException e) {
                OTLogger.a("OneTrust", 6, "showUIOnForeground, Failed to show fragment: " + e.getMessage());
            }
        } finally {
            this.a.getLifecycle().d(this);
        }
    }
}
