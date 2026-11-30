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

/* JADX INFO: compiled from: Outbound.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_outbound", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Outbound", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getOutbound", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OutboundKt {
    private static ImageVector _outbound;

    static {
    }

    public static final ImageVector getOutbound(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _outbound;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.Outbound", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(-4.41f, 0.0f, -8.0f, 3.59f, -8.0f, 8.0f);
        r12.curveToRelative(0.0f, 4.41f, 3.59f, 8.0f, 8.0f, 8.0f);
        r12.reflectiveCurveToRelative(8.0f, -3.59f, 8.0f, -8.0f);
        r12.curveTo(20.0f, 7.59f, 16.41f, 4.0f, 12.0f, 4.0f);
        r12.close();
        r12.moveTo(13.88f, 11.54f);
        r12.lineToRelative(-4.96f, 4.96f);
        r12.lineToRelative(-1.41f, -1.41f);
        r12.lineToRelative(4.96f, -4.96f);
        r12.lineTo(10.34f, 8.0f);
        r12.lineToRelative(5.65f, 0.01f);
        r12.lineTo(16.0f, 13.66f);
        r12.lineTo(13.88f, 11.54f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 0.3f, null, 0.3f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 4.0f);
        r15.curveToRelative(4.41f, 0.0f, 8.0f, 3.59f, 8.0f, 8.0f);
        r15.reflectiveCurveToRelative(-3.59f, 8.0f, -8.0f, 8.0f);
        r15.reflectiveCurveToRelative(-8.0f, -3.59f, -8.0f, -8.0f);
        r15.reflectiveCurveTo(7.59f, 4.0f, 12.0f, 4.0f);
        r15.moveTo(12.0f, 2.0f);
        r15.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r15.curveToRelative(0.0f, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
        r15.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r15.curveTo(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
        r15.lineTo(12.0f, 2.0f);
        r15.close();
        r15.moveTo(13.88f, 11.54f);
        r15.lineToRelative(-4.96f, 4.96f);
        r15.lineToRelative(-1.41f, -1.41f);
        r15.lineToRelative(4.96f, -4.96f);
        r15.lineTo(10.34f, 8.0f);
        r15.lineToRelative(5.65f, 0.01f);
        r15.lineTo(16.0f, 13.66f);
        r15.lineTo(13.88f, 11.54f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _outbound = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
