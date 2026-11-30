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

/* JADX INFO: compiled from: VolunteerActivism.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_volunteerActivism", "Landroidx/compose/ui/graphics/vector/ImageVector;", "VolunteerActivism", "Landroidx/compose/material/icons/Icons$Outlined;", "getVolunteerActivism", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VolunteerActivismKt {
    private static ImageVector _volunteerActivism;

    static {
    }

    public static final ImageVector getVolunteerActivism(Icons.Outlined r19) {
        ImageVector r0 = _volunteerActivism;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.VolunteerActivism", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.0f, 13.0f);
        r12.curveToRelative(3.09f, -2.81f, 6.0f, -5.44f, 6.0f, -7.7f);
        r12.curveTo(22.0f, 3.45f, 20.55f, 2.0f, 18.7f, 2.0f);
        r12.curveToRelative(-1.04f, 0.0f, -2.05f, 0.49f, -2.7f, 1.25f);
        r12.curveTo(15.34f, 2.49f, 14.34f, 2.0f, 13.3f, 2.0f);
        r12.curveTo(11.45f, 2.0f, 10.0f, 3.45f, 10.0f, 5.3f);
        r12.curveTo(10.0f, 7.56f, 12.91f, 10.19f, 16.0f, 13.0f);
        r12.close();
        r12.moveTo(13.3f, 4.0f);
        r12.curveToRelative(0.44f, 0.0f, 0.89f, 0.21f, 1.18f, 0.55f);
        r12.lineTo(16.0f, 6.34f);
        r12.lineToRelative(1.52f, -1.79f);
        r12.curveTo(17.81f, 4.21f, 18.26f, 4.0f, 18.7f, 4.0f);
        r12.curveTo(19.44f, 4.0f, 20.0f, 4.56f, 20.0f, 5.3f);
        r12.curveToRelative(0.0f, 1.12f, -2.04f, 3.17f, -4.0f, 4.99f);
        r12.curveToRelative(-1.96f, -1.82f, -4.0f, -3.88f, -4.0f, -4.99f);
        r12.curveTo(12.0f, 4.56f, 12.56f, 4.0f, 13.3f, 4.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(19.0f, 16.0f);
        r15.horizontalLineToRelative(-2.0f);
        r15.curveToRelative(0.0f, -1.2f, -0.75f, -2.28f, -1.87f, -2.7f);
        r15.lineTo(8.97f, 11.0f);
        r15.horizontalLineTo(1.0f);
        r15.verticalLineToRelative(11.0f);
        r15.horizontalLineToRelative(6.0f);
        r15.verticalLineToRelative(-1.44f);
        r15.lineToRelative(7.0f, 1.94f);
        r15.lineToRelative(8.0f, -2.5f);
        r15.verticalLineToRelative(-1.0f);
        r15.curveTo(22.0f, 17.34f, 20.66f, 16.0f, 19.0f, 16.0f);
        r15.close();
        r15.moveTo(3.0f, 20.0f);
        r15.verticalLineToRelative(-7.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineToRelative(7.0f);
        r15.horizontalLineTo(3.0f);
        r15.close();
        r15.moveTo(13.97f, 20.41f);
        r15.lineTo(7.0f, 18.48f);
        r15.verticalLineTo(13.0f);
        r15.horizontalLineToRelative(1.61f);
        r15.lineToRelative(5.82f, 2.17f);
        r15.curveTo(14.77f, 15.3f, 15.0f, 15.63f, 15.0f, 16.0f);
        r15.curveToRelative(0.0f, 0.0f, -1.99f, -0.05f, -2.3f, -0.15f);
        r15.lineToRelative(-2.38f, -0.79f);
        r15.lineToRelative(-0.63f, 1.9f);
        r15.lineToRelative(2.38f, 0.79f);
        r15.curveToRelative(0.51f, 0.17f, 1.04f, 0.26f, 1.58f, 0.26f);
        r15.horizontalLineTo(19.0f);
        r15.curveToRelative(0.39f, 0.0f, 0.74f, 0.23f, 0.9f, 0.56f);
        r15.lineTo(13.97f, 20.41f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _volunteerActivism = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
