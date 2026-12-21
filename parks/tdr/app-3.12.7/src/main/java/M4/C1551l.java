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

/* JADX INFO: renamed from: M4.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1551l implements T5.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f8348f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final T5.b f8349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final T5.b f8350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final T5.c f8351i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f8352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f8353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f8354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T5.c f8355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1579p f8356e = new C1579p(this);

    static {
        T5.b.C0126b c0126bA = T5.b.a("key");
        C1509f c1509f = new C1509f();
        c1509f.a(1);
        f8349g = c0126bA.b(c1509f.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("value");
        C1509f c1509f2 = new C1509f();
        c1509f2.a(2);
        f8350h = c0126bA2.b(c1509f2.b()).a();
        f8351i = new T5.c() { // from class: M4.k
            @Override // T5.c
            public final void a(Object obj, Object obj2) throws IOException {
                C1551l.k((Map.Entry) obj, (T5.d) obj2);
            }
        };
    }

    C1551l(OutputStream outputStream, Map map, Map map2, T5.c cVar) {
        this.f8352a = outputStream;
        this.f8353b = map;
        this.f8354c = map2;
        this.f8355d = cVar;
    }

    static /* synthetic */ void k(Map.Entry entry, T5.d dVar) throws IOException {
        dVar.e(f8349g, entry.getKey());
        dVar.e(f8350h, entry.getValue());
    }

    private static int l(T5.b bVar) {
        InterfaceC1537j interfaceC1537j = (InterfaceC1537j) bVar.c(InterfaceC1537j.class);
        if (interfaceC1537j != null) {
            return interfaceC1537j.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final long m(T5.c cVar, Object obj) throws IOException {
        C1516g c1516g = new C1516g();
        try {
            OutputStream outputStream = this.f8352a;
            this.f8352a = c1516g;
            try {
                cVar.a(obj, this);
                this.f8352a = outputStream;
                long jA = c1516g.a();
                c1516g.close();
                return jA;
            } catch (Throwable th) {
                this.f8352a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c1516g.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    private static InterfaceC1537j n(T5.b bVar) {
        InterfaceC1537j interfaceC1537j = (InterfaceC1537j) bVar.c(InterfaceC1537j.class);
        if (interfaceC1537j != null) {
            return interfaceC1537j;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final C1551l o(T5.c cVar, T5.b bVar, Object obj, boolean z10) throws IOException {
        long jM = m(cVar, obj);
        if (z10 && jM == 0) {
            return this;
        }
        r((l(bVar) << 3) | 2);
        s(jM);
        cVar.a(obj, this);
        return this;
    }

    private final C1551l p(T5.e eVar, T5.b bVar, Object obj, boolean z10) throws IOException {
        this.f8356e.b(bVar, z10);
        eVar.a(obj, this.f8356e);
        return this;
    }

    private static ByteBuffer q(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void r(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f8352a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f8352a.write(i10 & 127);
    }

    private final void s(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f8352a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f8352a.write(((int) j10) & 127);
    }

    final T5.d a(T5.b bVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        r((l(bVar) << 3) | 1);
        this.f8352a.write(q(8).putDouble(d10).array());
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
        this.f8352a.write(q(4).putFloat(f10).array());
        return this;
    }

    final T5.d g(T5.b bVar, Object obj, boolean z10) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    r((l(bVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f8348f);
                    r(bytes.length);
                    this.f8352a.write(bytes);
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
                    o(f8351i, bVar, (Map.Entry) it2.next(), false);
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
                    T5.c cVar = (T5.c) this.f8353b.get(obj.getClass());
                    if (cVar != null) {
                        o(cVar, bVar, obj, z10);
                        return this;
                    }
                    T5.e eVar = (T5.e) this.f8354c.get(obj.getClass());
                    if (eVar != null) {
                        p(eVar, bVar, obj, z10);
                        return this;
                    }
                    if (obj instanceof InterfaceC1523h) {
                        h(bVar, ((InterfaceC1523h) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        h(bVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    o(this.f8355d, bVar, obj, z10);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    r((l(bVar) << 3) | 2);
                    r(bArr.length);
                    this.f8352a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final C1551l h(T5.b bVar, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            InterfaceC1537j interfaceC1537jN = n(bVar);
            EnumC1530i enumC1530i = EnumC1530i.DEFAULT;
            int iOrdinal = interfaceC1537jN.zzb().ordinal();
            if (iOrdinal == 0) {
                r(interfaceC1537jN.zza() << 3);
                r(i10);
                return this;
            }
            if (iOrdinal == 1) {
                r(interfaceC1537jN.zza() << 3);
                r((i10 + i10) ^ (i10 >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                r((interfaceC1537jN.zza() << 3) | 5);
                this.f8352a.write(q(4).putInt(i10).array());
                return this;
            }
        }
        return this;
    }

    final C1551l i(T5.b bVar, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            InterfaceC1537j interfaceC1537jN = n(bVar);
            EnumC1530i enumC1530i = EnumC1530i.DEFAULT;
            int iOrdinal = interfaceC1537jN.zzb().ordinal();
            if (iOrdinal == 0) {
                r(interfaceC1537jN.zza() << 3);
                s(j10);
                return this;
            }
            if (iOrdinal == 1) {
                r(interfaceC1537jN.zza() << 3);
                s((j10 >> 63) ^ (j10 + j10));
                return this;
            }
            if (iOrdinal == 2) {
                r((interfaceC1537jN.zza() << 3) | 1);
                this.f8352a.write(q(8).putLong(j10).array());
                return this;
            }
        }
        return this;
    }

    final C1551l j(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        T5.c cVar = (T5.c) this.f8353b.get(obj.getClass());
        if (cVar == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        cVar.a(obj, this);
        return this;
    }
}
