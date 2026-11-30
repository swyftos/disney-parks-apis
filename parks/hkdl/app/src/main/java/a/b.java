package a;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class b<A, B, C> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static char[] f2d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f3a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f4b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f5c;

    public b(A a7, B b7, C c7) {
        this.f3a = a7;
        this.f4b = b7;
        this.f5c = c7;
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String a(String str) {
        if (f2d == null) {
            f2d = new char[32767];
            int i6 = 3;
            for (int i7 = 0; i7 < 32767; i7++) {
                i6 = ((i6 + (i6 ^ i7)) + 54) % 63;
                f2d[i7] = (char) i6;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i8 = 0; i8 < str.length(); i8++) {
            cArr[i8] = (char) (cArr[i8] + ((char) (charArray[i8] ^ f2d[i8])));
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return bVar.f3a.equals(this.f3a) && bVar.f4b.equals(this.f4b) && bVar.f5c.equals(this.f5c);
    }

    public int hashCode() {
        A a7 = this.f3a;
        int iHashCode = a7 == null ? 0 : a7.hashCode();
        B b7 = this.f4b;
        int iHashCode2 = iHashCode ^ (b7 == null ? 0 : b7.hashCode());
        C c7 = this.f5c;
        return iHashCode2 ^ (c7 != null ? c7.hashCode() : 0);
    }
}
