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

/* JADX INFO: compiled from: MarkChatUnread.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_markChatUnread", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MarkChatUnread", "Landroidx/compose/material/icons/Icons$Outlined;", "getMarkChatUnread", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MarkChatUnreadKt {
    private static ImageVector _markChatUnread;

    static {
    }

    public static final ImageVector getMarkChatUnread(Icons.Outlined r19) {
        ImageVector r0 = _markChatUnread;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.MarkChatUnread", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.0f, 6.98f);
        r12.verticalLineTo(16.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.horizontalLineTo(6.0f);
        r12.lineToRelative(-4.0f, 4.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.horizontalLineToRelative(10.1f);
        r12.curveTo(14.04f, 2.32f, 14.0f, 2.66f, 14.0f, 3.0f);
        r12.reflectiveCurveToRelative(0.04f, 0.68f, 0.1f, 1.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineToRelative(12.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.verticalLineTo(7.9f);
        r12.curveTo(20.74f, 7.75f, 21.42f, 7.42f, 22.0f, 6.98f);
        r12.close();
        r12.moveTo(16.0f, 3.0f);
        r12.curveToRelative(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r12.reflectiveCurveToRelative(-1.34f, -3.0f, -3.0f, -3.0f);
        r12.reflectiveCurveTo(16.0f, 1.34f, 16.0f, 3.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _markChatUnread = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
