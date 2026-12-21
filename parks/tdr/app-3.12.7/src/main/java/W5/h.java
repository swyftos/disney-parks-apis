package W5;

import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ProtobufEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, T5.c<?>> f12738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, T5.e<?>> f12739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T5.c<Object> f12740c;

    /* JADX INFO: compiled from: ProtobufEncoder.java */
    public static final class a implements U5.b<a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.c<Object> f12741d = new T5.c() { // from class: W5.g
            @Override // T5.c
            public final void a(Object obj, Object obj2) {
                h.a.b(obj, (T5.d) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, T5.c<?>> f12742a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<Class<?>, T5.e<?>> f12743b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T5.c<Object> f12744c = f12741d;

        public static /* synthetic */ void b(Object obj, T5.d dVar) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h c() {
            return new h(new HashMap(this.f12742a), new HashMap(this.f12743b), this.f12744c);
        }

        public a d(U5.a aVar) {
            aVar.a(this);
            return this;
        }

        @Override // U5.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public <U> a a(Class<U> cls, T5.c<? super U> cVar) {
            this.f12742a.put(cls, cVar);
            this.f12743b.remove(cls);
            return this;
        }
    }

    h(Map<Class<?>, T5.c<?>> map, Map<Class<?>, T5.e<?>> map2, T5.c<Object> cVar) {
        this.f12738a = map;
        this.f12739b = map2;
        this.f12740c = cVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) throws IOException {
        new f(outputStream, this.f12738a, this.f12739b, this.f12740c).s(obj);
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
