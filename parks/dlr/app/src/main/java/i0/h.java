package i0;

import a0.e4;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\u0006JI\u0010\r\u001a\u00020\u0002*\u00020\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Li0/h;", "", "Landroidx/compose/ui/e;", "", "fraction", "f", "(Landroidx/compose/ui/e;F)Landroidx/compose/ui/e;", "e", "La0/h0;", "fadeInSpec", "Lx3/n;", "placementSpec", "fadeOutSpec", "c", "(Landroidx/compose/ui/e;La0/h0;La0/h0;La0/h0;)Landroidx/compose/ui/e;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface h {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ androidx.compose.ui.e a(h hVar, androidx.compose.ui.e eVar, a0.h0 h0Var, a0.h0 h0Var2, a0.h0 h0Var3, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItem");
        }
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, null, 5, null);
        }
        if ((i6 & 2) != 0) {
            h0Var2 = a0.l.j(0.0f, 400.0f, x3.n.c(e4.e(x3.n.INSTANCE)), 1, null);
        }
        if ((i6 & 4) != 0) {
            h0Var3 = a0.l.j(0.0f, 400.0f, null, 5, null);
        }
        return hVar.c(eVar, h0Var, h0Var2, h0Var3);
    }

    static /* synthetic */ androidx.compose.ui.e b(h hVar, androidx.compose.ui.e eVar, float f6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxHeight");
        }
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        return hVar.e(eVar, f6);
    }

    static /* synthetic */ androidx.compose.ui.e d(h hVar, androidx.compose.ui.e eVar, float f6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxWidth");
        }
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        return hVar.f(eVar, f6);
    }

    @NotNull
    default androidx.compose.ui.e c(@NotNull androidx.compose.ui.e eVar, @Nullable a0.h0<Float> h0Var, @Nullable a0.h0<x3.n> h0Var2, @Nullable a0.h0<Float> h0Var3) {
        return eVar;
    }

    @NotNull
    androidx.compose.ui.e e(@NotNull androidx.compose.ui.e eVar, float f6);

    @NotNull
    androidx.compose.ui.e f(@NotNull androidx.compose.ui.e eVar, float f6);
}
