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

/* JADX INFO: compiled from: Pets.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_pets", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Pets", "Landroidx/compose/material/icons/Icons$Outlined;", "getPets", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PetsKt {
    private static ImageVector _pets;

    static {
    }

    public static final ImageVector getPets(Icons.Outlined r20) {
        ImageVector r0 = _pets;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Pets", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.5f, 9.5f);
        r12.moveToRelative(-2.5f, 0.0f);
        r12.arcToRelative(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f);
        r12.arcToRelative(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(9.0f, 5.5f);
        r15.moveToRelative(-2.5f, 0.0f);
        r15.arcToRelative(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f);
        r15.arcToRelative(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(15.0f, 5.5f);
        r18.moveToRelative(-2.5f, 0.0f);
        r18.arcToRelative(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f);
        r18.arcToRelative(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(19.5f, 9.5f);
        r112.moveToRelative(-2.5f, 0.0f);
        r112.arcToRelative(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f);
        r112.arcToRelative(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(17.34f, 14.86f);
        r115.curveToRelative(-0.87f, -1.02f, -1.6f, -1.89f, -2.48f, -2.91f);
        r115.curveToRelative(-0.46f, -0.54f, -1.05f, -1.08f, -1.75f, -1.32f);
        r115.curveToRelative(-0.11f, -0.04f, -0.22f, -0.07f, -0.33f, -0.09f);
        r115.curveToRelative(-0.25f, -0.04f, -0.52f, -0.04f, -0.78f, -0.04f);
        r115.reflectiveCurveToRelative(-0.53f, 0.0f, -0.79f, 0.05f);
        r115.curveToRelative(-0.11f, 0.02f, -0.22f, 0.05f, -0.33f, 0.09f);
        r115.curveToRelative(-0.7f, 0.24f, -1.28f, 0.78f, -1.75f, 1.32f);
        r115.curveToRelative(-0.87f, 1.02f, -1.6f, 1.89f, -2.48f, 2.91f);
        r115.curveToRelative(-1.31f, 1.31f, -2.92f, 2.76f, -2.62f, 4.79f);
        r115.curveToRelative(0.29f, 1.02f, 1.02f, 2.03f, 2.33f, 2.32f);
        r115.curveToRelative(0.73f, 0.15f, 3.06f, -0.44f, 5.54f, -0.44f);
        r115.horizontalLineToRelative(0.18f);
        r115.curveToRelative(2.48f, 0.0f, 4.81f, 0.58f, 5.54f, 0.44f);
        r115.curveToRelative(1.31f, -0.29f, 2.04f, -1.31f, 2.33f, -2.32f);
        r115.curveToRelative(0.31f, -2.04f, -1.3f, -3.49f, -2.61f, -4.8f);
        r115.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _pets = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
