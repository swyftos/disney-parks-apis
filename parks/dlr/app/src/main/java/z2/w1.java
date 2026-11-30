package z2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lz2/w1;", "Lz2/s1;", "Lx2/e0;", "result", "Lz2/s0;", "placeable", "<init>", "(Lx2/e0;Lz2/s0;)V", "a", "Lx2/e0;", "b", "()Lx2/e0;", "c", "(Lx2/e0;)V", "Lz2/s0;", "()Lz2/s0;", "", "p0", "()Z", "isValidOwnerScope", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class w1 implements s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private x2.e0 result;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s0 placeable;

    public w1(@NotNull x2.e0 e0Var, @NotNull s0 s0Var) {
        this.result = e0Var;
        this.placeable = s0Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final s0 getPlaceable() {
        return this.placeable;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final x2.e0 getResult() {
        return this.result;
    }

    public final void c(@NotNull x2.e0 e0Var) {
        this.result = e0Var;
    }

    @Override // z2.s1
    public boolean p0() {
        return this.placeable.p().t();
    }
}
