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

/* JADX INFO: compiled from: FaceRetouchingOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_faceRetouchingOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FaceRetouchingOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getFaceRetouchingOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FaceRetouchingOffKt {
    private static ImageVector _faceRetouchingOff;

    static {
    }

    public static final ImageVector getFaceRetouchingOff(Icons.Rounded r20) {
        ImageVector r0 = _faceRetouchingOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FaceRetouchingOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.0f, 13.0f);
        r12.moveToRelative(-1.25f, 0.0f);
        r12.arcToRelative(1.25f, 1.25f, 0.0f, true, true, 2.5f, 0.0f);
        r12.arcToRelative(1.25f, 1.25f, 0.0f, true, true, -2.5f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(17.5f, 10.0f);
        r15.curveToRelative(0.75f, 0.0f, 1.47f, -0.09f, 2.17f, -0.24f);
        r15.curveTo(19.88f, 10.47f, 20.0f, 11.22f, 20.0f, 12.0f);
        r15.curveToRelative(0.0f, 1.22f, -0.28f, 2.37f, -0.77f, 3.4f);
        r15.lineToRelative(1.49f, 1.49f);
        r15.curveTo(21.53f, 15.44f, 22.0f, 13.78f, 22.0f, 12.0f);
        r15.curveToRelative(0.0f, -5.52f, -4.48f, -10.0f, -10.0f, -10.0f);
        r15.curveToRelative(-1.78f, 0.0f, -3.44f, 0.47f, -4.89f, 1.28f);
        r15.lineToRelative(5.33f, 5.33f);
        r15.curveTo(13.93f, 9.49f, 15.65f, 10.0f, 17.5f, 10.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(2.6f, 4.43f);
        r18.lineToRelative(1.48f, 1.48f);
        r18.curveTo(2.51f, 7.95f, 1.7f, 10.6f, 2.1f, 13.46f);
        r18.curveToRelative(0.62f, 4.33f, 4.11f, 7.82f, 8.44f, 8.44f);
        r18.curveToRelative(2.85f, 0.41f, 5.51f, -0.41f, 7.55f, -1.98f);
        r18.lineToRelative(1.48f, 1.48f);
        r18.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r18.lineTo(4.01f, 3.01f);
        r18.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveTo(2.21f, 3.41f, 2.21f, 4.04f, 2.6f, 4.43f);
        r18.close();
        r18.moveTo(16.66f, 18.49f);
        r18.curveTo(15.35f, 19.44f, 13.74f, 20.0f, 12.0f, 20.0f);
        r18.curveToRelative(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        r18.curveToRelative(0.0f, -0.05f, 0.01f, -0.1f, 0.0f, -0.14f);
        r18.curveToRelative(1.39f, -0.52f, 2.63f, -1.35f, 3.64f, -2.39f);
        r18.lineTo(16.66f, 18.49f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _faceRetouchingOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
