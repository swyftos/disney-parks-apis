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

/* JADX INFO: compiled from: SportsFootball.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sportsFootball", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SportsFootball", "Landroidx/compose/material/icons/Icons$Outlined;", "getSportsFootball", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SportsFootballKt {
    private static ImageVector _sportsFootball;

    static {
    }

    public static final ImageVector getSportsFootball(Icons.Outlined r19) {
        ImageVector r0 = _sportsFootball;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SportsFootball", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.31f, 3.69f);
        r12.curveTo(19.99f, 3.36f, 18.37f, 3.0f, 16.26f, 3.0f);
        r12.curveToRelative(-3.03f, 0.0f, -7.09f, 0.75f, -9.8f, 3.46f);
        r12.curveTo(1.87f, 11.05f, 2.9f, 19.52f, 3.69f, 20.31f);
        r12.curveTo(4.01f, 20.64f, 5.63f, 21.0f, 7.74f, 21.0f);
        r12.curveToRelative(3.03f, 0.0f, 7.09f, -0.75f, 9.8f, -3.46f);
        r12.curveTo(22.13f, 12.95f, 21.1f, 4.48f, 20.31f, 3.69f);
        r12.close();
        r12.moveTo(7.74f, 19.0f);
        r12.curveToRelative(-1.14f, 0.0f, -2.02f, -0.12f, -2.53f, -0.23f);
        r12.curveToRelative(-0.18f, -0.79f, -0.3f, -2.21f, -0.17f, -3.83f);
        r12.lineToRelative(4.01f, 4.01f);
        r12.curveTo(8.53f, 18.99f, 8.08f, 19.0f, 7.74f, 19.0f);
        r12.close();
        r12.moveTo(16.13f, 16.13f);
        r12.curveToRelative(-1.33f, 1.33f, -3.06f, 2.05f, -4.66f, 2.44f);
        r12.lineToRelative(-6.04f, -6.04f);
        r12.curveToRelative(0.42f, -1.68f, 1.16f, -3.37f, 2.45f, -4.65f);
        r12.curveToRelative(1.32f, -1.32f, 3.05f, -2.04f, 4.64f, -2.43f);
        r12.lineToRelative(6.05f, 6.05f);
        r12.curveTo(18.15f, 13.17f, 17.4f, 14.85f, 16.13f, 16.13f);
        r12.close();
        r12.moveTo(18.96f, 9.09f);
        r12.lineToRelative(-4.03f, -4.03f);
        r12.curveTo(15.45f, 5.01f, 15.91f, 5.0f, 16.26f, 5.0f);
        r12.curveToRelative(1.14f, 0.0f, 2.02f, 0.12f, 2.53f, 0.23f);
        r12.curveTo(18.97f, 6.02f, 19.09f, 7.45f, 18.96f, 9.09f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(8.5f, 14.1f);
        r2.lineToRelative(5.6f, -5.6f);
        r2.lineToRelative(1.4f, 1.4f);
        r2.lineToRelative(-5.6f, 5.6f);
        r2.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sportsFootball = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
