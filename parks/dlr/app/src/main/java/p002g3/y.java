package p002g3;

import androidx.collection.q0;
import androidx.collection.r;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.j0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0080\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0011\u0010\"\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010!R\u0014\u0010$\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010#¨\u0006%"}, d2 = {"Lg3/y;", "", "Lz2/j0;", "rootNode", "Lg3/f;", "outerSemanticsNode", "Landroidx/collection/r;", "nodes", "<init>", "(Lz2/j0;Lg3/f;Landroidx/collection/r;)V", "", "semanticsId", "Lg3/q;", "a", "(I)Lg3/q;", "semanticsInfo", "Lg3/o;", "previousSemanticsConfiguration", "", "e", "(Lg3/q;Lg3/o;)V", "Lz2/j0;", "b", "Lg3/f;", "c", "Landroidx/collection/r;", "Landroidx/collection/q0;", "Lg3/s;", "d", "Landroidx/collection/q0;", "()Landroidx/collection/q0;", "listeners", "Lg3/v;", "()Lg3/v;", "unmergedRootSemanticsNode", "()Lg3/q;", "rootInfo", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsOwner.kt\nandroidx/compose/ui/semantics/SemanticsOwner\n+ 2 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,246:1\n287#2,6:247\n*S KotlinDebug\n*F\n+ 1 SemanticsOwner.kt\nandroidx/compose/ui/semantics/SemanticsOwner\n*L\n75#1:247,6\n*E\n"})
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 rootNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f outerSemanticsNode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r<j0> nodes;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final q0<s> listeners = new q0<>(2);

    public y(@NotNull j0 j0Var, @NotNull f fVar, @NotNull r<j0> rVar) {
        this.rootNode = j0Var;
        this.outerSemanticsNode = fVar;
        this.nodes = rVar;
    }

    @Nullable
    public final q a(int semanticsId) {
        return this.nodes.b(semanticsId);
    }

    @NotNull
    public final q0<s> b() {
        return this.listeners;
    }

    @NotNull
    public final q c() {
        return this.rootNode;
    }

    @NotNull
    public final v d() {
        return new v(this.outerSemanticsNode, false, this.rootNode, new o());
    }

    public final void e(@NotNull q semanticsInfo, @Nullable o previousSemanticsConfiguration) {
        q0<s> q0Var = this.listeners;
        Object[] objArr = q0Var.content;
        int i6 = q0Var._size;
        for (int i7 = 0; i7 < i6; i7++) {
            ((s) objArr[i7]).b(semanticsInfo, previousSemanticsConfiguration);
        }
    }
}
