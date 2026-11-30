package com.google.ar.core;

import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
final class m0 {
    boolean a = false;
    final /* synthetic */ InstallActivity b;

    m0(InstallActivity installActivity) {
        this.b = installActivity;
    }

    public final void a(n0 n0Var) {
        InstallActivity installActivity = this.b;
        synchronized (installActivity) {
            try {
                if (this.a) {
                    return;
                }
                installActivity.f(n0Var);
                ArCoreApk.UserMessageType userMessageType = ArCoreApk.UserMessageType.APPLICATION;
                ArCoreApk.Availability availability = ArCoreApk.Availability.UNKNOWN_ERROR;
                int iOrdinal = n0Var.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        installActivity.c(new UnavailableUserDeclinedInstallationException());
                    } else if (iOrdinal == 2) {
                        if (!installActivity.g() && b0.a().d) {
                            installActivity.e();
                        }
                        installActivity.c(null);
                    }
                    this.a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Exception exc) {
        InstallActivity installActivity = this.b;
        synchronized (installActivity) {
            try {
                if (this.a) {
                    return;
                }
                this.a = true;
                installActivity.f(n0.CANCELLED);
                installActivity.c(exc);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
