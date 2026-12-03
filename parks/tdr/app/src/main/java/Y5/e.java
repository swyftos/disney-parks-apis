package Y5;

import W5.f;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class e implements W5.d, f {
    private e a = null;
    private boolean b = true;
    private final JsonWriter c;
    private final Map<Class<?>, W5.c<?>> d;
    private final Map<Class<?>, W5.e<?>> e;
    private final W5.c<Object> f;
    private final boolean g;

    e(Writer writer, Map<Class<?>, W5.c<?>> map, Map<Class<?>, W5.e<?>> map2, W5.c<Object> cVar, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = cVar;
        this.g = z;
    }

    private boolean q(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e t(String str, Object obj) throws EncodingException, IOException {
        v();
        this.c.name(str);
        if (obj != null) {
            return i(obj, false);
        }
        this.c.nullValue();
        return this;
    }

    private e u(String str, Object obj) throws EncodingException, IOException {
        if (obj == null) {
            return this;
        }
        v();
        this.c.name(str);
        return i(obj, false);
    }

    private void v() throws IOException {
        if (!this.b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.a;
        if (eVar != null) {
            eVar.v();
            this.a.b = false;
            this.a = null;
            this.c.endObject();
        }
    }

    @Override // W5.d
    public W5.d a(W5.b bVar, Object obj) throws IOException {
        return m(bVar.b(), obj);
    }

    @Override // W5.d
    public W5.d c(W5.b bVar, int i) throws IOException {
        return k(bVar.b(), i);
    }

    @Override // W5.d
    public W5.d d(W5.b bVar, long j) throws IOException {
        return l(bVar.b(), j);
    }

    @Override // W5.d
    public W5.d e(W5.b bVar, boolean z) throws IOException {
        return n(bVar.b(), z);
    }

    public e g(int i) throws IOException {
        v();
        this.c.value(i);
        return this;
    }

    public e h(long j) throws IOException {
        v();
        this.c.value(j);
        return this;
    }

    e i(Object obj, boolean z) throws IOException {
        if (z && q(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.c.value((Number) obj);
            return this;
        }
        int i = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(it.next(), false);
                }
                this.c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.c.endObject();
                return this;
            }
            W5.c<?> cVar = this.d.get(obj.getClass());
            if (cVar != null) {
                return s(cVar, obj, z);
            }
            W5.e<?> eVar = this.e.get(obj.getClass());
            if (eVar != null) {
                eVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return s(this.f, obj, z);
            }
            b(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return p((byte[]) obj);
        }
        this.c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                this.c.value(iArr[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                h(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.c.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.c.value(zArr[i]);
                i++;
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
        this.c.endArray();
        return this;
    }

    @Override // W5.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public e b(String str) throws IOException {
        v();
        this.c.value(str);
        return this;
    }

    public e k(String str, int i) throws IOException {
        v();
        this.c.name(str);
        return g(i);
    }

    public e l(String str, long j) throws IOException {
        v();
        this.c.name(str);
        return h(j);
    }

    public e m(String str, Object obj) throws IOException {
        return this.g ? u(str, obj) : t(str, obj);
    }

    public e n(String str, boolean z) throws IOException {
        v();
        this.c.name(str);
        return f(z);
    }

    @Override // W5.f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public e f(boolean z) throws IOException {
        v();
        this.c.value(z);
        return this;
    }

    public e p(byte[] bArr) throws IOException {
        v();
        if (bArr == null) {
            this.c.nullValue();
            return this;
        }
        this.c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    void r() throws IOException {
        v();
        this.c.flush();
    }

    e s(W5.c<Object> cVar, Object obj, boolean z) throws IOException {
        if (!z) {
            this.c.beginObject();
        }
        cVar.a(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }
}
