package androidx.compose.foundation.layout;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/b2;", "Lz2/u1;", "Landroidx/compose/ui/e$c;", "", "weight", "", "fill", "<init>", "(FZ)V", "Lx3/d;", "", "parentData", "Landroidx/compose/foundation/layout/b3;", "M2", "(Lx3/d;Ljava/lang/Object;)Landroidx/compose/foundation/layout/b3;", "a", "F", "getWeight", "()F", "O2", "(F)V", "b", "Z", "getFill", "()Z", "N2", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b2 extends androidx.compose.ui.e.c implements z2.u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float weight;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean fill;

    public b2(float f6, boolean z5) {
        this.weight = f6;
        this.fill = z5;
    }

    @Override // z2.u1
    @NotNull
    /* JADX INFO: renamed from: M2, reason: merged with bridge method [inline-methods] */
    public RowColumnParentData v(@NotNull x3.d dVar, @Nullable Object obj) {
        RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
        if (rowColumnParentData == null) {
            rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
        }
        rowColumnParentData.g(this.weight);
        rowColumnParentData.f(this.fill);
        return rowColumnParentData;
    }

    public final void N2(boolean z5) {
        this.fill = z5;
    }

    public final void O2(float f6) {
        this.weight = f6;
    }
}
