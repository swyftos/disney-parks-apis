package p071f4;

/* JADX INFO: compiled from: AutoValue_ProductData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f33359a;

    b(Integer num) {
        this.f33359a = num;
    }

    @Override // p071f4.f
    public Integer a() {
        return this.f33359a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        Integer num = this.f33359a;
        if (num == null) {
            return fVar.a() == null;
        }
        return num.equals(fVar.a());
    }

    public int hashCode() {
        Integer num = this.f33359a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.f33359a + "}";
    }
}
