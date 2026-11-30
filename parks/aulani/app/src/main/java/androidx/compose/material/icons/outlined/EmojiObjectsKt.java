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

/* JADX INFO: compiled from: EmojiObjects.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_emojiObjects", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EmojiObjects", "Landroidx/compose/material/icons/Icons$Outlined;", "getEmojiObjects", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EmojiObjectsKt {
    private static ImageVector _emojiObjects;

    static {
    }

    public static final ImageVector getEmojiObjects(Icons.Outlined r19) {
        ImageVector r0 = _emojiObjects;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.EmojiObjects", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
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
        r12.moveTo(14.0f, 17.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(17.0f);
        r12.close();
        r12.moveTo(10.0f, 19.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(10.0f);
        r12.close();
        r12.moveTo(15.31f, 13.74f);
        r12.curveToRelative(-0.09f, 0.08f, -0.16f, 0.18f, -0.24f, 0.26f);
        r12.horizontalLineTo(8.92f);
        r12.curveToRelative(-0.08f, -0.09f, -0.15f, -0.19f, -0.24f, -0.27f);
        r12.curveToRelative(-1.32f, -1.18f, -1.91f, -2.94f, -1.59f, -4.7f);
        r12.curveToRelative(0.36f, -1.94f, 1.96f, -3.55f, 3.89f, -3.93f);
        r12.curveTo(11.32f, 5.03f, 11.66f, 5.0f, 12.0f, 5.0f);
        r12.curveToRelative(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        r12.curveTo(17.0f, 11.43f, 16.39f, 12.79f, 15.31f, 13.74f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(11.5f, 11.0f);
        r2.horizontalLineToRelative(1.0f);
        r2.verticalLineToRelative(3.0f);
        r2.horizontalLineToRelative(-1.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(9.672f, 9.581f);
        r9.lineToRelative(0.707f, -0.707f);
        r9.lineToRelative(2.121f, 2.121f);
        r9.lineToRelative(-0.707f, 0.707f);
        r9.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r20 = new PathBuilder();
        r20.moveTo(12.208f, 11.712f);
        r20.lineToRelative(-0.707f, -0.707f);
        r20.lineToRelative(2.121f, -2.121f);
        r20.lineToRelative(0.707f, 0.707f);
        r20.close();
        ImageVector r21 = ImageVector.Builder.addPath-oIyEayM$default(r1, r20.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _emojiObjects = r21;
        Intrinsics.checkNotNull(r21);
        return r21;
    }
}
