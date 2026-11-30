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

/* JADX INFO: compiled from: BedroomChild.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bedroomChild", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BedroomChild", "Landroidx/compose/material/icons/Icons$Rounded;", "getBedroomChild", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BedroomChildKt {
    private static ImageVector _bedroomChild;

    static {
    }

    public static final ImageVector getBedroomChild(Icons.Rounded r19) {
        ImageVector r0 = _bedroomChild;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.BedroomChild", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(9.0f, 8.5f);
        r2.horizontalLineToRelative(6.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-6.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(15.64f, 12.0f);
        r14.horizontalLineTo(8.37f);
        r14.curveToRelative(-0.48f, 0.0f, -0.87f, 0.39f, -0.87f, 0.87f);
        r14.horizontalLineToRelative(0.01f);
        r14.verticalLineTo(14.0f);
        r14.horizontalLineToRelative(9.0f);
        r14.verticalLineToRelative(-1.13f);
        r14.curveTo(16.51f, 12.39f, 16.12f, 12.0f, 15.64f, 12.0f);
        r14.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(20.0f, 2.0f);
        r17.horizontalLineTo(4.0f);
        r17.curveTo(2.9f, 2.0f, 2.0f, 2.9f, 2.0f, 4.0f);
        r17.verticalLineToRelative(16.0f);
        r17.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r17.horizontalLineToRelative(16.0f);
        r17.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r17.verticalLineTo(4.0f);
        r17.curveTo(22.0f, 2.9f, 21.1f, 2.0f, 20.0f, 2.0f);
        r17.close();
        r17.moveTo(17.25f, 17.0f);
        r17.lineTo(17.25f, 17.0f);
        r17.curveToRelative(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        r17.verticalLineTo(15.5f);
        r17.horizontalLineToRelative(-9.0f);
        r17.verticalLineToRelative(0.75f);
        r17.curveTo(7.5f, 16.66f, 7.16f, 17.0f, 6.75f, 17.0f);
        r17.horizontalLineToRelative(0.0f);
        r17.curveTo(6.34f, 17.0f, 6.0f, 16.66f, 6.0f, 16.25f);
        r17.verticalLineToRelative(-3.38f);
        r17.curveToRelative(0.0f, -1.0f, 0.62f, -1.85f, 1.5f, -2.2f);
        r17.verticalLineTo(9.0f);
        r17.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r17.horizontalLineToRelative(5.0f);
        r17.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r17.verticalLineToRelative(1.67f);
        r17.curveToRelative(0.88f, 0.35f, 1.5f, 1.2f, 1.5f, 2.2f);
        r17.verticalLineToRelative(3.38f);
        r17.curveTo(18.0f, 16.66f, 17.66f, 17.0f, 17.25f, 17.0f);
        r17.close();
        ImageVector r9 = ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bedroomChild = r9;
        Intrinsics.checkNotNull(r9);
        return r9;
    }
}
