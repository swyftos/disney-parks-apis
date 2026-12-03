package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d0 implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f8751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f8753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8754d;

    d0(P p5, String str, Object[] objArr) {
        this.f8751a = p5;
        this.f8752b = str;
        this.f8753c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f8754d = cCharAt;
            return;
        }
        int i5 = cCharAt & 8191;
        int i6 = 13;
        int i7 = 1;
        while (true) {
            int i8 = i7 + 1;
            char cCharAt2 = str.charAt(i7);
            if (cCharAt2 < 55296) {
                this.f8754d = i5 | (cCharAt2 << i6);
                return;
            } else {
                i5 |= (cCharAt2 & 8191) << i6;
                i6 += 13;
                i7 = i8;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.N
    public boolean a() {
        return (this.f8754d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.N
    public P b() {
        return this.f8751a;
    }

    @Override // androidx.datastore.preferences.protobuf.N
    public a0 c() {
        int i5 = this.f8754d;
        if ((i5 & 1) != 0) {
            return a0.PROTO2;
        }
        return (i5 & 4) == 4 ? a0.EDITIONS : a0.PROTO3;
    }

    Object[] d() {
        return this.f8753c;
    }

    String e() {
        return this.f8752b;
    }
}
