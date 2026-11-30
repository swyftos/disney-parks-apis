package androidx.compose.material.icons.filled;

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

/* JADX INFO: compiled from: Recommend.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_recommend", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Recommend", "Landroidx/compose/material/icons/Icons$Filled;", "getRecommend", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RecommendKt {
    private static ImageVector _recommend;

    static {
    }

    public static final ImageVector getRecommend(Icons.Filled r20) {
        ImageVector r0 = _recommend;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.Recommend", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 2.0f);
        r12.arcToRelative(10.0f, 10.0f, 0.0f, true, false, 10.0f, 10.0f);
        r12.arcTo(10.0f, 10.0f, 0.0f, false, false, 12.0f, 2.0f);
        r12.close();
        r12.moveTo(18.0f, 11.8f);
        r12.arcToRelative(0.9f, 0.9f, 0.0f, false, true, -0.1f, 0.5f);
        r12.lineToRelative(-2.1f, 4.9f);
        r12.arcToRelative(1.34f, 1.34f, 0.0f, false, true, -1.3f, 0.8f);
        r12.lineTo(9.0f, 18.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, false, true, -2.0f, -2.0f);
        r12.verticalLineToRelative(-5.0f);
        r12.arcToRelative(1.28f, 1.28f, 0.0f, false, true, 0.4f, -1.0f);
        r12.lineTo(12.0f, 5.0f);
        r12.lineToRelative(0.69f, 0.69f);
        r12.arcToRelative(1.08f, 1.08f, 0.0f, false, true, 0.3f, 0.7f);
        r12.verticalLineToRelative(0.2f);
        r12.lineTo(12.41f, 10.0f);
        r12.lineTo(17.0f, 10.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, true, 1.0f, 1.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _recommend = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
