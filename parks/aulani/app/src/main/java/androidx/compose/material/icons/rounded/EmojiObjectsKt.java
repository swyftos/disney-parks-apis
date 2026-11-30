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

/* JADX INFO: compiled from: EmojiObjects.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_emojiObjects", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EmojiObjects", "Landroidx/compose/material/icons/Icons$Rounded;", "getEmojiObjects", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EmojiObjectsKt {
    private static ImageVector _emojiObjects;

    static {
    }

    public static final ImageVector getEmojiObjects(Icons.Rounded r19) {
        ImageVector r0 = _emojiObjects;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.EmojiObjects", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 3.0f);
        r12.curveToRelative(-0.46f, 0.0f, -0.93f, 0.04f, -1.4f, 0.14f);
        r12.curveTo(7.84f, 3.67f, 5.64f, 5.9f, 5.12f, 8.66f);
        r12.curveToRelative(-0.48f, 2.61f, 0.48f, 5.01f, 2.22f, 6.56f);
        r12.curveTo(7.77f, 15.6f, 8.0f, 16.13f, 8.0f, 16.69f);
        r12.verticalLineTo(19.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(0.28f);
        r12.curveToRelative(0.35f, 0.6f, 0.98f, 1.0f, 1.72f, 1.0f);
        r12.reflectiveCurveToRelative(1.38f, -0.4f, 1.72f, -1.0f);
        r12.horizontalLineTo(14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-2.31f);
        r12.curveToRelative(0.0f, -0.55f, 0.22f, -1.09f, 0.64f, -1.46f);
        r12.curveTo(18.09f, 13.95f, 19.0f, 12.08f, 19.0f, 10.0f);
        r12.curveTo(19.0f, 6.13f, 15.87f, 3.0f, 12.0f, 3.0f);
        r12.close();
        r12.moveTo(12.5f, 14.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(-2.59f);
        r12.lineTo(9.67f, 9.59f);
        r12.lineToRelative(0.71f, -0.71f);
        r12.lineTo(12.0f, 10.5f);
        r12.lineToRelative(1.62f, -1.62f);
        r12.lineToRelative(0.71f, 0.71f);
        r12.lineToRelative(-1.83f, 1.83f);
        r12.verticalLineTo(14.0f);
        r12.close();
        r12.moveTo(13.5f, 19.0f);
        r12.curveToRelative(-0.01f, 0.0f, -0.02f, -0.01f, -0.03f, -0.01f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineToRelative(-2.94f);
        r12.verticalLineToRelative(-0.01f);
        r12.curveToRelative(-0.01f, 0.0f, -0.02f, 0.01f, -0.03f, 0.01f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.curveToRelative(0.01f, 0.0f, 0.02f, 0.01f, 0.03f, 0.01f);
        r12.verticalLineTo(18.0f);
        r12.horizontalLineToRelative(2.94f);
        r12.verticalLineToRelative(0.01f);
        r12.curveToRelative(0.01f, 0.0f, 0.02f, -0.01f, 0.03f, -0.01f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(14.0f, 18.78f, 13.78f, 19.0f, 13.5f, 19.0f);
        r12.close();
        r12.moveTo(13.5f, 17.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(3.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.curveTo(14.0f, 16.78f, 13.78f, 17.0f, 13.5f, 17.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _emojiObjects = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
