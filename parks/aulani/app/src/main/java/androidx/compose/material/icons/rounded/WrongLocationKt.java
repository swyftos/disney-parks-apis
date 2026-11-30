package androidx.compose.material.icons.rounded;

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

/* JADX INFO: compiled from: WrongLocation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_wrongLocation", "Landroidx/compose/ui/graphics/vector/ImageVector;", "WrongLocation", "Landroidx/compose/material/icons/Icons$Rounded;", "getWrongLocation", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WrongLocationKt {
    private static ImageVector _wrongLocation;

    static {
    }

    public static final ImageVector getWrongLocation(Icons.Rounded r19) {
        ImageVector r0 = _wrongLocation;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.WrongLocation", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.42f, 4.5f);
        r12.lineToRelative(1.38f, -1.38f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineTo(19.0f, 3.08f);
        r12.lineToRelative(-1.38f, -1.38f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.reflectiveCurveToRelative(-0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(1.38f, 1.38f);
        r12.lineToRelative(-1.38f, 1.38f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineTo(19.0f, 5.92f);
        r12.lineToRelative(1.38f, 1.38f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineTo(20.42f, 4.5f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(19.67f, 8.0f);
        r15.lineTo(19.0f, 7.33f);
        r15.lineToRelative(-0.59f, 0.59f);
        r15.curveToRelative(-0.7f, 0.7f, -1.84f, 0.88f, -2.65f, 0.3f);
        r15.curveToRelative(-1.03f, -0.74f, -1.12f, -2.19f, -0.26f, -3.05f);
        r15.lineToRelative(0.67f, -0.67f);
        r15.lineTo(15.5f, 3.83f);
        r15.curveToRelative(-0.36f, -0.36f, -0.54f, -0.81f, -0.57f, -1.28f);
        r15.curveTo(14.01f, 2.19f, 13.02f, 2.0f, 12.0f, 2.0f);
        r15.curveToRelative(-4.2f, 0.0f, -8.0f, 3.22f, -8.0f, 8.2f);
        r15.curveToRelative(0.0f, 3.18f, 2.45f, 6.92f, 7.34f, 11.23f);
        r15.curveToRelative(0.38f, 0.33f, 0.95f, 0.33f, 1.33f, 0.0f);
        r15.curveTo(17.55f, 17.12f, 20.0f, 13.38f, 20.0f, 10.2f);
        r15.curveToRelative(0.0f, -0.76f, -0.1f, -1.47f, -0.26f, -2.14f);
        r15.curveTo(19.72f, 8.04f, 19.69f, 8.02f, 19.67f, 8.0f);
        r15.close();
        r15.moveTo(12.0f, 12.0f);
        r15.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r15.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r15.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r15.reflectiveCurveTo(13.1f, 12.0f, 12.0f, 12.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _wrongLocation = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
