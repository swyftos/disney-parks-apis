package h0;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lh0/h;", "", "Landroidx/compose/ui/Modifier;", "", "fraction", "d", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "c", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface h {
    static /* synthetic */ Modifier a(h hVar, Modifier modifier, float f6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxWidth");
        }
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        return hVar.d(modifier, f6);
    }

    static /* synthetic */ Modifier b(h hVar, Modifier modifier, float f6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxHeight");
        }
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        return hVar.c(modifier, f6);
    }

    Modifier c(Modifier modifier, float f6);

    Modifier d(Modifier modifier, float f6);
}
