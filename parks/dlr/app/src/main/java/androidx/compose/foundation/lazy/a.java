package androidx.compose.foundation.lazy;

import a0.h0;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import androidx.compose.ui.e;
import i0.h;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.e4;
import p008n1.z1;
import x3.n;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJC\u0010\u0015\u001a\u00020\n*\u00020\n2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00102\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/lazy/a;", "Li0/h;", "<init>", "()V", "", "width", "height", "", "g", "(II)V", "Landroidx/compose/ui/e;", "", "fraction", "f", "(Landroidx/compose/ui/e;F)Landroidx/compose/ui/e;", "e", "La0/h0;", "fadeInSpec", "Lx3/n;", "placementSpec", "fadeOutSpec", "c", "(Landroidx/compose/ui/e;La0/h0;La0/h0;La0/h0;)Landroidx/compose/ui/e;", "Ln1/z1;", "a", "Ln1/z1;", "maxWidthState", "b", "maxHeightState", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private z1 maxWidthState = e4.a(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private z1 maxHeightState = e4.a(Integer.MAX_VALUE);

    @Override // i0.h
    @NotNull
    public e c(@NotNull e eVar, @Nullable h0<Float> h0Var, @Nullable h0<n> h0Var2, @Nullable h0<Float> h0Var3) {
        return (h0Var == null && h0Var2 == null && h0Var3 == null) ? eVar : eVar.then(new LazyLayoutAnimateItemElement(h0Var, h0Var2, h0Var3));
    }

    @Override // i0.h
    @NotNull
    public e e(@NotNull e eVar, float f6) {
        return eVar.then(new ParentSizeElement(f6, null, this.maxHeightState, "fillParentMaxHeight", 2, null));
    }

    @Override // i0.h
    @NotNull
    public e f(@NotNull e eVar, float f6) {
        return eVar.then(new ParentSizeElement(f6, this.maxWidthState, null, "fillParentMaxWidth", 4, null));
    }

    public final void g(int width, int height) {
        this.maxWidthState.f(width);
        this.maxHeightState.f(height);
    }
}
