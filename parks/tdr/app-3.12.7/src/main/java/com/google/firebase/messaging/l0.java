package com.google.firebase.messaging;

import W4.AbstractC2002j;
import W4.InterfaceC1997e;
import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* JADX INFO: compiled from: WithinAppServiceBinder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class l0 extends Binder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f32087f;

    /* JADX INFO: compiled from: WithinAppServiceBinder.java */
    interface a {
        AbstractC2002j<Void> a(Intent intent);
    }

    l0(a aVar) {
        this.f32087f = aVar;
    }

    void b(final o0.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f32087f.a(aVar.f32101a).c(new androidx.profileinstaller.g(), new InterfaceC1997e() { // from class: com.google.firebase.messaging.k0
            @Override // W4.InterfaceC1997e
            public final void a(AbstractC2002j abstractC2002j) {
                aVar.d();
            }
        });
    }
}
