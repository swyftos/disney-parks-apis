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

/* JADX INFO: compiled from: LocalSee.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_localSee", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LocalSee", "Landroidx/compose/material/icons/Icons$Rounded;", "getLocalSee", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LocalSeeKt {
    private static ImageVector _localSee;

    static {
    }

    public static final ImageVector getLocalSee(Icons.Rounded r19) {
        ImageVector r0 = _localSee;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.LocalSee", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.5f, 14.0f);
        r12.curveToRelative(0.0f, 1.38f, 1.12f, 2.5f, 2.5f, 2.5f);
        r12.curveToRelative(1.23f, 0.0f, 2.25f, -0.9f, 2.46f, -2.07f);
        r12.curveToRelative(-1.0f, -1.01f, -1.83f, -1.98f, -2.48f, -2.93f);
        r12.curveTo(10.61f, 11.52f, 9.5f, 12.63f, 9.5f, 14.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(18.65f, 17.08f);
        r15.curveToRelative(-0.37f, 0.32f, -0.92f, 0.32f, -1.3f, 0.0f);
        r15.curveToRelative(-1.26f, -1.08f, -0.7f, -0.61f, -1.3f, -1.14f);
        r15.curveToRelative(-0.83f, 1.74f, -2.73f, 2.87f, -4.85f, 2.5f);
        r15.curveToRelative(-1.83f, -0.32f, -3.31f, -1.8f, -3.63f, -3.63f);
        r15.curveToRelative(-0.42f, -2.44f, 1.13f, -4.58f, 3.31f, -5.14f);
        r15.curveTo(10.3f, 8.45f, 10.0f, 7.28f, 10.0f, 6.15f);
        r15.curveTo(10.0f, 5.4f, 10.1f, 4.68f, 10.28f, 4.0f);
        r15.horizontalLineToRelative(-0.4f);
        r15.curveToRelative(-0.56f, 0.0f, -1.1f, 0.24f, -1.48f, 0.65f);
        r15.lineTo(7.17f, 6.0f);
        r15.horizontalLineTo(4.0f);
        r15.curveTo(2.9f, 6.0f, 2.0f, 6.9f, 2.0f, 8.0f);
        r15.verticalLineToRelative(12.0f);
        r15.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r15.horizontalLineToRelative(16.0f);
        r15.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r15.verticalLineToRelative(-6.03f);
        r15.curveTo(20.59f, 15.46f, 19.35f, 16.48f, 18.65f, 17.08f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(17.34f, 14.42f);
        r18.curveToRelative(0.37f, 0.33f, 0.95f, 0.33f, 1.33f, 0.0f);
        r18.curveTo(22.22f, 11.25f, 24.0f, 8.5f, 24.0f, 6.15f);
        r18.curveTo(24.0f, 2.42f, 21.15f, 0.0f, 18.0f, 0.0f);
        r18.reflectiveCurveToRelative(-6.0f, 2.42f, -6.0f, 6.15f);
        r18.curveTo(12.0f, 8.5f, 13.78f, 11.25f, 17.34f, 14.42f);
        r18.close();
        r18.moveTo(17.27f, 5.25f);
        r18.lineTo(18.0f, 3.0f);
        r18.lineToRelative(0.73f, 2.25f);
        r18.horizontalLineTo(21.0f);
        r18.lineToRelative(-1.85f, 1.47f);
        r18.lineTo(19.85f, 9.0f);
        r18.lineTo(18.0f, 7.59f);
        r18.lineTo(16.15f, 9.0f);
        r18.lineToRelative(0.7f, -2.28f);
        r18.lineTo(15.0f, 5.25f);
        r18.horizontalLineTo(17.27f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _localSee = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
