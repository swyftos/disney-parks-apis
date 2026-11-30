package ca;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public abstract class a implements ca.g {
    private static final Set<a> c = new HashSet();
    private final String a;
    private final String b;

    /* JADX INFO: renamed from: ca.a$a, reason: collision with other inner class name */
    private static class C0072a {
        static final Set<String> a = new HashSet(Arrays.asList(s.d().a()));
    }

    public static class b extends a {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // ca.a
        public final boolean b() {
            return true;
        }
    }

    public static class c extends a {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // ca.a
        public final boolean b() {
            return true;
        }
    }

    public static class d extends a {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // ca.a
        public final boolean b() {
            return false;
        }
    }

    public static class e extends a {
        e(String str, String str2) {
            super(str, str2);
        }

        @Override // ca.a
        public final boolean b() {
            return true;
        }
    }

    public static class f extends a {
        f(String str, String str2) {
            super(str, str2);
        }

        @Override // ca.a
        public final boolean b() {
            return true;
        }
    }

    public static class g extends a {
        g(String str, String str2) {
            super(str, str2);
        }

        @Override // ca.a
        public final boolean b() {
            return true;
        }
    }

    public static class h extends a {
        h(String str, String str2) {
            super(str, str2);
        }

        @Override // ca.a
        public final boolean b() {
            return true;
        }
    }

    public static class i extends a {
        i(String str, String str2) {
            super(str, str2);
        }

        @Override // ca.a
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    a(String str, String str2) {
        this.a = str;
        this.b = str2;
        c.add(this);
    }

    public static Set<a> d() {
        return Collections.unmodifiableSet(c);
    }

    @Override // ca.g
    public String a() {
        return this.a;
    }

    public abstract boolean b();

    public boolean c() {
        return po0.a.b(C0072a.a, this.b);
    }

    @Override // ca.g
    public boolean isSupported() {
        return b() || c();
    }
}
