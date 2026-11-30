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

/* JADX INFO: compiled from: Webhook.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_webhook", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Webhook", "Landroidx/compose/material/icons/Icons$Outlined;", "getWebhook", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WebhookKt {
    private static ImageVector _webhook;

    static {
    }

    public static final ImageVector getWebhook(Icons.Outlined r19) {
        ImageVector r0 = _webhook;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Webhook", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.0f, 15.0f);
        r12.lineToRelative(5.88f, 0.0f);
        r12.curveToRelative(0.27f, -0.31f, 0.67f, -0.5f, 1.12f, -0.5f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        r12.curveToRelative(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        r12.curveToRelative(-0.44f, 0.0f, -0.84f, -0.19f, -1.12f, -0.5f);
        r12.lineToRelative(-3.98f, 0.0f);
        r12.curveToRelative(-0.46f, 2.28f, -2.48f, 4.0f, -4.9f, 4.0f);
        r12.curveToRelative(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        r12.curveToRelative(0.0f, -2.42f, 1.72f, -4.44f, 4.0f, -4.9f);
        r12.lineToRelative(0.0f, 2.07f);
        r12.curveTo(4.84f, 13.58f, 4.0f, 14.7f, 4.0f, 16.0f);
        r12.curveToRelative(0.0f, 1.65f, 1.35f, 3.0f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(3.0f, -1.35f, 3.0f, -3.0f);
        r12.verticalLineTo(15.0f);
        r12.close();
        r12.moveTo(12.5f, 4.0f);
        r12.curveToRelative(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r12.curveToRelative(0.0f, 1.43f, 0.6f, 2.71f, 1.55f, 3.62f);
        r12.lineToRelative(-2.35f, 3.9f);
        r12.curveTo(6.02f, 14.66f, 5.5f, 15.27f, 5.5f, 16.0f);
        r12.curveToRelative(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f);
        r12.curveToRelative(0.0f, -0.16f, -0.02f, -0.31f, -0.07f, -0.45f);
        r12.lineToRelative(3.38f, -5.63f);
        r12.curveTo(10.49f, 9.61f, 9.5f, 8.42f, 9.5f, 7.0f);
        r12.curveTo(9.5f, 5.35f, 10.85f, 4.0f, 12.5f, 4.0f);
        r12.close();
        r12.moveTo(17.0f, 13.0f);
        r12.curveToRelative(-0.64f, 0.0f, -1.23f, 0.2f, -1.72f, 0.54f);
        r12.lineToRelative(-3.05f, -5.07f);
        r12.curveTo(11.53f, 8.35f, 11.0f, 7.74f, 11.0f, 7.0f);
        r12.curveToRelative(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        r12.reflectiveCurveTo(14.0f, 6.17f, 14.0f, 7.0f);
        r12.curveToRelative(0.0f, 0.15f, -0.02f, 0.29f, -0.06f, 0.43f);
        r12.lineToRelative(2.19f, 3.65f);
        r12.curveTo(16.41f, 11.03f, 16.7f, 11.0f, 17.0f, 11.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        r12.curveToRelative(0.0f, 2.76f, -2.24f, 5.0f, -5.0f, 5.0f);
        r12.curveToRelative(-1.85f, 0.0f, -3.47f, -1.01f, -4.33f, -2.5f);
        r12.lineToRelative(2.67f, 0.0f);
        r12.curveTo(15.82f, 18.82f, 16.39f, 19.0f, 17.0f, 19.0f);
        r12.curveToRelative(1.65f, 0.0f, 3.0f, -1.35f, 3.0f, -3.0f);
        r12.reflectiveCurveTo(18.65f, 13.0f, 17.0f, 13.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _webhook = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
