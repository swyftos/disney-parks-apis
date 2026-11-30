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

/* JADX INFO: compiled from: Policy.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_policy", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Policy", "Landroidx/compose/material/icons/Icons$Rounded;", "getPolicy", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PolicyKt {
    private static ImageVector _policy;

    static {
    }

    public static final ImageVector getPolicy(Icons.Rounded r20) {
        ImageVector r0 = _policy;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Policy", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 6.3f);
        r12.curveToRelative(0.0f, -0.79f, -0.47f, -1.51f, -1.19f, -1.83f);
        r12.lineToRelative(-7.0f, -3.11f);
        r12.curveToRelative(-0.52f, -0.23f, -1.11f, -0.23f, -1.62f, 0.0f);
        r12.lineToRelative(-7.0f, 3.11f);
        r12.curveTo(3.47f, 4.79f, 3.0f, 5.51f, 3.0f, 6.3f);
        r12.verticalLineTo(11.0f);
        r12.curveToRelative(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        r12.curveToRelative(2.3f, -0.56f, 4.33f, -1.9f, 5.88f, -3.71f);
        r12.lineToRelative(-3.12f, -3.12f);
        r12.curveToRelative(-1.94f, 1.29f, -4.58f, 1.07f, -6.29f, -0.64f);
        r12.curveToRelative(-1.95f, -1.95f, -1.95f, -5.12f, 0.0f, -7.07f);
        r12.curveToRelative(1.95f, -1.95f, 5.12f, -1.95f, 7.07f, 0.0f);
        r12.curveToRelative(1.71f, 1.71f, 1.92f, 4.35f, 0.64f, 6.29f);
        r12.lineToRelative(2.9f, 2.9f);
        r12.curveTo(20.29f, 15.69f, 21.0f, 13.38f, 21.0f, 11.0f);
        r12.verticalLineTo(6.3f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 12.0f);
        r15.moveToRelative(-3.0f, 0.0f);
        r15.arcToRelative(3.0f, 3.0f, 0.0f, true, true, 6.0f, 0.0f);
        r15.arcToRelative(3.0f, 3.0f, 0.0f, true, true, -6.0f, 0.0f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _policy = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
