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

/* JADX INFO: compiled from: Rtt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_rtt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Rtt", "Landroidx/compose/material/icons/Icons$Filled;", "getRtt$annotations", "(Landroidx/compose/material/icons/Icons$Filled;)V", "getRtt", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RttKt {
    private static ImageVector _rtt;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Filled.Rtt", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Filled.Rtt", imports = {"androidx.compose.material.icons.automirrored.filled.Rtt"}))
    public static /* synthetic */ void getRtt$annotations(Icons.Filled r0) {
    }

    public static final ImageVector getRtt(Icons.Filled r18) {
        ImageVector r0 = _rtt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.Rtt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(9.03f, 3.0f);
        r2.lineToRelative(-1.11f, 7.07f);
        r2.horizontalLineToRelative(2.62f);
        r2.lineToRelative(0.7f, -4.5f);
        r2.horizontalLineToRelative(2.58f);
        r2.lineTo(11.8f, 18.43f);
        r2.lineTo(9.47f, 18.43f);
        r2.lineTo(9.06f, 21.0f);
        r2.horizontalLineToRelative(7.27f);
        r2.lineToRelative(0.4f, -2.57f);
        r2.horizontalLineToRelative(-2.35f);
        r2.lineToRelative(2.0f, -12.86f);
        r2.horizontalLineToRelative(2.58f);
        r2.lineToRelative(-0.71f, 4.5f);
        r2.horizontalLineToRelative(2.65f);
        r2.lineTo(22.0f, 3.0f);
        r2.lineTo(9.03f, 3.0f);
        r2.close();
        r2.moveTo(8.0f, 5.0f);
        r2.lineTo(4.0f, 5.0f);
        r2.lineToRelative(-0.31f, 2.0f);
        r2.horizontalLineToRelative(4.0f);
        r2.lineTo(8.0f, 5.0f);
        r2.close();
        r2.moveTo(7.39f, 9.0f);
        r2.horizontalLineToRelative(-4.0f);
        r2.lineToRelative(-0.31f, 2.0f);
        r2.horizontalLineToRelative(4.0f);
        r2.lineToRelative(0.31f, -2.0f);
        r2.close();
        r2.moveTo(8.31f, 17.0f);
        r2.horizontalLineToRelative(-6.0f);
        r2.lineTo(2.0f, 19.0f);
        r2.horizontalLineToRelative(6.0f);
        r2.lineToRelative(0.31f, -2.0f);
        r2.close();
        r2.moveTo(8.93f, 13.0f);
        r2.horizontalLineToRelative(-6.0f);
        r2.lineToRelative(-0.31f, 2.0f);
        r2.horizontalLineToRelative(6.01f);
        r2.lineToRelative(0.3f, -2.0f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _rtt = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
