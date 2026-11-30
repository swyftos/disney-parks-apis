package vc0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes35.dex */
public class h {
    private final Map<Class<?>, sc0.d<?>> a;
    private final Map<Class<?>, sc0.f<?>> b;
    private final sc0.d<Object> c;

    public static final class a implements tc0.b<a> {
        private static final sc0.d<Object> d = new sc0.d() { // from class: vc0.g
            @Override // sc0.d
            public final void encode(Object obj, Object obj2) {
                h.a.a(obj, (sc0.e) obj2);
            }
        };
        private final Map<Class<?>, sc0.d<?>> a = new HashMap();
        private final Map<Class<?>, sc0.f<?>> b = new HashMap();
        private sc0.d<Object> c = d;

        public static /* synthetic */ void a(Object obj, sc0.e eVar) {
            throw new sc0.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h b() {
            return new h(new HashMap(this.a), new HashMap(this.b), this.c);
        }

        public a c(tc0.a aVar) {
            aVar.configure(this);
            return this;
        }

        @Override // tc0.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public <U> a registerEncoder(Class<U> cls, sc0.d<? super U> dVar) {
            this.a.put(cls, dVar);
            this.b.remove(cls);
            return this;
        }
    }

    h(Map<Class<?>, sc0.d<?>> map, Map<Class<?>, sc0.f<?>> map2, sc0.d<Object> dVar) {
        this.a = map;
        this.b = map2;
        this.c = dVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) throws IOException {
        new f(outputStream, this.a, this.b, this.c).n(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
