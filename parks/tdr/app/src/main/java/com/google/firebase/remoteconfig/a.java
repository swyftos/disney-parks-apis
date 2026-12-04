package com.google.firebase.remoteconfig;

import X4.AbstractC0766j;
import X4.C0769m;
import X4.InterfaceC0759c;
import X4.InterfaceC0765i;
import android.content.Context;
import android.util.Log;
import com.google.firebase.abt.AbtException;
import com.google.firebase.e;
import com.google.firebase.remoteconfig.a;
import com.google.firebase.remoteconfig.internal.d;
import com.google.firebase.remoteconfig.internal.j;
import com.google.firebase.remoteconfig.internal.l;
import com.google.firebase.remoteconfig.internal.m;
import com.google.firebase.remoteconfig.internal.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p011e6.f;
import p041o6.g;

/* JADX INFO: compiled from: FirebaseRemoteConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {
    public static final byte[] l = new byte[0];
    private final Context a;
    private final e b;
    private final A5.b c;
    private final Executor d;
    private final d e;
    private final d f;
    private final d g;
    private final j h;
    private final l i;
    private final m j;
    private final f k;

    a(Context context, e eVar, f fVar, A5.b bVar, Executor executor, d dVar, d dVar2, d dVar3, j jVar, l lVar, m mVar) {
        this.a = context;
        this.b = eVar;
        this.k = fVar;
        this.c = bVar;
        this.d = executor;
        this.e = dVar;
        this.f = dVar2;
        this.g = dVar3;
        this.h = jVar;
        this.i = lVar;
        this.j = mVar;
    }

    public static /* synthetic */ Void a(a aVar, g gVar) {
        aVar.j.h(gVar);
        return null;
    }

    public static /* synthetic */ AbstractC0766j f(final a aVar, AbstractC0766j abstractC0766j, AbstractC0766j abstractC0766j2, AbstractC0766j abstractC0766j3) {
        aVar.getClass();
        if (!abstractC0766j.r() || abstractC0766j.n() == null) {
            return C0769m.f(Boolean.FALSE);
        }
        com.google.firebase.remoteconfig.internal.e eVar = (com.google.firebase.remoteconfig.internal.e) abstractC0766j.n();
        return (!abstractC0766j2.r() || n(eVar, (com.google.firebase.remoteconfig.internal.e) abstractC0766j2.n())) ? aVar.f.i(eVar).k(aVar.d, new InterfaceC0759c() { // from class: o6.f
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j4) {
                return Boolean.valueOf(this.a.o(abstractC0766j4));
            }
        }) : C0769m.f(Boolean.FALSE);
    }

    public static a k() {
        return l(e.k());
    }

    public static a l(e eVar) {
        return ((c) eVar.i(c.class)).e();
    }

    private static boolean n(com.google.firebase.remoteconfig.internal.e eVar, com.google.firebase.remoteconfig.internal.e eVar2) {
        return eVar2 == null || !eVar.e().equals(eVar2.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(AbstractC0766j<com.google.firebase.remoteconfig.internal.e> abstractC0766j) {
        if (!abstractC0766j.r()) {
            return false;
        }
        this.e.d();
        if (abstractC0766j.n() != null) {
            u(abstractC0766j.n().c());
            return true;
        }
        Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
        return true;
    }

    private AbstractC0766j<Void> r(Map<String, String> map) {
        try {
            return this.g.i(com.google.firebase.remoteconfig.internal.e.g().b(map).a()).s(new InterfaceC0765i() { // from class: o6.a
                @Override // X4.InterfaceC0765i
                public final AbstractC0766j a(Object obj) {
                    return C0769m.f(null);
                }
            });
        } catch (JSONException e) {
            Log.e("FirebaseRemoteConfig", "The provided defaults map could not be processed.", e);
            return C0769m.f(null);
        }
    }

    static List<Map<String, String>> t(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    public AbstractC0766j<Boolean> g() {
        final AbstractC0766j<com.google.firebase.remoteconfig.internal.e> abstractC0766jE = this.e.e();
        final AbstractC0766j<com.google.firebase.remoteconfig.internal.e> abstractC0766jE2 = this.f.e();
        return C0769m.k(abstractC0766jE, abstractC0766jE2).l(this.d, new InterfaceC0759c() { // from class: o6.d
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j) {
                return a.f(this.a, abstractC0766jE, abstractC0766jE2, abstractC0766j);
            }
        });
    }

    public AbstractC0766j<Void> h() {
        return this.h.h().s(new InterfaceC0765i() { // from class: o6.e
            @Override // X4.InterfaceC0765i
            public final AbstractC0766j a(Object obj) {
                return C0769m.f(null);
            }
        });
    }

    public AbstractC0766j<Boolean> i() {
        return h().t(this.d, new InterfaceC0765i() { // from class: o6.c
            @Override // X4.InterfaceC0765i
            public final AbstractC0766j a(Object obj) {
                return this.a.g();
            }
        });
    }

    public boolean j(String str) {
        return this.i.d(str);
    }

    public String m(String str) {
        return this.i.f(str);
    }

    public AbstractC0766j<Void> p(final g gVar) {
        return C0769m.c(this.d, new Callable() { // from class: o6.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return a.a(this.a, gVar);
            }
        });
    }

    public AbstractC0766j<Void> q(int i) {
        return r(o.a(this.a, i));
    }

    void s() {
        this.f.e();
        this.g.e();
        this.e.e();
    }

    void u(JSONArray jSONArray) {
        if (this.c == null) {
            return;
        }
        try {
            this.c.k(t(jSONArray));
        } catch (AbtException e) {
            Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e);
        } catch (JSONException e2) {
            Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e2);
        }
    }
}
