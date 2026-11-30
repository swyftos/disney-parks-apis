package t80;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
final class a<T> extends d<T> {
    private final Integer a;
    private final T b;
    private final e c;
    private final f d;

    a(Integer num, T t, e eVar, f fVar) {
        this.a = num;
        if (t == null) {
            throw new NullPointerException("Null payload");
        }
        this.b = t;
        if (eVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.c = eVar;
        this.d = fVar;
    }

    @Override // t80.d
    public Integer a() {
        return this.a;
    }

    @Override // t80.d
    public T b() {
        return this.b;
    }

    @Override // t80.d
    public e c() {
        return this.c;
    }

    @Override // t80.d
    public f d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            Integer num = this.a;
            if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
                if (this.b.equals(dVar.b()) && this.c.equals(dVar.c()) && ((fVar = this.d) != null ? fVar.equals(dVar.d()) : dVar.d() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        f fVar = this.d;
        return iHashCode ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + "}";
    }
}
