package com.google.firebase.analytics.connector.internal;

import F5.g;
import F5.q;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p035m6.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<F5.c<?>> getComponents() {
        return Arrays.asList(F5.c.e(C5.a.class).b(q.l(com.google.firebase.e.class)).b(q.l(Context.class)).b(q.l(p001a6.d.class)).f(new g() { // from class: com.google.firebase.analytics.connector.internal.a
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return C5.b.h((com.google.firebase.e) dVar.a(com.google.firebase.e.class), (Context) dVar.a(Context.class), (p001a6.d) dVar.a(p001a6.d.class));
            }
        }).e().d(), h.b("fire-analytics", "21.1.0"));
    }
}
