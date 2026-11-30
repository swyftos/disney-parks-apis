package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: BedroomParent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bedroomParent", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BedroomParent", "Landroidx/compose/material/icons/Icons$Sharp;", "getBedroomParent", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BedroomParentKt {
    private static ImageVector _bedroomParent;

    static {
    }

    public static final ImageVector getBedroomParent(Icons.Sharp r19) {
        ImageVector r0 = _bedroomParent;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.BedroomParent", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(6.5f, 12.0f);
        r2.horizontalLineToRelative(11.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-11.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(7.25f, 8.5f);
        r7.horizontalLineToRelative(4.0f);
        r7.verticalLineToRelative(2.0f);
        r7.horizontalLineToRelative(-4.0f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(12.75f, 8.5f);
        r16.horizontalLineToRelative(4.0f);
        r16.verticalLineToRelative(2.0f);
        r16.horizontalLineToRelative(-4.0f);
        r16.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(22.0f, 2.0f);
        r112.horizontalLineTo(2.0f);
        r112.verticalLineToRelative(20.0f);
        r112.horizontalLineToRelative(20.0f);
        r112.verticalLineTo(2.0f);
        r112.close();
        r112.moveTo(19.0f, 17.0f);
        r112.horizontalLineToRelative(-1.5f);
        r112.verticalLineToRelative(-1.5f);
        r112.horizontalLineToRelative(-11.0f);
        r112.verticalLineTo(17.0f);
        r112.horizontalLineTo(5.0f);
        r112.verticalLineToRelative(-5.0f);
        r112.lineToRelative(0.65f, -0.55f);
        r112.verticalLineTo(7.0f);
        r112.horizontalLineTo(11.0f);
        r112.curveToRelative(0.37f, 0.0f, 0.72f, 0.12f, 1.0f, 0.32f);
        r112.curveTo(12.28f, 7.12f, 12.63f, 7.0f, 13.0f, 7.0f);
        r112.horizontalLineToRelative(5.35f);
        r112.verticalLineToRelative(4.45f);
        r112.lineTo(19.0f, 12.0f);
        r112.verticalLineTo(17.0f);
        r112.close();
        ImageVector r20 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bedroomParent = r20;
        Intrinsics.checkNotNull(r20);
        return r20;
    }
}
