package di0;

import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements y, Cloneable {
    public static final d g = new d();
    private double a = -1.0d;
    private int b = 136;
    private boolean c = true;
    private boolean d;
    private List<com.newrelic.com.google.gson.a> e;
    private List<com.newrelic.com.google.gson.a> f;

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends x<T> {
        private x<T> a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ com.newrelic.com.google.gson.e d;
        final /* synthetic */ TypeToken e;

        a(boolean z, boolean z2, com.newrelic.com.google.gson.e eVar, TypeToken typeToken) {
            this.b = z;
            this.c = z2;
            this.d = eVar;
            this.e = typeToken;
        }

        private x<T> e() {
            x<T> xVar = this.a;
            if (xVar != null) {
                return xVar;
            }
            x<T> xVarN = this.d.n(d.this, this.e);
            this.a = xVarN;
            return xVarN;
        }

        @Override // com.newrelic.com.google.gson.x
        public T b(ii0.a aVar) throws IOException {
            if (!this.b) {
                return e().b(aVar);
            }
            aVar.l1();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        public void d(ii0.c cVar, T t) throws IOException {
            if (this.c) {
                cVar.b0();
            } else {
                e().d(cVar, t);
            }
        }
    }

    public d() {
        List<com.newrelic.com.google.gson.a> list = Collections.EMPTY_LIST;
        this.e = list;
        this.f = list;
    }

    private boolean d(Class<?> cls) {
        if (this.a == -1.0d || m((ci0.d) cls.getAnnotation(ci0.d.class), (ci0.e) cls.getAnnotation(ci0.e.class))) {
            return (!this.c && h(cls)) || g(cls);
        }
        return true;
    }

    private boolean e(Class<?> cls, boolean z) {
        Iterator<com.newrelic.com.google.gson.a> it = (z ? this.e : this.f).iterator();
        while (it.hasNext()) {
            if (it.next().shouldSkipClass(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean g(Class<?> cls) {
        if (Enum.class.isAssignableFrom(cls) || i(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    private boolean h(Class<?> cls) {
        return cls.isMemberClass() && !i(cls);
    }

    private boolean i(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean j(ci0.d dVar) {
        return dVar == null || dVar.value() <= this.a;
    }

    private boolean k(ci0.e eVar) {
        return eVar == null || eVar.value() > this.a;
    }

    private boolean m(ci0.d dVar, ci0.e eVar) {
        return j(dVar) && k(eVar);
    }

    @Override // com.newrelic.com.google.gson.y
    public <T> x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        boolean zD = d(rawType);
        boolean z = zD || e(rawType, true);
        boolean z2 = zD || e(rawType, false);
        if (z || z2) {
            return new a(z2, z, eVar, typeToken);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public boolean c(Class<?> cls, boolean z) {
        return d(cls) || e(cls, z);
    }

    public boolean f(Field field, boolean z) {
        ci0.a aVar;
        if ((this.b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.a != -1.0d && !m((ci0.d) field.getAnnotation(ci0.d.class), (ci0.e) field.getAnnotation(ci0.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.d && ((aVar = (ci0.a) field.getAnnotation(ci0.a.class)) == null || (!z ? aVar.deserialize() : aVar.serialize()))) {
            return true;
        }
        if ((!this.c && h(field.getType())) || g(field.getType())) {
            return true;
        }
        List<com.newrelic.com.google.gson.a> list = z ? this.e : this.f;
        if (list.isEmpty()) {
            return false;
        }
        com.newrelic.com.google.gson.b bVar = new com.newrelic.com.google.gson.b(field);
        Iterator<com.newrelic.com.google.gson.a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().a(bVar)) {
                return true;
            }
        }
        return false;
    }
}
