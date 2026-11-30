package com.google.ar.core;

import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class l0 {
    boolean a = false;
    final /* synthetic */ InstallActivity b;

    l0(InstallActivity installActivity) {
        this.b = installActivity;
    }

    public final void a(m0 m0Var) {
        synchronized (this.b) {
            try {
                if (this.a) {
                    return;
                }
                this.b.f(m0Var);
                ArCoreApk.UserMessageType userMessageType = ArCoreApk.UserMessageType.APPLICATION;
                ArCoreApk.Availability availability = ArCoreApk.Availability.UNKNOWN_ERROR;
                int iOrdinal = m0Var.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        this.b.c(new UnavailableUserDeclinedInstallationException());
                    } else if (iOrdinal == 2) {
                        if (!this.b.g() && a0.a().d) {
                            this.b.e();
                        }
                        this.b.c(null);
                    }
                    this.a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Exception exc) {
        synchronized (this.b) {
            try {
                if (this.a) {
                    return;
                }
                this.a = true;
                this.b.f(m0.CANCELLED);
                this.b.c(exc);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
