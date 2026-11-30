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

/* JADX INFO: compiled from: Repartition.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_repartition", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Repartition", "Landroidx/compose/material/icons/Icons$Rounded;", "getRepartition", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RepartitionKt {
    private static ImageVector _repartition;

    static {
    }

    public static final ImageVector getRepartition(Icons.Rounded r19) {
        ImageVector r0 = _repartition;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Repartition", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.5f, 21.0f);
        r12.horizontalLineToRelative(15.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.horizontalLineToRelative(-15.0f);
        r12.curveTo(3.67f, 15.0f, 3.0f, 15.67f, 3.0f, 16.5f);
        r12.verticalLineToRelative(3.0f);
        r12.curveTo(3.0f, 20.33f, 3.67f, 21.0f, 4.5f, 21.0f);
        r12.close();
        r12.moveTo(10.33f, 19.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(3.33f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(10.33f);
        r12.close();
        r12.moveTo(19.0f, 19.0f);
        r12.horizontalLineToRelative(-3.33f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(19.0f);
        r12.verticalLineTo(19.0f);
        r12.close();
        r12.moveTo(5.0f, 17.0f);
        r12.horizontalLineToRelative(3.33f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(17.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(6.71f, 9.29f);
        r15.lineTo(6.71f, 9.29f);
        r15.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.42f);
        r15.lineTo(5.83f, 7.0f);
        r15.lineToRelative(11.06f, 0.0f);
        r15.curveToRelative(1.0f, 0.0f, 1.92f, 0.68f, 2.08f, 1.66f);
        r15.curveTo(19.18f, 9.91f, 18.21f, 11.0f, 17.0f, 11.0f);
        r15.horizontalLineTo(4.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r15.lineToRelative(12.82f, 0.0f);
        r15.curveToRelative(2.09f, 0.0f, 3.96f, -1.52f, 4.16f, -3.6f);
        r15.curveTo(21.21f, 7.02f, 19.34f, 5.0f, 17.0f, 5.0f);
        r15.horizontalLineTo(5.83f);
        r15.lineToRelative(0.88f, -0.88f);
        r15.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.42f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r15.lineTo(2.71f, 5.29f);
        r15.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r15.lineToRelative(2.59f, 2.59f);
        r15.curveTo(5.68f, 9.68f, 6.32f, 9.68f, 6.71f, 9.29f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _repartition = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
