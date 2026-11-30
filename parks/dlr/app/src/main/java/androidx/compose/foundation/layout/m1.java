package androidx.compose.foundation.layout;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n*\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/layout/m1;", "Lz2/u1;", "Landroidx/compose/ui/e$c;", "Lb2/e$b;", "horizontal", "<init>", "(Lb2/e$b;)V", "Lx3/d;", "", "parentData", "Landroidx/compose/foundation/layout/b3;", "M2", "(Lx3/d;Ljava/lang/Object;)Landroidx/compose/foundation/layout/b3;", "a", "Lb2/e$b;", "getHorizontal", "()Lb2/e$b;", "N2", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m1 extends androidx.compose.ui.e.c implements z2.u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private b2.e.b horizontal;

    public m1(@NotNull b2.e.b bVar) {
        this.horizontal = bVar;
    }

    @Override // z2.u1
    @NotNull
    /* JADX INFO: renamed from: M2, reason: merged with bridge method [inline-methods] */
    public RowColumnParentData v(@NotNull x3.d dVar, @Nullable Object obj) {
        RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
        if (rowColumnParentData == null) {
            rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
        }
        rowColumnParentData.e(k0.INSTANCE.b(this.horizontal));
        return rowColumnParentData;
    }

    public final void N2(@NotNull b2.e.b bVar) {
        this.horizontal = bVar;
    }
}
