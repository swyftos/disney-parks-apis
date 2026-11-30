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

/* JADX INFO: compiled from: LabelOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_labelOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LabelOff", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getLabelOff", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LabelOffKt {
    private static ImageVector _labelOff;

    static {
    }

    public static final ImageVector getLabelOff(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _labelOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.LabelOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(5.0f, 7.03f);
        r2.verticalLineTo(17.0f);
        r2.horizontalLineToRelative(9.97f);
        r2.close();
        r2.moveTo(16.0f, 7.0f);
        r2.horizontalLineToRelative(-5.37f);
        r2.lineToRelative(7.29f, 7.29f);
        r2.lineTo(19.55f, 12.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 0.3f, null, 0.3f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(16.0f, 7.0f);
        r14.lineToRelative(3.55f, 5.0f);
        r14.lineToRelative(-1.63f, 2.29f);
        r14.lineToRelative(1.43f, 1.43f);
        r14.lineTo(22.0f, 12.0f);
        r14.lineToRelative(-4.37f, -6.16f);
        r14.curveTo(17.27f, 5.33f, 16.67f, 5.0f, 16.0f, 5.0f);
        r14.lineToRelative(-7.37f, 0.01f);
        r14.lineToRelative(2.0f, 1.99f);
        r14.lineTo(16.0f, 7.0f);
        r14.close();
        r14.moveTo(2.0f, 4.03f);
        r14.lineToRelative(1.58f, 1.58f);
        r14.curveTo(3.22f, 5.96f, 3.0f, 6.46f, 3.0f, 7.0f);
        r14.verticalLineToRelative(10.0f);
        r14.curveToRelative(0.0f, 1.1f, 0.9f, 1.99f, 2.0f, 1.99f);
        r14.lineTo(16.0f, 19.0f);
        r14.curveToRelative(0.28f, 0.0f, 0.55f, -0.07f, 0.79f, -0.18f);
        r14.lineTo(18.97f, 21.0f);
        r14.lineToRelative(1.41f, -1.41f);
        r14.lineTo(3.41f, 2.62f);
        r14.lineTo(2.0f, 4.03f);
        r14.close();
        r14.moveTo(5.0f, 7.03f);
        r14.lineTo(14.97f, 17.0f);
        r14.lineTo(5.0f, 17.0f);
        r14.lineTo(5.0f, 7.03f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _labelOff = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
