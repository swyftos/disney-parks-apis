package androidx.compose.material.icons.filled;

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
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_volunteerActivism", "Landroidx/compose/ui/graphics/vector/ImageVector;", "VolunteerActivism", "Landroidx/compose/material/icons/Icons$Filled;", "getVolunteerActivism", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VolunteerActivismKt {
    private static ImageVector _volunteerActivism;

    static {
    }

    public static final ImageVector getVolunteerActivism(Icons.Filled r19) {
        ImageVector r0 = _volunteerActivism;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.VolunteerActivism", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(1.0f, 11.0f);
        r2.horizontalLineToRelative(4.0f);
        r2.verticalLineToRelative(11.0f);
        r2.horizontalLineToRelative(-4.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(16.0f, 3.25f);
        r14.curveTo(16.65f, 2.49f, 17.66f, 2.0f, 18.7f, 2.0f);
        r14.curveTo(20.55f, 2.0f, 22.0f, 3.45f, 22.0f, 5.3f);
        r14.curveToRelative(0.0f, 2.27f, -2.91f, 4.9f, -6.0f, 7.7f);
        r14.curveToRelative(-3.09f, -2.81f, -6.0f, -5.44f, -6.0f, -7.7f);
        r14.curveTo(10.0f, 3.45f, 11.45f, 2.0f, 13.3f, 2.0f);
        r14.curveTo(14.34f, 2.0f, 15.35f, 2.49f, 16.0f, 3.25f);
        r14.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(20.0f, 17.0f);
        r17.horizontalLineToRelative(-7.0f);
        r17.lineToRelative(-2.09f, -0.73f);
        r17.lineToRelative(0.33f, -0.94f);
        r17.lineTo(13.0f, 16.0f);
        r17.horizontalLineToRelative(2.82f);
        r17.curveToRelative(0.65f, 0.0f, 1.18f, -0.53f, 1.18f, -1.18f);
        r17.verticalLineToRelative(0.0f);
        r17.curveToRelative(0.0f, -0.49f, -0.31f, -0.93f, -0.77f, -1.11f);
        r17.lineTo(8.97f, 11.0f);
        r17.horizontalLineTo(7.0f);
        r17.verticalLineToRelative(9.02f);
        r17.lineTo(14.0f, 22.0f);
        r17.lineToRelative(8.01f, -3.0f);
        r17.verticalLineToRelative(0.0f);
        r17.curveTo(22.0f, 17.9f, 21.11f, 17.0f, 20.0f, 17.0f);
        r17.close();
        ImageVector r9 = ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _volunteerActivism = r9;
        Intrinsics.checkNotNull(r9);
        return r9;
    }
}
