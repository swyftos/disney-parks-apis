package ak;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class f4 extends ti.a {

    @NotNull
    public final String n;

    public static final class a extends ti.a.AbstractC0313a<f4> {

        @NotNull
        public String k;

        public a() {
            super(22);
            this.k = "";
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new f4(this);
        }
    }

    public f4(a aVar) {
        super(aVar);
        this.n = aVar.k;
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("User identifier hashed sent " + this.n);
    }
}
