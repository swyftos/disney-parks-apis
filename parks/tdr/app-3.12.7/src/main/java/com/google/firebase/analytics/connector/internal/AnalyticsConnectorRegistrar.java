package com.google.firebase.analytics.connector.internal;

import C5.g;
import C5.q;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p125j6.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<C5.c<?>> getComponents() {
        return Arrays.asList(C5.c.e(p332z5.a.class).b(q.l(com.google.firebase.e.class)).b(q.l(Context.class)).b(q.l(X5.d.class)).f(new g() { // from class: com.google.firebase.analytics.connector.internal.a
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return p332z5.b.d((com.google.firebase.e) dVar.a(com.google.firebase.e.class), (Context) dVar.a(Context.class), (X5.d) dVar.a(X5.d.class));
            }
        }).e().d(), h.b("fire-analytics", "21.1.0"));
    }
}
