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

/* JADX INFO: compiled from: PersonalInjury.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_personalInjury", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PersonalInjury", "Landroidx/compose/material/icons/Icons$Rounded;", "getPersonalInjury", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PersonalInjuryKt {
    private static ImageVector _personalInjury;

    static {
    }

    public static final ImageVector getPersonalInjury(Icons.Rounded r19) {
        ImageVector r0 = _personalInjury;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.PersonalInjury", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(8.0f, 6.0f);
        r12.curveToRelative(0.0f, -2.21f, 1.79f, -4.0f, 4.0f, -4.0f);
        r12.reflectiveCurveToRelative(4.0f, 1.79f, 4.0f, 4.0f);
        r12.curveToRelative(0.0f, 2.21f, -1.79f, 4.0f, -4.0f, 4.0f);
        r12.reflectiveCurveTo(8.0f, 8.21f, 8.0f, 6.0f);
        r12.close();
        r12.moveTo(17.0f, 22.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.lineToRelative(0.0f, -4.78f);
        r12.curveToRelative(0.0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f);
        r12.curveToRelative(-0.43f, -0.22f, -0.9f, -0.43f, -1.39f, -0.62f);
        r12.lineTo(17.0f, 22.0f);
        r12.close();
        r12.moveTo(12.34f, 17.0f);
        r12.lineTo(15.0f, 11.33f);
        r12.curveTo(14.07f, 11.12f, 13.07f, 11.0f, 12.0f, 11.0f);
        r12.curveToRelative(-2.53f, 0.0f, -4.71f, 0.7f, -6.39f, 1.56f);
        r12.curveTo(4.61f, 13.07f, 4.0f, 14.1f, 4.0f, 15.22f);
        r12.lineTo(4.0f, 22.0f);
        r12.horizontalLineToRelative(2.34f);
        r12.curveTo(6.12f, 21.55f, 6.0f, 21.04f, 6.0f, 20.5f);
        r12.curveTo(6.0f, 18.57f, 7.57f, 17.0f, 9.5f, 17.0f);
        r12.horizontalLineTo(12.34f);
        r12.close();
        r12.moveTo(10.0f, 22.0f);
        r12.lineToRelative(1.41f, -3.0f);
        r12.horizontalLineTo(9.5f);
        r12.curveTo(8.67f, 19.0f, 8.0f, 19.67f, 8.0f, 20.5f);
        r12.reflectiveCurveTo(8.67f, 22.0f, 9.5f, 22.0f);
        r12.horizontalLineTo(10.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _personalInjury = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
