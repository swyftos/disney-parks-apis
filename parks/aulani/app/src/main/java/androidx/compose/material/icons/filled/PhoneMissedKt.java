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

/* JADX INFO: compiled from: PhoneMissed.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_phoneMissed", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PhoneMissed", "Landroidx/compose/material/icons/Icons$Filled;", "getPhoneMissed$annotations", "(Landroidx/compose/material/icons/Icons$Filled;)V", "getPhoneMissed", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PhoneMissedKt {
    private static ImageVector _phoneMissed;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Filled.PhoneMissed", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Filled.PhoneMissed", imports = {"androidx.compose.material.icons.automirrored.filled.PhoneMissed"}))
    public static /* synthetic */ void getPhoneMissed$annotations(Icons.Filled r0) {
    }

    public static final ImageVector getPhoneMissed(Icons.Filled r19) {
        ImageVector r0 = _phoneMissed;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.PhoneMissed", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.5f, 5.5f);
        r12.lineTo(12.0f, 11.0f);
        r12.lineToRelative(7.0f, -7.0f);
        r12.lineToRelative(-1.0f, -1.0f);
        r12.lineToRelative(-6.0f, 6.0f);
        r12.lineToRelative(-4.5f, -4.5f);
        r12.lineTo(11.0f, 4.5f);
        r12.lineTo(11.0f, 3.0f);
        r12.lineTo(5.0f, 3.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.lineTo(6.5f, 5.5f);
        r12.close();
        r12.moveTo(23.71f, 16.67f);
        r12.curveTo(20.66f, 13.78f, 16.54f, 12.0f, 12.0f, 12.0f);
        r12.curveTo(7.46f, 12.0f, 3.34f, 13.78f, 0.29f, 16.67f);
        r12.curveToRelative(-0.18f, 0.18f, -0.29f, 0.43f, -0.29f, 0.71f);
        r12.reflectiveCurveToRelative(0.11f, 0.53f, 0.29f, 0.71f);
        r12.lineToRelative(2.48f, 2.48f);
        r12.curveToRelative(0.18f, 0.18f, 0.43f, 0.29f, 0.71f, 0.29f);
        r12.curveToRelative(0.27f, 0.0f, 0.52f, -0.11f, 0.7f, -0.28f);
        r12.curveToRelative(0.79f, -0.74f, 1.69f, -1.36f, 2.66f, -1.85f);
        r12.curveToRelative(0.33f, -0.16f, 0.56f, -0.5f, 0.56f, -0.9f);
        r12.verticalLineToRelative(-3.1f);
        r12.curveToRelative(1.45f, -0.48f, 3.0f, -0.73f, 4.6f, -0.73f);
        r12.curveToRelative(1.6f, 0.0f, 3.15f, 0.25f, 4.6f, 0.72f);
        r12.verticalLineToRelative(3.1f);
        r12.curveToRelative(0.0f, 0.39f, 0.23f, 0.74f, 0.56f, 0.9f);
        r12.curveToRelative(0.98f, 0.49f, 1.87f, 1.12f, 2.67f, 1.85f);
        r12.curveToRelative(0.18f, 0.18f, 0.43f, 0.28f, 0.7f, 0.28f);
        r12.curveToRelative(0.28f, 0.0f, 0.53f, -0.11f, 0.71f, -0.29f);
        r12.lineToRelative(2.48f, -2.48f);
        r12.curveToRelative(0.18f, -0.18f, 0.29f, -0.43f, 0.29f, -0.71f);
        r12.reflectiveCurveToRelative(-0.12f, -0.52f, -0.3f, -0.7f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _phoneMissed = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
