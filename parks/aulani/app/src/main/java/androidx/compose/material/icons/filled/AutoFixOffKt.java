package androidx.compose.material.icons.filled;

import androidx.compose.material.icons.Icons;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoFixOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_autoFixOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AutoFixOff", "Landroidx/compose/material/icons/Icons$Filled;", "getAutoFixOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AutoFixOffKt {
    private static ImageVector _autoFixOff;

    static {
    }

    public static final ImageVector getAutoFixOff(Icons.Filled r19) {
        ImageVector r0 = _autoFixOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.AutoFixOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(23.0f, 1.0f);
        r12.lineToRelative(-2.5f, 1.4f);
        r12.lineTo(18.0f, 1.0f);
        r12.lineToRelative(1.4f, 2.5f);
        r12.lineTo(18.0f, 6.0f);
        r12.lineToRelative(2.5f, -1.4f);
        r12.lineTo(23.0f, 6.0f);
        r12.lineToRelative(-1.4f, -2.5f);
        r12.lineTo(23.0f, 1.0f);
        r12.close();
        r12.moveTo(14.66f, 7.22f);
        r12.lineToRelative(2.12f, 2.12f);
        r12.lineToRelative(-2.44f, 2.44f);
        r12.lineToRelative(0.81f, 0.81f);
        r12.lineToRelative(2.55f, -2.55f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(-2.34f, -2.34f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineTo(11.4f, 8.84f);
        r12.lineToRelative(0.81f, 0.81f);
        r12.lineToRelative(2.45f, -2.43f);
        r12.close();
        r12.moveTo(13.88f, 13.87f);
        r12.lineToRelative(-3.75f, -3.75f);
        r12.lineToRelative(-6.86f, -6.86f);
        r12.lineTo(2.0f, 4.53f);
        r12.lineToRelative(6.86f, 6.86f);
        r12.lineToRelative(-6.57f, 6.57f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(2.34f, 2.34f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(6.57f, -6.57f);
        r12.lineTo(19.47f, 22.0f);
        r12.lineToRelative(1.27f, -1.27f);
        r12.lineToRelative(-6.86f, -6.86f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _autoFixOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
