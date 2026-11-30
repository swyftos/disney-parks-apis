package v9;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class l {
    private static final Set<l> c = new HashSet();
    private final String a;
    private final String b;

    public static class a extends l {
        a(String str, String str2) {
            super(str, str2);
        }
    }

    public static class b extends l {
        b(String str, String str2) {
            super(str, str2);
        }
    }

    l(String str, String str2) {
        this.a = str;
        this.b = str2;
        c.add(this);
    }
}
