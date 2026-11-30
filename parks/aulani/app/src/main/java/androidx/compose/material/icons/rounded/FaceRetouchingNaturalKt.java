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

/* JADX INFO: compiled from: FaceRetouchingNatural.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_faceRetouchingNatural", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FaceRetouchingNatural", "Landroidx/compose/material/icons/Icons$Rounded;", "getFaceRetouchingNatural", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FaceRetouchingNaturalKt {
    private static ImageVector _faceRetouchingNatural;

    static {
    }

    public static final ImageVector getFaceRetouchingNatural(Icons.Rounded r20) {
        ImageVector r0 = _faceRetouchingNatural;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FaceRetouchingNatural", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.01f, 4.05f);
        r12.lineTo(20.6f, 3.4f);
        r12.lineToRelative(-0.65f, -1.41f);
        r12.curveToRelative(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
        r12.lineTo(18.4f, 3.4f);
        r12.lineToRelative(-1.41f, 0.65f);
        r12.curveToRelative(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        r12.lineTo(18.4f, 5.6f);
        r12.lineToRelative(0.65f, 1.41f);
        r12.curveToRelative(0.18f, 0.39f, 0.73f, 0.39f, 0.91f, 0.0f);
        r12.lineTo(20.6f, 5.6f);
        r12.lineToRelative(1.41f, -0.65f);
        r12.curveTo(22.4f, 4.78f, 22.4f, 4.22f, 22.01f, 4.05f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(9.0f, 13.0f);
        r15.moveToRelative(-1.25f, 0.0f);
        r15.arcToRelative(1.25f, 1.25f, 0.0f, true, true, 2.5f, 0.0f);
        r15.arcToRelative(1.25f, 1.25f, 0.0f, true, true, -2.5f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(15.0f, 13.0f);
        r18.moveToRelative(-1.25f, 0.0f);
        r18.arcToRelative(1.25f, 1.25f, 0.0f, true, true, 2.5f, 0.0f);
        r18.arcToRelative(1.25f, 1.25f, 0.0f, true, true, -2.5f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(19.5f, 8.8f);
        r112.curveToRelative(-0.78f, 0.0f, -1.49f, -0.46f, -1.82f, -1.17f);
        r112.lineToRelative(-0.41f, -0.9f);
        r112.lineToRelative(-0.9f, -0.41f);
        r112.curveTo(15.66f, 5.99f, 15.2f, 5.28f, 15.2f, 4.5f);
        r112.curveToRelative(0.0f, -0.66f, 0.34f, -1.26f, 0.87f, -1.63f);
        r112.curveTo(14.83f, 2.32f, 13.45f, 2.0f, 12.0f, 2.0f);
        r112.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r112.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        r112.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r112.curveToRelative(0.0f, -1.45f, -0.32f, -2.83f, -0.87f, -4.07f);
        r112.curveTo(20.76f, 8.46f, 20.16f, 8.8f, 19.5f, 8.8f);
        r112.close();
        r112.moveTo(12.0f, 20.0f);
        r112.curveToRelative(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        r112.curveToRelative(0.0f, -0.05f, 0.01f, -0.1f, 0.0f, -0.14f);
        r112.curveToRelative(2.6f, -0.98f, 4.69f, -2.99f, 5.74f, -5.55f);
        r112.curveTo(11.58f, 8.56f, 14.37f, 10.0f, 17.5f, 10.0f);
        r112.curveToRelative(0.75f, 0.0f, 1.47f, -0.09f, 2.17f, -0.24f);
        r112.curveTo(19.88f, 10.47f, 20.0f, 11.22f, 20.0f, 12.0f);
        r112.curveTo(20.0f, 16.41f, 16.41f, 20.0f, 12.0f, 20.0f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _faceRetouchingNatural = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
