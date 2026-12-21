package com.google.firebase.messaging;

import W4.AbstractC2002j;
import W4.InterfaceC1995c;
import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RequestDeduplicator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f31984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, AbstractC2002j<String>> f31985b = new S.a();

    /* JADX INFO: compiled from: RequestDeduplicator.java */
    interface a {
        AbstractC2002j<String> start();
    }

    X(Executor executor) {
        this.f31984a = executor;
    }

    public static /* synthetic */ AbstractC2002j a(X x10, String str, AbstractC2002j abstractC2002j) {
        synchronized (x10) {
            x10.f31985b.remove(str);
        }
        return abstractC2002j;
    }

    synchronized AbstractC2002j<String> b(final String str, a aVar) {
        AbstractC2002j<String> abstractC2002j = this.f31985b.get(str);
        if (abstractC2002j != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return abstractC2002j;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        AbstractC2002j abstractC2002jL = aVar.start().l(this.f31984a, new InterfaceC1995c() { // from class: com.google.firebase.messaging.W
            @Override // W4.InterfaceC1995c
            public final Object a(AbstractC2002j abstractC2002j2) {
                return X.a(this.f31982a, str, abstractC2002j2);
            }
        });
        this.f31985b.put(str, (AbstractC2002j<String>) abstractC2002jL);
        return abstractC2002jL;
    }
}
