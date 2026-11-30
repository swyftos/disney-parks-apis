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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmojiEvents.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_emojiEvents", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EmojiEvents", "Landroidx/compose/material/icons/Icons$Rounded;", "getEmojiEvents", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EmojiEventsKt {
    private static ImageVector _emojiEvents;

    static {
    }

    public static final ImageVector getEmojiEvents(Icons.Rounded r19) {
        ImageVector r0 = _emojiEvents;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.EmojiEvents", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 5.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(8.0f);
        r12.curveTo(7.45f, 3.0f, 7.0f, 3.45f, 7.0f, 4.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.9f, 5.0f, 3.0f, 5.9f, 3.0f, 7.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 2.55f, 1.92f, 4.63f, 4.39f, 4.94f);
        r12.curveToRelative(0.63f, 1.5f, 1.98f, 2.63f, 3.61f, 2.96f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineTo(8.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.verticalLineToRelative(-3.1f);
        r12.curveToRelative(1.63f, -0.33f, 2.98f, -1.46f, 3.61f, -2.96f);
        r12.curveTo(19.08f, 12.63f, 21.0f, 10.55f, 21.0f, 8.0f);
        r12.verticalLineTo(7.0f);
        r12.curveTo(21.0f, 5.9f, 20.1f, 5.0f, 19.0f, 5.0f);
        r12.close();
        r12.moveTo(5.0f, 8.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(3.82f);
        r12.curveTo(5.84f, 10.4f, 5.0f, 9.3f, 5.0f, 8.0f);
        r12.close();
        r12.moveTo(19.0f, 8.0f);
        r12.curveToRelative(0.0f, 1.3f, -0.84f, 2.4f, -2.0f, 2.82f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(8.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _emojiEvents = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
