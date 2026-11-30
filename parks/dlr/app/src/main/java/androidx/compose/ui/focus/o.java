package androidx.compose.ui.focus;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0001\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/focus/o;", "Lz2/j;", "Landroidx/compose/ui/focus/d;", "focusDirection", "", "R0", "(I)Z", "Lg2/q;", "Z0", "()Lg2/q;", "focusState", "Landroidx/compose/ui/focus/FocusTargetNode;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface o extends z2.j {
    static /* synthetic */ boolean a0(o oVar, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestFocus-3ESFkO8");
        }
        if ((i7 & 1) != 0) {
            i6 = d.INSTANCE.b();
        }
        return oVar.R0(i6);
    }

    boolean R0(int focusDirection);

    @NotNull
    g2.q Z0();
}
