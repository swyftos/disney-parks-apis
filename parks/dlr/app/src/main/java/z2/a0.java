package z2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p008n1.q4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000fJ\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000fJ\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR+\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u0018\u0010\u001e\"\u0004\b\u001f\u0010\u000b¨\u0006!"}, d2 = {"Lz2/a0;", "", "Lz2/j0;", "layoutNode", "Lx2/d0;", "policy", "<init>", "(Lz2/j0;Lx2/d0;)V", "measurePolicy", "", "k", "(Lx2/d0;)V", "", "height", "g", "(I)I", "width", "f", "c", "b", "i", "h", "e", "d", "a", "Lz2/j0;", "getLayoutNode", "()Lz2/j0;", "<set-?>", "Ln1/b2;", "()Lx2/d0;", "j", "measurePolicyState", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntrinsicsPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsPolicy.kt\nandroidx/compose/ui/node/IntrinsicsPolicy\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,88:1\n85#2:89\n117#2,2:90\n*S KotlinDebug\n*F\n+ 1 IntrinsicsPolicy.kt\nandroidx/compose/ui/node/IntrinsicsPolicy\n*L\n30#1:89\n30#1:90,2\n*E\n"})
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 layoutNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 measurePolicyState;

    public a0(@NotNull j0 j0Var, @NotNull x2.d0 d0Var) {
        this.layoutNode = j0Var;
        this.measurePolicyState = q4.d(d0Var, null, 2, null);
    }

    private final x2.d0 a() {
        return (x2.d0) this.measurePolicyState.getValue();
    }

    private final void j(x2.d0 d0Var) {
        this.measurePolicyState.setValue(d0Var);
    }

    public final int b(int width) {
        return a().k(this.layoutNode.w0(), this.layoutNode.P(), width);
    }

    public final int c(int height) {
        return a().d(this.layoutNode.w0(), this.layoutNode.P(), height);
    }

    public final int d(int width) {
        return a().k(this.layoutNode.w0(), this.layoutNode.O(), width);
    }

    public final int e(int height) {
        return a().d(this.layoutNode.w0(), this.layoutNode.O(), height);
    }

    public final int f(int width) {
        return a().i(this.layoutNode.w0(), this.layoutNode.P(), width);
    }

    public final int g(int height) {
        return a().j(this.layoutNode.w0(), this.layoutNode.P(), height);
    }

    public final int h(int width) {
        return a().i(this.layoutNode.w0(), this.layoutNode.O(), width);
    }

    public final int i(int height) {
        return a().j(this.layoutNode.w0(), this.layoutNode.O(), height);
    }

    public final void k(@NotNull x2.d0 measurePolicy) {
        j(measurePolicy);
    }
}
