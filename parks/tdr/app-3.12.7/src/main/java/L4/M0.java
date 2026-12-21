package L4;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class M0 implements T5.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f5645f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final T5.b f5646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final T5.b f5647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final T5.c f5648i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f5649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f5650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f5651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T5.c f5652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Q0 f5653e = new Q0(this);

    static {
        T5.b.C0126b c0126bA = T5.b.a("key");
        G0 g10 = new G0();
        g10.a(1);
        f5646g = c0126bA.b(g10.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("value");
        G0 g11 = new G0();
        g11.a(2);
        f5647h = c0126bA2.b(g11.b()).a();
        f5648i = new T5.c() { // from class: L4.L0
            @Override // T5.c
            public final void a(Object obj, Object obj2) throws IOException {
                M0.k((Map.Entry) obj, (T5.d) obj2);
            }
        };
    }

    M0(OutputStream outputStream, Map map, Map map2, T5.c cVar) {
        this.f5649a = outputStream;
        this.f5650b = map;
        this.f5651c = map2;
        this.f5652d = cVar;
    }

    static /* synthetic */ void k(Map.Entry entry, T5.d dVar) throws IOException {
        dVar.e(f5646g, entry.getKey());
        dVar.e(f5647h, entry.getValue());
    }

    private static int l(T5.b bVar) {
        K0 k10 = (K0) bVar.c(K0.class);
        if (k10 != null) {
            return k10.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final long m(T5.c cVar, Object obj) throws IOException {
        H0 h10 = new H0();
        try {
            OutputStream outputStream = this.f5649a;
            this.f5649a = h10;
            try {
                cVar.a(obj, this);
                this.f5649a = outputStream;
                long jA = h10.a();
                h10.close();
                return jA;
            } catch (Throwable th) {
                this.f5649a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                h10.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static K0 n(T5.b bVar) {
        K0 k10 = (K0) bVar.c(K0.class);
        if (k10 != null) {
            return k10;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final M0 o(T5.c cVar, T5.b bVar, Object obj, boolean z10) throws IOException {
        long jM = m(cVar, obj);
        if (z10 && jM == 0) {
            return this;
        }
        r((l(bVar) << 3) | 2);
        s(jM);
        cVar.a(obj, this);
        return this;
    }

    private final M0 p(T5.e eVar, T5.b bVar, Object obj, boolean z10) throws IOException {
        this.f5653e.b(bVar, z10);
        eVar.a(obj, this.f5653e);
        return this;
    }

    private static ByteBuffer q(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void r(int i10) throws IOException {
        while (true) {
            int i11 = i10 & 127;
            if ((i10 & (-128)) == 0) {
                this.f5649a.write(i11);
                return;
            } else {
                this.f5649a.write(i11 | 128);
                i10 >>>= 7;
            }
        }
    }

    private final void s(long j10) throws IOException {
        while (true) {
            int i10 = ((int) j10) & 127;
            if (((-128) & j10) == 0) {
                this.f5649a.write(i10);
                return;
            } else {
                this.f5649a.write(i10 | 128);
                j10 >>>= 7;
            }
        }
    }

    final T5.d a(T5.b bVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        r((l(bVar) << 3) | 1);
        this.f5649a.write(q(8).putDouble(d10).array());
        return this;
    }

    @Override // T5.d
    public final /* synthetic */ T5.d b(T5.b bVar, boolean z10) throws IOException {
        h(bVar, z10 ? 1 : 0, true);
        return this;
    }

    @Override // T5.d
    public final /* synthetic */ T5.d c(T5.b bVar, long j10) throws IOException {
        i(bVar, j10, true);
        return this;
    }

    @Override // T5.d
    public final /* synthetic */ T5.d d(T5.b bVar, int i10) throws IOException {
        h(bVar, i10, true);
        return this;
    }

    @Override // T5.d
    public final T5.d e(T5.b bVar, Object obj) throws IOException {
        g(bVar, obj, true);
        return this;
    }

    final T5.d f(T5.b bVar, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        r((l(bVar) << 3) | 5);
        this.f5649a.write(q(4).putFloat(f10).array());
        return this;
    }

    final T5.d g(T5.b bVar, Object obj, boolean z10) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    r((l(bVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f5645f);
                    r(bytes.length);
                    this.f5649a.write(bytes);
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
                    o(f5648i, bVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    a(bVar, ((Double) obj).doubleValue(), z10);
                    return this;
                }
                if (obj instanceof Float) {
                    f(bVar, ((Float) obj).floatValue(), z10);
                    return this;
                }
                if (obj instanceof Number) {
                    i(bVar, ((Number) obj).longValue(), z10);
                    return this;
                }
                if (obj instanceof Boolean) {
                    h(bVar, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    T5.c cVar = (T5.c) this.f5650b.get(obj.getClass());
                    if (cVar != null) {
                        o(cVar, bVar, obj, z10);
                        return this;
                    }
                    T5.e eVar = (T5.e) this.f5651c.get(obj.getClass());
                    if (eVar != null) {
                        p(eVar, bVar, obj, z10);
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
                    o(this.f5652d, bVar, obj, z10);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    r((l(bVar) << 3) | 2);
                    r(bArr.length);
                    this.f5649a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final M0 h(T5.b bVar, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            K0 k0N = n(bVar);
            int iOrdinal = k0N.zzb().ordinal();
            if (iOrdinal == 0) {
                r(k0N.zza() << 3);
                r(i10);
                return this;
            }
            if (iOrdinal == 1) {
                r(k0N.zza() << 3);
                r((i10 + i10) ^ (i10 >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                r((k0N.zza() << 3) | 5);
                this.f5649a.write(q(4).putInt(i10).array());
                return this;
            }
        }
        return this;
    }

    final M0 i(T5.b bVar, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            K0 k0N = n(bVar);
            int iOrdinal = k0N.zzb().ordinal();
            if (iOrdinal == 0) {
                r(k0N.zza() << 3);
                s(j10);
                return this;
            }
            if (iOrdinal == 1) {
                r(k0N.zza() << 3);
                s((j10 >> 63) ^ (j10 + j10));
                return this;
            }
            if (iOrdinal == 2) {
                r((k0N.zza() << 3) | 1);
                this.f5649a.write(q(8).putLong(j10).array());
                return this;
            }
        }
        return this;
    }

    final M0 j(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        T5.c cVar = (T5.c) this.f5650b.get(obj.getClass());
        if (cVar == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        cVar.a(obj, this);
        return this;
    }
}
