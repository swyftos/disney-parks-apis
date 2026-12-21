package YU;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public final class Z<A, B, C> {
    public static char[] UbE;
    public final A first;
    public final B second;
    public final C third;

    public Z(A a, B b, C c) {
        this.first = a;
        this.second = b;
        this.third = c;
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String UqJ(String str) {
        if (UbE == null) {
            UbE = new char[32767];
            int i = 3;
            for (int i2 = 0; i2 < 32767; i2++) {
                i = ((i + (i ^ i2)) + 19) % 63;
                UbE[i2] = (char) i;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i3 = 0; i3 < str.length(); i3++) {
            cArr[i3] = (char) (cArr[i3] + ((char) (charArray[i3] ^ UbE[i3])));
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z = (Z) obj;
        return z.first.equals(this.first) && z.second.equals(this.second) && z.third.equals(this.third);
    }

    public int hashCode() {
        A a = this.first;
        int iHashCode = a == null ? 0 : a.hashCode();
        B b = this.second;
        int iHashCode2 = iHashCode ^ (b == null ? 0 : b.hashCode());
        C c = this.third;
        return iHashCode2 ^ (c != null ? c.hashCode() : 0);
    }
}
