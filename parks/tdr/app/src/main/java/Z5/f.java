package Z5;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class f implements W5.d {
    private static final Charset f = Charset.forName("UTF-8");
    private static final W5.b g = W5.b.a("key").b(Z5.a.b().c(1).a()).a();
    private static final W5.b h = W5.b.a("value").b(Z5.a.b().c(2).a()).a();
    private static final W5.c<Map.Entry<Object, Object>> i = new W5.c() { // from class: Z5.e
        @Override // W5.c
        public final void a(Object obj, Object obj2) throws IOException {
            f.b((Map.Entry) obj, (W5.d) obj2);
        }
    };
    private OutputStream a;
    private final Map<Class<?>, W5.c<?>> b;
    private final Map<Class<?>, W5.e<?>> c;
    private final W5.c<Object> d;
    private final i e = new i(this);

    /* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.a.values().length];
            a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    f(OutputStream outputStream, Map<Class<?>, W5.c<?>> map, Map<Class<?>, W5.e<?>> map2, W5.c<Object> cVar) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = cVar;
    }

    public static /* synthetic */ void b(Map.Entry entry, W5.d dVar) throws IOException {
        dVar.a(g, entry.getKey());
        dVar.a(h, entry.getValue());
    }

    private static ByteBuffer o(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> long p(W5.c<T> cVar, T t) throws IOException {
        b bVar = new b();
        try {
            OutputStream outputStream = this.a;
            this.a = bVar;
            try {
                cVar.a(t, this);
                this.a = outputStream;
                long jA = bVar.a();
                bVar.close();
                return jA;
            } catch (Throwable th) {
                this.a = outputStream;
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

    private <T> f q(W5.c<T> cVar, W5.b bVar, T t, boolean z) throws IOException {
        long jP = p(cVar, t);
        if (z && jP == 0) {
            return this;
        }
        v((u(bVar) << 3) | 2);
        w(jP);
        cVar.a(t, this);
        return this;
    }

    private <T> f r(W5.e<T> eVar, W5.b bVar, T t, boolean z) throws IOException {
        this.e.c(bVar, z);
        eVar.a(t, this.e);
        return this;
    }

    private static d t(W5.b bVar) {
        d dVar = (d) bVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static int u(W5.b bVar) {
        d dVar = (d) bVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private void v(int i2) throws IOException {
        while ((i2 & (-128)) != 0) {
            this.a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.a.write(i2 & 127);
    }

    private void w(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.write(((int) j) & 127);
    }

    @Override // W5.d
    public W5.d a(W5.b bVar, Object obj) throws IOException {
        return h(bVar, obj, true);
    }

    W5.d f(W5.b bVar, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        v((u(bVar) << 3) | 1);
        this.a.write(o(8).putDouble(d).array());
        return this;
    }

    W5.d g(W5.b bVar, float f2, boolean z) throws IOException {
        if (z && f2 == 0.0f) {
            return this;
        }
        v((u(bVar) << 3) | 5);
        this.a.write(o(4).putFloat(f2).array());
        return this;
    }

    W5.d h(W5.b bVar, Object obj, boolean z) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    v((u(bVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f);
                    v(bytes.length);
                    this.a.write(bytes);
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
                    q(i, bVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return f(bVar, ((Double) obj).doubleValue(), z);
                }
                if (obj instanceof Float) {
                    return g(bVar, ((Float) obj).floatValue(), z);
                }
                if (obj instanceof Number) {
                    return l(bVar, ((Number) obj).longValue(), z);
                }
                if (obj instanceof Boolean) {
                    return n(bVar, ((Boolean) obj).booleanValue(), z);
                }
                if (!(obj instanceof byte[])) {
                    W5.c<?> cVar = this.b.get(obj.getClass());
                    if (cVar != null) {
                        return q(cVar, bVar, obj, z);
                    }
                    W5.e<?> eVar = this.c.get(obj.getClass());
                    if (eVar != null) {
                        return r(eVar, bVar, obj, z);
                    }
                    if (obj instanceof c) {
                        return c(bVar, ((c) obj).getNumber());
                    }
                    return obj instanceof Enum ? c(bVar, ((Enum) obj).ordinal()) : q(this.d, bVar, obj, z);
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    v((u(bVar) << 3) | 2);
                    v(bArr.length);
                    this.a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // W5.d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public f c(W5.b bVar, int i2) throws IOException {
        return j(bVar, i2, true);
    }

    f j(W5.b bVar, int i2, boolean z) throws IOException {
        if (!z || i2 != 0) {
            d dVarT = t(bVar);
            int i3 = a.a[dVarT.intEncoding().ordinal()];
            if (i3 == 1) {
                v(dVarT.tag() << 3);
                v(i2);
                return this;
            }
            if (i3 == 2) {
                v(dVarT.tag() << 3);
                v((i2 << 1) ^ (i2 >> 31));
                return this;
            }
            if (i3 == 3) {
                v((dVarT.tag() << 3) | 5);
                this.a.write(o(4).putInt(i2).array());
                return this;
            }
        }
        return this;
    }

    @Override // W5.d
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public f d(W5.b bVar, long j) throws IOException {
        return l(bVar, j, true);
    }

    f l(W5.b bVar, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            d dVarT = t(bVar);
            int i2 = a.a[dVarT.intEncoding().ordinal()];
            if (i2 == 1) {
                v(dVarT.tag() << 3);
                w(j);
                return this;
            }
            if (i2 == 2) {
                v(dVarT.tag() << 3);
                w((j >> 63) ^ (j << 1));
                return this;
            }
            if (i2 == 3) {
                v((dVarT.tag() << 3) | 1);
                this.a.write(o(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    @Override // W5.d
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public f e(W5.b bVar, boolean z) throws IOException {
        return n(bVar, z, true);
    }

    f n(W5.b bVar, boolean z, boolean z2) throws IOException {
        return j(bVar, z ? 1 : 0, z2);
    }

    f s(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        W5.c<?> cVar = this.b.get(obj.getClass());
        if (cVar != null) {
            cVar.a(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }
}
