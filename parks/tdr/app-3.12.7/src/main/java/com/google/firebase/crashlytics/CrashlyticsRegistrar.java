package com.google.firebase.crashlytics;

import C5.c;
import C5.d;
import C5.g;
import C5.q;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.e;
import java.util.Arrays;
import java.util.List;
import p021b6.f;
import p125j6.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public a b(d dVar) {
        return a.b((e) dVar.a(e.class), (f) dVar.a(f.class), dVar.i(F5.a.class), dVar.i(p332z5.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        return Arrays.asList(c.e(a.class).b(q.l(e.class)).b(q.l(f.class)).b(q.a(F5.a.class)).b(q.a(p332z5.a.class)).f(new g() { // from class: E5.f
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return this.f1855a.b(dVar);
            }
        }).e().d(), h.b("fire-cls", "18.2.12"));
    }
}
