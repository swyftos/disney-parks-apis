package ak;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class fb extends ti.a {

    @Nullable
    public final String n;

    public static final class a extends ti.a.AbstractC0313a<fb> {

        @Nullable
        public String k;

        public a() {
            super(30);
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new fb(this);
        }
    }

    public fb(a aVar) {
        super(aVar);
        this.n = aVar.k;
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("ActivityEvent - name " + this.n);
    }
}
