package androidx.compose.material.icons.automirrored.twotone;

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

/* JADX INFO: compiled from: Assignment.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_assignment", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Assignment", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getAssignment", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AssignmentKt {
    private static ImageVector _assignment;

    static {
    }

    public static final ImageVector getAssignment(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _assignment;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.Assignment", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(5.0f, 5.0f);
        r2.verticalLineToRelative(14.0f);
        r2.horizontalLineToRelative(14.0f);
        r2.lineTo(19.0f, 5.0f);
        r2.lineTo(5.0f, 5.0f);
        r2.close();
        r2.moveTo(14.0f, 17.0f);
        r2.lineTo(7.0f, 17.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(7.0f);
        r2.verticalLineToRelative(2.0f);
        r2.close();
        r2.moveTo(17.0f, 13.0f);
        r2.lineTo(7.0f, 13.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(10.0f);
        r2.verticalLineToRelative(2.0f);
        r2.close();
        r2.moveTo(17.0f, 9.0f);
        r2.lineTo(7.0f, 9.0f);
        r2.lineTo(7.0f, 7.0f);
        r2.horizontalLineToRelative(10.0f);
        r2.verticalLineToRelative(2.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 0.3f, null, 0.3f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(7.0f, 15.0f);
        r14.horizontalLineToRelative(7.0f);
        r14.verticalLineToRelative(2.0f);
        r14.lineTo(7.0f, 17.0f);
        r14.close();
        r14.moveTo(7.0f, 11.0f);
        r14.horizontalLineToRelative(10.0f);
        r14.verticalLineToRelative(2.0f);
        r14.lineTo(7.0f, 13.0f);
        r14.close();
        r14.moveTo(7.0f, 7.0f);
        r14.horizontalLineToRelative(10.0f);
        r14.verticalLineToRelative(2.0f);
        r14.lineTo(7.0f, 9.0f);
        r14.close();
        r14.moveTo(19.0f, 3.0f);
        r14.horizontalLineToRelative(-4.18f);
        r14.curveTo(14.4f, 1.84f, 13.3f, 1.0f, 12.0f, 1.0f);
        r14.curveToRelative(-1.3f, 0.0f, -2.4f, 0.84f, -2.82f, 2.0f);
        r14.lineTo(5.0f, 3.0f);
        r14.curveToRelative(-0.14f, 0.0f, -0.27f, 0.01f, -0.4f, 0.04f);
        r14.curveToRelative(-0.39f, 0.08f, -0.74f, 0.28f, -1.01f, 0.55f);
        r14.curveToRelative(-0.18f, 0.18f, -0.33f, 0.4f, -0.43f, 0.64f);
        r14.reflectiveCurveTo(3.0f, 4.72f, 3.0f, 5.0f);
        r14.verticalLineToRelative(14.0f);
        r14.curveToRelative(0.0f, 0.27f, 0.06f, 0.54f, 0.16f, 0.78f);
        r14.reflectiveCurveToRelative(0.25f, 0.45f, 0.43f, 0.64f);
        r14.curveToRelative(0.27f, 0.27f, 0.62f, 0.47f, 1.01f, 0.55f);
        r14.curveToRelative(0.13f, 0.02f, 0.26f, 0.03f, 0.4f, 0.03f);
        r14.horizontalLineToRelative(14.0f);
        r14.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r14.lineTo(21.0f, 5.0f);
        r14.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r14.close();
        r14.moveTo(12.0f, 2.75f);
        r14.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r14.reflectiveCurveToRelative(-0.34f, 0.75f, -0.75f, 0.75f);
        r14.reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f);
        r14.reflectiveCurveToRelative(0.34f, -0.75f, 0.75f, -0.75f);
        r14.close();
        r14.moveTo(19.0f, 19.0f);
        r14.lineTo(5.0f, 19.0f);
        r14.lineTo(5.0f, 5.0f);
        r14.horizontalLineToRelative(14.0f);
        r14.verticalLineToRelative(14.0f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _assignment = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
