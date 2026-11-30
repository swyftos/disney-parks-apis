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

/* JADX INFO: compiled from: Person3.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_person3", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Person3", "Landroidx/compose/material/icons/Icons$Outlined;", "getPerson3", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Person3Kt {
    private static ImageVector _person3;

    static {
    }

    public static final ImageVector getPerson3(Icons.Outlined r19) {
        ImageVector r0 = _person3;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Person3", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.39f, 14.56f);
        r12.curveTo(16.71f, 13.7f, 14.53f, 13.0f, 12.0f, 13.0f);
        r12.curveToRelative(-2.53f, 0.0f, -4.71f, 0.7f, -6.39f, 1.56f);
        r12.curveTo(4.61f, 15.07f, 4.0f, 16.1f, 4.0f, 17.22f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.verticalLineToRelative(-2.78f);
        r12.curveTo(20.0f, 16.1f, 19.39f, 15.07f, 18.39f, 14.56f);
        r12.close();
        r12.moveTo(18.0f, 18.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineToRelative(-0.78f);
        r12.curveToRelative(0.0f, -0.38f, 0.2f, -0.72f, 0.52f, -0.88f);
        r12.curveTo(7.71f, 15.73f, 9.63f, 15.0f, 12.0f, 15.0f);
        r12.curveToRelative(2.37f, 0.0f, 4.29f, 0.73f, 5.48f, 1.34f);
        r12.curveTo(17.8f, 16.5f, 18.0f, 16.84f, 18.0f, 17.22f);
        r12.verticalLineTo(18.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(10.0f, 12.0f);
        r15.curveToRelative(0.17f, 0.0f, 3.83f, 0.0f, 4.0f, 0.0f);
        r15.curveToRelative(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        r15.curveToRelative(0.0f, -0.73f, -0.27f, -1.4f, -0.71f, -1.92f);
        r15.curveTo(16.42f, 6.75f, 16.5f, 6.38f, 16.5f, 6.0f);
        r15.curveToRelative(0.0f, -1.25f, -0.77f, -2.32f, -1.86f, -2.77f);
        r15.curveTo(14.0f, 2.48f, 13.06f, 2.0f, 12.0f, 2.0f);
        r15.reflectiveCurveToRelative(-2.0f, 0.48f, -2.64f, 1.23f);
        r15.curveTo(8.27f, 3.68f, 7.5f, 4.75f, 7.5f, 6.0f);
        r15.curveToRelative(0.0f, 0.38f, 0.08f, 0.75f, 0.21f, 1.08f);
        r15.curveTo(7.27f, 7.6f, 7.0f, 8.27f, 7.0f, 9.0f);
        r15.curveTo(7.0f, 10.66f, 8.34f, 12.0f, 10.0f, 12.0f);
        r15.close();
        r15.moveTo(9.24f, 8.37f);
        r15.curveTo(10.11f, 7.33f, 9.5f, 6.37f, 9.5f, 6.0f);
        r15.curveToRelative(0.0f, -0.41f, 0.24f, -0.77f, 0.62f, -0.92f);
        r15.curveToRelative(0.29f, -0.12f, 0.55f, -0.31f, 0.75f, -0.54f);
        r15.curveTo(11.04f, 4.33f, 11.42f, 4.0f, 12.0f, 4.0f);
        r15.reflectiveCurveToRelative(0.96f, 0.33f, 1.13f, 0.53f);
        r15.curveToRelative(0.2f, 0.24f, 0.46f, 0.42f, 0.75f, 0.54f);
        r15.curveTo(14.26f, 5.23f, 14.5f, 5.59f, 14.5f, 6.0f);
        r15.curveToRelative(0.0f, 0.37f, -0.61f, 1.33f, 0.26f, 2.37f);
        r15.curveTo(15.34f, 9.06f, 14.8f, 10.0f, 14.0f, 10.0f);
        r15.horizontalLineToRelative(-4.0f);
        r15.curveTo(9.2f, 10.0f, 8.66f, 9.06f, 9.24f, 8.37f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _person3 = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
