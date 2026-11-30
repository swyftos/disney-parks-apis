package nc0;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import lc0.f;
import lc0.g;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class e implements lc0.e, g {
    private e a = null;
    private boolean b = true;
    private final JsonWriter c;
    private final Map<Class<?>, lc0.d<?>> d;
    private final Map<Class<?>, f<?>> e;
    private final lc0.d<Object> f;
    private final boolean g;

    e(Writer writer, Map<Class<?>, lc0.d<?>> map, Map<Class<?>, f<?>> map2, lc0.d<Object> dVar, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = dVar;
        this.g = z;
    }

    private boolean j(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e m(String str, Object obj) throws lc0.b, IOException {
        o();
        this.c.name(str);
        if (obj != null) {
            return c(obj, false);
        }
        this.c.nullValue();
        return this;
    }

    private e n(String str, Object obj) throws lc0.b, IOException {
        if (obj == null) {
            return this;
        }
        o();
        this.c.name(str);
        return c(obj, false);
    }

    private void o() throws IOException {
        if (!this.b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.a;
        if (eVar != null) {
            eVar.o();
            this.a.b = false;
            this.a = null;
            this.c.endObject();
        }
    }

    public e a(int i) throws IOException {
        o();
        this.c.value(i);
        return this;
    }

    public e b(long j) throws IOException {
        o();
        this.c.value(j);
        return this;
    }

    e c(Object obj, boolean z) throws IOException {
        if (z && j(obj)) {
            throw new lc0.b(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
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
                    c(it.next(), false);
                }
                this.c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        g((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new lc0.b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.c.endObject();
                return this;
            }
            lc0.d<?> dVar = this.d.get(obj.getClass());
            if (dVar != null) {
                return l(dVar, obj, z);
            }
            f<?> fVar = this.e.get(obj.getClass());
            if (fVar != null) {
                fVar.encode(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return l(this.f, obj, z);
            }
            add(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return i((byte[]) obj);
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
                b(jArr[i]);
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
                c(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                c(obj2, false);
            }
        }
        this.c.endArray();
        return this;
    }

    @Override // lc0.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e add(String str) throws IOException {
        o();
        this.c.value(str);
        return this;
    }

    public e e(String str, int i) throws IOException {
        o();
        this.c.name(str);
        return a(i);
    }

    public e f(String str, long j) throws IOException {
        o();
        this.c.name(str);
        return b(j);
    }

    public e g(String str, Object obj) throws IOException {
        return this.g ? n(str, obj) : m(str, obj);
    }

    @Override // lc0.g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public e add(boolean z) throws IOException {
        o();
        this.c.value(z);
        return this;
    }

    public e i(byte[] bArr) throws IOException {
        o();
        if (bArr == null) {
            this.c.nullValue();
            return this;
        }
        this.c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    void k() throws IOException {
        o();
        this.c.flush();
    }

    e l(lc0.d<Object> dVar, Object obj, boolean z) throws IOException {
        if (!z) {
            this.c.beginObject();
        }
        dVar.encode(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }

    @Override // lc0.e
    public lc0.e add(lc0.c cVar, Object obj) throws IOException {
        return g(cVar.b(), obj);
    }

    @Override // lc0.e
    public lc0.e add(lc0.c cVar, int i) throws IOException {
        return e(cVar.b(), i);
    }

    @Override // lc0.e
    public lc0.e add(lc0.c cVar, long j) throws IOException {
        return f(cVar.b(), j);
    }
}
