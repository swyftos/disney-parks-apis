package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import p165m6.e;
import p165m6.i;
import p165m6.j;
import p165m6.k;
import p165m6.p;
import p165m6.q;
import p165m6.v;
import p165m6.w;
import p190o6.l;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class TreeTypeAdapter<T> extends v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q<T> f32171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j<T> f32172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final e f32173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TypeToken<T> f32174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f32175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TreeTypeAdapter<T>.b f32176f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile v<T> f32177g;

    private static final class SingleTypeFactory implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TypeToken<?> f32178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f32179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<?> f32180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final q<?> f32181d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final j<?> f32182e;

        SingleTypeFactory(Object obj, TypeToken<?> typeToken, boolean z10, Class<?> cls) {
            q<?> qVar = obj instanceof q ? (q) obj : null;
            this.f32181d = qVar;
            j<?> jVar = obj instanceof j ? (j) obj : null;
            this.f32182e = jVar;
            p190o6.a.a((qVar == null && jVar == null) ? false : true);
            this.f32178a = typeToken;
            this.f32179b = z10;
            this.f32180c = cls;
        }

        @Override // p165m6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            boolean zIsAssignableFrom;
            TypeToken<?> typeToken2 = this.f32178a;
            if (typeToken2 != null) {
                zIsAssignableFrom = typeToken2.equals(typeToken) || (this.f32179b && this.f32178a.getType() == typeToken.getRawType());
            } else {
                zIsAssignableFrom = this.f32180c.isAssignableFrom(typeToken.getRawType());
            }
            if (zIsAssignableFrom) {
                return new TreeTypeAdapter(this.f32181d, this.f32182e, eVar, typeToken, this);
            }
            return null;
        }
    }

    private final class b implements p, i {
        private b() {
        }
    }

    public TreeTypeAdapter(q<T> qVar, j<T> jVar, e eVar, TypeToken<T> typeToken, w wVar) {
        this.f32171a = qVar;
        this.f32172b = jVar;
        this.f32173c = eVar;
        this.f32174d = typeToken;
        this.f32175e = wVar;
    }

    private v<T> e() {
        v<T> vVar = this.f32177g;
        if (vVar != null) {
            return vVar;
        }
        v<T> vVarN = this.f32173c.n(this.f32175e, this.f32174d);
        this.f32177g = vVarN;
        return vVarN;
    }

    public static w f(TypeToken<?> typeToken, Object obj) {
        return new SingleTypeFactory(obj, typeToken, typeToken.getType() == typeToken.getRawType(), null);
    }

    @Override // p165m6.v
    public T b(p229r6.a aVar) throws IOException {
        if (this.f32172b == null) {
            return e().b(aVar);
        }
        k kVarA = l.a(aVar);
        if (kVarA.n()) {
            return null;
        }
        return this.f32172b.b(kVarA, this.f32174d.getType(), this.f32176f);
    }

    @Override // p165m6.v
    public void d(p229r6.c cVar, T t10) throws IOException {
        q<T> qVar = this.f32171a;
        if (qVar == null) {
            e().d(cVar, t10);
        } else if (t10 == null) {
            cVar.W();
        } else {
            l.b(qVar.a(t10, this.f32174d.getType(), this.f32176f), cVar);
        }
    }
}
