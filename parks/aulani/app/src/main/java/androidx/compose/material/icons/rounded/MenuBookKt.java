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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuBook.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_menuBook", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MenuBook", "Landroidx/compose/material/icons/Icons$Rounded;", "getMenuBook$annotations", "(Landroidx/compose/material/icons/Icons$Rounded;)V", "getMenuBook", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MenuBookKt {
    private static ImageVector _menuBook;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Rounded.MenuBook", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Rounded.MenuBook", imports = {"androidx.compose.material.icons.automirrored.rounded.MenuBook"}))
    public static /* synthetic */ void getMenuBook$annotations(Icons.Rounded r0) {
    }

    public static final ImageVector getMenuBook(Icons.Rounded r19) {
        ImageVector r0 = _menuBook;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.MenuBook", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.5f, 4.5f);
        r12.curveToRelative(-1.95f, 0.0f, -4.05f, 0.4f, -5.5f, 1.5f);
        r12.curveToRelative(-1.45f, -1.1f, -3.55f, -1.5f, -5.5f, -1.5f);
        r12.curveToRelative(-1.45f, 0.0f, -2.99f, 0.22f, -4.28f, 0.79f);
        r12.curveTo(1.49f, 5.62f, 1.0f, 6.33f, 1.0f, 7.14f);
        r12.lineToRelative(0.0f, 11.28f);
        r12.curveToRelative(0.0f, 1.3f, 1.22f, 2.26f, 2.48f, 1.94f);
        r12.curveTo(4.46f, 20.11f, 5.5f, 20.0f, 6.5f, 20.0f);
        r12.curveToRelative(1.56f, 0.0f, 3.22f, 0.26f, 4.56f, 0.92f);
        r12.curveToRelative(0.6f, 0.3f, 1.28f, 0.3f, 1.87f, 0.0f);
        r12.curveToRelative(1.34f, -0.67f, 3.0f, -0.92f, 4.56f, -0.92f);
        r12.curveToRelative(1.0f, 0.0f, 2.04f, 0.11f, 3.02f, 0.36f);
        r12.curveToRelative(1.26f, 0.33f, 2.48f, -0.63f, 2.48f, -1.94f);
        r12.lineToRelative(0.0f, -11.28f);
        r12.curveToRelative(0.0f, -0.81f, -0.49f, -1.52f, -1.22f, -1.85f);
        r12.curveTo(20.49f, 4.72f, 18.95f, 4.5f, 17.5f, 4.5f);
        r12.close();
        r12.moveTo(21.0f, 17.23f);
        r12.curveToRelative(0.0f, 0.63f, -0.58f, 1.09f, -1.2f, 0.98f);
        r12.curveToRelative(-0.75f, -0.14f, -1.53f, -0.2f, -2.3f, -0.2f);
        r12.curveToRelative(-1.7f, 0.0f, -4.15f, 0.65f, -5.5f, 1.5f);
        r12.verticalLineTo(8.0f);
        r12.curveToRelative(1.35f, -0.85f, 3.8f, -1.5f, 5.5f, -1.5f);
        r12.curveToRelative(0.92f, 0.0f, 1.83f, 0.09f, 2.7f, 0.28f);
        r12.curveToRelative(0.46f, 0.1f, 0.8f, 0.51f, 0.8f, 0.98f);
        r12.verticalLineTo(17.23f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(13.98f, 11.01f);
        r15.curveToRelative(-0.32f, 0.0f, -0.61f, -0.2f, -0.71f, -0.52f);
        r15.curveToRelative(-0.13f, -0.39f, 0.09f, -0.82f, 0.48f, -0.94f);
        r15.curveToRelative(1.54f, -0.5f, 3.53f, -0.66f, 5.36f, -0.45f);
        r15.curveToRelative(0.41f, 0.05f, 0.71f, 0.42f, 0.66f, 0.83f);
        r15.curveToRelative(-0.05f, 0.41f, -0.42f, 0.71f, -0.83f, 0.66f);
        r15.curveToRelative(-1.62f, -0.19f, -3.39f, -0.04f, -4.73f, 0.39f);
        r15.curveTo(14.13f, 10.99f, 14.05f, 11.01f, 13.98f, 11.01f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(13.98f, 13.67f);
        r18.curveToRelative(-0.32f, 0.0f, -0.61f, -0.2f, -0.71f, -0.52f);
        r18.curveToRelative(-0.13f, -0.39f, 0.09f, -0.82f, 0.48f, -0.94f);
        r18.curveToRelative(1.53f, -0.5f, 3.53f, -0.66f, 5.36f, -0.45f);
        r18.curveToRelative(0.41f, 0.05f, 0.71f, 0.42f, 0.66f, 0.83f);
        r18.curveToRelative(-0.05f, 0.41f, -0.42f, 0.71f, -0.83f, 0.66f);
        r18.curveToRelative(-1.62f, -0.19f, -3.39f, -0.04f, -4.73f, 0.39f);
        r18.curveTo(14.13f, 13.66f, 14.05f, 13.67f, 13.98f, 13.67f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(13.98f, 16.33f);
        r112.curveToRelative(-0.32f, 0.0f, -0.61f, -0.2f, -0.71f, -0.52f);
        r112.curveToRelative(-0.13f, -0.39f, 0.09f, -0.82f, 0.48f, -0.94f);
        r112.curveToRelative(1.53f, -0.5f, 3.53f, -0.66f, 5.36f, -0.45f);
        r112.curveToRelative(0.41f, 0.05f, 0.71f, 0.42f, 0.66f, 0.83f);
        r112.curveToRelative(-0.05f, 0.41f, -0.42f, 0.7f, -0.83f, 0.66f);
        r112.curveToRelative(-1.62f, -0.19f, -3.39f, -0.04f, -4.73f, 0.39f);
        r112.curveTo(14.13f, 16.32f, 14.05f, 16.33f, 13.98f, 16.33f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _menuBook = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
