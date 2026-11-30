package com.google.common.cache;

import com.google.common.collect.j0;
import com.google.common.collect.l0;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e {
    private static final com.google.common.base.t o = com.google.common.base.t.e(',').k();
    private static final com.google.common.base.t p = com.google.common.base.t.e('=').k();
    private static final l0<String, m> q;
    Integer a;
    Long b;
    Long c;
    Integer d;
    com.google.common.cache.k.t e;
    com.google.common.cache.k.t f;
    Boolean g;
    long h;
    TimeUnit i;
    long j;
    TimeUnit k;
    long l;
    TimeUnit m;
    private final String n;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.google.common.cache.k.t.values().length];
            a = iArr;
            try {
                iArr[com.google.common.cache.k.t.WEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.google.common.cache.k.t.SOFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static class b extends d {
        b() {
        }

        @Override // com.google.common.cache.e.d
        protected void b(e eVar, long j, TimeUnit timeUnit) {
            com.google.common.base.p.e(eVar.k == null, "expireAfterAccess already set");
            eVar.j = j;
            eVar.k = timeUnit;
        }
    }

    static class c extends f {
        c() {
        }

        @Override // com.google.common.cache.e.f
        protected void b(e eVar, int i) {
            Integer num = eVar.d;
            com.google.common.base.p.l(num == null, "concurrency level was already set to %s", num);
            eVar.d = Integer.valueOf(i);
        }
    }

    static abstract class d implements m {
        d() {
        }

        @Override // com.google.common.cache.e.m
        public void a(e eVar, String str, String str2) {
            TimeUnit timeUnit;
            if (com.google.common.base.v.b(str2)) {
                throw new IllegalArgumentException("value of key " + str + " omitted");
            }
            try {
                char cCharAt = str2.charAt(str2.length() - 1);
                if (cCharAt == 'd') {
                    timeUnit = TimeUnit.DAYS;
                } else if (cCharAt == 'h') {
                    timeUnit = TimeUnit.HOURS;
                } else if (cCharAt == 'm') {
                    timeUnit = TimeUnit.MINUTES;
                } else {
                    if (cCharAt != 's') {
                        throw new IllegalArgumentException(e.c("key %s invalid unit: was %s, must end with one of [dhms]", str, str2));
                    }
                    timeUnit = TimeUnit.SECONDS;
                }
                b(eVar, Long.parseLong(str2.substring(0, str2.length() - 1)), timeUnit);
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(e.c("key %s value set to %s, must be integer", str, str2));
            }
        }

        protected abstract void b(e eVar, long j, TimeUnit timeUnit);
    }

    /* JADX INFO: renamed from: com.google.common.cache.e$e, reason: collision with other inner class name */
    static class C0006e extends f {
        C0006e() {
        }

        @Override // com.google.common.cache.e.f
        protected void b(e eVar, int i) {
            Integer num = eVar.a;
            com.google.common.base.p.l(num == null, "initial capacity was already set to %s", num);
            eVar.a = Integer.valueOf(i);
        }
    }

    static abstract class f implements m {
        f() {
        }

        @Override // com.google.common.cache.e.m
        public void a(e eVar, String str, String str2) {
            if (!com.google.common.base.v.b(str2)) {
                try {
                    b(eVar, Integer.parseInt(str2));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(e.c("key %s value set to %s, must be integer", str, str2), e);
                }
            } else {
                throw new IllegalArgumentException("value of key " + str + " omitted");
            }
        }

        protected abstract void b(e eVar, int i);
    }

    static class g implements m {
        private final com.google.common.cache.k.t a;

        public g(com.google.common.cache.k.t tVar) {
            this.a = tVar;
        }

        @Override // com.google.common.cache.e.m
        public void a(e eVar, String str, String str2) {
            com.google.common.base.p.l(str2 == null, "key %s does not take values", str);
            com.google.common.cache.k.t tVar = eVar.e;
            com.google.common.base.p.n(tVar == null, "%s was already set to %s", str, tVar);
            eVar.e = this.a;
        }
    }

    static abstract class h implements m {
        h() {
        }

        @Override // com.google.common.cache.e.m
        public void a(e eVar, String str, String str2) {
            if (!com.google.common.base.v.b(str2)) {
                try {
                    b(eVar, Long.parseLong(str2));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(e.c("key %s value set to %s, must be integer", str, str2), e);
                }
            } else {
                throw new IllegalArgumentException("value of key " + str + " omitted");
            }
        }

        protected abstract void b(e eVar, long j);
    }

    static class i extends h {
        i() {
        }

        @Override // com.google.common.cache.e.h
        protected void b(e eVar, long j) {
            Long l = eVar.b;
            com.google.common.base.p.l(l == null, "maximum size was already set to %s", l);
            Long l2 = eVar.c;
            com.google.common.base.p.l(l2 == null, "maximum weight was already set to %s", l2);
            eVar.b = Long.valueOf(j);
        }
    }

    static class j extends h {
        j() {
        }

        @Override // com.google.common.cache.e.h
        protected void b(e eVar, long j) {
            Long l = eVar.c;
            com.google.common.base.p.l(l == null, "maximum weight was already set to %s", l);
            Long l2 = eVar.b;
            com.google.common.base.p.l(l2 == null, "maximum size was already set to %s", l2);
            eVar.c = Long.valueOf(j);
        }
    }

    static class k implements m {
        k() {
        }

        @Override // com.google.common.cache.e.m
        public void a(e eVar, String str, String str2) {
            com.google.common.base.p.e(str2 == null, "recordStats does not take values");
            com.google.common.base.p.e(eVar.g == null, "recordStats already set");
            eVar.g = Boolean.TRUE;
        }
    }

    static class l extends d {
        l() {
        }

        @Override // com.google.common.cache.e.d
        protected void b(e eVar, long j, TimeUnit timeUnit) {
            com.google.common.base.p.e(eVar.m == null, "refreshAfterWrite already set");
            eVar.l = j;
            eVar.m = timeUnit;
        }
    }

    private interface m {
        void a(e eVar, String str, String str2);
    }

    static class n implements m {
        private final com.google.common.cache.k.t a;

        public n(com.google.common.cache.k.t tVar) {
            this.a = tVar;
        }

        @Override // com.google.common.cache.e.m
        public void a(e eVar, String str, String str2) {
            com.google.common.base.p.l(str2 == null, "key %s does not take values", str);
            com.google.common.cache.k.t tVar = eVar.f;
            com.google.common.base.p.n(tVar == null, "%s was already set to %s", str, tVar);
            eVar.f = this.a;
        }
    }

    static class o extends d {
        o() {
        }

        @Override // com.google.common.cache.e.d
        protected void b(e eVar, long j, TimeUnit timeUnit) {
            com.google.common.base.p.e(eVar.i == null, "expireAfterWrite already set");
            eVar.h = j;
            eVar.i = timeUnit;
        }
    }

    static {
        l0.a aVarG = l0.b().g("initialCapacity", new C0006e()).g("maximumSize", new i()).g("maximumWeight", new j()).g("concurrencyLevel", new c());
        com.google.common.cache.k.t tVar = com.google.common.cache.k.t.WEAK;
        q = aVarG.g("weakKeys", new g(tVar)).g("softValues", new n(com.google.common.cache.k.t.SOFT)).g("weakValues", new n(tVar)).g("recordStats", new k()).g("expireAfterAccess", new b()).g("expireAfterWrite", new o()).g("refreshAfterWrite", new l()).g("refreshInterval", new l()).d();
    }

    private e(String str) {
        this.n = str;
    }

    private static Long b(long j2, TimeUnit timeUnit) {
        if (timeUnit == null) {
            return null;
        }
        return Long.valueOf(timeUnit.toNanos(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e d(String str) {
        e eVar = new e(str);
        if (!str.isEmpty()) {
            for (String str2 : o.h(str)) {
                j0 j0VarP = j0.p(p.h(str2));
                com.google.common.base.p.e(!j0VarP.isEmpty(), "blank key-value pair");
                com.google.common.base.p.l(j0VarP.size() <= 2, "key-value pair %s with more than one equals sign", str2);
                String str3 = (String) j0VarP.get(0);
                m mVar = q.get(str3);
                com.google.common.base.p.l(mVar != null, "unknown key %s", str3);
                mVar.a(eVar, str3, j0VarP.size() == 1 ? null : (String) j0VarP.get(1));
            }
        }
        return eVar;
    }

    com.google.common.cache.d<Object, Object> e() {
        com.google.common.cache.d<Object, Object> dVarC = com.google.common.cache.d.C();
        Integer num = this.a;
        if (num != null) {
            dVarC.x(num.intValue());
        }
        Long l2 = this.b;
        if (l2 != null) {
            dVarC.A(l2.longValue());
        }
        Long l3 = this.c;
        if (l3 != null) {
            dVarC.B(l3.longValue());
        }
        Integer num2 = this.d;
        if (num2 != null) {
            dVarC.e(num2.intValue());
        }
        com.google.common.cache.k.t tVar = this.e;
        if (tVar != null) {
            if (a.a[tVar.ordinal()] != 1) {
                throw new AssertionError();
            }
            dVarC.L();
        }
        com.google.common.cache.k.t tVar2 = this.f;
        if (tVar2 != null) {
            int i2 = a.a[tVar2.ordinal()];
            if (i2 == 1) {
                dVarC.M();
            } else {
                if (i2 != 2) {
                    throw new AssertionError();
                }
                dVarC.I();
            }
        }
        Boolean bool = this.g;
        if (bool != null && bool.booleanValue()) {
            dVarC.D();
        }
        TimeUnit timeUnit = this.i;
        if (timeUnit != null) {
            dVarC.g(this.h, timeUnit);
        }
        TimeUnit timeUnit2 = this.k;
        if (timeUnit2 != null) {
            dVarC.f(this.j, timeUnit2);
        }
        TimeUnit timeUnit3 = this.m;
        if (timeUnit3 != null) {
            dVarC.E(this.l, timeUnit3);
        }
        return dVarC;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return com.google.common.base.l.a(this.a, eVar.a) && com.google.common.base.l.a(this.b, eVar.b) && com.google.common.base.l.a(this.c, eVar.c) && com.google.common.base.l.a(this.d, eVar.d) && com.google.common.base.l.a(this.e, eVar.e) && com.google.common.base.l.a(this.f, eVar.f) && com.google.common.base.l.a(this.g, eVar.g) && com.google.common.base.l.a(b(this.h, this.i), b(eVar.h, eVar.i)) && com.google.common.base.l.a(b(this.j, this.k), b(eVar.j, eVar.k)) && com.google.common.base.l.a(b(this.l, this.m), b(eVar.l, eVar.m));
    }

    public String f() {
        return this.n;
    }

    public int hashCode() {
        return com.google.common.base.l.b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, b(this.h, this.i), b(this.j, this.k), b(this.l, this.m));
    }

    public String toString() {
        return com.google.common.base.j.c(this).k(f()).toString();
    }
}
