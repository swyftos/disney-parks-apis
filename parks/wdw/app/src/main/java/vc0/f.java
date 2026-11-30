package vc0;

import com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes35.dex */
final class f implements sc0.e {
    private static final Charset f = Charset.forName(ViewAndSignAgreementFragment.UTF_8);
    private static final sc0.c g = sc0.c.a("key").b(vc0.a.b().c(1).a()).a();
    private static final sc0.c h = sc0.c.a("value").b(vc0.a.b().c(2).a()).a();
    private static final sc0.d<Map.Entry<Object, Object>> i = new sc0.d() { // from class: vc0.e
        @Override // sc0.d
        public final void encode(Object obj, Object obj2) throws IOException {
            f.a((Map.Entry) obj, (sc0.e) obj2);
        }
    };
    private OutputStream a;
    private final Map<Class<?>, sc0.d<?>> b;
    private final Map<Class<?>, sc0.f<?>> c;
    private final sc0.d<Object> d;
    private final i e = new i(this);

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

    f(OutputStream outputStream, Map<Class<?>, sc0.d<?>> map, Map<Class<?>, sc0.f<?>> map2, sc0.d<Object> dVar) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = dVar;
    }

    public static /* synthetic */ void a(Map.Entry entry, sc0.e eVar) throws IOException {
        eVar.add(g, entry.getKey());
        eVar.add(h, entry.getValue());
    }

    private static ByteBuffer j(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> long k(sc0.d<T> dVar, T t) throws IOException {
        b bVar = new b();
        try {
            OutputStream outputStream = this.a;
            this.a = bVar;
            try {
                dVar.encode(t, this);
                this.a = outputStream;
                long jB = bVar.b();
                bVar.close();
                return jB;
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

    private <T> f l(sc0.d<T> dVar, sc0.c cVar, T t, boolean z) throws IOException {
        long jK = k(dVar, t);
        if (z && jK == 0) {
            return this;
        }
        q((p(cVar) << 3) | 2);
        r(jK);
        dVar.encode(t, this);
        return this;
    }

    private <T> f m(sc0.f<T> fVar, sc0.c cVar, T t, boolean z) throws IOException {
        this.e.b(cVar, z);
        fVar.encode(t, this.e);
        return this;
    }

    private static d o(sc0.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new sc0.b("Field has no @Protobuf config");
    }

    private static int p(sc0.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new sc0.b("Field has no @Protobuf config");
    }

    private void q(int i2) throws IOException {
        while ((i2 & (-128)) != 0) {
            this.a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.a.write(i2 & 127);
    }

    private void r(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.write(((int) j) & 127);
    }

    sc0.e b(sc0.c cVar, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        q((p(cVar) << 3) | 1);
        this.a.write(j(8).putDouble(d).array());
        return this;
    }

    sc0.e c(sc0.c cVar, float f2, boolean z) throws IOException {
        if (z && f2 == 0.0f) {
            return this;
        }
        q((p(cVar) << 3) | 5);
        this.a.write(j(4).putFloat(f2).array());
        return this;
    }

    sc0.e d(sc0.c cVar, Object obj, boolean z) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    q((p(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f);
                    q(bytes.length);
                    this.a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    d(cVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    l(i, cVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return b(cVar, ((Double) obj).doubleValue(), z);
                }
                if (obj instanceof Float) {
                    return c(cVar, ((Float) obj).floatValue(), z);
                }
                if (obj instanceof Number) {
                    return h(cVar, ((Number) obj).longValue(), z);
                }
                if (obj instanceof Boolean) {
                    return i(cVar, ((Boolean) obj).booleanValue(), z);
                }
                if (!(obj instanceof byte[])) {
                    sc0.d<?> dVar = this.b.get(obj.getClass());
                    if (dVar != null) {
                        return l(dVar, cVar, obj, z);
                    }
                    sc0.f<?> fVar = this.c.get(obj.getClass());
                    if (fVar != null) {
                        return m(fVar, cVar, obj, z);
                    }
                    if (obj instanceof c) {
                        return add(cVar, ((c) obj).getNumber());
                    }
                    return obj instanceof Enum ? add(cVar, ((Enum) obj).ordinal()) : l(this.d, cVar, obj, z);
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    q((p(cVar) << 3) | 2);
                    q(bArr.length);
                    this.a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // sc0.e
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f add(sc0.c cVar, int i2) throws IOException {
        return f(cVar, i2, true);
    }

    f f(sc0.c cVar, int i2, boolean z) throws IOException {
        if (!z || i2 != 0) {
            d dVarO = o(cVar);
            int i3 = a.a[dVarO.intEncoding().ordinal()];
            if (i3 == 1) {
                q(dVarO.tag() << 3);
                q(i2);
                return this;
            }
            if (i3 == 2) {
                q(dVarO.tag() << 3);
                q((i2 << 1) ^ (i2 >> 31));
                return this;
            }
            if (i3 == 3) {
                q((dVarO.tag() << 3) | 5);
                this.a.write(j(4).putInt(i2).array());
                return this;
            }
        }
        return this;
    }

    @Override // sc0.e
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public f add(sc0.c cVar, long j) throws IOException {
        return h(cVar, j, true);
    }

    f h(sc0.c cVar, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            d dVarO = o(cVar);
            int i2 = a.a[dVarO.intEncoding().ordinal()];
            if (i2 == 1) {
                q(dVarO.tag() << 3);
                r(j);
                return this;
            }
            if (i2 == 2) {
                q(dVarO.tag() << 3);
                r((j >> 63) ^ (j << 1));
                return this;
            }
            if (i2 == 3) {
                q((dVarO.tag() << 3) | 1);
                this.a.write(j(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    f i(sc0.c cVar, boolean z, boolean z2) throws IOException {
        return f(cVar, z ? 1 : 0, z2);
    }

    f n(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        sc0.d<?> dVar = this.b.get(obj.getClass());
        if (dVar != null) {
            dVar.encode(obj, this);
            return this;
        }
        throw new sc0.b("No encoder for " + obj.getClass());
    }

    @Override // sc0.e
    public sc0.e add(sc0.c cVar, Object obj) throws IOException {
        return d(cVar, obj, true);
    }
}
