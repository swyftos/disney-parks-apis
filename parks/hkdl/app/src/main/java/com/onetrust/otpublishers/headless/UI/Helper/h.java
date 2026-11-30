package com.onetrust.otpublishers.headless.UI.Helper;

import androidx.fragment.app.r;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class h {

    public class a implements b0 {
        public final /* synthetic */ com.google.android.material.bottomsheet.b a;
        public final /* synthetic */ r b;

        public a(r rVar, com.google.android.material.bottomsheet.b bVar) {
            this.a = bVar;
            this.b = rVar;
        }

        public final void onStateChanged(e0 e0Var, u.a aVar) {
            if (aVar.compareTo(u.a.ON_RESUME) == 0) {
                this.a.show(this.b.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                this.b.getLifecycle().d(this);
            }
        }
    }

    public static void a(r rVar, com.google.android.material.bottomsheet.b bVar) {
        if (rVar == null) {
            OTLogger.a("OneTrust", 6, "showUIOnForeground UCP: Activity is null");
        } else if (rVar.isDestroyed()) {
            OTLogger.a("OneTrust", 6, "showUIOnForeground UCP: Activity is destroyed");
        } else {
            rVar.getLifecycle().a(new a(rVar, bVar));
        }
    }
}
