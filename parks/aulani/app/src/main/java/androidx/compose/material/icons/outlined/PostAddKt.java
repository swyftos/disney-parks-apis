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

/* JADX INFO: compiled from: PostAdd.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_postAdd", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PostAdd", "Landroidx/compose/material/icons/Icons$Outlined;", "getPostAdd", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PostAddKt {
    private static ImageVector _postAdd;

    static {
    }

    public static final ImageVector getPostAdd(Icons.Outlined r19) {
        ImageVector r0 = _postAdd;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PostAdd", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.0f, 19.22f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(7.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.9f, 5.0f, 3.0f, 5.9f, 3.0f, 7.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-7.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(19.22f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(19.0f, 2.0f);
        r15.horizontalLineToRelative(-2.0f);
        r15.verticalLineToRelative(3.0f);
        r15.horizontalLineToRelative(-3.0f);
        r15.curveToRelative(0.01f, 0.01f, 0.0f, 2.0f, 0.0f, 2.0f);
        r15.horizontalLineToRelative(3.0f);
        r15.verticalLineToRelative(2.99f);
        r15.curveToRelative(0.01f, 0.01f, 2.0f, 0.0f, 2.0f, 0.0f);
        r15.verticalLineTo(7.0f);
        r15.horizontalLineToRelative(3.0f);
        r15.verticalLineTo(5.0f);
        r15.horizontalLineToRelative(-3.0f);
        r15.verticalLineTo(2.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(7.0f, 9.0f);
        r2.horizontalLineToRelative(8.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-8.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r20 = new PathBuilder();
        r20.moveTo(7.0f, 12.0f);
        r20.lineToRelative(0.0f, 2.0f);
        r20.lineToRelative(8.0f, 0.0f);
        r20.lineToRelative(0.0f, -2.0f);
        r20.lineToRelative(-3.0f, 0.0f);
        r20.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r20.getNodes(), r9, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r112 = StrokeCap.Companion.getButt-KaPHkGw();
        int r113 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r23 = new PathBuilder();
        r23.moveTo(7.0f, 15.0f);
        r23.horizontalLineToRelative(8.0f);
        r23.verticalLineToRelative(2.0f);
        r23.horizontalLineToRelative(-8.0f);
        r23.close();
        ImageVector r24 = ImageVector.Builder.addPath-oIyEayM$default(r1, r23.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r112, r113, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _postAdd = r24;
        Intrinsics.checkNotNull(r24);
        return r24;
    }
}
