package ak;

import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class h6 extends ti.a {

    @Nullable
    public final String n;

    @Nullable
    public final String o;

    @Nullable
    public final String p;

    @Nullable
    public final Integer q;

    @Nullable
    public final Integer r;

    @Nullable
    public final String s;

    @Nullable
    public final Long t;

    public static final class a extends ti.a.AbstractC0313a<h6> {

        @Nullable
        public String k;

        @Nullable
        public String l;

        @Nullable
        public String m;

        @Nullable
        public Integer n;

        @Nullable
        public Integer o;

        @Nullable
        public String p;

        @Nullable
        public Long q;

        public a() {
            super(26);
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new h6(this);
        }
    }

    public h6(a aVar) {
        super(aVar);
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
        this.q = aVar.o;
        this.r = aVar.n;
        this.s = aVar.p;
        this.t = aVar.q;
    }

    @Override // ti.a
    public final void m() {
        cj.c cVarA = ti.a.INSTANCE.a();
        StringBuilder sb = new StringBuilder("JS Error (from ");
        sb.append(this.s);
        sb.append(") - ");
        String str = this.n;
        sb.append(str != null ? StringsKt.take(str, 100) : null);
        cVarA.j(sb.toString());
    }
}
