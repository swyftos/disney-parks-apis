package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class v7 extends ri.a {
    public final int n;
    public final int o;
    public final long p;

    public static final class a extends ri.a.AbstractC0243a<v7> {
        public int k;
        public int l;
        public long m;

        public a() {
            super(23);
            this.m = 250L;
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new v7(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(a aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "builder");
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
    }

    @Override // ri.a
    public final void m() {
        ri.a.INSTANCE.a().j("Scroll - deltaX: " + this.n + " - deltaY: " + this.o + " - Duration: " + this.p);
    }
}
