package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import ba0.i;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import da0.t;
import id0.h;
import java.util.Arrays;
import java.util.List;
import oc0.c;
import oc0.d;
import oc0.d0;
import oc0.g;
import oc0.q;
import qc0.b;

/* JADX INFO: loaded from: classes35.dex */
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
        return Arrays.asList(c.c(i.class).g(LIBRARY_NAME).b(q.j(Context.class)).e(new g() { // from class: qc0.c
            @Override // oc0.g
            public final Object a(oc0.d dVar) {
                return TransportRegistrar.c(dVar);
            }
        }).d(), c.e(d0.a(qc0.a.class, i.class)).b(q.j(Context.class)).e(new g() { // from class: qc0.d
            @Override // oc0.g
            public final Object a(oc0.d dVar) {
                return TransportRegistrar.b(dVar);
            }
        }).d(), c.e(d0.a(b.class, i.class)).b(q.j(Context.class)).e(new g() { // from class: qc0.e
            @Override // oc0.g
            public final Object a(oc0.d dVar) {
                return TransportRegistrar.a(dVar);
            }
        }).d(), h.b(LIBRARY_NAME, "18.2.0"));
    }
}
