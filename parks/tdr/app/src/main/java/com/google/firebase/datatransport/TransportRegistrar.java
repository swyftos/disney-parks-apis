package com.google.firebase.datatransport;

import F5.A;
import F5.c;
import F5.d;
import F5.g;
import F5.q;
import U5.b;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import g4.i;
import i4.t;
import java.util.Arrays;
import java.util.List;
import p035m6.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ i a(d dVar) {
        t.f((Context) dVar.a(Context.class));
        return t.c().g(a.g);
    }

    public static /* synthetic */ i b(d dVar) {
        t.f((Context) dVar.a(Context.class));
        return t.c().g(a.h);
    }

    public static /* synthetic */ i c(d dVar) {
        t.f((Context) dVar.a(Context.class));
        return t.c().g(a.h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        return Arrays.asList(c.e(i.class).h(LIBRARY_NAME).b(q.l(Context.class)).f(new g() { // from class: U5.c
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return TransportRegistrar.c(dVar);
            }
        }).d(), c.c(A.a(U5.a.class, i.class)).b(q.l(Context.class)).f(new g() { // from class: U5.d
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return TransportRegistrar.b(dVar);
            }
        }).d(), c.c(A.a(b.class, i.class)).b(q.l(Context.class)).f(new g() { // from class: U5.e
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return TransportRegistrar.a(dVar);
            }
        }).d(), h.b(LIBRARY_NAME, "18.2.0"));
    }
}
