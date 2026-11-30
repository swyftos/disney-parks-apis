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

/* JADX INFO: compiled from: Whatsapp.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_whatsapp", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Whatsapp", "Landroidx/compose/material/icons/Icons$Outlined;", "getWhatsapp", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WhatsappKt {
    private static ImageVector _whatsapp;

    static {
    }

    public static final ImageVector getWhatsapp(Icons.Outlined r19) {
        ImageVector r0 = _whatsapp;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Whatsapp", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.05f, 4.91f);
        r12.curveTo(17.18f, 3.03f, 14.69f, 2.0f, 12.04f, 2.0f);
        r12.curveToRelative(-5.46f, 0.0f, -9.91f, 4.45f, -9.91f, 9.91f);
        r12.curveToRelative(0.0f, 1.75f, 0.46f, 3.45f, 1.32f, 4.95f);
        r12.lineTo(2.05f, 22.0f);
        r12.lineToRelative(5.25f, -1.38f);
        r12.curveToRelative(1.45f, 0.79f, 3.08f, 1.21f, 4.74f, 1.21f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        r12.curveToRelative(5.46f, 0.0f, 9.91f, -4.45f, 9.91f, -9.91f);
        r12.curveTo(21.95f, 9.27f, 20.92f, 6.78f, 19.05f, 4.91f);
        r12.close();
        r12.moveTo(12.04f, 20.15f);
        r12.lineTo(12.04f, 20.15f);
        r12.curveToRelative(-1.48f, 0.0f, -2.93f, -0.4f, -4.2f, -1.15f);
        r12.lineToRelative(-0.3f, -0.18f);
        r12.lineToRelative(-3.12f, 0.82f);
        r12.lineToRelative(0.83f, -3.04f);
        r12.lineToRelative(-0.2f, -0.31f);
        r12.curveToRelative(-0.82f, -1.31f, -1.26f, -2.83f, -1.26f, -4.38f);
        r12.curveToRelative(0.0f, -4.54f, 3.7f, -8.24f, 8.24f, -8.24f);
        r12.curveToRelative(2.2f, 0.0f, 4.27f, 0.86f, 5.82f, 2.42f);
        r12.curveToRelative(1.56f, 1.56f, 2.41f, 3.63f, 2.41f, 5.83f);
        r12.curveTo(20.28f, 16.46f, 16.58f, 20.15f, 12.04f, 20.15f);
        r12.close();
        r12.moveTo(16.56f, 13.99f);
        r12.curveToRelative(-0.25f, -0.12f, -1.47f, -0.72f, -1.69f, -0.81f);
        r12.curveToRelative(-0.23f, -0.08f, -0.39f, -0.12f, -0.56f, 0.12f);
        r12.curveToRelative(-0.17f, 0.25f, -0.64f, 0.81f, -0.78f, 0.97f);
        r12.curveToRelative(-0.14f, 0.17f, -0.29f, 0.19f, -0.54f, 0.06f);
        r12.curveToRelative(-0.25f, -0.12f, -1.05f, -0.39f, -1.99f, -1.23f);
        r12.curveToRelative(-0.74f, -0.66f, -1.23f, -1.47f, -1.38f, -1.72f);
        r12.curveToRelative(-0.14f, -0.25f, -0.02f, -0.38f, 0.11f, -0.51f);
        r12.curveToRelative(0.11f, -0.11f, 0.25f, -0.29f, 0.37f, -0.43f);
        r12.curveToRelative(0.12f, -0.14f, 0.17f, -0.25f, 0.25f, -0.41f);
        r12.curveToRelative(0.08f, -0.17f, 0.04f, -0.31f, -0.02f, -0.43f);
        r12.curveToRelative(-0.06f, -0.12f, -0.56f, -1.34f, -0.76f, -1.84f);
        r12.curveToRelative(-0.2f, -0.48f, -0.41f, -0.42f, -0.56f, -0.43f);
        r12.curveTo(8.86f, 7.33f, 8.7f, 7.33f, 8.53f, 7.33f);
        r12.curveToRelative(-0.17f, 0.0f, -0.43f, 0.06f, -0.66f, 0.31f);
        r12.curveTo(7.65f, 7.89f, 7.01f, 8.49f, 7.01f, 9.71f);
        r12.curveToRelative(0.0f, 1.22f, 0.89f, 2.4f, 1.01f, 2.56f);
        r12.curveToRelative(0.12f, 0.17f, 1.75f, 2.67f, 4.23f, 3.74f);
        r12.curveToRelative(0.59f, 0.26f, 1.05f, 0.41f, 1.41f, 0.52f);
        r12.curveToRelative(0.59f, 0.19f, 1.13f, 0.16f, 1.56f, 0.1f);
        r12.curveToRelative(0.48f, -0.07f, 1.47f, -0.6f, 1.67f, -1.18f);
        r12.curveToRelative(0.21f, -0.58f, 0.21f, -1.07f, 0.14f, -1.18f);
        r12.reflectiveCurveTo(16.81f, 14.11f, 16.56f, 13.99f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _whatsapp = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
