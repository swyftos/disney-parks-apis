package androidx.compose.foundation;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0014\u001a\u00020\u0013*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u0013*\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J'\u0010\u0019\u001a\u00020\u0013*\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J'\u0010\u001b\u001a\u00020\u0013*\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J3\u0010!\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010%\u001a\u00020$*\u00020#H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Landroidx/compose/foundation/w0;", "Lz2/m;", "Lz2/t;", "Lz2/j;", "pointerInputNode", "Landroidx/compose/foundation/d;", "overscrollEffect", "Landroidx/compose/foundation/p0;", "edgeEffectWrapper", "Landroidx/compose/foundation/layout/s2;", "glowDrawPadding", "<init>", "(Lz2/j;Landroidx/compose/foundation/d;Landroidx/compose/foundation/p0;Landroidx/compose/foundation/layout/s2;)V", "Lj2/f;", "Landroid/widget/EdgeEffect;", "left", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "canvas", "", "T2", "(Lj2/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "top", "V2", "right", "U2", "bottom", "S2", "", "rotationDegrees", "Lh2/e;", "offset", "edgeEffect", "W2", "(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "Lj2/c;", "", "q", "(Lj2/c;)V", "c", "Landroidx/compose/foundation/d;", "d", "Landroidx/compose/foundation/p0;", "e", "Landroidx/compose/foundation/layout/s2;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/GlowOverscrollNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,1073:1\n61#2:1074\n57#2:1085\n57#2:1092\n61#2:1095\n70#3:1075\n53#3,3:1078\n53#3,3:1082\n60#3:1086\n53#3,3:1089\n60#3:1093\n70#3:1096\n53#3,3:1098\n60#3:1102\n70#3:1105\n22#4:1076\n22#4:1087\n22#4:1094\n22#4:1103\n30#5:1077\n30#5:1081\n30#5:1088\n30#5:1097\n65#6:1101\n69#6:1104\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/GlowOverscrollNode\n*L\n461#1:1074\n481#1:1085\n494#1:1092\n494#1:1095\n461#1:1075\n461#1:1078,3\n471#1:1082,3\n481#1:1086\n483#1:1089,3\n494#1:1093\n494#1:1096\n494#1:1098,3\n511#1:1102\n511#1:1105\n461#1:1076\n481#1:1087\n494#1:1094\n511#1:1103\n461#1:1077\n471#1:1081\n483#1:1088\n494#1:1097\n511#1:1101\n511#1:1104\n*E\n"})
final class w0 extends z2.m implements z2.t {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d overscrollEffect;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p0 edgeEffectWrapper;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.foundation.layout.s2 glowDrawPadding;

    public w0(@NotNull z2.j jVar, @NotNull d dVar, @NotNull p0 p0Var, @NotNull androidx.compose.foundation.layout.s2 s2Var) {
        this.overscrollEffect = dVar;
        this.edgeEffectWrapper = p0Var;
        this.glowDrawPadding = s2Var;
        M2(jVar);
    }

    private final boolean S2(j2.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        float fT1 = fVar.T1(this.glowDrawPadding.getBottom());
        float f6 = -Float.intBitsToFloat((int) (fVar.b() >> 32));
        float f7 = (-Float.intBitsToFloat((int) (fVar.b() & 4294967295L))) + fT1;
        return W2(180.0f, h2.e.e((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L)), edgeEffect, canvas);
    }

    private final boolean T2(j2.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        float f6 = -Float.intBitsToFloat((int) (fVar.b() & 4294967295L));
        float fT1 = fVar.T1(this.glowDrawPadding.c(fVar.getLayoutDirection()));
        return W2(270.0f, h2.e.e((((long) Float.floatToRawIntBits(f6)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fT1)))), edgeEffect, canvas);
    }

    private final boolean U2(j2.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        return W2(90.0f, h2.e.e((((long) Float.floatToRawIntBits((-MathKt.roundToInt(Float.intBitsToFloat((int) (fVar.b() >> 32)))) + fVar.T1(this.glowDrawPadding.b(fVar.getLayoutDirection())))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32)), edgeEffect, canvas);
    }

    private final boolean V2(j2.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        float fT1 = fVar.T1(this.glowDrawPadding.getTop());
        return W2(0.0f, h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fT1)) & 4294967295L)), edgeEffect, canvas);
    }

    private final boolean W2(float rotationDegrees, long offset, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(rotationDegrees);
        canvas.translate(Float.intBitsToFloat((int) (offset >> 32)), Float.intBitsToFloat((int) (offset & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // z2.t
    public void q(@NotNull j2.c cVar) {
        this.overscrollEffect.m(cVar.b());
        if (h2.k.m(cVar.b())) {
            cVar.O0();
            return;
        }
        cVar.O0();
        this.overscrollEffect.f().getValue();
        Canvas canvasD = androidx.compose.ui.graphics.c.d(cVar.getDrawContext().d());
        p0 p0Var = this.edgeEffectWrapper;
        boolean zT2 = p0Var.s() ? T2(cVar, p0Var.i(), canvasD) : false;
        if (p0Var.z()) {
            zT2 = V2(cVar, p0Var.m(), canvasD) || zT2;
        }
        if (p0Var.v()) {
            zT2 = U2(cVar, p0Var.k(), canvasD) || zT2;
        }
        if (p0Var.p()) {
            zT2 = S2(cVar, p0Var.g(), canvasD) || zT2;
        }
        if (zT2) {
            this.overscrollEffect.g();
        }
    }
}
