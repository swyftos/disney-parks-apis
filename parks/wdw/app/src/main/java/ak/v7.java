package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class v7 extends ti.a {
    public final int n;
    public final int o;
    public final long p;

    public static final class a extends ti.a.AbstractC0313a<v7> {
        public int k;
        public int l;
        public long m;

        public a() {
            super(23);
            this.m = 250L;
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new v7(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(@NotNull a aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "builder");
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("Scroll - deltaX: " + this.n + " - deltaY: " + this.o + " - Duration: " + this.p);
    }
}
