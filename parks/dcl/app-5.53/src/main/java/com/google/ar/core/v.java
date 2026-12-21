package com.google.ar.core;

import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;

/* JADX INFO: compiled from: InstallActivity.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class v {
    boolean a = false;
    final /* synthetic */ InstallActivity b;

    v(InstallActivity installActivity) {
        this.b = installActivity;
    }

    public final void a(w wVar) {
        synchronized (this.b) {
            try {
                if (this.a) {
                    return;
                }
                this.b.f(wVar);
                w wVar2 = w.ACCEPTED;
                ArCoreApk.UserMessageType userMessageType = ArCoreApk.UserMessageType.APPLICATION;
                ArCoreApk.Availability availability = ArCoreApk.Availability.UNKNOWN_ERROR;
                int iOrdinal = wVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        this.b.c(new UnavailableUserDeclinedInstallationException());
                    } else if (iOrdinal == 2) {
                        if (!this.b.g() && k.a().b) {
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
                this.b.f(w.CANCELLED);
                this.b.c(exc);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
