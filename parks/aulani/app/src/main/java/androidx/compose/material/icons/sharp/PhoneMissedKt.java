package androidx.compose.material.icons.sharp;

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
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_phoneMissed", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PhoneMissed", "Landroidx/compose/material/icons/Icons$Sharp;", "getPhoneMissed$annotations", "(Landroidx/compose/material/icons/Icons$Sharp;)V", "getPhoneMissed", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PhoneMissedKt {
    private static ImageVector _phoneMissed;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Sharp.PhoneMissed", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Sharp.PhoneMissed", imports = {"androidx.compose.material.icons.automirrored.sharp.PhoneMissed"}))
    public static /* synthetic */ void getPhoneMissed$annotations(Icons.Sharp r0) {
    }

    public static final ImageVector getPhoneMissed(Icons.Sharp r19) {
        ImageVector r0 = _phoneMissed;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.PhoneMissed", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(23.32f, 16.67f);
        r12.curveToRelative(-2.95f, -2.79f, -6.93f, -4.51f, -11.31f, -4.51f);
        r12.curveToRelative(-4.39f, 0.0f, -8.37f, 1.72f, -11.31f, 4.51f);
        r12.lineToRelative(-0.69f, 0.69f);
        r12.lineTo(3.65f, 21.0f);
        r12.lineToRelative(3.93f, -2.72f);
        r12.lineToRelative(-0.01f, -3.49f);
        r12.curveToRelative(1.4f, -0.45f, 2.9f, -0.7f, 4.44f, -0.7f);
        r12.curveToRelative(1.55f, 0.0f, 3.04f, 0.24f, 4.44f, 0.7f);
        r12.lineToRelative(-0.01f, 3.49f);
        r12.lineTo(20.37f, 21.0f);
        r12.lineToRelative(3.64f, -3.64f);
        r12.curveToRelative(0.0f, -0.01f, -0.52f, -0.52f, -0.69f, -0.69f);
        r12.close();
        r12.moveTo(7.0f, 6.43f);
        r12.lineToRelative(4.94f, 4.94f);
        r12.lineToRelative(7.07f, -7.07f);
        r12.lineToRelative(-1.41f, -1.42f);
        r12.lineToRelative(-5.66f, 5.66f);
        r12.lineTo(8.4f, 5.0f);
        r12.horizontalLineTo(11.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _phoneMissed = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
