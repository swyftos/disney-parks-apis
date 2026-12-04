package R3;

/* JADX INFO: compiled from: MultiClassKey.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f3886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f3887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<?> f3888c;

    public j() {
    }

    public void a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f3886a = cls;
        this.f3887b = cls2;
        this.f3888c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f3886a.equals(jVar.f3886a) && this.f3887b.equals(jVar.f3887b) && l.e(this.f3888c, jVar.f3888c);
    }

    public int hashCode() {
        int iHashCode = ((this.f3886a.hashCode() * 31) + this.f3887b.hashCode()) * 31;
        Class<?> cls = this.f3888c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f3886a + ", second=" + this.f3887b + '}';
    }

    public j(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
