package z2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bJ\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R \u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0018"}, d2 = {"Lz2/n1;", "", "<init>", "()V", "Lz2/j0;", "layoutNode", "", "b", "(Lz2/j0;)V", "", "c", "()Z", "node", "d", "f", "rootNode", "e", "a", "Lp1/c;", "Lp1/c;", "layoutNodes", "", "[Lz2/j0;", "cachedNodes", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnPositionedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnPositionedDispatcher.kt\nandroidx/compose/ui/node/OnPositionedDispatcher\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n*L\n1#1,103:1\n1107#2:104\n1085#2,2:105\n519#3:107\n643#3,2:108\n643#3,2:110\n472#3:112\n424#3,8:114\n207#4:113\n*S KotlinDebug\n*F\n+ 1 OnPositionedDispatcher.kt\nandroidx/compose/ui/node/OnPositionedDispatcher\n*L\n26#1:104\n26#1:105,2\n29#1:107\n33#1:108,2\n45#1:110,2\n65#1:112\n85#1:114,8\n85#1:113\n*E\n"})
public final class n1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f23416d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<j0> layoutNodes = new p1.c<>(new j0[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j0[] cachedNodes;

    private final void b(j0 layoutNode) {
        if (layoutNode.getGloballyPositionedObservers() > 0) {
            layoutNode.J();
            layoutNode.U1(false);
            p1.c<j0> cVarI0 = layoutNode.I0();
            j0[] j0VarArr = cVarI0.content;
            int size = cVarI0.getSize();
            for (int i6 = 0; i6 < size; i6++) {
                b(j0VarArr[i6]);
            }
        }
    }

    public final void a() {
        this.layoutNodes.A(Companion.C0295a.f23419a);
        int size = this.layoutNodes.getSize();
        j0[] j0VarArr = this.cachedNodes;
        if (j0VarArr == null || j0VarArr.length < size) {
            j0VarArr = new j0[Math.max(16, this.layoutNodes.getSize())];
        }
        this.cachedNodes = null;
        for (int i6 = 0; i6 < size; i6++) {
            j0VarArr[i6] = this.layoutNodes.content[i6];
        }
        this.layoutNodes.j();
        while (true) {
            size--;
            if (-1 >= size) {
                this.cachedNodes = j0VarArr;
                return;
            }
            j0 j0Var = j0VarArr[size];
            Intrinsics.checkNotNull(j0Var);
            if (j0Var.getNeedsOnGloballyPositionedDispatch()) {
                b(j0Var);
            }
            j0VarArr[size] = null;
        }
    }

    public final boolean c() {
        return this.layoutNodes.getSize() != 0;
    }

    public final void d(@NotNull j0 node) {
        if (node.getGloballyPositionedObservers() > 0) {
            this.layoutNodes.d(node);
            node.U1(true);
        }
    }

    public final void e(@NotNull j0 rootNode) {
        if (rootNode.getGloballyPositionedObservers() > 0) {
            this.layoutNodes.j();
            this.layoutNodes.d(rootNode);
            rootNode.U1(true);
        }
    }

    public final void f(@NotNull j0 node) {
        this.layoutNodes.s(node);
    }
}
