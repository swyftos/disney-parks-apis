package com.onetrust.otpublishers.headless.UI.Helper;

import androidx.fragment.app.r;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.UI.fragment.v;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class e implements b0 {
    public final /* synthetic */ v a;
    public final /* synthetic */ r b;

    public e(v vVar, r rVar) {
        this.a = vVar;
        this.b = rVar;
    }

    public final void onStateChanged(e0 e0Var, u.a aVar) {
        if (aVar.compareTo(u.a.ON_RESUME) == 0) {
            this.a.show(this.b.getSupportFragmentManager(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
            this.b.getLifecycle().d(this);
        }
    }
}
