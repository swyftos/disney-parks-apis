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

/* JADX INFO: compiled from: NextPlan.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_nextPlan", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NextPlan", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getNextPlan", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NextPlanKt {
    private static ImageVector _nextPlan;

    static {
    }

    public static final ImageVector getNextPlan(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _nextPlan;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.NextPlan", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(-4.42f, 0.0f, -8.0f, 3.58f, -8.0f, 8.0f);
        r12.reflectiveCurveToRelative(3.58f, 8.0f, 8.0f, 8.0f);
        r12.reflectiveCurveToRelative(8.0f, -3.58f, 8.0f, -8.0f);
        r12.reflectiveCurveTo(16.42f, 4.0f, 12.0f, 4.0f);
        r12.close();
        r12.moveTo(13.0f, 14.0f);
        r12.lineToRelative(2.26f, -2.26f);
        r12.curveTo(14.35f, 10.68f, 13.01f, 10.0f, 11.5f, 10.0f);
        r12.curveToRelative(-2.37f, 0.0f, -4.35f, 1.66f, -4.86f, 3.88f);
        r12.lineToRelative(-0.96f, -0.32f);
        r12.curveTo(6.32f, 10.95f, 8.68f, 9.0f, 11.5f, 9.0f);
        r12.curveToRelative(1.78f, 0.0f, 3.37f, 0.79f, 4.47f, 2.03f);
        r12.lineTo(18.0f, 9.0f);
        r12.verticalLineToRelative(5.0f);
        r12.horizontalLineTo(13.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 0.3f, null, 0.3f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 2.0f);
        r15.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r15.curveToRelative(0.0f, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
        r15.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r15.curveTo(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
        r15.close();
        r15.moveTo(12.0f, 20.0f);
        r15.curveToRelative(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        r15.reflectiveCurveToRelative(3.58f, -8.0f, 8.0f, -8.0f);
        r15.reflectiveCurveToRelative(8.0f, 3.58f, 8.0f, 8.0f);
        r15.reflectiveCurveTo(16.42f, 20.0f, 12.0f, 20.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(15.97f, 11.03f);
        r18.curveTo(14.87f, 9.79f, 13.28f, 9.0f, 11.5f, 9.0f);
        r18.curveToRelative(-2.82f, 0.0f, -5.18f, 1.95f, -5.82f, 4.56f);
        r18.lineToRelative(0.96f, 0.32f);
        r18.curveTo(7.15f, 11.66f, 9.13f, 10.0f, 11.5f, 10.0f);
        r18.curveToRelative(1.51f, 0.0f, 2.85f, 0.68f, 3.76f, 1.74f);
        r18.lineTo(13.0f, 14.0f);
        r18.horizontalLineToRelative(5.0f);
        r18.verticalLineTo(9.0f);
        r18.lineTo(15.97f, 11.03f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _nextPlan = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
