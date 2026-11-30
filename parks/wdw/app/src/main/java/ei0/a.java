package ei0;

import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class a<E> extends x<Object> {
    public static final y c = new C0019a();
    private final Class<E> a;
    private final x<E> b;

    /* JADX INFO: renamed from: ei0.a$a, reason: collision with other inner class name */
    class C0019a implements y {
        C0019a() {
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
            Type type = typeToken.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type typeG = di0.b.g(type);
            return new a(eVar, eVar.l(TypeToken.get(typeG)), di0.b.k(typeG));
        }
    }

    public a(com.newrelic.com.google.gson.e eVar, x<E> xVar, Class<E> cls) {
        this.b = new m(eVar, xVar, cls);
        this.a = cls;
    }

    @Override // com.newrelic.com.google.gson.x
    public Object b(ii0.a aVar) throws IOException {
        if (aVar.z0() == ii0.b.NULL) {
            aVar.o0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.b();
        while (aVar.Q()) {
            arrayList.add(this.b.b(aVar));
        }
        aVar.H();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.a, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // com.newrelic.com.google.gson.x
    public void d(ii0.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.b0();
            return;
        }
        cVar.q();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.b.d(cVar, (E) Array.get(obj, i));
        }
        cVar.H();
    }
}
