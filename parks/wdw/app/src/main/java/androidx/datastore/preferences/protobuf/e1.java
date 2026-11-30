package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
final class e1 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f7441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f7443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7444d;

    e1(r0 r0Var, String str, Object[] objArr) {
        this.f7441a = r0Var;
        this.f7442b = str;
        this.f7443c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f7444d = cCharAt;
            return;
        }
        int i6 = cCharAt & 8191;
        int i7 = 13;
        int i8 = 1;
        while (true) {
            int i9 = i8 + 1;
            char cCharAt2 = str.charAt(i8);
            if (cCharAt2 < 55296) {
                this.f7444d = i6 | (cCharAt2 << i7);
                return;
            } else {
                i6 |= (cCharAt2 & 8191) << i7;
                i7 += 13;
                i8 = i9;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public boolean a() {
        return (this.f7444d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public r0 b() {
        return this.f7441a;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public b1 c() {
        int i6 = this.f7444d;
        if ((i6 & 1) != 0) {
            return b1.PROTO2;
        }
        return (i6 & 4) == 4 ? b1.EDITIONS : b1.PROTO3;
    }

    Object[] d() {
        return this.f7443c;
    }

    String e() {
        return this.f7442b;
    }
}
