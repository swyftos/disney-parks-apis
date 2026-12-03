package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import p047q6.e;
import p047q6.i;
import p047q6.j;
import p047q6.k;
import p047q6.p;
import p047q6.q;
import p047q6.v;
import p047q6.w;
import p053s6.l;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class TreeTypeAdapter<T> extends v<T> {
    private final q<T> a;
    private final j<T> b;
    final e c;
    private final TypeToken<T> d;
    private final w e;
    private final TreeTypeAdapter<T>.b f = new b();
    private volatile v<T> g;

    private static final class SingleTypeFactory implements w {
        private final TypeToken<?> a;
        private final boolean b;
        private final Class<?> c;
        private final q<?> d;
        private final j<?> e;

        SingleTypeFactory(Object obj, TypeToken<?> typeToken, boolean z, Class<?> cls) {
            q<?> qVar = obj instanceof q ? (q) obj : null;
            this.d = qVar;
            j<?> jVar = obj instanceof j ? (j) obj : null;
            this.e = jVar;
            p053s6.a.a((qVar == null && jVar == null) ? false : true);
            this.a = typeToken;
            this.b = z;
            this.c = cls;
        }

        @Override // p047q6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            boolean zIsAssignableFrom;
            TypeToken<?> typeToken2 = this.a;
            if (typeToken2 != null) {
                zIsAssignableFrom = typeToken2.equals(typeToken) || (this.b && this.a.getType() == typeToken.getRawType());
            } else {
                zIsAssignableFrom = this.c.isAssignableFrom(typeToken.getRawType());
            }
            if (zIsAssignableFrom) {
                return new TreeTypeAdapter(this.d, this.e, eVar, typeToken, this);
            }
            return null;
        }
    }

    private final class b implements p, i {
        private b() {
        }
    }

    public TreeTypeAdapter(q<T> qVar, j<T> jVar, e eVar, TypeToken<T> typeToken, w wVar) {
        this.a = qVar;
        this.b = jVar;
        this.c = eVar;
        this.d = typeToken;
        this.e = wVar;
    }

    private v<T> e() {
        v<T> vVar = this.g;
        if (vVar != null) {
            return vVar;
        }
        v<T> vVarM = this.c.m(this.e, this.d);
        this.g = vVarM;
        return vVarM;
    }

    public static w f(TypeToken<?> typeToken, Object obj) {
        return new SingleTypeFactory(obj, typeToken, typeToken.getType() == typeToken.getRawType(), null);
    }

    @Override // p047q6.v
    public T b(p064v6.a aVar) throws IOException {
        if (this.b == null) {
            return e().b(aVar);
        }
        k kVarA = l.a(aVar);
        if (kVarA.n()) {
            return null;
        }
        return this.b.b(kVarA, this.d.getType(), this.f);
    }

    @Override // p047q6.v
    public void d(p064v6.c cVar, T t) throws IOException {
        q<T> qVar = this.a;
        if (qVar == null) {
            e().d(cVar, t);
        } else if (t == null) {
            cVar.Y();
        } else {
            l.b(qVar.a(t, this.d.getType(), this.f), cVar);
        }
    }
}
