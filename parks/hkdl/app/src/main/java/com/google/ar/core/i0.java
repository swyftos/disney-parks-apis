package com.google.ar.core;

import android.view.View;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class i0 implements View.OnClickListener {
    final /* synthetic */ InstallActivity a;
    private final /* synthetic */ int b;

    i0(InstallActivity installActivity, int i) {
        this.b = i;
        this.a = installActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.b != 0) {
            this.a.c(new UnavailableUserDeclinedInstallationException());
        } else {
            this.a.b();
            this.a.d();
        }
    }
}
