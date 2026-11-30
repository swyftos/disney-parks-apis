package yj;

import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h6 extends ri.a {
    public final String n;
    public final String o;
    public final String p;
    public final Integer q;
    public final Integer r;
    public final String s;
    public final Long t;

    public static final class a extends ri.a.AbstractC0243a<h6> {
        public String k;
        public String l;
        public String m;
        public Integer n;
        public Integer o;
        public String p;
        public Long q;

        public a() {
            super(26);
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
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

    @Override // ri.a
    public final void m() {
        aj.c cVarA = ri.a.INSTANCE.a();
        StringBuilder sb = new StringBuilder("JS Error (from ");
        sb.append(this.s);
        sb.append(") - ");
        String str = this.n;
        sb.append(str != null ? StringsKt.take(str, 100) : null);
        cVarA.j(sb.toString());
    }
}
