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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessibleForward.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_accessibleForward", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AccessibleForward", "Landroidx/compose/material/icons/Icons$Outlined;", "getAccessibleForward$annotations", "(Landroidx/compose/material/icons/Icons$Outlined;)V", "getAccessibleForward", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AccessibleForwardKt {
    private static ImageVector _accessibleForward;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Outlined.AccessibleForward", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Outlined.AccessibleForward", imports = {"androidx.compose.material.icons.automirrored.outlined.AccessibleForward"}))
    public static /* synthetic */ void getAccessibleForward$annotations(Icons.Outlined r0) {
    }

    public static final ImageVector getAccessibleForward(Icons.Outlined r20) {
        ImageVector r0 = _accessibleForward;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AccessibleForward", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 4.54f);
        r12.moveToRelative(-2.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(15.0f, 17.0f);
        r15.horizontalLineToRelative(-2.0f);
        r15.curveToRelative(0.0f, 1.65f, -1.35f, 3.0f, -3.0f, 3.0f);
        r15.reflectiveCurveToRelative(-3.0f, -1.35f, -3.0f, -3.0f);
        r15.reflectiveCurveToRelative(1.35f, -3.0f, 3.0f, -3.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r15.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
        r15.reflectiveCurveToRelative(5.0f, -2.24f, 5.0f, -5.0f);
        r15.close();
        r15.moveTo(18.0f, 13.5f);
        r15.horizontalLineToRelative(-1.86f);
        r15.lineToRelative(1.67f, -3.67f);
        r15.curveTo(18.42f, 8.5f, 17.44f, 7.0f, 15.96f, 7.0f);
        r15.horizontalLineToRelative(-5.2f);
        r15.curveToRelative(-0.81f, 0.0f, -1.54f, 0.47f, -1.87f, 1.2f);
        r15.lineTo(8.22f, 10.0f);
        r15.lineToRelative(1.92f, 0.53f);
        r15.lineToRelative(0.65f, -1.53f);
        r15.lineTo(13.0f, 9.0f);
        r15.lineToRelative(-1.83f, 4.1f);
        r15.curveToRelative(-0.6f, 1.33f, 0.39f, 2.9f, 1.85f, 2.9f);
        r15.lineTo(18.0f, 16.0f);
        r15.verticalLineToRelative(5.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineToRelative(-5.5f);
        r15.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _accessibleForward = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
