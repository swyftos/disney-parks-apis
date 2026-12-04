package Z5;

import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ProtobufEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class h {
    private final Map<Class<?>, W5.c<?>> a;
    private final Map<Class<?>, W5.e<?>> b;
    private final W5.c<Object> c;

    /* JADX INFO: compiled from: ProtobufEncoder.java */
    public static final class a implements X5.b<a> {
        private static final W5.c<Object> d = new W5.c() { // from class: Z5.g
            @Override // W5.c
            public final void a(Object obj, Object obj2) {
                h.a.b(obj, (W5.d) obj2);
            }
        };
        private final Map<Class<?>, W5.c<?>> a = new HashMap();
        private final Map<Class<?>, W5.e<?>> b = new HashMap();
        private W5.c<Object> c = d;

        public static /* synthetic */ void b(Object obj, W5.d dVar) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h c() {
            return new h(new HashMap(this.a), new HashMap(this.b), this.c);
        }

        public a d(X5.a aVar) {
            aVar.a(this);
            return this;
        }

        @Override // X5.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public <U> a a(Class<U> cls, W5.c<? super U> cVar) {
            this.a.put(cls, cVar);
            this.b.remove(cls);
            return this;
        }
    }

    h(Map<Class<?>, W5.c<?>> map, Map<Class<?>, W5.e<?>> map2, W5.c<Object> cVar) {
        this.a = map;
        this.b = map2;
        this.c = cVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) throws IOException {
        new f(outputStream, this.a, this.b, this.c).s(obj);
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
