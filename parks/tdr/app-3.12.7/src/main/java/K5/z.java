package K5;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_OsData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class z extends C.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4902c;

    z(String str, String str2, boolean z10) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f4900a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f4901b = str2;
        this.f4902c = z10;
    }

    @Override // K5.C.c
    public boolean b() {
        return this.f4902c;
    }

    @Override // K5.C.c
    public String c() {
        return this.f4901b;
    }

    @Override // K5.C.c
    public String d() {
        return this.f4900a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C.c) {
            C.c cVar = (C.c) obj;
            if (this.f4900a.equals(cVar.d()) && this.f4901b.equals(cVar.c()) && this.f4902c == cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f4902c ? 1231 : 1237) ^ ((((this.f4900a.hashCode() ^ 1000003) * 1000003) ^ this.f4901b.hashCode()) * 1000003);
    }

    public String toString() {
        return "OsData{osRelease=" + this.f4900a + ", osCodeName=" + this.f4901b + ", isRooted=" + this.f4902c + "}";
    }
}
