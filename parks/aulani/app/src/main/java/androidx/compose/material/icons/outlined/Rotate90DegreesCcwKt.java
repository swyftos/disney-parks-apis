package androidx.compose.material.icons.outlined;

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

/* JADX INFO: compiled from: Rotate90DegreesCcw.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_rotate90DegreesCcw", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Rotate90DegreesCcw", "Landroidx/compose/material/icons/Icons$Outlined;", "getRotate90DegreesCcw", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Rotate90DegreesCcwKt {
    private static ImageVector _rotate90DegreesCcw;

    static {
    }

    public static final ImageVector getRotate90DegreesCcw(Icons.Outlined r19) {
        ImageVector r0 = _rotate90DegreesCcw;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Rotate90DegreesCcw", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.34f, 6.41f);
        r12.lineTo(0.86f, 12.9f);
        r12.lineToRelative(6.49f, 6.48f);
        r12.lineToRelative(6.49f, -6.48f);
        r12.lineToRelative(-6.5f, -6.49f);
        r12.close();
        r12.moveTo(3.69f, 12.9f);
        r12.lineToRelative(3.66f, -3.66f);
        r12.lineTo(11.0f, 12.9f);
        r12.lineToRelative(-3.66f, 3.66f);
        r12.lineToRelative(-3.65f, -3.66f);
        r12.close();
        r12.moveTo(19.36f, 6.64f);
        r12.curveTo(17.61f, 4.88f, 15.3f, 4.0f, 13.0f, 4.0f);
        r12.lineTo(13.0f, 0.76f);
        r12.lineTo(8.76f, 5.0f);
        r12.lineTo(13.0f, 9.24f);
        r12.lineTo(13.0f, 6.0f);
        r12.curveToRelative(1.79f, 0.0f, 3.58f, 0.68f, 4.95f, 2.05f);
        r12.curveToRelative(2.73f, 2.73f, 2.73f, 7.17f, 0.0f, 9.9f);
        r12.curveTo(16.58f, 19.32f, 14.79f, 20.0f, 13.0f, 20.0f);
        r12.curveToRelative(-0.97f, 0.0f, -1.94f, -0.21f, -2.84f, -0.61f);
        r12.lineToRelative(-1.49f, 1.49f);
        r12.curveTo(10.02f, 21.62f, 11.51f, 22.0f, 13.0f, 22.0f);
        r12.curveToRelative(2.3f, 0.0f, 4.61f, -0.88f, 6.36f, -2.64f);
        r12.curveToRelative(3.52f, -3.51f, 3.52f, -9.21f, 0.0f, -12.72f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rotate90DegreesCcw = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
