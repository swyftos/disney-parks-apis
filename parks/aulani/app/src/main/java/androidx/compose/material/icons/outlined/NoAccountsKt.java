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

/* JADX INFO: compiled from: NoAccounts.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noAccounts", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoAccounts", "Landroidx/compose/material/icons/Icons$Outlined;", "getNoAccounts", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoAccountsKt {
    private static ImageVector _noAccounts;

    static {
    }

    public static final ImageVector getNoAccounts(Icons.Outlined r19) {
        ImageVector r0 = _noAccounts;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.NoAccounts", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.18f, 10.94f);
        r12.curveToRelative(0.2f, -0.44f, 0.32f, -0.92f, 0.32f, -1.44f);
        r12.curveTo(15.5f, 7.57f, 13.93f, 6.0f, 12.0f, 6.0f);
        r12.curveToRelative(-0.52f, 0.0f, -1.0f, 0.12f, -1.44f, 0.32f);
        r12.lineTo(15.18f, 10.94f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 2.0f);
        r15.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r15.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        r15.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r15.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
        r15.close();
        r15.moveTo(4.0f, 12.0f);
        r15.curveToRelative(0.0f, -1.85f, 0.63f, -3.55f, 1.69f, -4.9f);
        r15.lineToRelative(2.86f, 2.86f);
        r15.curveToRelative(0.21f, 1.56f, 1.43f, 2.79f, 2.99f, 2.99f);
        r15.lineToRelative(2.2f, 2.2f);
        r15.curveTo(13.17f, 15.05f, 12.59f, 15.0f, 12.0f, 15.0f);
        r15.curveToRelative(-2.32f, 0.0f, -4.45f, 0.8f, -6.14f, 2.12f);
        r15.curveTo(4.7f, 15.73f, 4.0f, 13.95f, 4.0f, 12.0f);
        r15.close();
        r15.moveTo(12.0f, 20.0f);
        r15.curveToRelative(-1.74f, 0.0f, -3.34f, -0.56f, -4.65f, -1.5f);
        r15.curveTo(8.66f, 17.56f, 10.26f, 17.0f, 12.0f, 17.0f);
        r15.reflectiveCurveToRelative(3.34f, 0.56f, 4.65f, 1.5f);
        r15.curveTo(15.34f, 19.44f, 13.74f, 20.0f, 12.0f, 20.0f);
        r15.close();
        r15.moveTo(18.31f, 16.9f);
        r15.lineTo(7.1f, 5.69f);
        r15.curveTo(8.45f, 4.63f, 10.15f, 4.0f, 12.0f, 4.0f);
        r15.curveToRelative(4.42f, 0.0f, 8.0f, 3.58f, 8.0f, 8.0f);
        r15.curveTo(20.0f, 13.85f, 19.37f, 15.54f, 18.31f, 16.9f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noAccounts = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
