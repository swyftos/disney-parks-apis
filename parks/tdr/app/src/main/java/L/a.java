package L;

/* JADX INFO: compiled from: AutoValue_Version.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f2669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f2670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f2671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f2672j;

    a(int i5, int i6, int i7, String str) {
        this.f2669g = i5;
        this.f2670h = i6;
        this.f2671i = i7;
        if (str == null) {
            throw new NullPointerException("Null description");
        }
        this.f2672j = str;
    }

    @Override // L.e
    String j() {
        return this.f2672j;
    }

    @Override // L.e
    public int k() {
        return this.f2669g;
    }

    @Override // L.e
    int l() {
        return this.f2670h;
    }

    @Override // L.e
    int m() {
        return this.f2671i;
    }
}
