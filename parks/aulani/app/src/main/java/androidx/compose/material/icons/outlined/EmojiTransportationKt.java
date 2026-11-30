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

/* JADX INFO: compiled from: EmojiTransportation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_emojiTransportation", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EmojiTransportation", "Landroidx/compose/material/icons/Icons$Outlined;", "getEmojiTransportation", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EmojiTransportationKt {
    private static ImageVector _emojiTransportation;

    static {
    }

    public static final ImageVector getEmojiTransportation(Icons.Outlined r19) {
        ImageVector r0 = _emojiTransportation;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.EmojiTransportation", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.57f, 10.66f);
        r12.curveTo(20.43f, 10.26f, 20.05f, 10.0f, 19.6f, 10.0f);
        r12.horizontalLineToRelative(-7.19f);
        r12.curveToRelative(-0.46f, 0.0f, -0.83f, 0.26f, -0.98f, 0.66f);
        r12.lineTo(10.0f, 14.77f);
        r12.lineToRelative(0.01f, 5.51f);
        r12.curveToRelative(0.0f, 0.38f, 0.31f, 0.72f, 0.69f, 0.72f);
        r12.horizontalLineToRelative(0.62f);
        r12.curveTo(11.7f, 21.0f, 12.0f, 20.62f, 12.0f, 20.24f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineToRelative(1.24f);
        r12.curveToRelative(0.0f, 0.38f, 0.31f, 0.76f, 0.69f, 0.76f);
        r12.horizontalLineToRelative(0.61f);
        r12.curveToRelative(0.38f, 0.0f, 0.69f, -0.34f, 0.69f, -0.72f);
        r12.lineTo(22.0f, 18.91f);
        r12.verticalLineToRelative(-4.14f);
        r12.lineTo(20.57f, 10.66f);
        r12.close();
        r12.moveTo(12.41f, 11.0f);
        r12.horizontalLineToRelative(7.19f);
        r12.lineToRelative(1.03f, 3.0f);
        r12.horizontalLineToRelative(-9.25f);
        r12.lineTo(12.41f, 11.0f);
        r12.close();
        r12.moveTo(12.0f, 17.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(12.55f, 17.0f, 12.0f, 17.0f);
        r12.close();
        r12.moveTo(20.0f, 17.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(20.55f, 17.0f, 20.0f, 17.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(14.0f, 9.0f);
        r2.lineToRelative(1.0f, 0.0f);
        r2.lineToRelative(0.0f, -6.0f);
        r2.lineToRelative(-8.0f, 0.0f);
        r2.lineToRelative(0.0f, 5.0f);
        r2.lineToRelative(-5.0f, 0.0f);
        r2.lineToRelative(0.0f, 13.0f);
        r2.lineToRelative(1.0f, 0.0f);
        r2.lineToRelative(0.0f, -12.0f);
        r2.lineToRelative(5.0f, 0.0f);
        r2.lineToRelative(0.0f, -5.0f);
        r2.lineToRelative(6.0f, 0.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(5.0f, 11.0f);
        r9.horizontalLineToRelative(2.0f);
        r9.verticalLineToRelative(2.0f);
        r9.horizontalLineToRelative(-2.0f);
        r9.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r20 = new PathBuilder();
        r20.moveTo(10.0f, 5.0f);
        r20.horizontalLineToRelative(2.0f);
        r20.verticalLineToRelative(2.0f);
        r20.horizontalLineToRelative(-2.0f);
        r20.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r20.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r112 = StrokeCap.Companion.getButt-KaPHkGw();
        int r113 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r23 = new PathBuilder();
        r23.moveTo(5.0f, 15.0f);
        r23.horizontalLineToRelative(2.0f);
        r23.verticalLineToRelative(2.0f);
        r23.horizontalLineToRelative(-2.0f);
        r23.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r23.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r112, r113, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r24 = VectorKt.getDefaultFillType();
        Brush r25 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r114 = StrokeCap.Companion.getButt-KaPHkGw();
        int r115 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r26 = new PathBuilder();
        r26.moveTo(5.0f, 19.0f);
        r26.horizontalLineToRelative(2.0f);
        r26.verticalLineToRelative(2.0f);
        r26.horizontalLineToRelative(-2.0f);
        r26.close();
        ImageVector r27 = ImageVector.Builder.addPath-oIyEayM$default(r1, r26.getNodes(), r24, "", r25, 1.0f, null, 1.0f, 1.0f, r114, r115, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _emojiTransportation = r27;
        Intrinsics.checkNotNull(r27);
        return r27;
    }
}
