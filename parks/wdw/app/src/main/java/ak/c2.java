package ak;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class c2 extends ti.a {

    @Nullable
    public final String n;

    public static final class a extends ti.a.AbstractC0313a<c2> {

        @Nullable
        public String k;

        public a() {
            super(28);
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new c2(this);
        }
    }

    public c2(a aVar) {
        super(aVar);
        this.n = aVar.k;
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("EtrSessionEvent - " + this.n);
    }
}
