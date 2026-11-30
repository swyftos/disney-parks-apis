package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u0000*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/layout/m;", "Lw2/u1;", "Landroidx/compose/ui/Modifier$c;", "Ly1/e;", "alignment", "", "matchParentSize", "<init>", "(Ly1/e;Z)V", "Lu3/d;", "", "parentData", "O2", "(Lu3/d;Ljava/lang/Object;)Landroidx/compose/foundation/layout/m;", "a", "Ly1/e;", "M2", "()Ly1/e;", "P2", "(Ly1/e;)V", "b", "Z", "N2", "()Z", "Q2", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class m extends Modifier.c implements w2.u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private y1.e alignment;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean matchParentSize;

    public m(y1.e eVar, boolean z6) {
        this.alignment = eVar;
        this.matchParentSize = z6;
    }

    /* JADX INFO: renamed from: M2, reason: from getter */
    public final y1.e getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: N2, reason: from getter */
    public final boolean getMatchParentSize() {
        return this.matchParentSize;
    }

    @Override // w2.u1
    /* JADX INFO: renamed from: O2, reason: merged with bridge method [inline-methods] */
    public m e(u3.d dVar, Object obj) {
        return this;
    }

    public final void P2(y1.e eVar) {
        this.alignment = eVar;
    }

    public final void Q2(boolean z6) {
        this.matchParentSize = z6;
    }
}
