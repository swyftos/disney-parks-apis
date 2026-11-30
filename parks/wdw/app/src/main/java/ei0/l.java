package ei0;

import com.newrelic.com.google.gson.r;
import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.s;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class l<T> extends x<T> {
    private final s<T> a;
    private final com.newrelic.com.google.gson.j<T> b;
    final com.newrelic.com.google.gson.e c;
    private final TypeToken<T> d;
    private final y e;
    private final l<T>.b f = new b();
    private x<T> g;

    private final class b implements r, com.newrelic.com.google.gson.i {
        private b() {
        }

        @Override // com.newrelic.com.google.gson.r
        public com.newrelic.com.google.gson.k serialize(Object obj) {
            return l.this.c.y(obj);
        }
    }

    private static final class c implements y {
        private final TypeToken<?> a;
        private final boolean b;
        private final Class<?> c;
        private final s<?> d;
        private final com.newrelic.com.google.gson.j<?> e;

        c(Object obj, TypeToken<?> typeToken, boolean z, Class<?> cls) {
            s<?> sVar = obj instanceof s ? (s) obj : null;
            this.d = sVar;
            com.newrelic.com.google.gson.j<?> jVar = obj instanceof com.newrelic.com.google.gson.j ? (com.newrelic.com.google.gson.j) obj : null;
            this.e = jVar;
            di0.a.a((sVar == null && jVar == null) ? false : true);
            this.a = typeToken;
            this.b = z;
            this.c = cls;
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
            boolean zIsAssignableFrom;
            TypeToken<?> typeToken2 = this.a;
            if (typeToken2 != null) {
                zIsAssignableFrom = typeToken2.equals(typeToken) || (this.b && this.a.getType() == typeToken.getRawType());
            } else {
                zIsAssignableFrom = this.c.isAssignableFrom(typeToken.getRawType());
            }
            if (zIsAssignableFrom) {
                return new l(this.d, this.e, eVar, typeToken, this);
            }
            return null;
        }
    }

    public l(s<T> sVar, com.newrelic.com.google.gson.j<T> jVar, com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken, y yVar) {
        this.a = sVar;
        this.b = jVar;
        this.c = eVar;
        this.d = typeToken;
        this.e = yVar;
    }

    private x<T> e() {
        x<T> xVar = this.g;
        if (xVar != null) {
            return xVar;
        }
        x<T> xVarN = this.c.n(this.e, this.d);
        this.g = xVarN;
        return xVarN;
    }

    public static y f(TypeToken<?> typeToken, Object obj) {
        return new c(obj, typeToken, typeToken.getType() == typeToken.getRawType(), null);
    }

    @Override // com.newrelic.com.google.gson.x
    public T b(ii0.a aVar) throws IOException {
        if (this.b == null) {
            return e().b(aVar);
        }
        com.newrelic.com.google.gson.k kVarA = di0.l.a(aVar);
        if (kVarA.l()) {
            return null;
        }
        return this.b.deserialize(kVarA, this.d.getType(), this.f);
    }

    @Override // com.newrelic.com.google.gson.x
    public void d(ii0.c cVar, T t) throws IOException {
        s<T> sVar = this.a;
        if (sVar == null) {
            e().d(cVar, t);
        } else if (t == null) {
            cVar.b0();
        } else {
            di0.l.b(sVar.serialize(t, this.d.getType(), this.f), cVar);
        }
    }
}
