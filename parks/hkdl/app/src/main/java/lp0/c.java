package lp0;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c {
    public static final c c;
    public static final c d;
    public static final c e;
    private final b a;
    private final Set<String> b;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.WHITELIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.BLACKLIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum b {
        WHITELIST,
        BLACKLIST
    }

    static {
        b bVar = b.BLACKLIST;
        c = new c(bVar, new String[0]);
        d = new c(bVar, "none");
        e = new c(b.WHITELIST, "none");
    }

    public c(b bVar, String... strArr) {
        if (bVar == null) {
            throw new NullPointerException("ConstraintType cannot be null");
        }
        this.a = bVar;
        this.b = new HashSet(Arrays.asList(strArr));
    }

    public void a(String str) throws vp0.e {
        int i = a.a[this.a.ordinal()];
        if (i == 1) {
            if (this.b.contains(str)) {
                return;
            }
            throw new vp0.e("'" + str + "' is not a whitelisted algorithm.");
        }
        if (i == 2 && this.b.contains(str)) {
            throw new vp0.e("'" + str + "' is a blacklisted algorithm.");
        }
    }
}
