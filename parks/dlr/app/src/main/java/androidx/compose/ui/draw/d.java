package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.j0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/e;", "Ll2/d;", "painter", "", "sizeToIntrinsics", "Lb2/e;", "alignment", "Lx2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "a", "(Landroidx/compose/ui/e;Ll2/d;ZLb2/e;Lx2/h;FLandroidx/compose/ui/graphics/j0;)Landroidx/compose/ui/e;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {
    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, @NotNull l2.d dVar, boolean z5, @NotNull b2.e eVar2, @NotNull h hVar, float f6, @Nullable j0 j0Var) {
        return eVar.then(new PainterElement(dVar, z5, eVar2, hVar, f6, j0Var));
    }

    public static /* synthetic */ androidx.compose.ui.e b(androidx.compose.ui.e eVar, l2.d dVar, boolean z5, b2.e eVar2, h hVar, float f6, j0 j0Var, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = true;
        }
        boolean z6 = z5;
        if ((i6 & 4) != 0) {
            eVar2 = b2.e.INSTANCE.e();
        }
        b2.e eVar3 = eVar2;
        if ((i6 & 8) != 0) {
            hVar = h.INSTANCE.f();
        }
        h hVar2 = hVar;
        if ((i6 & 16) != 0) {
            f6 = 1.0f;
        }
        float f7 = f6;
        if ((i6 & 32) != 0) {
            j0Var = null;
        }
        return a(eVar, dVar, z6, eVar3, hVar2, f7, j0Var);
    }
}
