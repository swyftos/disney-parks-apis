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

/* JADX INFO: compiled from: AddHomeWork.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_addHomeWork", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AddHomeWork", "Landroidx/compose/material/icons/Icons$Rounded;", "getAddHomeWork", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AddHomeWorkKt {
    private static ImageVector _addHomeWork;

    static {
    }

    public static final ImageVector getAddHomeWork(Icons.Rounded r19) {
        ImageVector r0 = _addHomeWork;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AddHomeWork", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.96f, 11.7f);
        r12.curveToRelative(-0.09f, -0.52f, -0.36f, -0.99f, -0.8f, -1.3f);
        r12.lineToRelative(-5.0f, -3.57f);
        r12.curveToRelative(-0.7f, -0.5f, -1.63f, -0.5f, -2.32f, 0.0f);
        r12.lineToRelative(-5.0f, 3.57f);
        r12.curveTo(1.31f, 10.78f, 1.0f, 11.38f, 1.0f, 12.03f);
        r12.verticalLineTo(19.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(1.68f);
        r12.curveTo(11.25f, 20.09f, 11.0f, 19.08f, 11.0f, 18.0f);
        r12.curveTo(11.0f, 15.22f, 12.62f, 12.83f, 14.96f, 11.7f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(23.0f, 13.11f);
        r15.verticalLineTo(4.97f);
        r15.curveTo(23.0f, 3.88f, 22.12f, 3.0f, 21.03f, 3.0f);
        r15.horizontalLineToRelative(-9.06f);
        r15.curveTo(10.88f, 3.0f, 10.0f, 3.88f, 10.0f, 4.97f);
        r15.lineToRelative(0.02f, 0.05f);
        r15.curveToRelative(0.1f, 0.06f, 0.21f, 0.11f, 0.3f, 0.18f);
        r15.lineToRelative(5.0f, 3.57f);
        r15.curveToRelative(0.79f, 0.56f, 1.34f, 1.4f, 1.56f, 2.32f);
        r15.curveTo(17.25f, 11.04f, 17.62f, 11.0f, 18.0f, 11.0f);
        r15.curveTo(19.96f, 11.0f, 21.73f, 11.81f, 23.0f, 13.11f);
        r15.close();
        r15.moveTo(17.0f, 7.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineToRelative(2.0f);
        r15.horizontalLineToRelative(-2.0f);
        r15.verticalLineTo(7.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(23.0f, 18.0f);
        r18.curveToRelative(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        r18.reflectiveCurveToRelative(-5.0f, 2.24f, -5.0f, 5.0f);
        r18.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
        r18.reflectiveCurveTo(23.0f, 20.76f, 23.0f, 18.0f);
        r18.close();
        r18.moveTo(17.5f, 21.0f);
        r18.verticalLineToRelative(-2.5f);
        r18.horizontalLineTo(15.0f);
        r18.verticalLineToRelative(-1.0f);
        r18.horizontalLineToRelative(2.5f);
        r18.verticalLineTo(15.0f);
        r18.horizontalLineToRelative(1.0f);
        r18.verticalLineToRelative(2.5f);
        r18.horizontalLineTo(21.0f);
        r18.verticalLineToRelative(1.0f);
        r18.horizontalLineToRelative(-2.5f);
        r18.verticalLineTo(21.0f);
        r18.horizontalLineTo(17.5f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _addHomeWork = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
