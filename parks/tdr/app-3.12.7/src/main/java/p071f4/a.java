package p071f4;

/* JADX INFO: compiled from: AutoValue_Event.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a<T> extends d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f33355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f33356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f33357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f33358d;

    a(Integer num, T t10, e eVar, f fVar) {
        this.f33355a = num;
        if (t10 == null) {
            throw new NullPointerException("Null payload");
        }
        this.f33356b = t10;
        if (eVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f33357c = eVar;
        this.f33358d = fVar;
    }

    @Override // p071f4.d
    public Integer a() {
        return this.f33355a;
    }

    @Override // p071f4.d
    public T b() {
        return this.f33356b;
    }

    @Override // p071f4.d
    public e c() {
        return this.f33357c;
    }

    @Override // p071f4.d
    public f d() {
        return this.f33358d;
    }

    public boolean equals(Object obj) {
        f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            Integer num = this.f33355a;
            if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
                if (this.f33356b.equals(dVar.b()) && this.f33357c.equals(dVar.c()) && ((fVar = this.f33358d) != null ? fVar.equals(dVar.d()) : dVar.d() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f33355a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f33356b.hashCode()) * 1000003) ^ this.f33357c.hashCode()) * 1000003;
        f fVar = this.f33358d;
        return iHashCode ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.f33355a + ", payload=" + this.f33356b + ", priority=" + this.f33357c + ", productData=" + this.f33358d + "}";
    }
}
