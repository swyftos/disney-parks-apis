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

/* JADX INFO: compiled from: Stream.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_stream", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Stream", "Landroidx/compose/material/icons/Icons$Filled;", "getStream", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StreamKt {
    private static ImageVector _stream;

    static {
    }

    public static final ImageVector getStream(Icons.Filled r20) {
        ImageVector r0 = _stream;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.Stream", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 12.0f);
        r12.moveToRelative(-2.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f);
        r12.arcToRelative(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(4.0f, 12.0f);
        r15.moveToRelative(-2.0f, 0.0f);
        r15.arcToRelative(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f);
        r15.arcToRelative(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(12.0f, 20.0f);
        r18.moveToRelative(-2.0f, 0.0f);
        r18.arcToRelative(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f);
        r18.arcToRelative(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(10.05f, 8.59f);
        r2.lineTo(6.03f, 4.55f);
        r2.horizontalLineToRelative(-0.01f);
        r2.lineToRelative(-0.31f, -0.32f);
        r2.lineToRelative(-1.42f, 1.41f);
        r2.lineToRelative(4.02f, 4.05f);
        r2.lineToRelative(0.01f, -0.01f);
        r2.lineToRelative(0.31f, 0.32f);
        r2.close();
        r2.moveTo(13.943f, 8.617f);
        r2.lineToRelative(4.405f, -4.392f);
        r2.lineTo(19.76f, 5.64f);
        r2.lineToRelative(-4.405f, 4.393f);
        r2.close();
        r2.moveTo(10.01f, 15.36f);
        r2.lineToRelative(-1.42f, -1.41f);
        r2.lineToRelative(-4.03f, 4.01f);
        r2.lineToRelative(-0.32f, 0.33f);
        r2.lineToRelative(1.41f, 1.41f);
        r2.lineToRelative(4.03f, -4.02f);
        r2.close();
        r2.moveTo(19.76f, 18.3f);
        r2.lineToRelative(-3.99f, -4.01f);
        r2.lineToRelative(-0.36f, -0.35f);
        r2.lineTo(14.0f, 15.35f);
        r2.lineToRelative(3.99f, 4.01f);
        r2.lineToRelative(0.35f, 0.35f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r112 = StrokeCap.Companion.getButt-KaPHkGw();
        int r113 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r114 = new PathBuilder();
        r114.moveTo(12.0f, 4.0f);
        r114.moveToRelative(-2.0f, 0.0f);
        r114.arcToRelative(2.0f, 2.0f, 0.0f, true, true, 4.0f, 0.0f);
        r114.arcToRelative(2.0f, 2.0f, 0.0f, true, true, -4.0f, 0.0f);
        ImageVector r23 = ImageVector.Builder.addPath-oIyEayM$default(r1, r114.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r112, r113, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _stream = r23;
        Intrinsics.checkNotNull(r23);
        return r23;
    }
}
