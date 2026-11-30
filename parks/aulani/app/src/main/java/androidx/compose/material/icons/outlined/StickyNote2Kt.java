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

/* JADX INFO: compiled from: StickyNote2.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_stickyNote2", "Landroidx/compose/ui/graphics/vector/ImageVector;", "StickyNote2", "Landroidx/compose/material/icons/Icons$Outlined;", "getStickyNote2$annotations", "(Landroidx/compose/material/icons/Icons$Outlined;)V", "getStickyNote2", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StickyNote2Kt {
    private static ImageVector _stickyNote2;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Outlined.StickyNote2", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Outlined.StickyNote2", imports = {"androidx.compose.material.icons.automirrored.outlined.StickyNote2"}))
    public static /* synthetic */ void getStickyNote2$annotations(Icons.Outlined r0) {
    }

    public static final ImageVector getStickyNote2(Icons.Outlined r19) {
        ImageVector r0 = _stickyNote2;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.StickyNote2", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 5.0f);
        r12.verticalLineToRelative(9.0f);
        r12.lineToRelative(-5.0f, 0.0f);
        r12.lineToRelative(0.0f, 5.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineTo(19.0f);
        r12.moveTo(19.0f, 3.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.lineToRelative(6.0f, -6.0f);
        r12.verticalLineTo(5.0f);
        r12.curveTo(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        r12.close();
        r12.moveTo(12.0f, 14.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineTo(14.0f);
        r12.close();
        r12.moveTo(17.0f, 10.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineTo(10.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _stickyNote2 = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
