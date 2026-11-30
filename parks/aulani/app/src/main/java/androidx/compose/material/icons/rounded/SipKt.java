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

/* JADX INFO: compiled from: Sip.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sip", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Sip", "Landroidx/compose/material/icons/Icons$Rounded;", "getSip", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SipKt {
    private static ImageVector _sip;

    static {
    }

    public static final ImageVector getSip(Icons.Rounded r19) {
        ImageVector r0 = _sip;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Sip", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(15.5f, 10.5f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(1.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(20.0f, 4.0f);
        r14.horizontalLineTo(4.0f);
        r14.curveTo(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        r14.verticalLineToRelative(12.0f);
        r14.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r14.horizontalLineToRelative(16.0f);
        r14.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r14.verticalLineTo(6.0f);
        r14.curveTo(22.0f, 4.9f, 21.1f, 4.0f, 20.0f, 4.0f);
        r14.close();
        r14.moveTo(10.0f, 9.75f);
        r14.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r14.horizontalLineTo(6.5f);
        r14.verticalLineToRelative(0.75f);
        r14.horizontalLineTo(9.0f);
        r14.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r14.verticalLineTo(14.0f);
        r14.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r14.horizontalLineTo(5.75f);
        r14.curveTo(5.34f, 15.0f, 5.0f, 14.66f, 5.0f, 14.25f);
        r14.verticalLineToRelative(0.0f);
        r14.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r14.horizontalLineTo(8.5f);
        r14.verticalLineToRelative(-0.75f);
        r14.horizontalLineTo(6.0f);
        r14.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r14.verticalLineTo(10.0f);
        r14.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r14.horizontalLineToRelative(3.25f);
        r14.curveTo(9.66f, 9.0f, 10.0f, 9.34f, 10.0f, 9.75f);
        r14.lineTo(10.0f, 9.75f);
        r14.close();
        r14.moveTo(12.0f, 15.0f);
        r14.lineTo(12.0f, 15.0f);
        r14.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r14.verticalLineToRelative(-4.0f);
        r14.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r14.horizontalLineToRelative(0.0f);
        r14.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r14.verticalLineToRelative(4.0f);
        r14.curveTo(13.0f, 14.55f, 12.55f, 15.0f, 12.0f, 15.0f);
        r14.close();
        r14.moveTo(19.0f, 12.0f);
        r14.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r14.horizontalLineToRelative(-2.5f);
        r14.verticalLineToRelative(1.25f);
        r14.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r14.horizontalLineToRelative(0.0f);
        r14.curveTo(14.34f, 15.0f, 14.0f, 14.66f, 14.0f, 14.25f);
        r14.verticalLineTo(10.0f);
        r14.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r14.horizontalLineToRelative(3.0f);
        r14.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r14.verticalLineTo(12.0f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sip = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
