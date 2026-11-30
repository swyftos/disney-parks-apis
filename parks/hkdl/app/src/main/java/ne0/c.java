package ne0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class c {
    private final List<b> a;
    private final int b;

    c(List<b> list, int i) {
        this.a = new ArrayList(list);
        this.b = i;
    }

    List<b> a() {
        return this.a;
    }

    int b() {
        return this.b;
    }

    boolean c(List<b> list) {
        return this.a.equals(list);
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.a.equals(((c) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "{ " + this.a + " }";
    }
}
