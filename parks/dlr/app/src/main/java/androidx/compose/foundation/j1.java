package androidx.compose.foundation;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/j1;", "Lz2/m;", "Lz2/j;", "indicationNode", "<init>", "(Lz2/j;)V", "", "S2", "c", "Lz2/j;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class j1 extends z2.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private z2.j indicationNode;

    public j1(@NotNull z2.j jVar) {
        this.indicationNode = jVar;
        M2(jVar);
    }

    public final void S2(@NotNull z2.j indicationNode) {
        P2(this.indicationNode);
        this.indicationNode = indicationNode;
        M2(indicationNode);
    }
}
