package androidx.compose.ui.graphics;

import androidx.core.app.NotificationCompat;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a¿\u0001\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aÕ\u0001\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a,\u0010&\u001a\u00020\u0000*\u00020\u00002\u0017\u0010%\u001a\u0013\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!¢\u0006\u0002\b$H\u0007¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010(\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/ui/e;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/f2;", "transformOrigin", "Landroidx/compose/ui/graphics/x1;", "shape", "", "clip", "Landroidx/compose/ui/graphics/r1;", "renderEffect", "Landroidx/compose/ui/graphics/i0;", "ambientShadowColor", "spotShadowColor", "Landroidx/compose/ui/graphics/s0;", "compositingStrategy", "b", "(Landroidx/compose/ui/e;FFFFFFFFFFJLandroidx/compose/ui/graphics/x1;ZLandroidx/compose/ui/graphics/r1;JJI)Landroidx/compose/ui/e;", "Landroidx/compose/ui/graphics/x;", "blendMode", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "d", "(Landroidx/compose/ui/e;FFFFFFFFFFJLandroidx/compose/ui/graphics/x1;ZLandroidx/compose/ui/graphics/r1;JJIILandroidx/compose/ui/graphics/j0;)Landroidx/compose/ui/e;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;", "f", "(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w0 {
    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, @NotNull Function1<? super x0, Unit> function1) {
        return eVar.then(new BlockGraphicsLayerElement(function1));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replace with graphicsLayer that consumes a blend mode and a color filter", replaceWith = @ReplaceWith(expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, renderEffect, ambientShadowColor, spotShadowColor, compositingStrategy, BlendMode.SrcOver, null)", imports = {"androidx.compose.ui.graphics"}))
    public static final /* synthetic */ androidx.compose.ui.e b(androidx.compose.ui.e eVar, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, long j6, x1 x1Var, boolean z5, r1 r1Var, long j7, long j8, int i6) {
        return d(eVar, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, j6, x1Var, z5, r1Var, j7, j8, i6, x.INSTANCE.B(), null);
    }

    @NotNull
    public static final androidx.compose.ui.e d(@NotNull androidx.compose.ui.e eVar, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, long j6, @NotNull x1 x1Var, boolean z5, @Nullable r1 r1Var, long j7, long j8, int i6, int i7, @Nullable j0 j0Var) {
        return eVar.then(new GraphicsLayerElement(f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, j6, x1Var, z5, r1Var, j7, j8, i6, i7, j0Var, null));
    }

    public static /* synthetic */ androidx.compose.ui.e e(androidx.compose.ui.e eVar, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, long j6, x1 x1Var, boolean z5, r1 r1Var, long j7, long j8, int i6, int i7, j0 j0Var, int i8, Object obj) {
        return d(eVar, (i8 & 1) != 0 ? 1.0f : f6, (i8 & 2) != 0 ? 1.0f : f7, (i8 & 4) == 0 ? f8 : 1.0f, (i8 & 8) != 0 ? 0.0f : f9, (i8 & 16) != 0 ? 0.0f : f10, (i8 & 32) != 0 ? 0.0f : f11, (i8 & 64) != 0 ? 0.0f : f12, (i8 & 128) != 0 ? 0.0f : f13, (i8 & 256) == 0 ? f14 : 0.0f, (i8 & 512) != 0 ? 8.0f : f15, (i8 & 1024) != 0 ? f2.INSTANCE.a() : j6, (i8 & 2048) != 0 ? q1.a() : x1Var, (i8 & NotificationCompat.FLAG_BUBBLE) != 0 ? false : z5, (i8 & 8192) != 0 ? null : r1Var, (i8 & 16384) != 0 ? y0.a() : j7, (32768 & i8) != 0 ? y0.a() : j8, (65536 & i8) != 0 ? s0.INSTANCE.a() : i6, (i8 & 131072) != 0 ? x.INSTANCE.B() : i7, (i8 & 262144) != 0 ? null : j0Var);
    }

    @NotNull
    public static final androidx.compose.ui.e f(@NotNull androidx.compose.ui.e eVar) {
        return androidx.compose.ui.platform.w1.b() ? eVar.then(e(androidx.compose.ui.e.INSTANCE, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524287, null)) : eVar;
    }
}
