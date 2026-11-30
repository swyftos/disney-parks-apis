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

/* JADX INFO: compiled from: PersonalInjury.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_personalInjury", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PersonalInjury", "Landroidx/compose/material/icons/Icons$Outlined;", "getPersonalInjury", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PersonalInjuryKt {
    private static ImageVector _personalInjury;

    static {
    }

    public static final ImageVector getPersonalInjury(Icons.Outlined r19) {
        ImageVector r0 = _personalInjury;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PersonalInjury", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 10.0f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r12.curveToRelative(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        r12.reflectiveCurveTo(8.0f, 3.79f, 8.0f, 6.0f);
        r12.curveTo(8.0f, 8.21f, 9.79f, 10.0f, 12.0f, 10.0f);
        r12.close();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveTo(10.0f, 4.9f, 10.9f, 4.0f, 12.0f, 4.0f);
        r12.close();
        r12.moveTo(18.39f, 12.56f);
        r12.curveTo(16.71f, 11.7f, 14.53f, 11.0f, 12.0f, 11.0f);
        r12.curveToRelative(-2.53f, 0.0f, -4.71f, 0.7f, -6.39f, 1.56f);
        r12.curveTo(4.61f, 13.07f, 4.0f, 14.1f, 4.0f, 15.22f);
        r12.verticalLineTo(22.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-6.78f);
        r12.curveToRelative(0.0f, -0.38f, 0.2f, -0.72f, 0.52f, -0.88f);
        r12.curveTo(7.71f, 13.73f, 9.63f, 13.0f, 12.0f, 13.0f);
        r12.curveToRelative(0.76f, 0.0f, 1.47f, 0.07f, 2.13f, 0.2f);
        r12.lineToRelative(-1.55f, 3.3f);
        r12.horizontalLineTo(9.75f);
        r12.curveTo(8.23f, 16.5f, 7.0f, 17.73f, 7.0f, 19.25f);
        r12.curveTo(7.0f, 20.77f, 8.23f, 22.0f, 9.75f, 22.0f);
        r12.horizontalLineToRelative(2.18f);
        r12.horizontalLineTo(18.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-4.78f);
        r12.curveTo(20.0f, 14.1f, 19.39f, 13.07f, 18.39f, 12.56f);
        r12.close();
        r12.moveTo(10.94f, 20.0f);
        r12.horizontalLineTo(9.75f);
        r12.curveTo(9.34f, 20.0f, 9.0f, 19.66f, 9.0f, 19.25f);
        r12.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r12.horizontalLineToRelative(1.89f);
        r12.lineTo(10.94f, 20.0f);
        r12.close();
        r12.moveTo(18.0f, 20.0f);
        r12.horizontalLineToRelative(-4.85f);
        r12.lineToRelative(2.94f, -6.27f);
        r12.curveToRelative(0.54f, 0.2f, 1.01f, 0.41f, 1.4f, 0.61f);
        r12.curveTo(17.8f, 14.5f, 18.0f, 14.84f, 18.0f, 15.22f);
        r12.verticalLineTo(20.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _personalInjury = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
