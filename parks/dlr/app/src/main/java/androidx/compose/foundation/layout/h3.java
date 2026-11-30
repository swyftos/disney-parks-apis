package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0001\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/layout/h3;", "Lz2/u1;", "Landroidx/compose/ui/e$c;", "<init>", "()V", "a", "Landroidx/compose/foundation/layout/h3$a;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class h3 extends androidx.compose.ui.e.c implements z2.u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f3587a = androidx.compose.ui.e.c.$stable;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0005¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/layout/h3$a;", "Landroidx/compose/foundation/layout/h3;", "Lx2/a;", "alignmentLine", "<init>", "(Lx2/a;)V", "Lx3/d;", "", "parentData", "v", "(Lx3/d;Ljava/lang/Object;)Ljava/lang/Object;", "b", "Lx2/a;", "getAlignmentLine", "()Lx2/a;", "M2", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends h3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private x2.a alignmentLine;

        public a(@NotNull x2.a aVar) {
            super(null);
            this.alignmentLine = aVar;
        }

        public final void M2(@NotNull x2.a aVar) {
            this.alignmentLine = aVar;
        }

        @Override // z2.u1
        @NotNull
        public Object v(@NotNull x3.d dVar, @Nullable Object obj) {
            RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
            if (rowColumnParentData == null) {
                rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
            }
            rowColumnParentData.e(k0.INSTANCE.a(new e.Value(this.alignmentLine)));
            return rowColumnParentData;
        }
    }

    public /* synthetic */ h3(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private h3() {
    }
}
