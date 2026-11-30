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

/* JADX INFO: compiled from: AccountBalance.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_accountBalance", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AccountBalance", "Landroidx/compose/material/icons/Icons$Rounded;", "getAccountBalance", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AccountBalanceKt {
    private static ImageVector _accountBalance;

    static {
    }

    public static final ImageVector getAccountBalance(Icons.Rounded r19) {
        ImageVector r0 = _accountBalance;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AccountBalance", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.0f, 11.5f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.reflectiveCurveTo(7.0f, 16.33f, 7.0f, 15.5f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.reflectiveCurveTo(4.0f, 10.67f, 4.0f, 11.5f);
        r12.close();
        r12.moveTo(10.0f, 11.5f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.reflectiveCurveToRelative(-1.5f, 0.67f, -1.5f, 1.5f);
        r12.close();
        r12.moveTo(3.5f, 22.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.reflectiveCurveToRelative(-0.67f, -1.5f, -1.5f, -1.5f);
        r12.horizontalLineToRelative(-16.0f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        r12.reflectiveCurveTo(2.67f, 22.0f, 3.5f, 22.0f);
        r12.close();
        r12.moveTo(16.0f, 11.5f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.reflectiveCurveToRelative(-1.5f, 0.67f, -1.5f, 1.5f);
        r12.close();
        r12.moveTo(10.57f, 1.49f);
        r12.lineToRelative(-7.9f, 4.16f);
        r12.curveToRelative(-0.41f, 0.21f, -0.67f, 0.64f, -0.67f, 1.1f);
        r12.curveTo(2.0f, 7.44f, 2.56f, 8.0f, 3.25f, 8.0f);
        r12.horizontalLineToRelative(16.51f);
        r12.curveTo(20.44f, 8.0f, 21.0f, 7.44f, 21.0f, 6.75f);
        r12.curveToRelative(0.0f, -0.46f, -0.26f, -0.89f, -0.67f, -1.1f);
        r12.lineToRelative(-7.9f, -4.16f);
        r12.curveToRelative(-0.58f, -0.31f, -1.28f, -0.31f, -1.86f, 0.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _accountBalance = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
