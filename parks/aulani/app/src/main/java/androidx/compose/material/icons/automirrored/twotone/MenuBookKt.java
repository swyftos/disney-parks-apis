package androidx.compose.material.icons.automirrored.twotone;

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

/* JADX INFO: compiled from: MenuBook.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_menuBook", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MenuBook", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getMenuBook", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MenuBookKt {
    private static ImageVector _menuBook;

    static {
    }

    public static final ImageVector getMenuBook(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _menuBook;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.MenuBook", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 5.0f);
        r12.curveToRelative(-1.11f, -0.35f, -2.33f, -0.5f, -3.5f, -0.5f);
        r12.curveToRelative(-1.95f, 0.0f, -4.05f, 0.4f, -5.5f, 1.5f);
        r12.curveToRelative(-1.45f, -1.1f, -3.55f, -1.5f, -5.5f, -1.5f);
        r12.reflectiveCurveTo(2.45f, 4.9f, 1.0f, 6.0f);
        r12.verticalLineToRelative(14.65f);
        r12.curveToRelative(0.0f, 0.25f, 0.25f, 0.5f, 0.5f, 0.5f);
        r12.curveToRelative(0.1f, 0.0f, 0.15f, -0.05f, 0.25f, -0.05f);
        r12.curveTo(3.1f, 20.45f, 5.05f, 20.0f, 6.5f, 20.0f);
        r12.curveToRelative(1.95f, 0.0f, 4.05f, 0.4f, 5.5f, 1.5f);
        r12.curveToRelative(1.35f, -0.85f, 3.8f, -1.5f, 5.5f, -1.5f);
        r12.curveToRelative(1.65f, 0.0f, 3.35f, 0.3f, 4.75f, 1.05f);
        r12.curveToRelative(0.1f, 0.05f, 0.15f, 0.05f, 0.25f, 0.05f);
        r12.curveToRelative(0.25f, 0.0f, 0.5f, -0.25f, 0.5f, -0.5f);
        r12.verticalLineTo(6.0f);
        r12.curveTo(22.4f, 5.55f, 21.75f, 5.25f, 21.0f, 5.0f);
        r12.close();
        r12.moveTo(3.0f, 18.5f);
        r12.verticalLineTo(7.0f);
        r12.curveToRelative(1.1f, -0.35f, 2.3f, -0.5f, 3.5f, -0.5f);
        r12.curveToRelative(1.34f, 0.0f, 3.13f, 0.41f, 4.5f, 0.99f);
        r12.verticalLineToRelative(11.5f);
        r12.curveTo(9.63f, 18.41f, 7.84f, 18.0f, 6.5f, 18.0f);
        r12.curveTo(5.3f, 18.0f, 4.1f, 18.15f, 3.0f, 18.5f);
        r12.close();
        r12.moveTo(21.0f, 18.5f);
        r12.curveToRelative(-1.1f, -0.35f, -2.3f, -0.5f, -3.5f, -0.5f);
        r12.curveToRelative(-1.34f, 0.0f, -3.13f, 0.41f, -4.5f, 0.99f);
        r12.verticalLineTo(7.49f);
        r12.curveToRelative(1.37f, -0.59f, 3.16f, -0.99f, 4.5f, -0.99f);
        r12.curveToRelative(1.2f, 0.0f, 2.4f, 0.15f, 3.5f, 0.5f);
        r12.verticalLineTo(18.5f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(11.0f, 7.49f);
        r15.curveTo(9.63f, 6.91f, 7.84f, 6.5f, 6.5f, 6.5f);
        r15.curveTo(5.3f, 6.5f, 4.1f, 6.65f, 3.0f, 7.0f);
        r15.verticalLineToRelative(11.5f);
        r15.curveTo(4.1f, 18.15f, 5.3f, 18.0f, 6.5f, 18.0f);
        r15.curveToRelative(1.34f, 0.0f, 3.13f, 0.41f, 4.5f, 0.99f);
        r15.verticalLineTo(7.49f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 0.3f, null, 0.3f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(17.5f, 10.5f);
        r18.curveToRelative(0.88f, 0.0f, 1.73f, 0.09f, 2.5f, 0.26f);
        r18.verticalLineTo(9.24f);
        r18.curveTo(19.21f, 9.09f, 18.36f, 9.0f, 17.5f, 9.0f);
        r18.curveToRelative(-1.28f, 0.0f, -2.46f, 0.16f, -3.5f, 0.47f);
        r18.verticalLineToRelative(1.57f);
        r18.curveTo(14.99f, 10.69f, 16.18f, 10.5f, 17.5f, 10.5f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(17.5f, 13.16f);
        r112.curveToRelative(0.88f, 0.0f, 1.73f, 0.09f, 2.5f, 0.26f);
        r112.verticalLineTo(11.9f);
        r112.curveToRelative(-0.79f, -0.15f, -1.64f, -0.24f, -2.5f, -0.24f);
        r112.curveToRelative(-1.28f, 0.0f, -2.46f, 0.16f, -3.5f, 0.47f);
        r112.verticalLineToRelative(1.57f);
        r112.curveTo(14.99f, 13.36f, 16.18f, 13.16f, 17.5f, 13.16f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(17.5f, 15.83f);
        r115.curveToRelative(0.88f, 0.0f, 1.73f, 0.09f, 2.5f, 0.26f);
        r115.verticalLineToRelative(-1.52f);
        r115.curveToRelative(-0.79f, -0.15f, -1.64f, -0.24f, -2.5f, -0.24f);
        r115.curveToRelative(-1.28f, 0.0f, -2.46f, 0.16f, -3.5f, 0.47f);
        r115.verticalLineToRelative(1.57f);
        r115.curveTo(14.99f, 16.02f, 16.18f, 15.83f, 17.5f, 15.83f);
        r115.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _menuBook = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
