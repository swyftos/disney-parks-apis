package L;

/* JADX INFO: compiled from: AutoValue_Version.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f5075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f5076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f5077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f5078j;

    a(int i10, int i11, int i12, String str) {
        this.f5075g = i10;
        this.f5076h = i11;
        this.f5077i = i12;
        if (str == null) {
            throw new NullPointerException("Null description");
        }
        this.f5078j = str;
    }

    @Override // L.e
    String j() {
        return this.f5078j;
    }

    @Override // L.e
    public int k() {
        return this.f5075g;
    }

    @Override // L.e
    int l() {
        return this.f5076h;
    }

    @Override // L.e
    int m() {
        return this.f5077i;
    }
}
