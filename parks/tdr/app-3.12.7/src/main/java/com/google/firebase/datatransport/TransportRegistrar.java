package com.google.firebase.datatransport;

import C5.A;
import C5.c;
import C5.d;
import C5.g;
import C5.q;
import R5.b;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import java.util.Arrays;
import java.util.List;
import p071f4.i;
import p097h4.t;
import p125j6.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ i a(d dVar) {
        t.f((Context) dVar.a(Context.class));
        return t.c().g(a.f26126g);
    }

    public static /* synthetic */ i b(d dVar) {
        t.f((Context) dVar.a(Context.class));
        return t.c().g(a.f26127h);
    }

    public static /* synthetic */ i c(d dVar) {
        t.f((Context) dVar.a(Context.class));
        return t.c().g(a.f26127h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        return Arrays.asList(c.e(i.class).h(LIBRARY_NAME).b(q.l(Context.class)).f(new g() { // from class: R5.c
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return TransportRegistrar.c(dVar);
            }
        }).d(), c.c(A.a(R5.a.class, i.class)).b(q.l(Context.class)).f(new g() { // from class: R5.d
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return TransportRegistrar.b(dVar);
            }
        }).d(), c.c(A.a(b.class, i.class)).b(q.l(Context.class)).f(new g() { // from class: R5.e
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return TransportRegistrar.a(dVar);
            }
        }).d(), h.b(LIBRARY_NAME, "18.2.0"));
    }
}
