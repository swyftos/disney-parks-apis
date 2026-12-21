package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d0 implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f18103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f18105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18106d;

    d0(P p10, String str, Object[] objArr) {
        this.f18103a = p10;
        this.f18104b = str;
        this.f18105c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f18106d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f18106d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.N
    public boolean a() {
        return (this.f18106d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.N
    public P b() {
        return this.f18103a;
    }

    @Override // androidx.datastore.preferences.protobuf.N
    public a0 c() {
        int i10 = this.f18106d;
        if ((i10 & 1) != 0) {
            return a0.PROTO2;
        }
        return (i10 & 4) == 4 ? a0.EDITIONS : a0.PROTO3;
    }

    Object[] d() {
        return this.f18105c;
    }

    String e() {
        return this.f18104b;
    }
}
