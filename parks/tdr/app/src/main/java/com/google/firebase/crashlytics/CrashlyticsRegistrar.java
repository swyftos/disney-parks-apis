package com.google.firebase.crashlytics;

import F5.c;
import F5.d;
import F5.g;
import F5.q;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.e;
import java.util.Arrays;
import java.util.List;
import p011e6.f;
import p035m6.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public a b(d dVar) {
        return a.b((e) dVar.a(e.class), (f) dVar.a(f.class), dVar.i(I5.a.class), dVar.i(C5.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        return Arrays.asList(c.e(a.class).b(q.l(e.class)).b(q.l(f.class)).b(q.a(I5.a.class)).b(q.a(C5.a.class)).f(new g() { // from class: H5.f
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return this.a.b(dVar);
            }
        }).e().d(), h.b("fire-cls", "18.2.12"));
    }
}
