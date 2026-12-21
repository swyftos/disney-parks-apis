package K5;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_DeviceData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class y extends C.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f4898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f4899i;

    y(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f4891a = i10;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f4892b = str;
        this.f4893c = i11;
        this.f4894d = j10;
        this.f4895e = j11;
        this.f4896f = z10;
        this.f4897g = i12;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f4898h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f4899i = str3;
    }

    @Override // K5.C.b
    public int a() {
        return this.f4891a;
    }

    @Override // K5.C.b
    public int b() {
        return this.f4893c;
    }

    @Override // K5.C.b
    public long d() {
        return this.f4895e;
    }

    @Override // K5.C.b
    public boolean e() {
        return this.f4896f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C.b) {
            C.b bVar = (C.b) obj;
            if (this.f4891a == bVar.a() && this.f4892b.equals(bVar.g()) && this.f4893c == bVar.b() && this.f4894d == bVar.j() && this.f4895e == bVar.d() && this.f4896f == bVar.e() && this.f4897g == bVar.i() && this.f4898h.equals(bVar.f()) && this.f4899i.equals(bVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // K5.C.b
    public String f() {
        return this.f4898h;
    }

    @Override // K5.C.b
    public String g() {
        return this.f4892b;
    }

    @Override // K5.C.b
    public String h() {
        return this.f4899i;
    }

    public int hashCode() {
        int iHashCode = (((((this.f4891a ^ 1000003) * 1000003) ^ this.f4892b.hashCode()) * 1000003) ^ this.f4893c) * 1000003;
        long j10 = this.f4894d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f4895e;
        return this.f4899i.hashCode() ^ ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f4896f ? 1231 : 1237)) * 1000003) ^ this.f4897g) * 1000003) ^ this.f4898h.hashCode()) * 1000003);
    }

    @Override // K5.C.b
    public int i() {
        return this.f4897g;
    }

    @Override // K5.C.b
    public long j() {
        return this.f4894d;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f4891a + ", model=" + this.f4892b + ", availableProcessors=" + this.f4893c + ", totalRam=" + this.f4894d + ", diskSpace=" + this.f4895e + ", isEmulator=" + this.f4896f + ", state=" + this.f4897g + ", manufacturer=" + this.f4898h + ", modelClass=" + this.f4899i + "}";
    }
}
