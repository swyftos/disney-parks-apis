package com.google.crypto.tink.internal;

import java.util.Objects;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class k extends ob0.t {
    private final g0 a;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[o0.values().length];
            a = iArr;
            try {
                iArr[o0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[o0.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[o0.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[o0.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public k(g0 g0Var) {
        this.a = g0Var;
    }

    private static String c(o0 o0Var) {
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

    @Override // ob0.t
    public boolean a() {
        return this.a.d().V() != o0.RAW;
    }

    public g0 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        g0 g0Var = ((k) obj).a;
        return this.a.d().V().equals(g0Var.d().V()) && this.a.d().W().equals(g0Var.d().W()) && this.a.d().X().equals(g0Var.d().X());
    }

    public int hashCode() {
        return Objects.hash(this.a.d(), this.a.a());
    }

    public String toString() {
        return String.format("(typeUrl=%s, outputPrefixType=%s)", this.a.d().W(), c(this.a.d().V()));
    }
}
