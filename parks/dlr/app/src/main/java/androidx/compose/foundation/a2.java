package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\u0005R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/a2;", "Lz2/m;", "Lz2/j;", "overscrollNode", "<init>", "(Lz2/j;)V", "", "S2", "()V", "v2", "w2", "T2", "c", "Lz2/j;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverscroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,396:1\n1#2:397\n*E\n"})
final class a2 extends z2.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private z2.j overscrollNode;

    public a2(@Nullable z2.j jVar) {
        this.overscrollNode = jVar;
    }

    private final void S2() {
        z2.j jVarM2;
        androidx.compose.ui.e.c node;
        z2.j jVar = this.overscrollNode;
        if (jVar == null || (node = jVar.getNode()) == null || node.getIsAttached()) {
            jVarM2 = null;
        } else {
            z2.j jVar2 = this.overscrollNode;
            Intrinsics.checkNotNull(jVar2);
            jVarM2 = M2(jVar2);
        }
        this.overscrollNode = jVarM2;
    }

    public final void T2(@Nullable z2.j overscrollNode) {
        z2.j jVar = this.overscrollNode;
        if (jVar != null) {
            P2(jVar);
        }
        this.overscrollNode = overscrollNode;
        S2();
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        S2();
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        z2.j jVar = this.overscrollNode;
        if (jVar != null) {
            P2(jVar);
        }
    }
}
