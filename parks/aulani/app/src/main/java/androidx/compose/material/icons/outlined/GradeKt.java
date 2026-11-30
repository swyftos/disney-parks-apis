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

/* JADX INFO: compiled from: Grade.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_grade", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Grade", "Landroidx/compose/material/icons/Icons$Outlined;", "getGrade", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class GradeKt {
    private static ImageVector _grade;

    static {
    }

    public static final ImageVector getGrade(Icons.Outlined r18) {
        ImageVector r0 = _grade;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Grade", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(12.0f, 7.13f);
        r2.lineToRelative(0.97f, 2.29f);
        r2.lineToRelative(0.47f, 1.11f);
        r2.lineToRelative(1.2f, 0.1f);
        r2.lineToRelative(2.47f, 0.21f);
        r2.lineToRelative(-1.88f, 1.63f);
        r2.lineToRelative(-0.91f, 0.79f);
        r2.lineToRelative(0.27f, 1.18f);
        r2.lineToRelative(0.56f, 2.41f);
        r2.lineToRelative(-2.12f, -1.28f);
        r2.lineToRelative(-1.03f, -0.64f);
        r2.lineToRelative(-1.03f, 0.62f);
        r2.lineToRelative(-2.12f, 1.28f);
        r2.lineToRelative(0.56f, -2.41f);
        r2.lineToRelative(0.27f, -1.18f);
        r2.lineToRelative(-0.91f, -0.79f);
        r2.lineToRelative(-1.88f, -1.63f);
        r2.lineToRelative(2.47f, -0.21f);
        r2.lineToRelative(1.2f, -0.1f);
        r2.lineToRelative(0.47f, -1.11f);
        r2.lineToRelative(0.97f, -2.27f);
        r2.moveTo(12.0f, 2.0f);
        r2.lineTo(9.19f, 8.63f);
        r2.lineTo(2.0f, 9.24f);
        r2.lineToRelative(5.46f, 4.73f);
        r2.lineTo(5.82f, 21.0f);
        r2.lineTo(12.0f, 17.27f);
        r2.lineTo(18.18f, 21.0f);
        r2.lineToRelative(-1.64f, -7.03f);
        r2.lineTo(22.0f, 9.24f);
        r2.lineToRelative(-7.19f, -0.61f);
        r2.lineTo(12.0f, 2.0f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _grade = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
