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

/* JADX INFO: compiled from: Backspace.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_backspace", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Backspace", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getBackspace", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BackspaceKt {
    private static ImageVector _backspace;

    static {
    }

    public static final ImageVector getBackspace(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _backspace;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.Backspace", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.06f, 5.0f);
        r12.lineTo(2.4f, 12.0f);
        r12.lineToRelative(4.67f, 7.0f);
        r12.horizontalLineTo(22.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineTo(7.06f);
        r12.curveToRelative(0.01f, 0.0f, 0.01f, 0.0f, 0.0f, 0.0f);
        r12.close();
        r12.moveTo(9.0f, 8.41f);
        r12.lineTo(10.41f, 7.0f);
        r12.lineTo(14.0f, 10.59f);
        r12.lineTo(17.59f, 7.0f);
        r12.lineTo(19.0f, 8.41f);
        r12.lineTo(15.41f, 12.0f);
        r12.lineTo(19.0f, 15.59f);
        r12.lineTo(17.59f, 17.0f);
        r12.lineTo(14.0f, 13.41f);
        r12.lineTo(10.41f, 17.0f);
        r12.lineTo(9.0f, 15.59f);
        r12.lineTo(12.59f, 12.0f);
        r12.lineTo(9.0f, 8.41f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 0.3f, null, 0.3f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(22.0f, 3.0f);
        r15.lineTo(7.0f, 3.0f);
        r15.curveToRelative(-0.69f, 0.0f, -1.23f, 0.35f, -1.59f, 0.88f);
        r15.lineTo(0.0f, 12.0f);
        r15.lineToRelative(5.41f, 8.11f);
        r15.curveToRelative(0.36f, 0.53f, 0.9f, 0.89f, 1.59f, 0.89f);
        r15.horizontalLineToRelative(15.0f);
        r15.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r15.lineTo(24.0f, 5.0f);
        r15.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r15.close();
        r15.moveTo(22.0f, 19.0f);
        r15.lineTo(7.07f, 19.0f);
        r15.lineTo(2.4f, 12.0f);
        r15.lineToRelative(4.66f, -7.0f);
        r15.lineTo(22.0f, 5.0f);
        r15.verticalLineToRelative(14.0f);
        r15.close();
        r15.moveTo(10.41f, 17.0f);
        r15.lineTo(14.0f, 13.41f);
        r15.lineTo(17.59f, 17.0f);
        r15.lineTo(19.0f, 15.59f);
        r15.lineTo(15.41f, 12.0f);
        r15.lineTo(19.0f, 8.41f);
        r15.lineTo(17.59f, 7.0f);
        r15.lineTo(14.0f, 10.59f);
        r15.lineTo(10.41f, 7.0f);
        r15.lineTo(9.0f, 8.41f);
        r15.lineTo(12.59f, 12.0f);
        r15.lineTo(9.0f, 15.59f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _backspace = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
