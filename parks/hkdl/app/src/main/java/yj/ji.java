package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ji extends ri.a {
    public final int n;
    public final int o;
    public final int p;

    public static final class a extends ri.a.AbstractC0243a<ji> {
        public int k;
        public int l;
        public final int m;

        public a() {
            super(5);
            this.m = 250;
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new ji(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(a aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "builder");
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
    }

    @Override // ri.a
    public final void m() {
        ri.a.INSTANCE.a().j("Resize - Screen width: " + this.n + " - Screen height: " + this.o + " - Duration: " + this.p);
    }
}
