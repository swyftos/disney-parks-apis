package com.google.firebase.datatransport;

import ac0.h;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import gb0.c;
import gb0.d;
import gb0.d0;
import gb0.g;
import gb0.q;
import ib0.b;
import java.util.Arrays;
import java.util.List;
import t80.i;
import v80.t;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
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
        return Arrays.asList(c.e(i.class).g(LIBRARY_NAME).b(q.k(Context.class)).e(new g() { // from class: ib0.c
            @Override // gb0.g
            public final Object a(gb0.d dVar) {
                return TransportRegistrar.c(dVar);
            }
        }).d(), c.c(d0.a(ib0.a.class, i.class)).b(q.k(Context.class)).e(new g() { // from class: ib0.d
            @Override // gb0.g
            public final Object a(gb0.d dVar) {
                return TransportRegistrar.b(dVar);
            }
        }).d(), c.c(d0.a(b.class, i.class)).b(q.k(Context.class)).e(new g() { // from class: ib0.e
            @Override // gb0.g
            public final Object a(gb0.d dVar) {
                return TransportRegistrar.a(dVar);
            }
        }).d(), h.b(LIBRARY_NAME, "18.2.0"));
    }
}
