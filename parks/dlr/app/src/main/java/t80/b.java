package t80;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
final class b extends f {
    private final Integer a;

    b(Integer num) {
        this.a = num;
    }

    @Override // t80.f
    public Integer a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        Integer num = this.a;
        if (num == null) {
            return fVar.a() == null;
        }
        return num.equals(fVar.a());
    }

    public int hashCode() {
        Integer num = this.a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.a + "}";
    }
}
