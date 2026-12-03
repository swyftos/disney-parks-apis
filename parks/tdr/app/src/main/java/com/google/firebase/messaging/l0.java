package com.google.firebase.messaging;

import X4.AbstractC0766j;
import X4.InterfaceC0761e;
import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* JADX INFO: compiled from: WithinAppServiceBinder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class l0 extends Binder {
    private final a f;

    /* JADX INFO: compiled from: WithinAppServiceBinder.java */
    interface a {
        AbstractC0766j<Void> a(Intent intent);
    }

    l0(a aVar) {
        this.f = aVar;
    }

    void b(final o0.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f.a(aVar.a).c(new androidx.profileinstaller.g(), new InterfaceC0761e() { // from class: com.google.firebase.messaging.k0
            @Override // X4.InterfaceC0761e
            public final void a(AbstractC0766j abstractC0766j) {
                aVar.d();
            }
        });
    }
}
