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

/* JADX INFO: compiled from: PersonAddDisabled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_personAddDisabled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PersonAddDisabled", "Landroidx/compose/material/icons/Icons$Outlined;", "getPersonAddDisabled", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PersonAddDisabledKt {
    private static ImageVector _personAddDisabled;

    static {
    }

    public static final ImageVector getPersonAddDisabled(Icons.Outlined r19) {
        ImageVector r0 = _personAddDisabled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PersonAddDisabled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.0f, 6.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveToRelative(0.0f, 0.99f, -0.73f, 1.82f, -1.67f, 1.97f);
        r12.lineToRelative(-2.31f, -2.31f);
        r12.curveTo(13.19f, 6.72f, 14.01f, 6.0f, 15.0f, 6.0f);
        r12.moveToRelative(0.0f, -2.0f);
        r12.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        r12.curveToRelative(0.0f, 0.18f, 0.03f, 0.35f, 0.05f, 0.52f);
        r12.lineToRelative(3.43f, 3.43f);
        r12.curveToRelative(0.17f, 0.02f, 0.34f, 0.05f, 0.52f, 0.05f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r12.reflectiveCurveToRelative(-1.79f, -4.0f, -4.0f, -4.0f);
        r12.close();
        r12.moveTo(16.69f, 14.16f);
        r12.lineTo(22.53f, 20.0f);
        r12.lineTo(23.0f, 20.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -2.14f, -3.56f, -3.5f, -6.31f, -3.84f);
        r12.close();
        r12.moveTo(13.01f, 16.13f);
        r12.lineTo(14.88f, 18.0f);
        r12.lineTo(9.0f, 18.0f);
        r12.curveToRelative(0.08f, -0.24f, 0.88f, -1.01f, 2.91f, -1.57f);
        r12.lineToRelative(1.1f, -0.3f);
        r12.moveTo(1.41f, 1.71f);
        r12.lineTo(0.0f, 3.12f);
        r12.lineToRelative(4.0f, 4.0f);
        r12.lineTo(4.0f, 10.0f);
        r12.lineTo(1.0f, 10.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(2.88f);
        r12.lineToRelative(2.51f, 2.51f);
        r12.curveTo(9.19f, 15.11f, 7.0f, 16.3f, 7.0f, 18.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(9.88f);
        r12.lineToRelative(4.0f, 4.0f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(1.41f, 1.71f);
        r12.close();
        r12.moveTo(6.0f, 10.0f);
        r12.verticalLineToRelative(-0.88f);
        r12.lineToRelative(0.88f, 0.88f);
        r12.lineTo(6.0f, 10.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _personAddDisabled = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
