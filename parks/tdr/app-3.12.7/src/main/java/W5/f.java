package W5;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class f implements T5.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f12728f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final T5.b f12729g = T5.b.a("key").b(W5.a.b().c(1).a()).a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final T5.b f12730h = T5.b.a("value").b(W5.a.b().c(2).a()).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final T5.c<Map.Entry<Object, Object>> f12731i = new T5.c() { // from class: W5.e
        @Override // T5.c
        public final void a(Object obj, Object obj2) throws IOException {
            f.a((Map.Entry) obj, (T5.d) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f12732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, T5.c<?>> f12733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, T5.e<?>> f12734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T5.c<Object> f12735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f12736e = new i(this);

    /* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12737a;

        static {
            int[] iArr = new int[d.a.values().length];
            f12737a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12737a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12737a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    f(OutputStream outputStream, Map<Class<?>, T5.c<?>> map, Map<Class<?>, T5.e<?>> map2, T5.c<Object> cVar) {
        this.f12732a = outputStream;
        this.f12733b = map;
        this.f12734c = map2;
        this.f12735d = cVar;
    }

    public static /* synthetic */ void a(Map.Entry entry, T5.d dVar) throws IOException {
        dVar.e(f12729g, entry.getKey());
        dVar.e(f12730h, entry.getValue());
    }

    private static ByteBuffer o(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> long p(T5.c<T> cVar, T t10) throws IOException {
        b bVar = new b();
        try {
            OutputStream outputStream = this.f12732a;
            this.f12732a = bVar;
            try {
                cVar.a(t10, this);
                this.f12732a = outputStream;
                long jA = bVar.a();
                bVar.close();
                return jA;
            } catch (Throwable th) {
                this.f12732a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private <T> f q(T5.c<T> cVar, T5.b bVar, T t10, boolean z10) throws IOException {
        long jP = p(cVar, t10);
        if (z10 && jP == 0) {
            return this;
        }
        v((u(bVar) << 3) | 2);
        w(jP);
        cVar.a(t10, this);
        return this;
    }

    private <T> f r(T5.e<T> eVar, T5.b bVar, T t10, boolean z10) throws IOException {
        this.f12736e.c(bVar, z10);
        eVar.a(t10, this.f12736e);
        return this;
    }

    private static d t(T5.b bVar) {
        d dVar = (d) bVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static int u(T5.b bVar) {
        d dVar = (d) bVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private void v(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f12732a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f12732a.write(i10 & 127);
    }

    private void w(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f12732a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f12732a.write(((int) j10) & 127);
    }

    @Override // T5.d
    public T5.d e(T5.b bVar, Object obj) throws IOException {
        return h(bVar, obj, true);
    }

    T5.d f(T5.b bVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        v((u(bVar) << 3) | 1);
        this.f12732a.write(o(8).putDouble(d10).array());
        return this;
    }

    T5.d g(T5.b bVar, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        v((u(bVar) << 3) | 5);
        this.f12732a.write(o(4).putFloat(f10).array());
        return this;
    }

    T5.d h(T5.b bVar, Object obj, boolean z10) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    v((u(bVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f12728f);
                    v(bytes.length);
                    this.f12732a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(bVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    q(f12731i, bVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return f(bVar, ((Double) obj).doubleValue(), z10);
                }
                if (obj instanceof Float) {
                    return g(bVar, ((Float) obj).floatValue(), z10);
                }
                if (obj instanceof Number) {
                    return l(bVar, ((Number) obj).longValue(), z10);
                }
                if (obj instanceof Boolean) {
                    return n(bVar, ((Boolean) obj).booleanValue(), z10);
                }
                if (!(obj instanceof byte[])) {
                    T5.c<?> cVar = this.f12733b.get(obj.getClass());
                    if (cVar != null) {
                        return q(cVar, bVar, obj, z10);
                    }
                    T5.e<?> eVar = this.f12734c.get(obj.getClass());
                    if (eVar != null) {
                        return r(eVar, bVar, obj, z10);
                    }
                    if (obj instanceof c) {
                        return d(bVar, ((c) obj).getNumber());
                    }
                    return obj instanceof Enum ? d(bVar, ((Enum) obj).ordinal()) : q(this.f12735d, bVar, obj, z10);
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    v((u(bVar) << 3) | 2);
                    v(bArr.length);
                    this.f12732a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // T5.d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public f d(T5.b bVar, int i10) throws IOException {
        return j(bVar, i10, true);
    }

    f j(T5.b bVar, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            d dVarT = t(bVar);
            int i11 = a.f12737a[dVarT.intEncoding().ordinal()];
            if (i11 == 1) {
                v(dVarT.tag() << 3);
                v(i10);
                return this;
            }
            if (i11 == 2) {
                v(dVarT.tag() << 3);
                v((i10 << 1) ^ (i10 >> 31));
                return this;
            }
            if (i11 == 3) {
                v((dVarT.tag() << 3) | 5);
                this.f12732a.write(o(4).putInt(i10).array());
                return this;
            }
        }
        return this;
    }

    @Override // T5.d
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public f c(T5.b bVar, long j10) throws IOException {
        return l(bVar, j10, true);
    }

    f l(T5.b bVar, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            d dVarT = t(bVar);
            int i10 = a.f12737a[dVarT.intEncoding().ordinal()];
            if (i10 == 1) {
                v(dVarT.tag() << 3);
                w(j10);
                return this;
            }
            if (i10 == 2) {
                v(dVarT.tag() << 3);
                w((j10 >> 63) ^ (j10 << 1));
                return this;
            }
            if (i10 == 3) {
                v((dVarT.tag() << 3) | 1);
                this.f12732a.write(o(8).putLong(j10).array());
                return this;
            }
        }
        return this;
    }

    @Override // T5.d
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public f b(T5.b bVar, boolean z10) throws IOException {
        return n(bVar, z10, true);
    }

    f n(T5.b bVar, boolean z10, boolean z11) throws IOException {
        return j(bVar, z10 ? 1 : 0, z11);
    }

    f s(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        T5.c<?> cVar = this.f12733b.get(obj.getClass());
        if (cVar != null) {
            cVar.a(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }
}
