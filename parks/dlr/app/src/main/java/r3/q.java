package r3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;
import p008n1.v4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007¨\u0006\f"}, d2 = {"Lr3/q;", "Lr3/t;", "<init>", "()V", "Ln1/v4;", "", "c", "()Ln1/v4;", "a", "Ln1/v4;", "loadState", "fontLoaded", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class q implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private v4<Boolean> loadState;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"r3/q$a", "Landroidx/emoji2/text/e$f;", "", "b", "()V", "", "throwable", "a", "(Ljava/lang/Throwable;)V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.emoji2.text.e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b2<Boolean> f21477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f21478b;

        a(b2<Boolean> b2Var, q qVar) {
            this.f21477a = b2Var;
            this.f21478b = qVar;
        }

        @Override // androidx.emoji2.text.e.f
        public void a(Throwable throwable) {
            this.f21478b.loadState = u.f21483a;
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            this.f21477a.setValue(Boolean.TRUE);
            this.f21478b.loadState = new v(true);
        }
    }

    public q() {
        this.loadState = androidx.emoji2.text.e.k() ? c() : null;
    }

    private final v4<Boolean> c() {
        androidx.emoji2.text.e eVarC = androidx.emoji2.text.e.c();
        if (eVarC.g() == 1) {
            return new v(true);
        }
        b2 b2VarD = q4.d(Boolean.FALSE, null, 2, null);
        eVarC.v(new a(b2VarD, this));
        return b2VarD;
    }

    @Override // r3.t
    @NotNull
    public v4<Boolean> a() {
        v4<Boolean> v4Var = this.loadState;
        if (v4Var != null) {
            Intrinsics.checkNotNull(v4Var);
            return v4Var;
        }
        if (!androidx.emoji2.text.e.k()) {
            return u.f21483a;
        }
        v4<Boolean> v4VarC = c();
        this.loadState = v4VarC;
        Intrinsics.checkNotNull(v4VarC);
        return v4VarC;
    }
}
