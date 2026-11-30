package androidx.compose.foundation;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\f\u0010\u0010\u001a\u00020\u0011*\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u001c\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001bH\u0002J\u001c\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001bH\u0002J\u001c\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001bH\u0002J\u001c\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001bH\u0002J$\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006&"}, d2 = {"Landroidx/compose/foundation/StretchOverscrollNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "pointerInputNode", "Landroidx/compose/ui/node/DelegatableNode;", "overscrollEffect", "Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "edgeEffectWrapper", "Landroidx/compose/foundation/EdgeEffectWrapper;", "<init>", "(Landroidx/compose/ui/node/DelegatableNode;Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;Landroidx/compose/foundation/EdgeEffectWrapper;)V", "_renderNode", "Landroid/graphics/RenderNode;", "renderNode", "getRenderNode", "()Landroid/graphics/RenderNode;", "draw", "", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "shouldDrawVerticalStretch", "", "shouldDrawHorizontalStretch", "drawLeftStretch", "left", "Landroid/widget/EdgeEffect;", "canvas", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "drawTopStretch", "top", "drawRightStretch", "right", "drawBottomStretch", "bottom", "drawWithRotation", "rotationDegrees", "", "edgeEffect", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class StretchOverscrollNode extends DelegatingNode implements DrawModifierNode {
    private RenderNode _renderNode;
    private final EdgeEffectWrapper edgeEffectWrapper;
    private final AndroidEdgeEffectOverscrollEffect overscrollEffect;

    public StretchOverscrollNode(DelegatableNode r1, AndroidEdgeEffectOverscrollEffect r2, EdgeEffectWrapper r3) {
        this.overscrollEffect = r2;
        this.edgeEffectWrapper = r3;
        delegate(r1);
    }

    private final RenderNode getRenderNode() {
        RenderNode r0 = this._renderNode;
        if (r0 != null) goto L6;
        RenderNode r1 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this._renderNode = r1;
        return r1;
    L6:
        return r0;
    }

    public void draw(ContentDrawScope r20) {
        this.overscrollEffect.m329updateSizeuvyYCjk$foundation_release(r20.getSize-NH-jbRc());
        Canvas r2 = AndroidCanvas_androidKt.getNativeCanvas(r20.getDrawContext().getCanvas());
        this.overscrollEffect.getRedrawSignal$foundation_release().getValue();
        if (Size.isEmpty-impl(r20.getSize-NH-jbRc()) == false) goto L7;
        r20.drawContent();
        return;
    L7:
        if (r2.isHardwareAccelerated() == true) goto L10;
        this.edgeEffectWrapper.finishAll();
        r20.drawContent();
        return;
    L10:
        float r3 = r20.toPx-0680j_4(ClipScrollableContainerKt.getMaxSupportedElevation());
        EdgeEffectWrapper r4 = this.edgeEffectWrapper;
        boolean r5 = shouldDrawVerticalStretch();
        boolean r6 = shouldDrawHorizontalStretch();
        if (r5 == false) goto L14;
        if (r6 == false) goto L14;
        getRenderNode().setPosition(0, 0, r2.getWidth(), r2.getHeight());
    L18:
        RecordingCanvas r8 = getRenderNode().beginRecording();
        if (r4.isLeftNegationStretched() == false) goto L22;
        EdgeEffect r9 = r4.getOrCreateLeftEffectNegation();
        drawRightStretch(r9, r8);
        r9.finish();
    L22:
        if (r4.isLeftAnimating() == false) goto L27;
        EdgeEffect r10 = r4.getOrCreateLeftEffect();
        boolean r13 = drawLeftStretch(r10, r8);
        if (r4.isLeftStretched() == false) goto L29;
        EdgeEffectCompat.INSTANCE.onPullDistanceCompat(r4.getOrCreateLeftEffectNegation(), EdgeEffectCompat.INSTANCE.getDistanceCompat(r10), 1 - Float.intBitsToFloat((int) (this.overscrollEffect.m328displacementF1C5BW0$foundation_release() & 4294967295L)));
    L29:
        if (r4.isTopNegationStretched() == false) goto L32;
        EdgeEffect r7 = r4.getOrCreateTopEffectNegation();
        drawBottomStretch(r7, r8);
        r7.finish();
    L32:
        if (r4.isTopAnimating() == false) goto L43;
        EdgeEffect r11 = r4.getOrCreateTopEffect();
        if (drawTopStretch(r11, r8) == true) goto L38;
        if (r13 == true) goto L38;
        r13 = false;
    L40:
        if (r4.isTopStretched() == false) goto L43;
        EdgeEffectCompat.INSTANCE.onPullDistanceCompat(r4.getOrCreateTopEffectNegation(), EdgeEffectCompat.INSTANCE.getDistanceCompat(r11), Float.intBitsToFloat((int) (this.overscrollEffect.m328displacementF1C5BW0$foundation_release() >> 32)));
    L38:
        r13 = true;
    L43:
        if (r4.isRightNegationStretched() == false) goto L46;
        EdgeEffect r12 = r4.getOrCreateRightEffectNegation();
        drawLeftStretch(r12, r8);
        r12.finish();
    L46:
        if (r4.isRightAnimating() == false) goto L57;
        EdgeEffect r14 = r4.getOrCreateRightEffect();
        if (drawRightStretch(r14, r8) == true) goto L52;
        if (r13 == true) goto L52;
        r13 = false;
    L54:
        if (r4.isRightStretched() == false) goto L57;
        EdgeEffectCompat.INSTANCE.onPullDistanceCompat(r4.getOrCreateRightEffectNegation(), EdgeEffectCompat.INSTANCE.getDistanceCompat(r14), Float.intBitsToFloat((int) (this.overscrollEffect.m328displacementF1C5BW0$foundation_release() & 4294967295L)));
    L52:
        r13 = true;
    L57:
        if (r4.isBottomNegationStretched() == false) goto L60;
        EdgeEffect r15 = r4.getOrCreateBottomEffectNegation();
        drawTopStretch(r15, r8);
        r15.finish();
    L60:
        if (r4.isBottomAnimating() == false) goto L71;
        EdgeEffect r16 = r4.getOrCreateBottomEffect();
        if (drawBottomStretch(r16, r8) == true) goto L66;
        if (r13 == true) goto L66;
        boolean r17 = false;
    L68:
        if (r4.isBottomStretched() == false) goto L70;
        EdgeEffectCompat.INSTANCE.onPullDistanceCompat(r4.getOrCreateBottomEffectNegation(), EdgeEffectCompat.INSTANCE.getDistanceCompat(r16), 1 - Float.intBitsToFloat((int) (this.overscrollEffect.m328displacementF1C5BW0$foundation_release() >> 32)));
    L70:
        r13 = r17;
    L66:
        r17 = true;
    L71:
        if (r13 == false) goto L74;
        this.overscrollEffect.invalidateOverscroll$foundation_release();
    L74:
        if (r6 == false) goto L76;
        float r18 = 0.0f;
    L77:
        if (r5 == false) goto L79;
        r3 = 0.0f;
    L79:
        DrawScope r19 = (DrawScope) r20;
        LayoutDirection r21 = r20.getLayoutDirection();
        androidx.compose.ui.graphics.Canvas r22 = AndroidCanvas_androidKt.Canvas(r8);
        long r23 = r20.getSize-NH-jbRc();
        Density r110 = r19.getDrawContext().getDensity();
        LayoutDirection r111 = r19.getDrawContext().getLayoutDirection();
        androidx.compose.ui.graphics.Canvas r112 = r19.getDrawContext().getCanvas();
        long r113 = r19.getDrawContext().getSize-NH-jbRc();
        GraphicsLayer r114 = r19.getDrawContext().getGraphicsLayer();
        DrawContext r0 = r19.getDrawContext();
        r0.setDensity((Density) r20);
        r0.setLayoutDirection(r21);
        r0.setCanvas(r22);
        r0.setSize-uvyYCjk(r23);
        r0.setGraphicsLayer(null);
        r22.save();
        r19.getDrawContext().getTransform().translate(r18, r3);     // Catch: Throwable -> L88
        r20.drawContent();     // Catch: Throwable -> L85
        float r1 = -r18;
        float r24 = -r3;
        r19.getDrawContext().getTransform().translate(r1, r24);     // Catch: Throwable -> L88
        r22.restore();
        DrawContext r25 = r19.getDrawContext();
        r25.setDensity(r110);
        r25.setLayoutDirection(r111);
        r25.setCanvas(r112);
        r25.setSize-uvyYCjk(r113);
        r25.setGraphicsLayer(r114);
        getRenderNode().endRecording();
        int r26 = r2.save();
        r2.translate(r1, r24);
        r2.drawRenderNode(getRenderNode());
        r2.restoreToCount(r26);
        return;
    L85:
        th = move-exception;
        r19.getDrawContext().getTransform().translate(-r18, -r3);     // Catch: Throwable -> L88
        throw th;     // Catch: Throwable -> L88
    L88:
        th = move-exception;
        r22.restore();
        DrawContext r27 = r19.getDrawContext();
        r27.setDensity(r110);
        r27.setLayoutDirection(r111);
        r27.setCanvas(r112);
        r27.setSize-uvyYCjk(r113);
        r27.setGraphicsLayer(r114);
        throw th;
    L76:
        r18 = r3;
        goto L77
    L27:
        r13 = false;
    L14:
        if (r5 == false) goto L16;
        getRenderNode().setPosition(0, 0, r2.getWidth() + (MathKt.roundToInt(r3) * 2), r2.getHeight());
        goto L18
    L16:
        if (r6 == false) goto L91;
        getRenderNode().setPosition(0, 0, r2.getWidth(), r2.getHeight() + (MathKt.roundToInt(r3) * 2));
        goto L18
    L91:
        r20.drawContent();
    }

    private final boolean shouldDrawVerticalStretch() {
        EdgeEffectWrapper r1 = this.edgeEffectWrapper;
        if (r1.isTopAnimating() == false) goto L5;
        return true;
    L5:
        if (r1.isTopNegationStretched() == false) goto L7;
        return true;
    L7:
        if (r1.isBottomAnimating() == false) goto L9;
        return true;
    L9:
        if (r1.isBottomNegationStretched() == true) goto L17;
        return false;
    L17:
        return true;
    }

    private final boolean shouldDrawHorizontalStretch() {
        EdgeEffectWrapper r1 = this.edgeEffectWrapper;
        if (r1.isLeftAnimating() == false) goto L5;
        return true;
    L5:
        if (r1.isLeftNegationStretched() == false) goto L7;
        return true;
    L7:
        if (r1.isRightAnimating() == false) goto L9;
        return true;
    L9:
        if (r1.isRightNegationStretched() == true) goto L17;
        return false;
    L17:
        return true;
    }

    private final boolean drawLeftStretch(EdgeEffect r2, Canvas r3) {
        return drawWithRotation(270.0f, r2, r3);
    }

    private final boolean drawTopStretch(EdgeEffect r2, Canvas r3) {
        return drawWithRotation(0.0f, r2, r3);
    }

    private final boolean drawRightStretch(EdgeEffect r2, Canvas r3) {
        return drawWithRotation(90.0f, r2, r3);
    }

    private final boolean drawBottomStretch(EdgeEffect r2, Canvas r3) {
        return drawWithRotation(180.0f, r2, r3);
    }

    private final boolean drawWithRotation(float r1, EdgeEffect r2, Canvas r3) {
        if (r1 == 0.0f) goto L5;
        int r0 = r3.save();
        r3.rotate(r1);
        boolean r4 = r2.draw(r3);
        r3.restoreToCount(r0);
        return r4;
    L5:
        return r2.draw(r3);
    }
}
