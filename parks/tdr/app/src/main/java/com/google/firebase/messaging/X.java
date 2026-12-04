package com.google.firebase.messaging;

import X4.AbstractC0766j;
import X4.InterfaceC0759c;
import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RequestDeduplicator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class X {
    private final Executor a;
    private final Map<String, AbstractC0766j<String>> b = new S.a();

    /* JADX INFO: compiled from: RequestDeduplicator.java */
    interface a {
        AbstractC0766j<String> start();
    }

    X(Executor executor) {
        this.a = executor;
    }

    public static /* synthetic */ AbstractC0766j a(X x, String str, AbstractC0766j abstractC0766j) {
        synchronized (x) {
            x.b.remove(str);
        }
        return abstractC0766j;
    }

    synchronized AbstractC0766j<String> b(final String str, a aVar) {
        AbstractC0766j<String> abstractC0766j = this.b.get(str);
        if (abstractC0766j != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return abstractC0766j;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        AbstractC0766j abstractC0766jL = aVar.start().l(this.a, new InterfaceC0759c() { // from class: com.google.firebase.messaging.W
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j2) {
                return X.a(this.a, str, abstractC0766j2);
            }
        });
        this.b.put(str, (AbstractC0766j<String>) abstractC0766jL);
        return abstractC0766jL;
    }
}
