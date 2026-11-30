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

/* JADX INFO: compiled from: ShareLocation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_shareLocation", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ShareLocation", "Landroidx/compose/material/icons/Icons$Rounded;", "getShareLocation", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ShareLocationKt {
    private static ImageVector _shareLocation;

    static {
    }

    public static final ImageVector getShareLocation(Icons.Rounded r19) {
        ImageVector r0 = _shareLocation;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.ShareLocation", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.02f, 20.77f);
        r12.lineTo(13.02f, 20.77f);
        r12.curveToRelative(0.0f, 0.64f, 0.59f, 1.13f, 1.21f, 0.99f);
        r12.curveToRelative(1.12f, -0.26f, 2.18f, -0.7f, 3.12f, -1.3f);
        r12.curveToRelative(0.53f, -0.34f, 0.61f, -1.1f, 0.16f, -1.55f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.32f, -0.32f, -0.83f, -0.4f, -1.21f, -0.16f);
        r12.curveToRelative(-0.77f, 0.49f, -1.62f, 0.85f, -2.53f, 1.05f);
        r12.curveTo(13.32f, 19.9f, 13.02f, 20.31f, 13.02f, 20.77f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(4.03f, 12.0f);
        r15.curveToRelative(0.0f, -3.79f, 2.65f, -6.97f, 6.2f, -7.79f);
        r15.curveToRelative(0.44f, -0.1f, 0.75f, -0.51f, 0.75f, -0.96f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.0f, -0.64f, -0.6f, -1.13f, -1.22f, -0.98f);
        r15.curveTo(5.33f, 3.29f, 2.03f, 7.26f, 2.03f, 12.0f);
        r15.curveToRelative(0.0f, 4.74f, 3.3f, 8.71f, 7.73f, 9.74f);
        r15.curveToRelative(0.62f, 0.15f, 1.22f, -0.34f, 1.22f, -0.98f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.0f, -0.46f, -0.31f, -0.86f, -0.75f, -0.96f);
        r15.curveTo(6.68f, 18.97f, 4.03f, 15.79f, 4.03f, 12.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(20.79f, 11.0f);
        r18.lineTo(20.79f, 11.0f);
        r18.curveToRelative(0.64f, 0.0f, 1.13f, -0.59f, 0.99f, -1.21f);
        r18.curveToRelative(-0.26f, -1.12f, -0.7f, -2.17f, -1.3f, -3.12f);
        r18.curveToRelative(-0.34f, -0.54f, -1.1f, -0.61f, -1.55f, -0.16f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveToRelative(-0.32f, 0.32f, -0.4f, 0.83f, -0.15f, 1.21f);
        r18.curveToRelative(0.49f, 0.76f, 0.85f, 1.61f, 1.05f, 2.53f);
        r18.curveTo(19.92f, 10.7f, 20.33f, 11.0f, 20.79f, 11.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(17.35f, 3.55f);
        r112.curveToRelative(-0.95f, -0.6f, -2.0f, -1.04f, -3.12f, -1.3f);
        r112.curveToRelative(-0.62f, -0.14f, -1.21f, 0.35f, -1.21f, 0.98f);
        r112.verticalLineToRelative(0.0f);
        r112.curveToRelative(0.0f, 0.45f, 0.3f, 0.87f, 0.74f, 0.96f);
        r112.curveToRelative(0.91f, 0.2f, 1.77f, 0.57f, 2.53f, 1.05f);
        r112.curveToRelative(0.39f, 0.24f, 0.89f, 0.17f, 1.21f, -0.16f);
        r112.lineToRelative(0.0f, 0.0f);
        r112.curveTo(17.96f, 4.64f, 17.89f, 3.89f, 17.35f, 3.55f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(18.92f, 17.49f);
        r115.lineTo(18.92f, 17.49f);
        r115.curveToRelative(0.45f, 0.45f, 1.21f, 0.38f, 1.55f, -0.16f);
        r115.curveToRelative(0.6f, -0.94f, 1.04f, -2.0f, 1.3f, -3.12f);
        r115.curveToRelative(0.14f, -0.62f, -0.35f, -1.21f, -0.98f, -1.21f);
        r115.horizontalLineToRelative(0.0f);
        r115.curveToRelative(-0.45f, 0.0f, -0.87f, 0.3f, -0.96f, 0.74f);
        r115.curveToRelative(-0.2f, 0.91f, -0.57f, 1.77f, -1.05f, 2.53f);
        r115.curveTo(18.52f, 16.66f, 18.6f, 17.17f, 18.92f, 17.49f);
        r115.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r23 = VectorKt.getDefaultFillType();
        Brush r24 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r116 = StrokeCap.Companion.getButt-KaPHkGw();
        int r117 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r118 = new PathBuilder();
        r118.moveTo(16.0f, 11.1f);
        r118.curveTo(16.0f, 8.61f, 14.1f, 7.0f, 12.0f, 7.0f);
        r118.reflectiveCurveToRelative(-4.0f, 1.61f, -4.0f, 4.1f);
        r118.curveToRelative(0.0f, 1.51f, 1.1f, 3.28f, 3.31f, 5.3f);
        r118.curveToRelative(0.39f, 0.36f, 0.98f, 0.36f, 1.38f, 0.0f);
        r118.curveTo(14.9f, 14.37f, 16.0f, 12.61f, 16.0f, 11.1f);
        r118.close();
        r118.moveTo(12.0f, 12.0f);
        r118.curveToRelative(-0.59f, 0.0f, -1.07f, -0.48f, -1.07f, -1.07f);
        r118.curveToRelative(0.0f, -0.59f, 0.48f, -1.07f, 1.07f, -1.07f);
        r118.reflectiveCurveToRelative(1.07f, 0.48f, 1.07f, 1.07f);
        r118.curveTo(13.07f, 11.52f, 12.59f, 12.0f, 12.0f, 12.0f);
        r118.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r118.getNodes(), r23, "", r24, 1.0f, null, 1.0f, 1.0f, r116, r117, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _shareLocation = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
