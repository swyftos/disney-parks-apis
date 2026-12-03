package androidx.camera.core.impl;

/* JADX INFO: renamed from: androidx.camera.core.impl.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Config_Option.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0801c<T> extends k.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<T> f7430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f7431c;

    C0801c(String str, Class<T> cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f7429a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f7430b = cls;
        this.f7431c = obj;
    }

    @Override // androidx.camera.core.impl.k.a
    public String c() {
        return this.f7429a;
    }

    @Override // androidx.camera.core.impl.k.a
    public Object d() {
        return this.f7431c;
    }

    @Override // androidx.camera.core.impl.k.a
    public Class<T> e() {
        return this.f7430b;
    }

    public boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof k.a) {
            k.a aVar = (k.a) obj;
            if (this.f7429a.equals(aVar.c()) && this.f7430b.equals(aVar.e()) && ((obj2 = this.f7431c) != null ? obj2.equals(aVar.d()) : aVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f7429a.hashCode() ^ 1000003) * 1000003) ^ this.f7430b.hashCode()) * 1000003;
        Object obj = this.f7431c;
        return (obj == null ? 0 : obj.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "Option{id=" + this.f7429a + ", valueClass=" + this.f7430b + ", token=" + this.f7431c + "}";
    }
}
