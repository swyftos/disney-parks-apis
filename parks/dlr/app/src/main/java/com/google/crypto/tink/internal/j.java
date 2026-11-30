package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class j extends na0.g {
    private final f0 a;
    private final cb0.a b;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[ya0.e0.c.values().length];
            b = iArr;
            try {
                iArr[ya0.e0.c.SYMMETRIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[ya0.e0.c.ASYMMETRIC_PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[o0.values().length];
            a = iArr2;
            try {
                iArr2[o0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[o0.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[o0.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[o0.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static class b extends na0.t {
        private final String a;
        private final o0 b;

        /* synthetic */ b(String str, o0 o0Var, a aVar) {
            this(str, o0Var);
        }

        private static String b(o0 o0Var) {
            int i = a.a[o0Var.ordinal()];
            if (i == 1) {
                return "TINK";
            }
            if (i == 2) {
                return "LEGACY";
            }
            if (i != 3) {
                return i != 4 ? "UNKNOWN" : "CRUNCHY";
            }
            return "RAW";
        }

        @Override // na0.t
        public boolean a() {
            return this.b != o0.RAW;
        }

        public String toString() {
            return String.format("(typeUrl=%s, outputPrefixType=%s)", this.a, b(this.b));
        }

        private b(String str, o0 o0Var) {
            this.a = str;
            this.b = o0Var;
        }
    }

    public j(f0 f0Var, na0.v vVar) throws GeneralSecurityException {
        f(f0Var, vVar);
        this.a = f0Var;
        this.b = b(f0Var);
    }

    private static cb0.a b(f0 f0Var) throws GeneralSecurityException {
        if (f0Var.e().equals(o0.RAW)) {
            return cb0.a.a(new byte[0]);
        }
        if (f0Var.e().equals(o0.TINK)) {
            return x.b(f0Var.c().intValue());
        }
        if (f0Var.e().equals(o0.LEGACY) || f0Var.e().equals(o0.CRUNCHY)) {
            return x.a(f0Var.c().intValue());
        }
        throw new GeneralSecurityException("Unknown output prefix type");
    }

    private static void f(f0 f0Var, na0.v vVar) throws GeneralSecurityException {
        int i = a.b[f0Var.d().ordinal()];
        if (i == 1 || i == 2) {
            na0.v.b(vVar);
        }
    }

    @Override // na0.g
    public na0.t a() {
        return new b(this.a.f(), this.a.e(), null);
    }

    public Integer c() {
        return this.a.c();
    }

    public cb0.a d() {
        return this.b;
    }

    public f0 e(na0.v vVar) throws GeneralSecurityException {
        f(this.a, vVar);
        return this.a;
    }
}
