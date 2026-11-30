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

/* JADX INFO: compiled from: AlignHorizontalRight.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_alignHorizontalRight", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AlignHorizontalRight", "Landroidx/compose/material/icons/Icons$Rounded;", "getAlignHorizontalRight$annotations", "(Landroidx/compose/material/icons/Icons$Rounded;)V", "getAlignHorizontalRight", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AlignHorizontalRightKt {
    private static ImageVector _alignHorizontalRight;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Rounded.AlignHorizontalRight", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Rounded.AlignHorizontalRight", imports = {"androidx.compose.material.icons.automirrored.rounded.AlignHorizontalRight"}))
    public static /* synthetic */ void getAlignHorizontalRight$annotations(Icons.Rounded r0) {
    }

    public static final ImageVector getAlignHorizontalRight(Icons.Rounded r19) {
        ImageVector r0 = _alignHorizontalRight;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AlignHorizontalRight", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 2.0f);
        r12.lineTo(21.0f, 2.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(18.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(3.0f);
        r12.curveTo(20.0f, 2.45f, 20.45f, 2.0f, 21.0f, 2.0f);
        r12.close();
        r12.moveTo(3.5f, 10.0f);
        r12.horizontalLineToRelative(13.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(18.0f, 7.67f, 17.33f, 7.0f, 16.5f, 7.0f);
        r12.horizontalLineToRelative(-13.0f);
        r12.curveTo(2.67f, 7.0f, 2.0f, 7.67f, 2.0f, 8.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(2.0f, 9.33f, 2.67f, 10.0f, 3.5f, 10.0f);
        r12.close();
        r12.moveTo(9.5f, 17.0f);
        r12.horizontalLineToRelative(7.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.horizontalLineToRelative(-7.0f);
        r12.curveTo(8.67f, 14.0f, 8.0f, 14.67f, 8.0f, 15.5f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(8.0f, 16.33f, 8.67f, 17.0f, 9.5f, 17.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _alignHorizontalRight = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
