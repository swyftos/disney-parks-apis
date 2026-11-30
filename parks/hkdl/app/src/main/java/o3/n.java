package o3;

import androidx.compose.runtime.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p008k1.n3;
import p008k1.o1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007¨\u0006\f"}, d2 = {"Lo3/n;", "Lo3/q;", "<init>", "()V", "Lk1/n3;", "", "c", "()Lk1/n3;", "a", "Lk1/n3;", "loadState", "fontLoaded", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private n3<Boolean> loadState;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"o3/n$a", "Landroidx/emoji2/text/e$f;", "", "b", "()V", "", "throwable", "a", "(Ljava/lang/Throwable;)V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.emoji2.text.e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o1<Boolean> f20781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f20782b;

        a(o1<Boolean> o1Var, n nVar) {
            this.f20781a = o1Var;
            this.f20782b = nVar;
        }

        @Override // androidx.emoji2.text.e.f
        public void a(Throwable throwable) {
            this.f20782b.loadState = r.f20787a;
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            this.f20781a.setValue(Boolean.TRUE);
            this.f20782b.loadState = new s(true);
        }
    }

    public n() {
        this.loadState = androidx.emoji2.text.e.k() ? c() : null;
    }

    private final n3<Boolean> c() {
        androidx.emoji2.text.e eVarC = androidx.emoji2.text.e.c();
        if (eVarC.g() == 1) {
            return new s(true);
        }
        o1 o1VarD = k0.d(Boolean.FALSE, null, 2, null);
        eVarC.v(new a(o1VarD, this));
        return o1VarD;
    }

    @Override // o3.q
    public n3<Boolean> a() {
        n3<Boolean> n3Var = this.loadState;
        if (n3Var != null) {
            Intrinsics.checkNotNull(n3Var);
            return n3Var;
        }
        if (!androidx.emoji2.text.e.k()) {
            return r.f20787a;
        }
        n3<Boolean> n3VarC = c();
        this.loadState = n3VarC;
        Intrinsics.checkNotNull(n3VarC);
        return n3VarC;
    }
}
