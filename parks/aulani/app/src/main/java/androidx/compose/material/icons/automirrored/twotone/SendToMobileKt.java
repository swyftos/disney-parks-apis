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

/* JADX INFO: compiled from: SendToMobile.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sendToMobile", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SendToMobile", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getSendToMobile", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SendToMobileKt {
    private static ImageVector _sendToMobile;

    static {
    }

    public static final ImageVector getSendToMobile(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _sendToMobile;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.SendToMobile", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(7.0f, 3.0f);
        r2.horizontalLineToRelative(10.0f);
        r2.verticalLineToRelative(1.0f);
        r2.horizontalLineToRelative(-10.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 0.3f, null, 0.3f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(7.0f, 20.0f);
        r7.horizontalLineToRelative(10.0f);
        r7.verticalLineToRelative(1.0f);
        r7.horizontalLineToRelative(-10.0f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 0.3f, null, 0.3f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(22.0f, 12.0f);
        r16.lineToRelative(-4.0f, -4.0f);
        r16.verticalLineToRelative(3.0f);
        r16.horizontalLineToRelative(-5.0f);
        r16.verticalLineToRelative(2.0f);
        r16.horizontalLineToRelative(5.0f);
        r16.verticalLineToRelative(3.0f);
        r16.lineTo(22.0f, 12.0f);
        r16.close();
        r16.moveTo(17.0f, 18.0f);
        r16.horizontalLineTo(7.0f);
        r16.verticalLineTo(6.0f);
        r16.horizontalLineToRelative(10.0f);
        r16.verticalLineToRelative(1.0f);
        r16.horizontalLineToRelative(2.0f);
        r16.verticalLineTo(3.0f);
        r16.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r16.lineTo(7.0f, 1.01f);
        r16.curveTo(5.9f, 1.01f, 5.0f, 1.9f, 5.0f, 3.0f);
        r16.verticalLineToRelative(18.0f);
        r16.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r16.horizontalLineToRelative(10.0f);
        r16.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r16.verticalLineToRelative(-4.0f);
        r16.horizontalLineToRelative(-2.0f);
        r16.verticalLineTo(18.0f);
        r16.close();
        r16.moveTo(7.0f, 3.0f);
        r16.horizontalLineToRelative(10.0f);
        r16.verticalLineToRelative(1.0f);
        r16.horizontalLineTo(7.0f);
        r16.verticalLineTo(3.0f);
        r16.close();
        r16.moveTo(17.0f, 21.0f);
        r16.horizontalLineTo(7.0f);
        r16.verticalLineToRelative(-1.0f);
        r16.horizontalLineToRelative(10.0f);
        r16.verticalLineTo(21.0f);
        r16.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sendToMobile = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
