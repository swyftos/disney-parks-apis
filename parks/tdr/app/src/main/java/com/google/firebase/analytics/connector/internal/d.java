package com.google.firebase.analytics.connector.internal;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class d {
    final Set a;
    private final C5.a.b b;
    private final S4.a c;
    private final c d;

    public d(S4.a aVar, C5.a.b bVar) {
        this.b = bVar;
        this.c = aVar;
        c cVar = new c(this);
        this.d = cVar;
        aVar.f(cVar);
        this.a = new HashSet();
    }
}
