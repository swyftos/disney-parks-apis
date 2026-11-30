package kotlin;

import a0.e;
import a0.l;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.i0;
import f0.f;
import f0.k;
import kotlin.jvm.internal.SourceDebugExtension;
import p008n1.j4;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f²\u0006\f\u0010\u000e\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "enabled", "isError", "Lf0/k;", "interactionSource", "Lc1/l9;", "colors", "Lx3/h;", "focusedBorderThickness", "unfocusedBorderThickness", "Ln1/v4;", "Landroidx/compose/foundation/t;", "b", "(ZZLf0/k;Lc1/l9;FFLn1/m;I)Ln1/v4;", "focused", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/TextFieldDefaultsKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,964:1\n85#2:965\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/TextFieldDefaultsKt\n*L\n951#1:965\n*E\n"})
public final class p9 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final v4<BorderStroke> b(boolean z5, boolean z6, k kVar, l9 l9Var, float f6, float f7, m mVar, int i6) {
        v4<h> v4VarO;
        if (w.P()) {
            w.Y(1097899920, i6, -1, "androidx.compose.material.animateBorderStrokeAsState (TextFieldDefaults.kt:949)");
        }
        v4<Boolean> v4VarA = f.a(kVar, mVar, (i6 >> 6) & 14);
        v4<i0> v4VarG = l9Var.g(z5, z6, kVar, mVar, i6 & 8190);
        float f8 = c(v4VarA) ? f6 : f7;
        if (z5) {
            mVar.s(1361102414);
            v4VarO = e.d(f8, l.l(150, 0, null, 6, null), null, null, mVar, 48, 12);
            mVar.q();
        } else {
            mVar.s(1361206636);
            v4VarO = j4.o(h.e(f7), mVar, (i6 >> 15) & 14);
            mVar.q();
        }
        v4<BorderStroke> v4VarO2 = j4.o(new BorderStroke(v4VarO.getValue().getValue(), new SolidColor(v4VarG.getValue().getValue(), null), null), mVar, 0);
        if (w.P()) {
            w.X();
        }
        return v4VarO2;
    }

    private static final boolean c(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }
}
