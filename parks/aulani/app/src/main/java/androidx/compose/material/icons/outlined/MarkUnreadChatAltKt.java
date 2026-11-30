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

/* JADX INFO: compiled from: MarkUnreadChatAlt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_markUnreadChatAlt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MarkUnreadChatAlt", "Landroidx/compose/material/icons/Icons$Outlined;", "getMarkUnreadChatAlt", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MarkUnreadChatAltKt {
    private static ImageVector _markUnreadChatAlt;

    static {
    }

    public static final ImageVector getMarkUnreadChatAlt(Icons.Outlined r20) {
        ImageVector r0 = _markUnreadChatAlt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.MarkUnreadChatAlt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 16.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(10.1f);
        r12.curveToRelative(-0.08f, -0.39f, -0.18f, -1.11f, 0.0f, -2.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 2.0f, 2.0f, 2.9f, 2.0f, 4.0f);
        r12.verticalLineToRelative(18.0f);
        r12.lineToRelative(4.0f, -4.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(6.98f);
        r12.curveToRelative(-0.58f, 0.44f, -1.26f, 0.77f, -2.0f, 0.92f);
        r12.verticalLineTo(16.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(19.0f, 3.0f);
        r15.moveToRelative(-3.0f, 0.0f);
        r15.arcToRelative(3.0f, 3.0f, 0.0f, true, true, 6.0f, 0.0f);
        r15.arcToRelative(3.0f, 3.0f, 0.0f, true, true, -6.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(6.0f, 12.0f);
        r2.horizontalLineToRelative(8.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-8.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r19 = StrokeCap.Companion.getButt-KaPHkGw();
        int r110 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r21 = new PathBuilder();
        r21.moveTo(6.0f, 9.0f);
        r21.horizontalLineToRelative(12.0f);
        r21.verticalLineToRelative(2.0f);
        r21.horizontalLineToRelative(-12.0f);
        r21.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r21.getNodes(), r9, "", r18, 1.0f, null, 1.0f, 1.0f, r19, r110, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r22 = VectorKt.getDefaultFillType();
        Brush r23 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r111 = StrokeCap.Companion.getButt-KaPHkGw();
        int r112 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r113 = new PathBuilder();
        r113.moveTo(6.0f, 8.0f);
        r113.horizontalLineToRelative(12.0f);
        r113.verticalLineTo(7.9f);
        r113.curveToRelative(-1.21f, -0.25f, -2.25f, -0.95f, -2.97f, -1.9f);
        r113.horizontalLineTo(6.0f);
        r113.verticalLineTo(8.0f);
        r113.close();
        ImageVector r24 = ImageVector.Builder.addPath-oIyEayM$default(r1, r113.getNodes(), r22, "", r23, 1.0f, null, 1.0f, 1.0f, r111, r112, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _markUnreadChatAlt = r24;
        Intrinsics.checkNotNull(r24);
        return r24;
    }
}
