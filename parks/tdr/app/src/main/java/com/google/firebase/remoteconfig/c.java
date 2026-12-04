package com.google.firebase.remoteconfig;

import B4.e;
import B4.h;
import X4.C0769m;
import android.content.Context;
import com.google.firebase.remoteconfig.c;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import com.google.firebase.remoteconfig.internal.d;
import com.google.firebase.remoteconfig.internal.j;
import com.google.firebase.remoteconfig.internal.l;
import com.google.firebase.remoteconfig.internal.m;
import com.google.firebase.remoteconfig.internal.n;
import com.google.firebase.remoteconfig.internal.p;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p011e6.f;

/* JADX INFO: compiled from: RemoteConfigComponent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c {
    private static final e j = h.d();
    private static final Random k = new Random();
    private final Map<String, a> a;
    private final Context b;
    private final ExecutorService c;
    private final com.google.firebase.e d;
    private final f e;
    private final A5.b f;
    private final p008d6.b<C5.a> g;
    private final String h;
    private Map<String, String> i;

    c(Context context, com.google.firebase.e eVar, f fVar, A5.b bVar, p008d6.b<C5.a> bVar2) {
        this(context, Executors.newCachedThreadPool(), eVar, fVar, bVar, bVar2, true);
    }

    public static /* synthetic */ C5.a a() {
        return null;
    }

    private d d(String str, String str2) {
        return d.h(Executors.newCachedThreadPool(), n.c(this.b, String.format("%s_%s_%s_%s.json", "frc", this.h, str, str2)));
    }

    private l h(d dVar, d dVar2) {
        return new l(this.c, dVar, dVar2);
    }

    static m i(Context context, String str, String str2) {
        return new m(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    private static p j(com.google.firebase.e eVar, String str, p008d6.b<C5.a> bVar) {
        if (l(eVar) && str.equals("firebase")) {
            return new p(bVar);
        }
        return null;
    }

    private static boolean k(com.google.firebase.e eVar, String str) {
        return str.equals("firebase") && l(eVar);
    }

    private static boolean l(com.google.firebase.e eVar) {
        return eVar.l().equals("[DEFAULT]");
    }

    synchronized a b(com.google.firebase.e eVar, String str, f fVar, A5.b bVar, Executor executor, d dVar, d dVar2, d dVar3, j jVar, l lVar, m mVar) {
        try {
            if (!this.a.containsKey(str)) {
                a aVar = new a(this.b, eVar, fVar, k(eVar, str) ? bVar : null, executor, dVar, dVar2, dVar3, jVar, lVar, mVar);
                aVar.s();
                this.a.put(str, aVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a.get(str);
    }

    public synchronized a c(String str) throws Throwable {
        Throwable th;
        try {
            try {
                d dVarD = d(str, "fetch");
                d dVarD2 = d(str, "activate");
                d dVarD3 = d(str, "defaults");
                m mVarI = i(this.b, this.h, str);
                l lVarH = h(dVarD2, dVarD3);
                final p pVarJ = j(this.d, str, this.g);
                if (pVarJ != null) {
                    try {
                        lVarH.b(new B4.d() { // from class: o6.h
                            @Override // B4.d
                            public final void a(Object obj, Object obj2) {
                                pVarJ.a((String) obj, (com.google.firebase.remoteconfig.internal.e) obj2);
                            }
                        });
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                return b(this.d, str, this.e, this.f, this.c, dVarD, dVarD2, dVarD3, f(str, dVarD, mVarI), lVarH, mVarI);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    a e() {
        return c("firebase");
    }

    synchronized j f(String str, d dVar, m mVar) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return new j(this.e, l(this.d) ? this.g : new p008d6.b() { // from class: o6.i
            @Override // p008d6.b
            public final Object get() {
                return c.a();
            }
        }, this.c, j, k, dVar, g(this.d.m().b(), str, mVar), mVar, this.i);
    }

    ConfigFetchHttpClient g(String str, String str2, m mVar) {
        return new ConfigFetchHttpClient(this.b, this.d.m().c(), str, str2, mVar.b(), mVar.b());
    }

    protected c(Context context, ExecutorService executorService, com.google.firebase.e eVar, f fVar, A5.b bVar, p008d6.b<C5.a> bVar2, boolean z) {
        this.a = new HashMap();
        this.i = new HashMap();
        this.b = context;
        this.c = executorService;
        this.d = eVar;
        this.e = fVar;
        this.f = bVar;
        this.g = bVar2;
        this.h = eVar.m().c();
        if (z) {
            C0769m.c(executorService, new Callable() { // from class: com.google.firebase.remoteconfig.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.e();
                }
            });
        }
    }
}
