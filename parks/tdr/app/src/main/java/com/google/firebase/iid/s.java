package com.google.firebase.iid;

import X4.AbstractC0766j;
import X4.InterfaceC0759c;
import android.util.Log;
import android.util.Pair;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class s {
    private final Executor a;
    private final Map<Pair<String, String>, AbstractC0766j<l>> b = new S.a();

    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
    interface a {
        AbstractC0766j<l> start();
    }

    s(Executor executor) {
        this.a = executor;
    }

    synchronized AbstractC0766j<l> a(String str, String str2, a aVar) {
        final Pair<String, String> pair = new Pair<>(str, str2);
        AbstractC0766j<l> abstractC0766j = this.b.get(pair);
        if (abstractC0766j != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(pair);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 29);
                sb.append("Joining ongoing request for: ");
                sb.append(strValueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            return abstractC0766j;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf2 = String.valueOf(pair);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
            sb2.append("Making new request for: ");
            sb2.append(strValueOf2);
            Log.d("FirebaseInstanceId", sb2.toString());
        }
        AbstractC0766j abstractC0766jL = aVar.start().l(this.a, new InterfaceC0759c(this, pair) { // from class: com.google.firebase.iid.r
            private final s a;
            private final Pair b;

            {
                this.a = this;
                this.b = pair;
            }

            @Override // X4.InterfaceC0759c
            public Object a(AbstractC0766j abstractC0766j2) throws Exception {
                this.a.b(this.b, abstractC0766j2);
                return abstractC0766j2;
            }
        });
        this.b.put(pair, (AbstractC0766j<l>) abstractC0766jL);
        return abstractC0766jL;
    }

    final /* synthetic */ AbstractC0766j b(Pair pair, AbstractC0766j abstractC0766j) throws Exception {
        synchronized (this) {
            this.b.remove(pair);
        }
        return abstractC0766j;
    }
}
