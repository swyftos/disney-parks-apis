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

/* JADX INFO: compiled from: PersonAddAlt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_personAddAlt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PersonAddAlt", "Landroidx/compose/material/icons/Icons$Outlined;", "getPersonAddAlt", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PersonAddAltKt {
    private static ImageVector _personAddAlt;

    static {
    }

    public static final ImageVector getPersonAddAlt(Icons.Outlined r19) {
        ImageVector r0 = _personAddAlt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PersonAddAlt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 9.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineTo(20.0f);
        r12.close();
        r12.moveTo(9.0f, 12.0f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r12.curveToRelative(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        r12.reflectiveCurveTo(5.0f, 5.79f, 5.0f, 8.0f);
        r12.curveTo(5.0f, 10.21f, 6.79f, 12.0f, 9.0f, 12.0f);
        r12.close();
        r12.moveTo(9.0f, 6.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(7.0f, 9.1f, 7.0f, 8.0f);
        r12.curveTo(7.0f, 6.9f, 7.9f, 6.0f, 9.0f, 6.0f);
        r12.close();
        r12.moveTo(15.39f, 14.56f);
        r12.curveTo(13.71f, 13.7f, 11.53f, 13.0f, 9.0f, 13.0f);
        r12.curveToRelative(-2.53f, 0.0f, -4.71f, 0.7f, -6.39f, 1.56f);
        r12.curveTo(1.61f, 15.07f, 1.0f, 16.1f, 1.0f, 17.22f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.verticalLineToRelative(-2.78f);
        r12.curveTo(17.0f, 16.1f, 16.39f, 15.07f, 15.39f, 14.56f);
        r12.close();
        r12.moveTo(15.0f, 18.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(-0.78f);
        r12.curveToRelative(0.0f, -0.38f, 0.2f, -0.72f, 0.52f, -0.88f);
        r12.curveTo(4.71f, 15.73f, 6.63f, 15.0f, 9.0f, 15.0f);
        r12.curveToRelative(2.37f, 0.0f, 4.29f, 0.73f, 5.48f, 1.34f);
        r12.curveTo(14.8f, 16.5f, 15.0f, 16.84f, 15.0f, 17.22f);
        r12.verticalLineTo(18.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _personAddAlt = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
