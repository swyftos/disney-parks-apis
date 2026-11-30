package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0012\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/d;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "Lx2/a;", "alignmentLine", "Lx3/h;", "before", "after", "<init>", "(Lx2/a;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "a", "Lx2/a;", "getAlignmentLine", "()Lx2/a;", "N2", "(Lx2/a;)V", "b", "F", "getBefore-D9Ej5fM", "()F", "O2", "(F)V", "c", "getAfter-D9Ej5fM", "M2", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class d extends androidx.compose.ui.e.c implements z2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private x2.a alignmentLine;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float before;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float after;

    public /* synthetic */ d(x2.a aVar, float f6, float f7, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, f6, f7);
    }

    public final void M2(float f6) {
        this.after = f6;
    }

    public final void N2(@NotNull x2.a aVar) {
        this.alignmentLine = aVar;
    }

    public final void O2(float f6) {
        this.before = f6;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        return c.c(mVar, this.alignmentLine, this.before, this.after, c0Var, j6);
    }

    private d(x2.a aVar, float f6, float f7) {
        this.alignmentLine = aVar;
        this.before = f6;
        this.after = f7;
    }
}
