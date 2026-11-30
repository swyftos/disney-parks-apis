package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jf {
    public final jj a;
    public final int b;
    public final String c;

    public jf(jj jjVar, int i, String str) {
        this.a = jjVar;
        this.b = i;
        this.c = str;
    }

    public final jf a(String customString) {
        Intrinsics.checkNotNullParameter(customString, "customString");
        return new jf(this.a, this.b, customString);
    }

    public final String b() {
        return this.c;
    }

    public final jj c() {
        return this.a;
    }

    public final int d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jf)) {
            return false;
        }
        jf jfVar = (jf) obj;
        return this.a == jfVar.a && this.b == jfVar.b && Intrinsics.areEqual(this.c, jfVar.c);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.b) + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "[" + this.a + "][" + this.b + "][" + this.c + ']';
    }
}
