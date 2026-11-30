package nb0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public class h {
    private final Map<Class<?>, kb0.d<?>> a;
    private final Map<Class<?>, kb0.f<?>> b;
    private final kb0.d<Object> c;

    public static final class a implements lb0.b<a> {
        private static final kb0.d<Object> d = new kb0.d() { // from class: nb0.g
            @Override // kb0.d
            public final void encode(Object obj, Object obj2) {
                h.a.a(obj, (kb0.e) obj2);
            }
        };
        private final Map<Class<?>, kb0.d<?>> a = new HashMap();
        private final Map<Class<?>, kb0.f<?>> b = new HashMap();
        private kb0.d<Object> c = d;

        public static /* synthetic */ void a(Object obj, kb0.e eVar) {
            throw new kb0.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h b() {
            return new h(new HashMap(this.a), new HashMap(this.b), this.c);
        }

        public a c(lb0.a aVar) {
            aVar.configure(this);
            return this;
        }

        @Override // lb0.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public <U> a registerEncoder(Class<U> cls, kb0.d<? super U> dVar) {
            this.a.put(cls, dVar);
            this.b.remove(cls);
            return this;
        }
    }

    h(Map<Class<?>, kb0.d<?>> map, Map<Class<?>, kb0.f<?>> map2, kb0.d<Object> dVar) {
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
