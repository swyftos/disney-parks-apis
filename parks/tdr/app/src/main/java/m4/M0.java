package M4;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class M0 implements W5.d {
    private static final Charset f = Charset.forName("UTF-8");
    private static final W5.b g;
    private static final W5.b h;
    private static final W5.c i;
    private OutputStream a;
    private final Map b;
    private final Map c;
    private final W5.c d;
    private final Q0 e = new Q0(this);

    static {
        W5.b.C0040b c0040bA = W5.b.a("key");
        G0 g0 = new G0();
        g0.a(1);
        g = c0040bA.b(g0.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("value");
        G0 g1 = new G0();
        g1.a(2);
        h = c0040bA2.b(g1.b()).a();
        i = new W5.c() { // from class: M4.L0
            @Override // W5.c
            public final void a(Object obj, Object obj2) throws IOException {
                M0.k((Map.Entry) obj, (W5.d) obj2);
            }
        };
    }

    M0(OutputStream outputStream, Map map, Map map2, W5.c cVar) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = cVar;
    }

    static /* synthetic */ void k(Map.Entry entry, W5.d dVar) throws IOException {
        dVar.a(g, entry.getKey());
        dVar.a(h, entry.getValue());
    }

    private static int l(W5.b bVar) {
        K0 k0 = (K0) bVar.c(K0.class);
        if (k0 != null) {
            return k0.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final long m(W5.c cVar, Object obj) throws IOException {
        H0 h0 = new H0();
        try {
            OutputStream outputStream = this.a;
            this.a = h0;
            try {
                cVar.a(obj, this);
                this.a = outputStream;
                long jA = h0.a();
                h0.close();
                return jA;
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                h0.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static K0 n(W5.b bVar) {
        K0 k0 = (K0) bVar.c(K0.class);
        if (k0 != null) {
            return k0;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final M0 o(W5.c cVar, W5.b bVar, Object obj, boolean z) throws IOException {
        long jM = m(cVar, obj);
        if (z && jM == 0) {
            return this;
        }
        r((l(bVar) << 3) | 2);
        s(jM);
        cVar.a(obj, this);
        return this;
    }

    private final M0 p(W5.e eVar, W5.b bVar, Object obj, boolean z) throws IOException {
        this.e.a(bVar, z);
        eVar.a(obj, this.e);
        return this;
    }

    private static ByteBuffer q(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void r(int i2) throws IOException {
        while (true) {
            int i3 = i2 & 127;
            if ((i2 & (-128)) == 0) {
                this.a.write(i3);
                return;
            } else {
                this.a.write(i3 | 128);
                i2 >>>= 7;
            }
        }
    }

    private final void s(long j) throws IOException {
        while (true) {
            int i2 = ((int) j) & 127;
            if (((-128) & j) == 0) {
                this.a.write(i2);
                return;
            } else {
                this.a.write(i2 | 128);
                j >>>= 7;
            }
        }
    }

    @Override // W5.d
    public final W5.d a(W5.b bVar, Object obj) throws IOException {
        g(bVar, obj, true);
        return this;
    }

    final W5.d b(W5.b bVar, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        r((l(bVar) << 3) | 1);
        this.a.write(q(8).putDouble(d).array());
        return this;
    }

    @Override // W5.d
    public final /* synthetic */ W5.d c(W5.b bVar, int i2) throws IOException {
        h(bVar, i2, true);
        return this;
    }

    @Override // W5.d
    public final /* synthetic */ W5.d d(W5.b bVar, long j) throws IOException {
        i(bVar, j, true);
        return this;
    }

    @Override // W5.d
    public final /* synthetic */ W5.d e(W5.b bVar, boolean z) throws IOException {
        h(bVar, z ? 1 : 0, true);
        return this;
    }

    final W5.d f(W5.b bVar, float f2, boolean z) throws IOException {
        if (z && f2 == 0.0f) {
            return this;
        }
        r((l(bVar) << 3) | 5);
        this.a.write(q(4).putFloat(f2).array());
        return this;
    }

    final W5.d g(W5.b bVar, Object obj, boolean z) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    r((l(bVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f);
                    r(bytes.length);
                    this.a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    g(bVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    o(i, bVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    b(bVar, ((Double) obj).doubleValue(), z);
                    return this;
                }
                if (obj instanceof Float) {
                    f(bVar, ((Float) obj).floatValue(), z);
                    return this;
                }
                if (obj instanceof Number) {
                    i(bVar, ((Number) obj).longValue(), z);
                    return this;
                }
                if (obj instanceof Boolean) {
                    h(bVar, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    W5.c cVar = (W5.c) this.b.get(obj.getClass());
                    if (cVar != null) {
                        o(cVar, bVar, obj, z);
                        return this;
                    }
                    W5.e eVar = (W5.e) this.c.get(obj.getClass());
                    if (eVar != null) {
                        p(eVar, bVar, obj, z);
                        return this;
                    }
                    if (obj instanceof I0) {
                        h(bVar, ((I0) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        h(bVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    o(this.d, bVar, obj, z);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    r((l(bVar) << 3) | 2);
                    r(bArr.length);
                    this.a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final M0 h(W5.b bVar, int i2, boolean z) throws IOException {
        if (!z || i2 != 0) {
            K0 k0N = n(bVar);
            int iOrdinal = k0N.zzb().ordinal();
            if (iOrdinal == 0) {
                r(k0N.zza() << 3);
                r(i2);
                return this;
            }
            if (iOrdinal == 1) {
                r(k0N.zza() << 3);
                r((i2 + i2) ^ (i2 >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                r((k0N.zza() << 3) | 5);
                this.a.write(q(4).putInt(i2).array());
                return this;
            }
        }
        return this;
    }

    final M0 i(W5.b bVar, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            K0 k0N = n(bVar);
            int iOrdinal = k0N.zzb().ordinal();
            if (iOrdinal == 0) {
                r(k0N.zza() << 3);
                s(j);
                return this;
            }
            if (iOrdinal == 1) {
                r(k0N.zza() << 3);
                s((j >> 63) ^ (j + j));
                return this;
            }
            if (iOrdinal == 2) {
                r((k0N.zza() << 3) | 1);
                this.a.write(q(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    final M0 j(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        W5.c cVar = (W5.c) this.b.get(obj.getClass());
        if (cVar == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        cVar.a(obj, this);
        return this;
    }
}
