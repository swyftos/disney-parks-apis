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

/* JADX INFO: compiled from: EmojiNature.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_emojiNature", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EmojiNature", "Landroidx/compose/material/icons/Icons$Outlined;", "getEmojiNature", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EmojiNatureKt {
    private static ImageVector _emojiNature;

    static {
    }

    public static final ImageVector getEmojiNature(Icons.Outlined r19) {
        ImageVector r0 = _emojiNature;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.EmojiNature", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.94f, 4.88f);
        r12.curveTo(21.76f, 4.35f, 21.25f, 4.0f, 20.68f, 4.0f);
        r12.curveToRelative(-0.03f, 0.0f, -0.06f, 0.0f, -0.09f, 0.0f);
        r12.horizontalLineTo(19.6f);
        r12.lineToRelative(-0.31f, -0.97f);
        r12.curveTo(19.15f, 2.43f, 18.61f, 2.0f, 18.0f, 2.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.61f, 0.0f, -1.15f, 0.43f, -1.29f, 1.04f);
        r12.lineTo(16.4f, 4.0f);
        r12.horizontalLineToRelative(-0.98f);
        r12.curveToRelative(-0.03f, 0.0f, -0.06f, 0.0f, -0.09f, 0.0f);
        r12.curveToRelative(-0.57f, 0.0f, -1.08f, 0.35f, -1.26f, 0.88f);
        r12.curveToRelative(-0.19f, 0.56f, 0.04f, 1.17f, 0.56f, 1.48f);
        r12.lineToRelative(0.87f, 0.52f);
        r12.lineTo(15.1f, 8.12f);
        r12.curveToRelative(-0.23f, 0.58f, -0.04f, 1.25f, 0.45f, 1.62f);
        r12.curveTo(15.78f, 9.91f, 16.06f, 10.0f, 16.33f, 10.0f);
        r12.curveToRelative(0.31f, 0.0f, 0.61f, -0.11f, 0.86f, -0.32f);
        r12.lineTo(18.0f, 8.98f);
        r12.lineToRelative(0.81f, 0.7f);
        r12.curveTo(19.06f, 9.89f, 19.36f, 10.0f, 19.67f, 10.0f);
        r12.curveToRelative(0.27f, 0.0f, 0.55f, -0.09f, 0.78f, -0.26f);
        r12.curveToRelative(0.5f, -0.37f, 0.68f, -1.04f, 0.45f, -1.62f);
        r12.lineToRelative(-0.39f, -1.24f);
        r12.lineToRelative(0.87f, -0.52f);
        r12.curveTo(21.89f, 6.05f, 22.12f, 5.44f, 21.94f, 4.88f);
        r12.close();
        r12.moveTo(18.0f, 7.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(19.0f, 6.55f, 18.55f, 7.0f, 18.0f, 7.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(13.49f, 10.51f);
        r15.curveToRelative(-0.43f, -0.43f, -0.94f, -0.73f, -1.49f, -0.93f);
        r15.verticalLineTo(8.0f);
        r15.horizontalLineToRelative(-1.0f);
        r15.verticalLineToRelative(1.38f);
        r15.curveToRelative(-0.11f, -0.01f, -0.23f, -0.03f, -0.34f, -0.03f);
        r15.curveToRelative(-1.02f, 0.0f, -2.05f, 0.39f, -2.83f, 1.17f);
        r15.curveToRelative(-0.12f, 0.12f, -0.3f, 0.3f, -0.5f, 0.5f);
        r15.lineTo(6.0f, 10.52f);
        r15.curveToRelative(-1.56f, -0.55f, -3.28f, 0.27f, -3.83f, 1.82f);
        r15.curveToRelative(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        r15.curveToRelative(-0.27f, 0.75f, -0.23f, 1.57f, 0.12f, 2.29f);
        r15.curveToRelative(0.23f, 0.48f, 0.58f, 0.87f, 1.0f, 1.16f);
        r15.curveToRelative(-0.38f, 1.35f, -0.06f, 2.85f, 1.0f, 3.91f);
        r15.curveToRelative(0.78f, 0.78f, 1.8f, 1.17f, 2.83f, 1.17f);
        r15.curveToRelative(0.37f, 0.0f, 0.73f, -0.07f, 1.09f, -0.17f);
        r15.curveToRelative(0.29f, 0.42f, 0.68f, 0.77f, 1.16f, 1.0f);
        r15.curveTo(9.78f, 21.9f, 10.21f, 22.0f, 10.65f, 22.0f);
        r15.curveToRelative(0.34f, 0.0f, 0.68f, -0.06f, 1.01f, -0.17f);
        r15.curveToRelative(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        r15.curveToRelative(1.56f, -0.55f, 2.38f, -2.27f, 1.82f, -3.85f);
        r15.lineToRelative(-0.49f, -1.3f);
        r15.curveToRelative(0.2f, -0.2f, 0.38f, -0.38f, 0.5f, -0.5f);
        r15.curveToRelative(0.87f, -0.87f, 1.24f, -2.04f, 1.14f, -3.17f);
        r15.horizontalLineTo(16.0f);
        r15.verticalLineToRelative(-1.0f);
        r15.horizontalLineToRelative(-1.59f);
        r15.curveTo(14.22f, 11.46f, 13.92f, 10.95f, 13.49f, 10.51f);
        r15.close();
        r15.moveTo(7.58f, 18.82f);
        r15.curveToRelative(-0.15f, 0.04f, -0.3f, 0.06f, -0.46f, 0.06f);
        r15.curveToRelative(-0.53f, 0.0f, -1.04f, -0.21f, -1.41f, -0.59f);
        r15.curveToRelative(-0.38f, -0.38f, -0.59f, -0.88f, -0.59f, -1.41f);
        r15.curveToRelative(0.0f, -0.16f, 0.03f, -0.32f, 0.06f, -0.47f);
        r15.curveToRelative(0.14f, 0.01f, 0.28f, 0.03f, 0.42f, 0.03f);
        r15.curveToRelative(0.85f, 0.0f, 1.68f, -0.2f, 2.44f, -0.48f);
        r15.curveTo(7.72f, 16.85f, 7.5f, 17.83f, 7.58f, 18.82f);
        r15.close();
        r15.moveTo(4.67f, 14.29f);
        r15.curveToRelative(-0.25f, -0.09f, -0.45f, -0.27f, -0.57f, -0.51f);
        r15.reflectiveCurveToRelative(-0.13f, -0.51f, -0.04f, -0.76f);
        r15.curveToRelative(0.19f, -0.52f, 0.76f, -0.79f, 1.26f, -0.61f);
        r15.lineToRelative(3.16f, 1.19f);
        r15.curveTo(7.33f, 14.2f, 5.85f, 14.71f, 4.67f, 14.29f);
        r15.close();
        r15.moveTo(10.99f, 19.94f);
        r15.curveToRelative(-0.25f, 0.09f, -0.52f, 0.08f, -0.76f, -0.04f);
        r15.curveToRelative(-0.24f, -0.11f, -0.42f, -0.32f, -0.51f, -0.57f);
        r15.curveToRelative(-0.42f, -1.18f, 0.09f, -2.65f, 0.7f, -3.8f);
        r15.lineToRelative(1.18f, 3.13f);
        r15.curveTo(11.78f, 19.18f, 11.51f, 19.76f, 10.99f, 19.94f);
        r15.close();
        r15.moveTo(12.2f, 14.6f);
        r15.lineToRelative(-0.61f, -1.61f);
        r15.curveToRelative(0.0f, -0.01f, -0.01f, -0.02f, -0.02f, -0.03f);
        r15.curveToRelative(-0.02f, -0.04f, -0.04f, -0.08f, -0.06f, -0.12f);
        r15.curveToRelative(-0.02f, -0.04f, -0.04f, -0.07f, -0.07f, -0.11f);
        r15.curveToRelative(-0.03f, -0.03f, -0.06f, -0.06f, -0.09f, -0.09f);
        r15.curveToRelative(-0.03f, -0.03f, -0.06f, -0.06f, -0.09f, -0.09f);
        r15.curveToRelative(-0.03f, -0.03f, -0.07f, -0.05f, -0.11f, -0.07f);
        r15.curveToRelative(-0.04f, -0.02f, -0.07f, -0.05f, -0.12f, -0.06f);
        r15.curveToRelative(-0.01f, 0.0f, -0.02f, -0.01f, -0.03f, -0.02f);
        r15.lineTo(9.4f, 11.8f);
        r15.curveToRelative(0.36f, -0.29f, 0.79f, -0.46f, 1.26f, -0.46f);
        r15.curveToRelative(0.53f, 0.0f, 1.04f, 0.21f, 1.41f, 0.59f);
        r15.curveTo(12.8f, 12.66f, 12.84f, 13.81f, 12.2f, 14.6f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _emojiNature = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
