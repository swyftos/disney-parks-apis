package Q3;

/* JADX INFO: compiled from: MultiClassKey.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f10099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f10100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<?> f10101c;

    public j() {
    }

    public void a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f10099a = cls;
        this.f10100b = cls2;
        this.f10101c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f10099a.equals(jVar.f10099a) && this.f10100b.equals(jVar.f10100b) && l.e(this.f10101c, jVar.f10101c);
    }

    public int hashCode() {
        int iHashCode = ((this.f10099a.hashCode() * 31) + this.f10100b.hashCode()) * 31;
        Class<?> cls = this.f10101c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f10099a + ", second=" + this.f10100b + '}';
    }

    public j(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
