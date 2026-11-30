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

/* JADX INFO: compiled from: MapsHomeWork.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_mapsHomeWork", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MapsHomeWork", "Landroidx/compose/material/icons/Icons$Rounded;", "getMapsHomeWork", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MapsHomeWorkKt {
    private static ImageVector _mapsHomeWork;

    static {
    }

    public static final ImageVector getMapsHomeWork(Icons.Rounded r19) {
        ImageVector r0 = _mapsHomeWork;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.MapsHomeWork", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.16f, 10.4f);
        r12.lineToRelative(-5.0f, -3.57f);
        r12.curveToRelative(-0.7f, -0.5f, -1.63f, -0.5f, -2.32f, 0.0f);
        r12.lineToRelative(-5.0f, 3.57f);
        r12.curveTo(1.31f, 10.78f, 1.0f, 11.38f, 1.0f, 12.03f);
        r12.verticalLineTo(20.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-7.97f);
        r12.curveTo(15.0f, 11.38f, 14.69f, 10.78f, 14.16f, 10.4f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(21.03f, 3.0f);
        r15.horizontalLineToRelative(-9.06f);
        r15.curveTo(10.88f, 3.0f, 10.0f, 3.88f, 10.0f, 4.97f);
        r15.lineToRelative(0.09f, 0.09f);
        r15.curveToRelative(0.08f, 0.05f, 0.16f, 0.09f, 0.24f, 0.14f);
        r15.lineToRelative(5.0f, 3.57f);
        r15.curveToRelative(0.76f, 0.54f, 1.3f, 1.34f, 1.54f, 2.23f);
        r15.horizontalLineTo(19.0f);
        r15.verticalLineToRelative(2.0f);
        r15.horizontalLineToRelative(-2.0f);
        r15.verticalLineToRelative(2.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineToRelative(2.0f);
        r15.horizontalLineToRelative(-2.0f);
        r15.verticalLineToRelative(3.0f);
        r15.verticalLineToRelative(1.0f);
        r15.horizontalLineToRelative(4.03f);
        r15.curveToRelative(1.09f, 0.0f, 1.97f, -0.88f, 1.97f, -1.97f);
        r15.verticalLineTo(4.97f);
        r15.curveTo(23.0f, 3.88f, 22.12f, 3.0f, 21.03f, 3.0f);
        r15.close();
        r15.moveTo(19.0f, 9.0f);
        r15.horizontalLineToRelative(-2.0f);
        r15.verticalLineTo(7.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineTo(9.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _mapsHomeWork = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
