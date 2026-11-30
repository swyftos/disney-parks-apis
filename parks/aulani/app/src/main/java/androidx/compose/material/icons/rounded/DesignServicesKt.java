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

/* JADX INFO: compiled from: DesignServices.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_designServices", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DesignServices", "Landroidx/compose/material/icons/Icons$Rounded;", "getDesignServices", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DesignServicesKt {
    private static ImageVector _designServices;

    static {
    }

    public static final ImageVector getDesignServices(Icons.Rounded r19) {
        ImageVector r0 = _designServices;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.DesignServices", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.24f, 11.51f);
        r12.lineToRelative(1.57f, -1.57f);
        r12.lineToRelative(-3.75f, -3.75f);
        r12.lineToRelative(-1.57f, 1.57f);
        r12.lineTo(8.35f, 3.63f);
        r12.curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0.0f);
        r12.lineToRelative(-1.9f, 1.9f);
        r12.curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0.0f, 2.83f);
        r12.lineToRelative(4.13f, 4.13f);
        r12.lineTo(3.15f, 17.1f);
        r12.curveTo(3.05f, 17.2f, 3.0f, 17.32f, 3.0f, 17.46f);
        r12.verticalLineToRelative(3.04f);
        r12.curveTo(3.0f, 20.78f, 3.22f, 21.0f, 3.5f, 21.0f);
        r12.horizontalLineToRelative(3.04f);
        r12.curveToRelative(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
        r12.lineToRelative(4.62f, -4.62f);
        r12.lineToRelative(4.13f, 4.13f);
        r12.curveToRelative(1.32f, 1.32f, 2.76f, 0.07f, 2.83f, 0.0f);
        r12.lineToRelative(1.9f, -1.9f);
        r12.curveToRelative(0.78f, -0.78f, 0.78f, -2.05f, 0.0f, -2.83f);
        r12.lineTo(16.24f, 11.51f);
        r12.close();
        r12.moveTo(9.18f, 11.07f);
        r12.lineTo(5.04f, 6.94f);
        r12.lineToRelative(1.89f, -1.9f);
        r12.curveToRelative(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        r12.lineToRelative(1.27f, 1.27f);
        r12.lineTo(7.73f, 6.8f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.48f, -0.48f);
        r12.lineToRelative(1.45f, 1.45f);
        r12.lineTo(9.18f, 11.07f);
        r12.close();
        r12.moveTo(17.06f, 18.96f);
        r12.lineToRelative(-4.13f, -4.13f);
        r12.lineToRelative(1.9f, -1.9f);
        r12.lineToRelative(1.45f, 1.45f);
        r12.lineToRelative(-0.48f, 0.48f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.48f, -0.48f);
        r12.lineToRelative(1.27f, 1.27f);
        r12.lineTo(17.06f, 18.96f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(20.71f, 7.04f);
        r15.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r15.lineToRelative(-2.34f, -2.34f);
        r15.curveToRelative(-0.47f, -0.47f, -1.12f, -0.29f, -1.41f, 0.0f);
        r15.lineToRelative(-1.83f, 1.83f);
        r15.lineToRelative(3.75f, 3.75f);
        r15.lineTo(20.71f, 7.04f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _designServices = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
