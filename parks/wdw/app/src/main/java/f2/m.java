package f2;

import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aC\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/e;", "Lx3/h;", "elevation", "Landroidx/compose/ui/graphics/x1;", "shape", "", "clip", "Landroidx/compose/ui/graphics/i0;", "ambientColor", "spotColor", "a", "(Landroidx/compose/ui/e;FLandroidx/compose/ui/graphics/x1;ZJJ)Landroidx/compose/ui/e;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShadow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/ShadowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,865:1\n113#2:866\n113#2:867\n113#2:868\n*S KotlinDebug\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/ShadowKt\n*L\n82#1:866\n118#1:867\n114#1:868\n*E\n"})
public final class m {
    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, float f6, @NotNull x1 x1Var, boolean z5, long j6, long j7) {
        return (x3.h.g(f6, x3.h.h((float) 0)) > 0 || z5) ? eVar.then(new ShadowGraphicsLayerElement(f6, x1Var, z5, j6, j7, null)) : eVar;
    }

    public static /* synthetic */ androidx.compose.ui.e b(androidx.compose.ui.e eVar, float f6, x1 x1Var, boolean z5, long j6, long j7, int i6, Object obj) {
        boolean z6;
        x1 x1VarA = (i6 & 2) != 0 ? q1.a() : x1Var;
        if ((i6 & 4) != 0) {
            z6 = false;
            if (x3.h.g(f6, x3.h.h(0)) > 0) {
                z6 = true;
            }
        } else {
            z6 = z5;
        }
        return a(eVar, f6, x1VarA, z6, (i6 & 8) != 0 ? y0.a() : j6, (i6 & 16) != 0 ? y0.a() : j7);
    }
}
