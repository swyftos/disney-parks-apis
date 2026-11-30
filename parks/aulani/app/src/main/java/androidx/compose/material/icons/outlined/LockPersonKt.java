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

/* JADX INFO: compiled from: LockPerson.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_lockPerson", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LockPerson", "Landroidx/compose/material/icons/Icons$Outlined;", "getLockPerson", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LockPersonKt {
    private static ImageVector _lockPerson;

    static {
    }

    public static final ImageVector getLockPerson(Icons.Outlined r19) {
        ImageVector r0 = _lockPerson;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.LockPerson", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.0f, 20.0f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.7f, 0.0f, 1.37f, 0.1f, 2.0f, 0.29f);
        r12.verticalLineTo(10.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        r12.reflectiveCurveTo(7.0f, 3.24f, 7.0f, 6.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(10.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(6.26f);
        r12.curveToRelative(-0.42f, -0.6f, -0.75f, -1.28f, -0.97f, -2.0f);
        r12.horizontalLineTo(6.0f);
        r12.close();
        r12.moveTo(9.0f, 6.0f);
        r12.curveToRelative(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
        r12.reflectiveCurveToRelative(3.0f, 1.34f, 3.0f, 3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineTo(6.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(18.0f, 13.0f);
        r15.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r15.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
        r15.reflectiveCurveToRelative(5.0f, -2.24f, 5.0f, -5.0f);
        r15.reflectiveCurveTo(20.76f, 13.0f, 18.0f, 13.0f);
        r15.close();
        r15.moveTo(18.0f, 15.0f);
        r15.curveToRelative(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        r15.reflectiveCurveTo(18.83f, 18.0f, 18.0f, 18.0f);
        r15.reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f);
        r15.reflectiveCurveTo(17.17f, 15.0f, 18.0f, 15.0f);
        r15.close();
        r15.moveTo(18.0f, 21.0f);
        r15.curveToRelative(-1.03f, 0.0f, -1.94f, -0.52f, -2.48f, -1.32f);
        r15.curveTo(16.25f, 19.26f, 17.09f, 19.0f, 18.0f, 19.0f);
        r15.reflectiveCurveToRelative(1.75f, 0.26f, 2.48f, 0.68f);
        r15.curveTo(19.94f, 20.48f, 19.03f, 21.0f, 18.0f, 21.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _lockPerson = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
