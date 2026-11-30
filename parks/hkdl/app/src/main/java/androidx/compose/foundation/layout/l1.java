package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n*\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/layout/l1;", "Lw2/u1;", "Landroidx/compose/ui/Modifier$c;", "Ly1/e$b;", "horizontal", "<init>", "(Ly1/e$b;)V", "Lu3/d;", "", "parentData", "Landroidx/compose/foundation/layout/a3;", "M2", "(Lu3/d;Ljava/lang/Object;)Landroidx/compose/foundation/layout/a3;", "a", "Ly1/e$b;", "getHorizontal", "()Ly1/e$b;", "N2", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l1 extends Modifier.c implements w2.u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private y1.e.b horizontal;

    public l1(y1.e.b bVar) {
        this.horizontal = bVar;
    }

    @Override // w2.u1
    /* JADX INFO: renamed from: M2, reason: merged with bridge method [inline-methods] */
    public RowColumnParentData e(u3.d dVar, Object obj) {
        RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
        if (rowColumnParentData == null) {
            rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
        }
        rowColumnParentData.e(j0.INSTANCE.a(this.horizontal));
        return rowColumnParentData;
    }

    public final void N2(y1.e.b bVar) {
        this.horizontal = bVar;
    }
}
