package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import bd0.h;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import hc0.c;
import hc0.d;
import hc0.d0;
import hc0.g;
import hc0.q;
import java.util.Arrays;
import java.util.List;
import jc0.b;
import k90.i;
import m90.t;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ i a(d dVar) {
        t.f((Context) dVar.get(Context.class));
        return t.c().g(a.g);
    }

    public static /* synthetic */ i b(d dVar) {
        t.f((Context) dVar.get(Context.class));
        return t.c().g(a.h);
    }

    public static /* synthetic */ i c(d dVar) {
        t.f((Context) dVar.get(Context.class));
        return t.c().g(a.h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        return Arrays.asList(c.e(i.class).g(LIBRARY_NAME).b(q.k(Context.class)).e(new g() { // from class: jc0.c
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return TransportRegistrar.c(dVar);
            }
        }).d(), c.c(d0.a(jc0.a.class, i.class)).b(q.k(Context.class)).e(new g() { // from class: jc0.d
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return TransportRegistrar.b(dVar);
            }
        }).d(), c.c(d0.a(b.class, i.class)).b(q.k(Context.class)).e(new g() { // from class: jc0.e
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return TransportRegistrar.a(dVar);
            }
        }).d(), h.b(LIBRARY_NAME, "18.2.0"));
    }
}
