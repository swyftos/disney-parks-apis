package androidx.compose.material.icons.rounded;

import androidx.compose.material.icons.Icons;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.unit.Dp;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FactCheck.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_factCheck", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FactCheck", "Landroidx/compose/material/icons/Icons$Rounded;", "getFactCheck$annotations", "(Landroidx/compose/material/icons/Icons$Rounded;)V", "getFactCheck", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FactCheckKt {
    private static ImageVector _factCheck;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Rounded.FactCheck", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Rounded.FactCheck", imports = {"androidx.compose.material.icons.automirrored.rounded.FactCheck"}))
    public static /* synthetic */ void getFactCheck$annotations(Icons.Rounded r0) {
    }

    public static final ImageVector getFactCheck(Icons.Rounded r19) {
        ImageVector r0 = _factCheck;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FactCheck", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = PathFillType.Companion.getEvenOdd-Rg-k1Os();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 3.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 3.0f, 2.0f, 3.9f, 2.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(5.0f);
        r12.curveTo(22.0f, 3.9f, 21.1f, 3.0f, 20.0f, 3.0f);
        r12.close();
        r12.moveTo(9.0f, 17.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(10.0f, 16.55f, 9.55f, 17.0f, 9.0f, 17.0f);
        r12.close();
        r12.moveTo(9.0f, 13.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(10.0f, 12.55f, 9.55f, 13.0f, 9.0f, 13.0f);
        r12.close();
        r12.moveTo(9.0f, 9.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveTo(5.45f, 9.0f, 5.0f, 8.55f, 5.0f, 8.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(10.0f, 8.55f, 9.55f, 9.0f, 9.0f, 9.0f);
        r12.close();
        r12.moveTo(18.7f, 11.12f);
        r12.lineToRelative(-3.17f, 3.17f);
        r12.curveToRelative(-0.39f, 0.39f, -1.03f, 0.39f, -1.42f, 0.0f);
        r12.lineToRelative(-1.41f, -1.42f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.71f, 0.71f);
        r12.lineToRelative(2.47f, -2.47f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.01f, 0.01f);
        r12.curveTo(19.09f, 10.1f, 19.09f, 10.74f, 18.7f, 11.12f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _factCheck = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
