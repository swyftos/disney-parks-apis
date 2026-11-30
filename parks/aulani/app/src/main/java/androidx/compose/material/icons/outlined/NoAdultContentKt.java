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

/* JADX INFO: compiled from: NoAdultContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noAdultContent", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoAdultContent", "Landroidx/compose/material/icons/Icons$Outlined;", "getNoAdultContent", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoAdultContentKt {
    private static ImageVector _noAdultContent;

    static {
    }

    public static final ImageVector getNoAdultContent(Icons.Outlined r19) {
        ImageVector r0 = _noAdultContent;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.NoAdultContent", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 2.0f);
        r12.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r12.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        r12.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r12.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
        r12.close();
        r12.moveTo(4.0f, 12.0f);
        r12.curveToRelative(0.0f, -1.85f, 0.63f, -3.54f, 1.69f, -4.9f);
        r12.lineTo(7.59f, 9.0f);
        r12.horizontalLineToRelative(2.83f);
        r12.lineTo(7.1f, 5.69f);
        r12.curveTo(8.46f, 4.63f, 10.15f, 4.0f, 12.0f, 4.0f);
        r12.curveToRelative(4.41f, 0.0f, 8.0f, 3.59f, 8.0f, 8.0f);
        r12.curveToRelative(0.0f, 1.85f, -0.63f, 3.54f, -1.69f, 4.9f);
        r12.lineToRelative(-1.9f, -1.9f);
        r12.horizontalLineToRelative(-2.83f);
        r12.lineToRelative(3.31f, 3.31f);
        r12.curveTo(15.54f, 19.37f, 13.85f, 20.0f, 12.0f, 20.0f);
        r12.curveTo(7.59f, 20.0f, 4.0f, 16.41f, 4.0f, 12.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(14.25f, 14.0f);
        r2.lineToRelative(-1.5f, -2.0f);
        r2.lineToRelative(1.5f, -2.0f);
        r2.lineToRelative(-1.5f, 0.0f);
        r2.lineToRelative(-0.75f, 1.0f);
        r2.lineToRelative(-0.75f, -1.0f);
        r2.lineToRelative(-1.5f, 0.0f);
        r2.lineToRelative(1.5f, 2.0f);
        r2.lineToRelative(-1.5f, 2.0f);
        r2.lineToRelative(1.5f, 0.0f);
        r2.lineToRelative(0.75f, -1.0f);
        r2.lineToRelative(0.75f, 1.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(8.0f, 10.0f);
        r9.lineToRelative(-0.75f, 1.0f);
        r9.lineToRelative(-0.75f, -1.0f);
        r9.lineToRelative(-1.5f, 0.0f);
        r9.lineToRelative(1.5f, 2.0f);
        r9.lineToRelative(-1.5f, 2.0f);
        r9.lineToRelative(1.5f, 0.0f);
        r9.lineToRelative(0.75f, -1.0f);
        r9.lineToRelative(0.75f, 1.0f);
        r9.lineToRelative(1.5f, 0.0f);
        r9.lineToRelative(-1.5f, -2.0f);
        r9.lineToRelative(1.5f, -2.0f);
        r9.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r20 = new PathBuilder();
        r20.moveTo(16.0f, 14.0f);
        r20.lineToRelative(0.75f, -1.0f);
        r20.lineToRelative(0.75f, 1.0f);
        r20.lineToRelative(1.5f, 0.0f);
        r20.lineToRelative(-1.5f, -2.0f);
        r20.lineToRelative(1.5f, -2.0f);
        r20.lineToRelative(-1.5f, 0.0f);
        r20.lineToRelative(-0.75f, 1.0f);
        r20.lineToRelative(-0.75f, -1.0f);
        r20.lineToRelative(-1.5f, 0.0f);
        r20.lineToRelative(1.5f, 2.0f);
        r20.lineToRelative(-1.5f, 2.0f);
        r20.close();
        ImageVector r21 = ImageVector.Builder.addPath-oIyEayM$default(r1, r20.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noAdultContent = r21;
        Intrinsics.checkNotNull(r21);
        return r21;
    }
}
