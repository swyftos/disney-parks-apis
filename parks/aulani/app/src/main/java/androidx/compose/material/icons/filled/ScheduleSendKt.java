package androidx.compose.material.icons.filled;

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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduleSend.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_scheduleSend", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ScheduleSend", "Landroidx/compose/material/icons/Icons$Filled;", "getScheduleSend$annotations", "(Landroidx/compose/material/icons/Icons$Filled;)V", "getScheduleSend", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ScheduleSendKt {
    private static ImageVector _scheduleSend;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Filled.ScheduleSend", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Filled.ScheduleSend", imports = {"androidx.compose.material.icons.automirrored.filled.ScheduleSend"}))
    public static /* synthetic */ void getScheduleSend$annotations(Icons.Filled r0) {
    }

    public static final ImageVector getScheduleSend(Icons.Filled r19) {
        ImageVector r0 = _scheduleSend;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.ScheduleSend", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.5f, 12.5f);
        r12.lineTo(15.0f, 12.5f);
        r12.verticalLineToRelative(4.0f);
        r12.lineToRelative(3.0f, 2.0f);
        r12.lineToRelative(0.75f, -1.23f);
        r12.lineToRelative(-2.25f, -1.52f);
        r12.lineTo(16.5f, 12.5f);
        r12.close();
        r12.moveTo(16.0f, 9.0f);
        r12.lineTo(2.0f, 3.0f);
        r12.verticalLineToRelative(7.0f);
        r12.lineToRelative(9.0f, 2.0f);
        r12.lineToRelative(-9.0f, 2.0f);
        r12.verticalLineToRelative(7.0f);
        r12.lineToRelative(7.27f, -3.11f);
        r12.curveTo(10.09f, 20.83f, 12.79f, 23.0f, 16.0f, 23.0f);
        r12.curveToRelative(3.86f, 0.0f, 7.0f, -3.14f, 7.0f, -7.0f);
        r12.reflectiveCurveToRelative(-3.14f, -7.0f, -7.0f, -7.0f);
        r12.close();
        r12.moveTo(16.0f, 21.0f);
        r12.curveToRelative(-2.75f, 0.0f, -4.98f, -2.22f, -5.0f, -4.97f);
        r12.verticalLineToRelative(-0.07f);
        r12.curveToRelative(0.02f, -2.74f, 2.25f, -4.97f, 5.0f, -4.97f);
        r12.curveToRelative(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        r12.reflectiveCurveTo(18.76f, 21.0f, 16.0f, 21.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _scheduleSend = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
