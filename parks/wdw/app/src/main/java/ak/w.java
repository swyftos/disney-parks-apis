package ak;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class w extends ti.a {

    @Nullable
    public final String n;

    public static final class a extends ti.a.AbstractC0313a<w> {

        @Nullable
        public String k;

        public a() {
            super(29);
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new w(this);
        }
    }

    public w(a aVar) {
        super(aVar);
        this.n = aVar.k;
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("EtrScreenEvent - " + this.n);
    }
}
