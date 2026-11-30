package p003d;

import androidx.core.app.c;
import g.b;
import h.a;
import kotlin.Deprecated;
import kotlin.Metadata;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B1\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00028\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R&\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Ld/x;", "I", "O", "Lg/b;", "Ld/a;", "launcher", "Lk1/n3;", "Lh/a;", "currentContract", "<init>", "(Ld/a;Lk1/n3;)V", "", "c", "()V", "input", "Landroidx/core/app/c;", "options", "b", "(Ljava/lang/Object;Landroidx/core/app/c;)V", "a", "Ld/a;", "Lk1/n3;", "activity-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x<I, O> extends b<I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a<I> launcher;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n3<a<I, O>> currentContract;

    /* JADX WARN: Multi-variable type inference failed */
    public x(a<I> aVar, n3<? extends a<I, O>> n3Var) {
        this.launcher = aVar;
        this.currentContract = n3Var;
    }

    @Override // g.b
    public void b(I input, c options) {
        this.launcher.a(input, options);
    }

    @Override // g.b
    @Deprecated(message = "Registration is automatically handled by rememberLauncherForActivityResult")
    public void c() {
        throw new UnsupportedOperationException("Registration is automatically handled by rememberLauncherForActivityResult");
    }
}
