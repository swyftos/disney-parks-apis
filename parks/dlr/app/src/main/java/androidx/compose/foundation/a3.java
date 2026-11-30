package androidx.compose.foundation;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ#\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J#\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J#\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J+\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010#\u001a\u00020\"*\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Landroidx/compose/foundation/a3;", "Lz2/m;", "Lz2/t;", "Lz2/j;", "pointerInputNode", "Landroidx/compose/foundation/d;", "overscrollEffect", "Landroidx/compose/foundation/p0;", "edgeEffectWrapper", "<init>", "(Lz2/j;Landroidx/compose/foundation/d;Landroidx/compose/foundation/p0;)V", "", "Z2", "()Z", "Y2", "Landroid/widget/EdgeEffect;", "left", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "canvas", "T2", "(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "top", "V2", "right", "U2", "bottom", "S2", "", "rotationDegrees", "edgeEffect", "W2", "(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "Lj2/c;", "", "q", "(Lj2/c;)V", "c", "Landroidx/compose/foundation/d;", "d", "Landroidx/compose/foundation/p0;", "Landroid/graphics/RenderNode;", "e", "Landroid/graphics/RenderNode;", "_renderNode", "X2", "()Landroid/graphics/RenderNode;", "renderNode", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/StretchOverscrollNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1073:1\n1#2:1074\n69#3:1075\n65#3:1078\n69#3:1081\n65#3:1084\n70#4:1076\n60#4:1079\n70#4:1082\n60#4:1085\n22#5:1077\n22#5:1080\n22#5:1083\n22#5:1086\n293#6,27:1087\n120#6,7:1114\n321#6,10:1121\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/StretchOverscrollNode\n*L\n278#1:1075\n295#1:1078\n312#1:1081\n330#1:1084\n278#1:1076\n295#1:1079\n312#1:1082\n330#1:1085\n278#1:1077\n295#1:1080\n312#1:1083\n330#1:1086\n348#1:1087,27\n349#1:1114,7\n348#1:1121,10\n*E\n"})
final class a3 extends z2.m implements z2.t {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d overscrollEffect;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p0 edgeEffectWrapper;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private RenderNode _renderNode;

    public a3(@NotNull z2.j jVar, @NotNull d dVar, @NotNull p0 p0Var) {
        this.overscrollEffect = dVar;
        this.edgeEffectWrapper = p0Var;
        M2(jVar);
    }

    private final boolean S2(EdgeEffect bottom, Canvas canvas) {
        return W2(180.0f, bottom, canvas);
    }

    private final boolean T2(EdgeEffect left, Canvas canvas) {
        return W2(270.0f, left, canvas);
    }

    private final boolean U2(EdgeEffect right, Canvas canvas) {
        return W2(90.0f, right, canvas);
    }

    private final boolean V2(EdgeEffect top, Canvas canvas) {
        return W2(0.0f, top, canvas);
    }

    private final boolean W2(float rotationDegrees, EdgeEffect edgeEffect, Canvas canvas) {
        if (rotationDegrees == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(rotationDegrees);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final RenderNode X2() {
        RenderNode renderNode = this._renderNode;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this._renderNode = renderNode2;
        return renderNode2;
    }

    private final boolean Y2() {
        p0 p0Var = this.edgeEffectWrapper;
        return p0Var.s() || p0Var.t() || p0Var.v() || p0Var.w();
    }

    private final boolean Z2() {
        p0 p0Var = this.edgeEffectWrapper;
        return p0Var.z() || p0Var.A() || p0Var.p() || p0Var.q();
    }

    @Override // z2.t
    public void q(@NotNull j2.c cVar) {
        boolean zT2;
        this.overscrollEffect.m(cVar.b());
        Canvas canvasD = androidx.compose.ui.graphics.c.d(cVar.getDrawContext().d());
        this.overscrollEffect.f().getValue();
        if (h2.k.m(cVar.b())) {
            cVar.O0();
            return;
        }
        if (!canvasD.isHardwareAccelerated()) {
            this.edgeEffectWrapper.f();
            cVar.O0();
            return;
        }
        float fT1 = cVar.T1(d0.b());
        p0 p0Var = this.edgeEffectWrapper;
        boolean zZ2 = Z2();
        boolean zY2 = Y2();
        if (zZ2 && zY2) {
            X2().setPosition(0, 0, canvasD.getWidth(), canvasD.getHeight());
        } else if (zZ2) {
            X2().setPosition(0, 0, canvasD.getWidth() + (MathKt.roundToInt(fT1) * 2), canvasD.getHeight());
        } else {
            if (!zY2) {
                cVar.O0();
                return;
            }
            X2().setPosition(0, 0, canvasD.getWidth(), canvasD.getHeight() + (MathKt.roundToInt(fT1) * 2));
        }
        RecordingCanvas recordingCanvasBeginRecording = X2().beginRecording();
        if (p0Var.t()) {
            EdgeEffect edgeEffectJ = p0Var.j();
            U2(edgeEffectJ, recordingCanvasBeginRecording);
            edgeEffectJ.finish();
        }
        if (p0Var.s()) {
            EdgeEffect edgeEffectI = p0Var.i();
            zT2 = T2(edgeEffectI, recordingCanvasBeginRecording);
            if (p0Var.u()) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.overscrollEffect.e() & 4294967295L));
                n0 n0Var = n0.f4200a;
                n0Var.e(p0Var.j(), n0Var.c(edgeEffectI), 1 - fIntBitsToFloat);
            }
        } else {
            zT2 = false;
        }
        if (p0Var.A()) {
            EdgeEffect edgeEffectN = p0Var.n();
            S2(edgeEffectN, recordingCanvasBeginRecording);
            edgeEffectN.finish();
        }
        if (p0Var.z()) {
            EdgeEffect edgeEffectM = p0Var.m();
            zT2 = V2(edgeEffectM, recordingCanvasBeginRecording) || zT2;
            if (p0Var.B()) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.overscrollEffect.e() >> 32));
                n0 n0Var2 = n0.f4200a;
                n0Var2.e(p0Var.n(), n0Var2.c(edgeEffectM), fIntBitsToFloat2);
            }
        }
        if (p0Var.w()) {
            EdgeEffect edgeEffectL = p0Var.l();
            T2(edgeEffectL, recordingCanvasBeginRecording);
            edgeEffectL.finish();
        }
        if (p0Var.v()) {
            EdgeEffect edgeEffectK = p0Var.k();
            zT2 = U2(edgeEffectK, recordingCanvasBeginRecording) || zT2;
            if (p0Var.x()) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (this.overscrollEffect.e() & 4294967295L));
                n0 n0Var3 = n0.f4200a;
                n0Var3.e(p0Var.l(), n0Var3.c(edgeEffectK), fIntBitsToFloat3);
            }
        }
        if (p0Var.q()) {
            EdgeEffect edgeEffectH = p0Var.h();
            V2(edgeEffectH, recordingCanvasBeginRecording);
            edgeEffectH.finish();
        }
        if (p0Var.p()) {
            EdgeEffect edgeEffectG = p0Var.g();
            boolean z5 = S2(edgeEffectG, recordingCanvasBeginRecording) || zT2;
            if (p0Var.r()) {
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (this.overscrollEffect.e() >> 32));
                n0 n0Var4 = n0.f4200a;
                n0Var4.e(p0Var.h(), n0Var4.c(edgeEffectG), 1 - fIntBitsToFloat4);
            }
            zT2 = z5;
        }
        if (zT2) {
            this.overscrollEffect.g();
        }
        float f6 = zY2 ? 0.0f : fT1;
        if (zZ2) {
            fT1 = 0.0f;
        }
        x3.t layoutDirection = cVar.getLayoutDirection();
        androidx.compose.ui.graphics.c0 c0VarB = androidx.compose.ui.graphics.c.b(recordingCanvasBeginRecording);
        long jB = cVar.b();
        x3.d density = cVar.getDrawContext().getDensity();
        x3.t layoutDirection2 = cVar.getDrawContext().getLayoutDirection();
        androidx.compose.ui.graphics.c0 c0VarD = cVar.getDrawContext().d();
        long jB2 = cVar.getDrawContext().b();
        k2.c graphicsLayer = cVar.getDrawContext().getGraphicsLayer();
        j2.d drawContext = cVar.getDrawContext();
        drawContext.a(cVar);
        drawContext.c(layoutDirection);
        drawContext.i(c0VarB);
        drawContext.e(jB);
        drawContext.g(null);
        c0VarB.u();
        try {
            cVar.getDrawContext().getTransform().d(f6, fT1);
            try {
                cVar.O0();
                float f7 = -f6;
                float f8 = -fT1;
                cVar.getDrawContext().getTransform().d(f7, f8);
                c0VarB.o();
                j2.d drawContext2 = cVar.getDrawContext();
                drawContext2.a(density);
                drawContext2.c(layoutDirection2);
                drawContext2.i(c0VarD);
                drawContext2.e(jB2);
                drawContext2.g(graphicsLayer);
                X2().endRecording();
                int iSave = canvasD.save();
                canvasD.translate(f7, f8);
                canvasD.drawRenderNode(X2());
                canvasD.restoreToCount(iSave);
            } catch (Throwable th) {
                cVar.getDrawContext().getTransform().d(-f6, -fT1);
                throw th;
            }
        } catch (Throwable th2) {
            c0VarB.o();
            j2.d drawContext3 = cVar.getDrawContext();
            drawContext3.a(density);
            drawContext3.c(layoutDirection2);
            drawContext3.i(c0VarD);
            drawContext3.e(jB2);
            drawContext3.g(graphicsLayer);
            throw th2;
        }
    }
}
