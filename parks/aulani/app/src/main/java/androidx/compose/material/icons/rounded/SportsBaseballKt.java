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

/* JADX INFO: compiled from: SportsBaseball.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sportsBaseball", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SportsBaseball", "Landroidx/compose/material/icons/Icons$Rounded;", "getSportsBaseball", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SportsBaseballKt {
    private static ImageVector _sportsBaseball;

    static {
    }

    public static final ImageVector getSportsBaseball(Icons.Rounded r19) {
        ImageVector r0 = _sportsBaseball;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SportsBaseball", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.81f, 6.28f);
        r12.curveTo(2.67f, 7.9f, 2.0f, 9.87f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(0.67f, 4.1f, 1.81f, 5.72f);
        r12.curveTo(6.23f, 16.95f, 8.0f, 14.68f, 8.0f, 12.0f);
        r12.reflectiveCurveTo(6.23f, 7.05f, 3.81f, 6.28f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(20.19f, 6.28f);
        r15.curveTo(17.77f, 7.05f, 16.0f, 9.32f, 16.0f, 12.0f);
        r15.reflectiveCurveToRelative(1.77f, 4.95f, 4.19f, 5.72f);
        r15.curveTo(21.33f, 16.1f, 22.0f, 14.13f, 22.0f, 12.0f);
        r15.reflectiveCurveTo(21.33f, 7.9f, 20.19f, 6.28f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(14.0f, 12.0f);
        r18.curveToRelative(0.0f, -3.28f, 1.97f, -6.09f, 4.79f, -7.33f);
        r18.curveTo(17.01f, 3.02f, 14.63f, 2.0f, 12.0f, 2.0f);
        r18.reflectiveCurveTo(6.99f, 3.02f, 5.21f, 4.67f);
        r18.curveTo(8.03f, 5.91f, 10.0f, 8.72f, 10.0f, 12.0f);
        r18.reflectiveCurveToRelative(-1.97f, 6.09f, -4.79f, 7.33f);
        r18.curveTo(6.99f, 20.98f, 9.37f, 22.0f, 12.0f, 22.0f);
        r18.reflectiveCurveToRelative(5.01f, -1.02f, 6.79f, -2.67f);
        r18.curveTo(15.97f, 18.09f, 14.0f, 15.28f, 14.0f, 12.0f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sportsBaseball = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
