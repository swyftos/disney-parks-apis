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

/* JADX INFO: compiled from: EditOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_editOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EditOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getEditOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EditOffKt {
    private static ImageVector _editOff;

    static {
    }

    public static final ImageVector getEditOff(Icons.Outlined r19) {
        ImageVector r0 = _editOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.EditOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.06f, 9.02f);
        r12.lineToRelative(0.92f, 0.92f);
        r12.lineToRelative(-1.11f, 1.11f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineToRelative(2.52f, -2.52f);
        r12.lineToRelative(-3.75f, -3.75f);
        r12.lineToRelative(-2.52f, 2.52f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineTo(14.06f, 9.02f);
        r12.close();
        r12.moveTo(20.71f, 7.04f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(-2.34f, -2.34f);
        r12.curveTo(18.17f, 3.09f, 17.92f, 3.0f, 17.66f, 3.0f);
        r12.reflectiveCurveToRelative(-0.51f, 0.1f, -0.7f, 0.29f);
        r12.lineToRelative(-1.83f, 1.83f);
        r12.lineToRelative(3.75f, 3.75f);
        r12.lineTo(20.71f, 7.04f);
        r12.close();
        r12.moveTo(2.81f, 2.81f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(7.32f, 7.32f);
        r12.lineTo(3.0f, 17.25f);
        r12.verticalLineTo(21.0f);
        r12.horizontalLineToRelative(3.75f);
        r12.lineToRelative(5.71f, -5.71f);
        r12.lineToRelative(7.32f, 7.32f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(2.81f, 2.81f);
        r12.close();
        r12.moveTo(5.92f, 19.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineToRelative(-0.92f);
        r12.lineToRelative(5.13f, -5.13f);
        r12.lineToRelative(0.92f, 0.92f);
        r12.lineTo(5.92f, 19.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _editOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
