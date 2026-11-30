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

/* JADX INFO: compiled from: SpeakerPhone.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_speakerPhone", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SpeakerPhone", "Landroidx/compose/material/icons/Icons$Outlined;", "getSpeakerPhone", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpeakerPhoneKt {
    private static ImageVector _speakerPhone;

    static {
    }

    public static final ImageVector getSpeakerPhone(Icons.Outlined r19) {
        ImageVector r0 = _speakerPhone;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SpeakerPhone", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.0f, 7.07f);
        r12.lineTo(8.43f, 8.5f);
        r12.curveToRelative(0.91f, -0.91f, 2.18f, -1.48f, 3.57f, -1.48f);
        r12.reflectiveCurveToRelative(2.66f, 0.57f, 3.57f, 1.48f);
        r12.lineTo(17.0f, 7.07f);
        r12.curveTo(15.72f, 5.79f, 13.95f, 5.0f, 12.0f, 5.0f);
        r12.reflectiveCurveToRelative(-3.72f, 0.79f, -5.0f, 2.07f);
        r12.close();
        r12.moveTo(12.0f, 1.0f);
        r12.curveTo(8.98f, 1.0f, 6.24f, 2.23f, 4.25f, 4.21f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.curveTo(7.28f, 4.0f, 9.53f, 3.0f, 12.0f, 3.0f);
        r12.reflectiveCurveToRelative(4.72f, 1.0f, 6.34f, 2.62f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.curveTo(17.76f, 2.23f, 15.02f, 1.0f, 12.0f, 1.0f);
        r12.close();
        r12.moveTo(14.86f, 10.01f);
        r12.lineTo(9.14f, 10.0f);
        r12.curveTo(8.51f, 10.0f, 8.0f, 10.51f, 8.0f, 11.14f);
        r12.verticalLineToRelative(9.71f);
        r12.curveToRelative(0.0f, 0.63f, 0.51f, 1.14f, 1.14f, 1.14f);
        r12.horizontalLineToRelative(5.71f);
        r12.curveToRelative(0.63f, 0.0f, 1.14f, -0.51f, 1.14f, -1.14f);
        r12.verticalLineToRelative(-9.71f);
        r12.curveToRelative(0.01f, -0.63f, -0.5f, -1.13f, -1.13f, -1.13f);
        r12.close();
        r12.moveTo(15.0f, 20.0f);
        r12.lineTo(9.0f, 20.0f);
        r12.verticalLineToRelative(-8.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(8.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _speakerPhone = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
