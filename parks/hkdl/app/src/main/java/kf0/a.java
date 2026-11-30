package kf0;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class a {
    public static final a d = a();
    private final boolean a;
    private final int b;
    private final String c;

    private a(int i, String str, boolean z) {
        this.b = i;
        this.c = str;
        this.a = z;
    }

    static a a() {
        return new a(0, null, true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && Objects.equals(this.c, aVar.c);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), Integer.valueOf(this.b), this.c);
    }

    public String toString() {
        if (this.a) {
            return "Selector(empty)";
        }
        return "Selector(" + this.b + "," + this.c + ")";
    }
}
