package com.google.ar.core;

import android.view.View;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
final class j0 implements View.OnClickListener {
    final /* synthetic */ InstallActivity a;
    private final /* synthetic */ int b;

    j0(InstallActivity installActivity, int i) {
        this.b = i;
        this.a = installActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.b != 0) {
            this.a.c(new UnavailableUserDeclinedInstallationException());
        } else {
            InstallActivity installActivity = this.a;
            installActivity.b();
            installActivity.d();
        }
    }
}
