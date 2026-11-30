package androidx.compose.material.icons.outlined;

import androidx.compose.material.icons.Icons;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.unit.Dp;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FactCheck.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_factCheck", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FactCheck", "Landroidx/compose/material/icons/Icons$Outlined;", "getFactCheck$annotations", "(Landroidx/compose/material/icons/Icons$Outlined;)V", "getFactCheck", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FactCheckKt {
    private static ImageVector _factCheck;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Outlined.FactCheck", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Outlined.FactCheck", imports = {"androidx.compose.material.icons.automirrored.outlined.FactCheck"}))
    public static /* synthetic */ void getFactCheck$annotations(Icons.Outlined r0) {
    }

    public static final ImageVector getFactCheck(Icons.Outlined r19) {
        ImageVector r0 = _factCheck;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.FactCheck", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = PathFillType.Companion.getEvenOdd-Rg-k1Os();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 3.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 3.0f, 2.0f, 3.9f, 2.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(5.0f);
        r12.curveTo(22.0f, 3.9f, 21.1f, 3.0f, 20.0f, 3.0f);
        r12.close();
        r12.moveTo(20.0f, 19.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.verticalLineTo(19.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = PathFillType.Companion.getEvenOdd-Rg-k1Os();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(19.41f, 10.42f);
        r2.lineToRelative(-1.42f, -1.42f);
        r2.lineToRelative(-3.17f, 3.17f);
        r2.lineToRelative(-1.41f, -1.42f);
        r2.lineToRelative(-1.41f, 1.41f);
        r2.lineToRelative(2.82f, 2.84f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = PathFillType.Companion.getEvenOdd-Rg-k1Os();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(5.0f, 7.0f);
        r9.horizontalLineToRelative(5.0f);
        r9.verticalLineToRelative(2.0f);
        r9.horizontalLineToRelative(-5.0f);
        r9.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r17 = PathFillType.Companion.getEvenOdd-Rg-k1Os();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r20 = new PathBuilder();
        r20.moveTo(5.0f, 11.0f);
        r20.horizontalLineToRelative(5.0f);
        r20.verticalLineToRelative(2.0f);
        r20.horizontalLineToRelative(-5.0f);
        r20.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r20.getNodes(), r17, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = PathFillType.Companion.getEvenOdd-Rg-k1Os();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r112 = StrokeCap.Companion.getButt-KaPHkGw();
        int r113 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r23 = new PathBuilder();
        r23.moveTo(5.0f, 15.0f);
        r23.horizontalLineToRelative(5.0f);
        r23.verticalLineToRelative(2.0f);
        r23.horizontalLineToRelative(-5.0f);
        r23.close();
        ImageVector r24 = ImageVector.Builder.addPath-oIyEayM$default(r1, r23.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r112, r113, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _factCheck = r24;
        Intrinsics.checkNotNull(r24);
        return r24;
    }
}
