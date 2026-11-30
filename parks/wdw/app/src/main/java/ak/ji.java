package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ji extends ti.a {
    public final int n;
    public final int o;
    public final int p;

    public static final class a extends ti.a.AbstractC0313a<ji> {
        public int k;
        public int l;
        public final int m;

        public a() {
            super(5);
            this.m = androidx.recyclerview.widget.l.e.DEFAULT_SWIPE_ANIMATION_DURATION;
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new ji(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(@NotNull a aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "builder");
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("Resize - Screen width: " + this.n + " - Screen height: " + this.o + " - Duration: " + this.p);
    }
}
