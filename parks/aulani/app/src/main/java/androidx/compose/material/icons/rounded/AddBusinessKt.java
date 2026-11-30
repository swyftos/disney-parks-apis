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

/* JADX INFO: compiled from: AddBusiness.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_addBusiness", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AddBusiness", "Landroidx/compose/material/icons/Icons$Rounded;", "getAddBusiness", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AddBusinessKt {
    private static ImageVector _addBusiness;

    static {
    }

    public static final ImageVector getAddBusiness(Icons.Rounded r19) {
        ImageVector r0 = _addBusiness;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AddBusiness", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.0f, 6.0f);
        r12.horizontalLineToRelative(13.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(3.0f);
        r12.curveTo(2.45f, 4.0f, 2.0f, 4.45f, 2.0f, 5.0f);
        r12.curveTo(2.0f, 5.55f, 2.45f, 6.0f, 3.0f, 6.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(15.0f, 17.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineToRelative(-3.0f);
        r15.horizontalLineToRelative(0.18f);
        r15.curveToRelative(0.63f, 0.0f, 1.1f, -0.58f, 0.98f, -1.2f);
        r15.lineToRelative(-1.0f, -5.0f);
        r15.curveTo(17.07f, 7.34f, 16.66f, 7.0f, 16.18f, 7.0f);
        r15.horizontalLineTo(2.82f);
        r15.curveTo(2.34f, 7.0f, 1.93f, 7.34f, 1.84f, 7.8f);
        r15.lineToRelative(-1.0f, 5.0f);
        r15.curveTo(0.72f, 13.42f, 1.19f, 14.0f, 1.82f, 14.0f);
        r15.horizontalLineTo(2.0f);
        r15.verticalLineToRelative(5.0f);
        r15.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(7.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.verticalLineToRelative(-5.0f);
        r15.horizontalLineToRelative(4.0f);
        r15.verticalLineTo(17.0f);
        r15.close();
        r15.moveTo(9.0f, 18.0f);
        r15.horizontalLineTo(4.0f);
        r15.verticalLineToRelative(-4.0f);
        r15.horizontalLineToRelative(5.0f);
        r15.verticalLineTo(18.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(22.0f, 18.0f);
        r18.horizontalLineToRelative(-2.0f);
        r18.verticalLineToRelative(-2.0f);
        r18.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r18.reflectiveCurveToRelative(-1.0f, 0.45f, -1.0f, 1.0f);
        r18.verticalLineToRelative(2.0f);
        r18.horizontalLineToRelative(-2.0f);
        r18.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r18.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r18.horizontalLineToRelative(2.0f);
        r18.verticalLineToRelative(2.0f);
        r18.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r18.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r18.verticalLineToRelative(-2.0f);
        r18.horizontalLineToRelative(2.0f);
        r18.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r18.curveTo(23.0f, 18.45f, 22.55f, 18.0f, 22.0f, 18.0f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _addBusiness = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
