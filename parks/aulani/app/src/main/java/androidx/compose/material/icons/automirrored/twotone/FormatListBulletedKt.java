package androidx.compose.material.icons.automirrored.twotone;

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

/* JADX INFO: compiled from: FormatListBulleted.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_formatListBulleted", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FormatListBulleted", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getFormatListBulleted", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FormatListBulletedKt {
    private static ImageVector _formatListBulleted;

    static {
    }

    public static final ImageVector getFormatListBulleted(Icons.AutoMirrored.TwoTone r20) {
        ImageVector r0 = _formatListBulleted;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.FormatListBulleted", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(7.0f, 5.0f);
        r2.horizontalLineToRelative(14.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineTo(7.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(4.0f, 6.0f);
        r14.moveToRelative(-1.5f, 0.0f);
        r14.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r14.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(7.0f, 11.0f);
        r17.horizontalLineToRelative(14.0f);
        r17.verticalLineToRelative(2.0f);
        r17.lineTo(7.0f, 13.0f);
        r17.close();
        r17.moveTo(7.0f, 17.0f);
        r17.horizontalLineToRelative(14.0f);
        r17.verticalLineToRelative(2.0f);
        r17.lineTo(7.0f, 19.0f);
        r17.close();
        r17.moveTo(4.0f, 19.5f);
        r17.curveToRelative(0.82f, 0.0f, 1.5f, -0.68f, 1.5f, -1.5f);
        r17.reflectiveCurveToRelative(-0.67f, -1.5f, -1.5f, -1.5f);
        r17.reflectiveCurveToRelative(-1.5f, 0.68f, -1.5f, 1.5f);
        r17.reflectiveCurveToRelative(0.68f, 1.5f, 1.5f, 1.5f);
        r17.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r19 = StrokeCap.Companion.getButt-KaPHkGw();
        int r110 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r111 = new PathBuilder();
        r111.moveTo(4.0f, 12.0f);
        r111.moveToRelative(-1.5f, 0.0f);
        r111.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r111.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector r21 = ImageVector.Builder.addPath-oIyEayM$default(r1, r111.getNodes(), r9, "", r18, 1.0f, null, 1.0f, 1.0f, r19, r110, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _formatListBulleted = r21;
        Intrinsics.checkNotNull(r21);
        return r21;
    }
}
