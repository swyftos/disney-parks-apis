package com.google.firebase.remoteconfig;

import F5.d;
import F5.g;
import F5.q;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.e;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.Arrays;
import java.util.List;
import p011e6.f;
import p035m6.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Keep
public class RemoteConfigRegistrar implements ComponentRegistrar {
    public static /* synthetic */ c a(d dVar) {
        return new c((Context) dVar.a(Context.class), (e) dVar.a(e.class), (f) dVar.a(f.class), ((com.google.firebase.abt.component.a) dVar.a(com.google.firebase.abt.component.a.class)).b("frc"), dVar.g(C5.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<F5.c<?>> getComponents() {
        return Arrays.asList(F5.c.e(c.class).b(q.l(Context.class)).b(q.l(e.class)).b(q.l(f.class)).b(q.l(com.google.firebase.abt.component.a.class)).b(q.j(C5.a.class)).f(new g() { // from class: o6.j
            @Override // F5.g
            public final Object a(d dVar) {
                return RemoteConfigRegistrar.a(dVar);
            }
        }).e().d(), h.b("fire-rc", "21.1.1"));
    }
}
