package androidx.camera.core.impl;

/* JADX INFO: renamed from: androidx.camera.core.impl.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Config_Option.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2274c<T> extends k.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<T> f16782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f16783c;

    C2274c(String str, Class<T> cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f16781a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f16782b = cls;
        this.f16783c = obj;
    }

    @Override // androidx.camera.core.impl.k.a
    public String c() {
        return this.f16781a;
    }

    @Override // androidx.camera.core.impl.k.a
    public Object d() {
        return this.f16783c;
    }

    @Override // androidx.camera.core.impl.k.a
    public Class<T> e() {
        return this.f16782b;
    }

    public boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof k.a) {
            k.a aVar = (k.a) obj;
            if (this.f16781a.equals(aVar.c()) && this.f16782b.equals(aVar.e()) && ((obj2 = this.f16783c) != null ? obj2.equals(aVar.d()) : aVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f16781a.hashCode() ^ 1000003) * 1000003) ^ this.f16782b.hashCode()) * 1000003;
        Object obj = this.f16783c;
        return (obj == null ? 0 : obj.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "Option{id=" + this.f16781a + ", valueClass=" + this.f16782b + ", token=" + this.f16783c + "}";
    }
}
