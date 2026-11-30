package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: SendAndArchive.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_sendAndArchive", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SendAndArchive", "Landroidx/compose/material/icons/Icons$Sharp;", "getSendAndArchive$annotations", "(Landroidx/compose/material/icons/Icons$Sharp;)V", "getSendAndArchive", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SendAndArchiveKt {
    private static ImageVector _sendAndArchive;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Sharp.SendAndArchive", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Sharp.SendAndArchive", imports = {"androidx.compose.material.icons.automirrored.sharp.SendAndArchive"}))
    public static /* synthetic */ void getSendAndArchive$annotations(Icons.Sharp r0) {
    }

    public static final ImageVector getSendAndArchive(Icons.Sharp r28) {
        ImageVector r0 = _sendAndArchive;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.SendAndArchive", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.0f, 10.0f);
        r12.curveToRelative(0.1f, 0.0f, 0.19f, 0.01f, 0.28f, 0.01f);
        r12.lineTo(3.0f, 4.0f);
        r12.verticalLineToRelative(6.0f);
        r12.lineToRelative(8.0f, 2.0f);
        r12.lineToRelative(-8.0f, 2.0f);
        r12.verticalLineToRelative(6.0f);
        r12.lineToRelative(7.0f, -2.95f);
        r12.curveToRelative(0.0f, -0.02f, 0.0f, -0.03f, 0.0f, -0.05f);
        r12.curveTo(10.0f, 13.13f, 13.13f, 10.0f, 17.0f, 10.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(17.0f, 12.0f);
        r2.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r2.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
        r2.reflectiveCurveToRelative(5.0f, -2.24f, 5.0f, -5.0f);
        r2.reflectiveCurveTo(19.76f, 12.0f, 17.0f, 12.0f);
        r2.close();
        r2.moveTo(17.0f, 20.0f);
        r2.lineToRelative(-3.0f, -3.0f);
        r2.horizontalLineToRelative(2.5f);
        r2.verticalLineToRelative(-3.0f);
        r2.horizontalLineToRelative(1.0f);
        r2.verticalLineToRelative(3.0f);
        r2.horizontalLineTo(20.0f);
        r2.lineTo(17.0f, 20.0f);
        r2.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sendAndArchive = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
