package oc0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class h {
    private final Map<Class<?>, lc0.d<?>> a;
    private final Map<Class<?>, lc0.f<?>> b;
    private final lc0.d<Object> c;

    public static final class a implements mc0.b<a> {
        private static final lc0.d<Object> d = new lc0.d() { // from class: oc0.g
            @Override // lc0.d
            public final void encode(Object obj, Object obj2) {
                h.a.a(obj, (lc0.e) obj2);
            }
        };
        private final Map<Class<?>, lc0.d<?>> a = new HashMap();
        private final Map<Class<?>, lc0.f<?>> b = new HashMap();
        private lc0.d<Object> c = d;

        public static /* synthetic */ void a(Object obj, lc0.e eVar) {
            throw new lc0.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h b() {
            return new h(new HashMap(this.a), new HashMap(this.b), this.c);
        }

        public a c(mc0.a aVar) {
            aVar.configure(this);
            return this;
        }

        @Override // mc0.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public <U> a registerEncoder(Class<U> cls, lc0.d<? super U> dVar) {
            this.a.put(cls, dVar);
            this.b.remove(cls);
            return this;
        }
    }

    h(Map<Class<?>, lc0.d<?>> map, Map<Class<?>, lc0.f<?>> map2, lc0.d<Object> dVar) {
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
