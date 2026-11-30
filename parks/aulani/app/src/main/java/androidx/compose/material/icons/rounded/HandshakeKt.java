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

/* JADX INFO: compiled from: Handshake.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_handshake", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Handshake", "Landroidx/compose/material/icons/Icons$Rounded;", "getHandshake", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HandshakeKt {
    private static ImageVector _handshake;

    static {
    }

    public static final ImageVector getHandshake(Icons.Rounded r19) {
        ImageVector r0 = _handshake;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Handshake", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.48f, 10.41f);
        r12.curveToRelative(-0.39f, 0.39f, -1.04f, 0.39f, -1.43f, 0.0f);
        r12.lineToRelative(-4.47f, -4.46f);
        r12.lineToRelative(-7.05f, 7.04f);
        r12.lineToRelative(-0.66f, -0.63f);
        r12.curveToRelative(-1.17f, -1.17f, -1.17f, -3.07f, 0.0f, -4.24f);
        r12.lineToRelative(4.24f, -4.24f);
        r12.curveToRelative(1.17f, -1.17f, 3.07f, -1.17f, 4.24f, 0.0f);
        r12.lineTo(16.48f, 9.0f);
        r12.curveTo(16.87f, 9.39f, 16.87f, 10.02f, 16.48f, 10.41f);
        r12.close();
        r12.moveTo(17.18f, 8.29f);
        r12.curveToRelative(0.78f, 0.78f, 0.78f, 2.05f, 0.0f, 2.83f);
        r12.curveToRelative(-1.27f, 1.27f, -2.61f, 0.22f, -2.83f, 0.0f);
        r12.lineToRelative(-3.76f, -3.76f);
        r12.lineToRelative(-5.57f, 5.57f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0.0f);
        r12.lineToRelative(4.62f, -4.62f);
        r12.lineToRelative(0.71f, 0.71f);
        r12.lineToRelative(-4.62f, 4.62f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0.0f);
        r12.lineToRelative(4.62f, -4.62f);
        r12.lineToRelative(0.71f, 0.71f);
        r12.lineToRelative(-4.62f, 4.62f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(4.62f, -4.62f);
        r12.lineToRelative(0.71f, 0.71f);
        r12.lineToRelative(-4.62f, 4.62f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(8.32f, -8.34f);
        r12.curveToRelative(1.17f, -1.17f, 1.17f, -3.07f, 0.0f, -4.24f);
        r12.lineToRelative(-4.24f, -4.24f);
        r12.curveToRelative(-1.15f, -1.15f, -3.01f, -1.17f, -4.18f, -0.06f);
        r12.lineTo(17.18f, 8.29f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _handshake = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
