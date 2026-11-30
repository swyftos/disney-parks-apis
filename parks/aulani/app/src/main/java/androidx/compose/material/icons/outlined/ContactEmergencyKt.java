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

/* JADX INFO: compiled from: ContactEmergency.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_contactEmergency", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ContactEmergency", "Landroidx/compose/material/icons/Icons$Outlined;", "getContactEmergency", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContactEmergencyKt {
    private static ImageVector _contactEmergency;

    static {
    }

    public static final ImageVector getContactEmergency(Icons.Outlined r19) {
        ImageVector r0 = _contactEmergency;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ContactEmergency", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.0f, 14.0f);
        r12.curveToRelative(1.65f, 0.0f, 3.0f, -1.35f, 3.0f, -3.0f);
        r12.reflectiveCurveToRelative(-1.35f, -3.0f, -3.0f, -3.0f);
        r12.reflectiveCurveToRelative(-3.0f, 1.35f, -3.0f, 3.0f);
        r12.reflectiveCurveTo(7.35f, 14.0f, 9.0f, 14.0f);
        r12.close();
        r12.moveTo(9.0f, 10.0f);
        r12.curveToRelative(0.54f, 0.0f, 1.0f, 0.46f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-0.46f, 1.0f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-1.0f, -0.46f, -1.0f, -1.0f);
        r12.reflectiveCurveTo(8.46f, 10.0f, 9.0f, 10.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(22.0f, 3.0f);
        r15.horizontalLineTo(2.0f);
        r15.curveTo(0.9f, 3.0f, 0.0f, 3.9f, 0.0f, 5.0f);
        r15.verticalLineToRelative(14.0f);
        r15.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r15.horizontalLineToRelative(20.0f);
        r15.curveToRelative(1.1f, 0.0f, 1.99f, -0.9f, 1.99f, -2.0f);
        r15.lineTo(24.0f, 5.0f);
        r15.curveTo(24.0f, 3.9f, 23.1f, 3.0f, 22.0f, 3.0f);
        r15.close();
        r15.moveTo(4.54f, 19.0f);
        r15.curveToRelative(1.1f, -1.22f, 2.69f, -2.0f, 4.46f, -2.0f);
        r15.reflectiveCurveToRelative(3.36f, 0.78f, 4.46f, 2.0f);
        r15.horizontalLineTo(4.54f);
        r15.close();
        r15.moveTo(22.0f, 19.0f);
        r15.horizontalLineToRelative(-6.08f);
        r15.curveToRelative(-1.38f, -2.39f, -3.96f, -4.0f, -6.92f, -4.0f);
        r15.reflectiveCurveToRelative(-5.54f, 1.61f, -6.92f, 4.0f);
        r15.horizontalLineTo(2.0f);
        r15.verticalLineTo(5.0f);
        r15.horizontalLineToRelative(20.0f);
        r15.verticalLineTo(19.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(15.78f, 11.15f);
        r2.lineToRelative(1.47f, -0.85f);
        r2.lineToRelative(0.0f, 1.7f);
        r2.lineToRelative(1.5f, 0.0f);
        r2.lineToRelative(0.0f, -1.7f);
        r2.lineToRelative(1.47f, 0.85f);
        r2.lineToRelative(0.75f, -1.3f);
        r2.lineToRelative(-1.47f, -0.85f);
        r2.lineToRelative(1.47f, -0.85f);
        r2.lineToRelative(-0.75f, -1.3f);
        r2.lineToRelative(-1.47f, 0.85f);
        r2.lineToRelative(0.0f, -1.7f);
        r2.lineToRelative(-1.5f, 0.0f);
        r2.lineToRelative(0.0f, 1.7f);
        r2.lineToRelative(-1.47f, -0.85f);
        r2.lineToRelative(-0.75f, 1.3f);
        r2.lineToRelative(1.47f, 0.85f);
        r2.lineToRelative(-1.47f, 0.85f);
        r2.close();
        ImageVector r9 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _contactEmergency = r9;
        Intrinsics.checkNotNull(r9);
        return r9;
    }
}
