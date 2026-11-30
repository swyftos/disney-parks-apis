package e3;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "id", "Landroidx/compose/ui/graphics/i0;", "a", "(ILn1/m;I)J", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorResources.android.kt\nandroidx/compose/ui/res/ColorResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,39:1\n75#2:40\n75#2:41\n*S KotlinDebug\n*F\n+ 1 ColorResources.android.kt\nandroidx/compose/ui/res/ColorResources_androidKt\n*L\n36#1:40\n37#1:41\n*E\n"})
public final class a {
    public static final long a(int i6, @Nullable m mVar, int i7) {
        if (w.P()) {
            w.Y(-1777644873, i7, -1, "androidx.compose.ui.res.colorResource (ColorResources.android.kt:34)");
        }
        long jB = k0.b(l4.h.d((Resources) mVar.l(AndroidCompositionLocals_androidKt.j()), i6, ((Context) mVar.l(AndroidCompositionLocals_androidKt.g())).getTheme()));
        if (w.P()) {
            w.X();
        }
        return jB;
    }
}
