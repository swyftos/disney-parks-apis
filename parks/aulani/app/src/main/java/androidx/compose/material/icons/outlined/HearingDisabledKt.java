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

/* JADX INFO: compiled from: HearingDisabled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hearingDisabled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HearingDisabled", "Landroidx/compose/material/icons/Icons$Outlined;", "getHearingDisabled", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HearingDisabledKt {
    private static ImageVector _hearingDisabled;

    static {
    }

    public static final ImageVector getHearingDisabled(Icons.Outlined r19) {
        ImageVector r0 = _hearingDisabled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.HearingDisabled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.03f, 3.2f);
        r12.curveTo(7.15f, 2.44f, 8.51f, 2.0f, 10.0f, 2.0f);
        r12.curveToRelative(3.93f, 0.0f, 7.0f, 3.07f, 7.0f, 7.0f);
        r12.curveToRelative(0.0f, 1.26f, -0.38f, 2.65f, -1.07f, 3.9f);
        r12.curveToRelative(-0.02f, 0.04f, -0.05f, 0.08f, -0.08f, 0.13f);
        r12.lineToRelative(-1.48f, -1.48f);
        r12.curveTo(14.77f, 10.69f, 15.0f, 9.8f, 15.0f, 9.0f);
        r12.curveToRelative(0.0f, -2.8f, -2.2f, -5.0f, -5.0f, -5.0f);
        r12.curveTo(9.08f, 4.0f, 8.24f, 4.26f, 7.5f, 4.67f);
        r12.lineTo(6.03f, 3.2f);
        r12.close();
        r12.moveTo(17.21f, 14.38f);
        r12.lineToRelative(1.43f, 1.43f);
        r12.curveTo(20.11f, 13.93f, 21.0f, 11.57f, 21.0f, 9.0f);
        r12.curveToRelative(0.0f, -3.04f, -1.23f, -5.79f, -3.22f, -7.78f);
        r12.lineToRelative(-1.42f, 1.42f);
        r12.curveTo(17.99f, 4.26f, 19.0f, 6.51f, 19.0f, 9.0f);
        r12.curveTo(19.0f, 11.02f, 18.33f, 12.88f, 17.21f, 14.38f);
        r12.close();
        r12.moveTo(10.0f, 6.5f);
        r12.curveToRelative(-0.21f, 0.0f, -0.4f, 0.03f, -0.59f, 0.08f);
        r12.lineToRelative(3.01f, 3.01f);
        r12.curveTo(12.47f, 9.4f, 12.5f, 9.21f, 12.5f, 9.0f);
        r12.curveTo(12.5f, 7.62f, 11.38f, 6.5f, 10.0f, 6.5f);
        r12.close();
        r12.moveTo(21.19f, 21.19f);
        r12.lineTo(2.81f, 2.81f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(2.13f, 2.13f);
        r12.curveTo(3.19f, 7.16f, 3.0f, 8.05f, 3.0f, 9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, -0.36f, 0.05f, -0.71f, 0.12f, -1.05f);
        r12.lineToRelative(6.61f, 6.61f);
        r12.curveToRelative(-0.88f, 0.68f, -1.78f, 1.41f, -2.27f, 2.9f);
        r12.curveToRelative(-0.5f, 1.5f, -1.0f, 2.01f, -1.71f, 2.38f);
        r12.curveTo(7.56f, 19.94f, 7.29f, 20.0f, 7.0f, 20.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.horizontalLineTo(3.0f);
        r12.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r12.curveToRelative(0.57f, 0.0f, 1.13f, -0.12f, 1.64f, -0.35f);
        r12.curveToRelative(1.36f, -0.71f, 2.13f, -1.73f, 2.73f, -3.55f);
        r12.curveToRelative(0.32f, -0.98f, 0.9f, -1.43f, 1.71f, -2.05f);
        r12.curveToRelative(0.03f, -0.02f, 0.05f, -0.04f, 0.08f, -0.06f);
        r12.lineToRelative(6.62f, 6.62f);
        r12.lineTo(21.19f, 21.19f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hearingDisabled = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
