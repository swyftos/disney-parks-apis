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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StarHalf.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_starHalf", "Landroidx/compose/ui/graphics/vector/ImageVector;", "StarHalf", "Landroidx/compose/material/icons/Icons$Rounded;", "getStarHalf$annotations", "(Landroidx/compose/material/icons/Icons$Rounded;)V", "getStarHalf", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StarHalfKt {
    private static ImageVector _starHalf;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Rounded.StarHalf", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Rounded.StarHalf", imports = {"androidx.compose.material.icons.automirrored.rounded.StarHalf"}))
    public static /* synthetic */ void getStarHalf$annotations(Icons.Rounded r0) {
    }

    public static final ImageVector getStarHalf(Icons.Rounded r19) {
        ImageVector r0 = _starHalf;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.StarHalf", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.65f, 9.04f);
        r12.lineToRelative(-4.84f, -0.42f);
        r12.lineToRelative(-1.89f, -4.45f);
        r12.curveToRelative(-0.34f, -0.81f, -1.5f, -0.81f, -1.84f, 0.0f);
        r12.lineTo(9.19f, 8.63f);
        r12.lineToRelative(-4.83f, 0.41f);
        r12.curveToRelative(-0.88f, 0.07f, -1.24f, 1.17f, -0.57f, 1.75f);
        r12.lineToRelative(3.67f, 3.18f);
        r12.lineToRelative(-1.1f, 4.72f);
        r12.curveToRelative(-0.2f, 0.86f, 0.73f, 1.54f, 1.49f, 1.08f);
        r12.lineToRelative(4.15f, -2.5f);
        r12.lineToRelative(4.15f, 2.51f);
        r12.curveToRelative(0.76f, 0.46f, 1.69f, -0.22f, 1.49f, -1.08f);
        r12.lineToRelative(-1.1f, -4.73f);
        r12.lineToRelative(3.67f, -3.18f);
        r12.curveToRelative(0.67f, -0.58f, 0.32f, -1.68f, -0.56f, -1.75f);
        r12.close();
        r12.moveTo(12.0f, 15.4f);
        r12.verticalLineTo(6.1f);
        r12.lineToRelative(1.71f, 4.04f);
        r12.lineToRelative(4.38f, 0.38f);
        r12.lineToRelative(-3.32f, 2.88f);
        r12.lineToRelative(1.0f, 4.28f);
        r12.lineTo(12.0f, 15.4f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _starHalf = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
