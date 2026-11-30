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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfflineShare.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_offlineShare", "Landroidx/compose/ui/graphics/vector/ImageVector;", "OfflineShare", "Landroidx/compose/material/icons/Icons$Outlined;", "getOfflineShare$annotations", "(Landroidx/compose/material/icons/Icons$Outlined;)V", "getOfflineShare", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OfflineShareKt {
    private static ImageVector _offlineShare;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Outlined.OfflineShare", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Outlined.OfflineShare", imports = {"androidx.compose.material.icons.automirrored.outlined.OfflineShare"}))
    public static /* synthetic */ void getOfflineShare$annotations(Icons.Outlined r0) {
    }

    public static final ImageVector getOfflineShare(Icons.Outlined r19) {
        ImageVector r0 = _offlineShare;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.OfflineShare", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.0f, 5.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineToRelative(16.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(5.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(18.0f, 1.0f);
        r15.horizontalLineToRelative(-8.0f);
        r15.curveTo(8.9f, 1.0f, 8.0f, 1.9f, 8.0f, 3.0f);
        r15.verticalLineToRelative(14.0f);
        r15.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r15.horizontalLineToRelative(8.0f);
        r15.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r15.verticalLineTo(3.0f);
        r15.curveTo(20.0f, 1.9f, 19.1f, 1.0f, 18.0f, 1.0f);
        r15.close();
        r15.moveTo(18.0f, 17.0f);
        r15.horizontalLineToRelative(-8.0f);
        r15.verticalLineToRelative(-1.0f);
        r15.horizontalLineToRelative(8.0f);
        r15.verticalLineTo(17.0f);
        r15.close();
        r15.moveTo(18.0f, 14.0f);
        r15.horizontalLineToRelative(-8.0f);
        r15.verticalLineTo(6.0f);
        r15.horizontalLineToRelative(8.0f);
        r15.verticalLineTo(14.0f);
        r15.close();
        r15.moveTo(18.0f, 4.0f);
        r15.horizontalLineToRelative(-8.0f);
        r15.verticalLineTo(3.0f);
        r15.horizontalLineToRelative(8.0f);
        r15.verticalLineTo(4.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(12.5f, 10.25f);
        r18.horizontalLineToRelative(1.63f);
        r18.lineToRelative(-0.69f, 0.69f);
        r18.lineTo(14.5f, 12.0f);
        r18.lineTo(17.0f, 9.5f);
        r18.lineTo(14.5f, 7.0f);
        r18.lineToRelative(-1.06f, 1.06f);
        r18.lineToRelative(0.69f, 0.69f);
        r18.horizontalLineTo(12.0f);
        r18.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r18.verticalLineTo(12.0f);
        r18.horizontalLineToRelative(1.5f);
        r18.verticalLineTo(10.25f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _offlineShare = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
