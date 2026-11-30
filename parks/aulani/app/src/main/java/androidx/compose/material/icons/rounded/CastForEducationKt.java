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

/* JADX INFO: compiled from: CastForEducation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_castForEducation", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CastForEducation", "Landroidx/compose/material/icons/Icons$Rounded;", "getCastForEducation", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CastForEducationKt {
    private static ImageVector _castForEducation;

    static {
    }

    public static final ImageVector getCastForEducation(Icons.Rounded r19) {
        ImageVector r0 = _castForEducation;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.CastForEducation", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.2f, 8.56f);
        r12.lineToRelative(-4.22f, -2.3f);
        r12.curveToRelative(-0.3f, -0.16f, -0.66f, -0.16f, -0.96f, 0.0f);
        r12.lineTo(9.8f, 8.56f);
        r12.curveToRelative(-0.35f, 0.19f, -0.35f, 0.69f, 0.0f, 0.88f);
        r12.lineToRelative(4.22f, 2.3f);
        r12.curveToRelative(0.3f, 0.16f, 0.66f, 0.16f, 0.96f, 0.0f);
        r12.lineToRelative(4.22f, -2.3f);
        r12.curveToRelative(0.34f, -0.19f, 0.34f, -0.69f, 0.0f, -0.88f);
        r12.close();
        r12.moveTo(21.0f, 3.0f);
        r12.lineTo(3.0f, 3.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r12.lineTo(3.0f, 6.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(-5.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.lineTo(23.0f, 5.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.close();
        r12.moveTo(14.02f, 12.74f);
        r12.lineTo(11.0f, 11.09f);
        r12.verticalLineToRelative(1.41f);
        r12.curveToRelative(0.0f, 0.37f, 0.2f, 0.7f, 0.52f, 0.88f);
        r12.lineToRelative(2.5f, 1.36f);
        r12.curveToRelative(0.3f, 0.16f, 0.66f, 0.16f, 0.96f, 0.0f);
        r12.lineToRelative(2.5f, -1.36f);
        r12.curveToRelative(0.32f, -0.18f, 0.52f, -0.52f, 0.52f, -0.88f);
        r12.verticalLineToRelative(-1.41f);
        r12.lineToRelative(-3.02f, 1.65f);
        r12.curveToRelative(-0.3f, 0.16f, -0.66f, 0.16f, -0.96f, 0.0f);
        r12.close();
        r12.moveTo(1.0f, 18.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.curveToRelative(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        r12.close();
        r12.moveTo(2.14f, 14.09f);
        r12.curveToRelative(-0.6f, -0.1f, -1.14f, 0.39f, -1.14f, 1.0f);
        r12.curveToRelative(0.0f, 0.49f, 0.36f, 0.9f, 0.85f, 0.98f);
        r12.curveToRelative(2.08f, 0.36f, 3.72f, 2.0f, 4.08f, 4.08f);
        r12.curveToRelative(0.08f, 0.49f, 0.49f, 0.85f, 0.98f, 0.85f);
        r12.curveToRelative(0.61f, 0.0f, 1.09f, -0.54f, 1.0f, -1.14f);
        r12.curveToRelative(-0.48f, -2.96f, -2.82f, -5.29f, -5.77f, -5.77f);
        r12.close();
        r12.moveTo(2.1f, 10.05f);
        r12.curveToRelative(-0.59f, -0.05f, -1.1f, 0.41f, -1.1f, 1.0f);
        r12.curveToRelative(0.0f, 0.51f, 0.38f, 0.94f, 0.88f, 0.99f);
        r12.curveToRelative(4.27f, 0.41f, 7.67f, 3.81f, 8.08f, 8.08f);
        r12.curveToRelative(0.05f, 0.5f, 0.48f, 0.87f, 0.99f, 0.87f);
        r12.curveToRelative(0.6f, 0.0f, 1.06f, -0.52f, 1.0f, -1.11f);
        r12.curveToRelative(-0.53f, -5.19f, -4.66f, -9.31f, -9.85f, -9.83f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _castForEducation = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
