package V5;

import T5.f;
import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: JsonValueObjectEncoderContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class e implements T5.d, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f11960a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11961b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JsonWriter f11962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, T5.c<?>> f11963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, T5.e<?>> f11964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final T5.c<Object> f11965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f11966g;

    e(Writer writer, Map<Class<?>, T5.c<?>> map, Map<Class<?>, T5.e<?>> map2, T5.c<Object> cVar, boolean z10) {
        this.f11962c = new JsonWriter(writer);
        this.f11963d = map;
        this.f11964e = map2;
        this.f11965f = cVar;
        this.f11966g = z10;
    }

    private boolean q(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e t(String str, Object obj) throws EncodingException, IOException {
        v();
        this.f11962c.name(str);
        if (obj != null) {
            return i(obj, false);
        }
        this.f11962c.nullValue();
        return this;
    }

    private e u(String str, Object obj) throws EncodingException, IOException {
        if (obj == null) {
            return this;
        }
        v();
        this.f11962c.name(str);
        return i(obj, false);
    }

    private void v() throws IOException {
        if (!this.f11961b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.f11960a;
        if (eVar != null) {
            eVar.v();
            this.f11960a.f11961b = false;
            this.f11960a = null;
            this.f11962c.endObject();
        }
    }

    @Override // T5.d
    public T5.d b(T5.b bVar, boolean z10) throws IOException {
        return n(bVar.b(), z10);
    }

    @Override // T5.d
    public T5.d c(T5.b bVar, long j10) throws IOException {
        return l(bVar.b(), j10);
    }

    @Override // T5.d
    public T5.d d(T5.b bVar, int i10) throws IOException {
        return k(bVar.b(), i10);
    }

    @Override // T5.d
    public T5.d e(T5.b bVar, Object obj) throws IOException {
        return m(bVar.b(), obj);
    }

    public e g(int i10) throws IOException {
        v();
        this.f11962c.value(i10);
        return this;
    }

    public e h(long j10) throws IOException {
        v();
        this.f11962c.value(j10);
        return this;
    }

    e i(Object obj, boolean z10) throws IOException {
        if (z10 && q(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f11962c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f11962c.value((Number) obj);
            return this;
        }
        int i10 = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f11962c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(it.next(), false);
                }
                this.f11962c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f11962c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m((String) key, entry.getValue());
                    } catch (ClassCastException e10) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                    }
                }
                this.f11962c.endObject();
                return this;
            }
            T5.c<?> cVar = this.f11963d.get(obj.getClass());
            if (cVar != null) {
                return s(cVar, obj, z10);
            }
            T5.e<?> eVar = this.f11964e.get(obj.getClass());
            if (eVar != null) {
                eVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return s(this.f11965f, obj, z10);
            }
            a(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return p((byte[]) obj);
        }
        this.f11962c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i10 < length) {
                this.f11962c.value(iArr[i10]);
                i10++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i10 < length2) {
                h(jArr[i10]);
                i10++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i10 < length3) {
                this.f11962c.value(dArr[i10]);
                i10++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i10 < length4) {
                this.f11962c.value(zArr[i10]);
                i10++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                i(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                i(obj2, false);
            }
        }
        this.f11962c.endArray();
        return this;
    }

    @Override // T5.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public e a(String str) throws IOException {
        v();
        this.f11962c.value(str);
        return this;
    }

    public e k(String str, int i10) throws IOException {
        v();
        this.f11962c.name(str);
        return g(i10);
    }

    public e l(String str, long j10) throws IOException {
        v();
        this.f11962c.name(str);
        return h(j10);
    }

    public e m(String str, Object obj) throws IOException {
        return this.f11966g ? u(str, obj) : t(str, obj);
    }

    public e n(String str, boolean z10) throws IOException {
        v();
        this.f11962c.name(str);
        return f(z10);
    }

    @Override // T5.f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public e f(boolean z10) throws IOException {
        v();
        this.f11962c.value(z10);
        return this;
    }

    public e p(byte[] bArr) throws IOException {
        v();
        if (bArr == null) {
            this.f11962c.nullValue();
            return this;
        }
        this.f11962c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    void r() throws IOException {
        v();
        this.f11962c.flush();
    }

    e s(T5.c<Object> cVar, Object obj, boolean z10) throws IOException {
        if (!z10) {
            this.f11962c.beginObject();
        }
        cVar.a(obj, this);
        if (!z10) {
            this.f11962c.endObject();
        }
        return this;
    }
}
