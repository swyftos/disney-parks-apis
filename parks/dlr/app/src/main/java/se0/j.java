package se0;

import com.launchdarkly.sdk.EvaluationReason;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class j {
    private final long a;
    private final LDContext b;

    public static final class a extends j {
        private final String c;
        private final LDValue d;
        private final Double e;

        public LDValue d() {
            return this.d;
        }

        public String e() {
            return this.c;
        }

        public Double f() {
            return this.e;
        }
    }

    public static final class c extends j {
        public c(long j, LDContext lDContext) {
            super(j, lDContext);
        }
    }

    public static final class d extends j {
    }

    public static final class e extends j {
        private final String c;
        private final int d;
        private final LDValue e;
        private final LDValue f;
        private final EvaluationReason g;
        private final long h;
        private final String i;
        private final int j;

        public static final class a {
        }

        public static final class b {
        }

        public static final class c {
        }

        public static final class d {
        }

        @Override // se0.j
        public long c() {
            return this.h;
        }

        @Nullable
        public a d() {
            return null;
        }

        @NotNull
        public LDValue e() {
            return this.f;
        }

        @Nullable
        public b f() {
            return null;
        }

        @NotNull
        public String g() {
            return this.c;
        }

        public int h() {
            return this.j;
        }

        @NotNull
        public c i() {
            return null;
        }

        @Nullable
        public d j() {
            return null;
        }

        public String k() {
            return this.i;
        }

        @Nullable
        public EvaluationReason l() {
            return this.g;
        }

        @NotNull
        public LDValue m() {
            return this.e;
        }

        public int n() {
            return this.d;
        }
    }

    public j(long j, LDContext lDContext) {
        this.a = j;
        this.b = lDContext;
    }

    public LDContext a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }

    public long c() {
        return 1L;
    }

    public static final class b extends j {
        private final String c;
        private final int d;
        private final LDValue e;
        private final LDValue f;
        private final int g;
        private final String h;
        private final boolean i;
        private final Long j;
        private final EvaluationReason k;
        private final boolean l;
        private final long m;
        private final boolean n;

        public b(long j, String str, LDContext lDContext, int i, int i2, LDValue lDValue, LDValue lDValue2, EvaluationReason evaluationReason, String str2, boolean z, Long l, boolean z2, long j2, boolean z3) {
            super(j, lDContext);
            this.c = str;
            this.g = i;
            this.d = i2;
            this.e = lDValue;
            this.f = lDValue2;
            this.h = str2;
            this.i = z;
            this.j = l;
            this.k = evaluationReason;
            this.l = z2;
            this.n = z3;
            this.m = j2;
        }

        @Override // se0.j
        public long c() {
            return this.m;
        }

        public Long d() {
            return this.j;
        }

        public LDValue e() {
            return this.f;
        }

        public String f() {
            return this.c;
        }

        public String g() {
            return this.h;
        }

        public EvaluationReason h() {
            return this.k;
        }

        public LDValue i() {
            return this.e;
        }

        public int j() {
            return this.d;
        }

        public int k() {
            return this.g;
        }

        public boolean l() {
            return this.l;
        }

        public boolean m() {
            return this.n;
        }

        public boolean n() {
            return this.i;
        }

        public b o() {
            return new b(b(), f(), a(), k(), j(), i(), e(), h(), g(), false, null, true, this.m, this.n);
        }

        public b(long j, String str, LDContext lDContext, int i, int i2, LDValue lDValue, LDValue lDValue2, EvaluationReason evaluationReason, String str2, boolean z, Long l, boolean z2) {
            this(j, str, lDContext, i, i2, lDValue, lDValue2, evaluationReason, str2, z, l, z2, 1L, false);
        }
    }
}
