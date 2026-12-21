package com.google.firebase.iid;

import W4.AbstractC2002j;
import W4.InterfaceC1995c;
import android.util.Log;
import android.util.Pair;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f31876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Pair<String, String>, AbstractC2002j<l>> f31877b = new S.a();

    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
    interface a {
        AbstractC2002j<l> start();
    }

    s(Executor executor) {
        this.f31876a = executor;
    }

    synchronized AbstractC2002j<l> a(String str, String str2, a aVar) {
        final Pair<String, String> pair = new Pair<>(str, str2);
        AbstractC2002j<l> abstractC2002j = this.f31877b.get(pair);
        if (abstractC2002j != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(pair);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 29);
                sb2.append("Joining ongoing request for: ");
                sb2.append(strValueOf);
                Log.d("FirebaseInstanceId", sb2.toString());
            }
            return abstractC2002j;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf2 = String.valueOf(pair);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 24);
            sb3.append("Making new request for: ");
            sb3.append(strValueOf2);
            Log.d("FirebaseInstanceId", sb3.toString());
        }
        AbstractC2002j abstractC2002jL = aVar.start().l(this.f31876a, new InterfaceC1995c(this, pair) { // from class: com.google.firebase.iid.r

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final s f31874a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Pair f31875b;

            {
                this.f31874a = this;
                this.f31875b = pair;
            }

            @Override // W4.InterfaceC1995c
            public Object a(AbstractC2002j abstractC2002j2) throws Exception {
                this.f31874a.b(this.f31875b, abstractC2002j2);
                return abstractC2002j2;
            }
        });
        this.f31877b.put(pair, (AbstractC2002j<l>) abstractC2002jL);
        return abstractC2002jL;
    }

    final /* synthetic */ AbstractC2002j b(Pair pair, AbstractC2002j abstractC2002j) throws Exception {
        synchronized (this) {
            this.f31877b.remove(pair);
        }
        return abstractC2002j;
    }
}
