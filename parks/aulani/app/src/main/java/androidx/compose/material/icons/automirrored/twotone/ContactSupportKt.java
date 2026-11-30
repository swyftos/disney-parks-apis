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

/* JADX INFO: compiled from: ContactSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_contactSupport", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ContactSupport", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getContactSupport", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContactSupportKt {
    private static ImageVector _contactSupport;

    static {
    }

    public static final ImageVector getContactSupport(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _contactSupport;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.ContactSupport", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.5f, 3.0f);
        r12.curveTo(7.36f, 3.0f, 4.0f, 6.36f, 4.0f, 10.5f);
        r12.reflectiveCurveTo(7.36f, 18.0f, 11.5f, 18.0f);
        r12.lineTo(13.0f, 18.0f);
        r12.verticalLineToRelative(2.3f);
        r12.curveToRelative(3.64f, -2.3f, 6.0f, -6.08f, 6.0f, -9.8f);
        r12.curveTo(19.0f, 6.36f, 15.64f, 3.0f, 11.5f, 3.0f);
        r12.close();
        r12.moveTo(12.5f, 16.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.close();
        r12.moveTo(12.5f, 13.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -3.25f, 3.0f, -3.0f, 3.0f, -5.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -2.21f, 1.79f, -4.0f, 4.0f, -4.0f);
        r12.reflectiveCurveToRelative(4.0f, 1.79f, 4.0f, 4.0f);
        r12.curveToRelative(0.0f, 2.5f, -3.0f, 2.75f, -3.0f, 5.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 0.3f, null, 0.3f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(11.5f, 1.0f);
        r15.curveTo(6.26f, 1.0f, 2.0f, 5.26f, 2.0f, 10.5f);
        r15.curveToRelative(0.0f, 5.07f, 3.99f, 9.23f, 9.0f, 9.49f);
        r15.verticalLineToRelative(3.6f);
        r15.lineToRelative(1.43f, -0.69f);
        r15.curveTo(17.56f, 20.43f, 21.0f, 15.45f, 21.0f, 10.5f);
        r15.curveTo(21.0f, 5.26f, 16.74f, 1.0f, 11.5f, 1.0f);
        r15.close();
        r15.moveTo(13.0f, 20.3f);
        r15.lineTo(13.0f, 18.0f);
        r15.horizontalLineToRelative(-1.5f);
        r15.curveTo(7.36f, 18.0f, 4.0f, 14.64f, 4.0f, 10.5f);
        r15.reflectiveCurveTo(7.36f, 3.0f, 11.5f, 3.0f);
        r15.reflectiveCurveTo(19.0f, 6.36f, 19.0f, 10.5f);
        r15.curveToRelative(0.0f, 3.73f, -2.36f, 7.51f, -6.0f, 9.8f);
        r15.close();
        r15.moveTo(10.5f, 14.5f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineToRelative(2.0f);
        r15.horizontalLineToRelative(-2.0f);
        r15.close();
        r15.moveTo(11.5f, 4.0f);
        r15.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r15.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r15.curveToRelative(0.0f, 2.0f, -3.0f, 1.75f, -3.0f, 5.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.curveToRelative(0.0f, -2.25f, 3.0f, -2.5f, 3.0f, -5.0f);
        r15.curveToRelative(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _contactSupport = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
