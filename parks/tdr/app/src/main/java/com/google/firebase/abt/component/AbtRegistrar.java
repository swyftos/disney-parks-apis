package com.google.firebase.abt.component;

import F5.c;
import F5.d;
import F5.g;
import F5.q;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p035m6.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Keep
public class AbtRegistrar implements ComponentRegistrar {
    public static /* synthetic */ a a(d dVar) {
        return new a((Context) dVar.a(Context.class), dVar.g(C5.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        return Arrays.asList(c.e(a.class).b(q.l(Context.class)).b(q.j(C5.a.class)).f(new g() { // from class: B5.a
            @Override // F5.g
            public final Object a(d dVar) {
                return AbtRegistrar.a(dVar);
            }
        }).d(), h.b("fire-abt", "21.0.1"));
    }
}
