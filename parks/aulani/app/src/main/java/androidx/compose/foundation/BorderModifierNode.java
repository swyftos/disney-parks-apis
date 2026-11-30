package androidx.compose.foundation;

import androidx.compose.ui.draw.CacheDrawModifierNode;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Border.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ,\u0010%\u001a\u00020&*\u00020'2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020,H\u0002JC\u0010-\u001a\u00020&*\u00020'2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010(\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020,H\u0002¢\u0006\u0004\b3\u00104J\f\u00105\u001a\u000206*\u000207H\u0016R\u0014\u0010\u000b\u001a\u00020\fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Landroidx/compose/foundation/BorderModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "widthParameter", "Landroidx/compose/ui/unit/Dp;", "brushParameter", "Landroidx/compose/ui/graphics/Brush;", "shapeParameter", "Landroidx/compose/ui/graphics/Shape;", "<init>", "(FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "shouldAutoInvalidate", "", "getShouldAutoInvalidate", "()Z", "isImportantForBounds", "borderCache", "Landroidx/compose/foundation/BorderCache;", "value", "width", "getWidth-D9Ej5fM", "()F", "setWidth-0680j_4", "(F)V", "F", "brush", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "setBrush", "(Landroidx/compose/ui/graphics/Brush;)V", "shape", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "drawWithCacheModifierNode", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "drawGenericBorder", "Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/draw/CacheDrawScope;", "outline", "Landroidx/compose/ui/graphics/Outline$Generic;", "fillArea", "strokeWidth", "", "drawRoundRectBorder", "Landroidx/compose/ui/graphics/Outline$Rounded;", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "borderSize", "Landroidx/compose/ui/geometry/Size;", "drawRoundRectBorder-JqoCqck", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Outline$Rounded;JJZF)Landroidx/compose/ui/draw/DrawResult;", "applySemantics", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BorderModifierNode extends DelegatingNode implements SemanticsModifierNode {
    public static final int $stable = 8;
    private BorderCache borderCache;
    private Brush brush;
    private final CacheDrawModifierNode drawWithCacheModifierNode;
    private final boolean isImportantForBounds;
    private Shape shape;
    private final boolean shouldAutoInvalidate;
    private float width;

    public static /* synthetic */ Unit $r8$lambda$0jSj_QEAZdix2T1IsxFsenypr08(boolean r0, Brush r1, long r2, float r4, float r5, long r6, long r8, Stroke r10, ContentDrawScope r11) {
        return drawRoundRectBorder_JqoCqck$lambda$10(r0, r1, r2, r4, r5, r6, r8, r10, r11);
    }

    /* JADX INFO: renamed from: $r8$lambda$I9Gq-iOpWQq8yiiPel9bYeemlDw, reason: not valid java name */
    public static /* synthetic */ Unit m366$r8$lambda$I9GqiOpWQq8yiiPel9bYeemlDw(Outline.Generic r0, Brush r1, ContentDrawScope r2) {
        return drawGenericBorder$lambda$1(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$Q6fEZyEcIFdBkPJ-N7zOqV_U4Ys, reason: not valid java name */
    public static /* synthetic */ DrawResult m367$r8$lambda$Q6fEZyEcIFdBkPJN7zOqV_U4Ys(BorderModifierNode r0, CacheDrawScope r1) {
        return drawWithCacheModifierNode$lambda$0(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$bONCAX4dthVqVhknU0Iu-oCKmdM, reason: not valid java name */
    public static /* synthetic */ Unit m368$r8$lambda$bONCAX4dthVqVhknU0IuoCKmdM(Path r0, Brush r1, ContentDrawScope r2) {
        return drawRoundRectBorder_JqoCqck$lambda$11(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$v2sqOSstZY8xYruF2QTSK5pb028(Rect r0, Ref.ObjectRef r1, long r2, ColorFilter r4, ContentDrawScope r5) {
        return drawGenericBorder$lambda$8(r0, r1, r2, r4, r5);
    }

    static {
    }

    public /* synthetic */ BorderModifierNode(float r1, Brush r2, Shape r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public void applySemantics(SemanticsPropertyReceiver r1) {
    }

    private BorderModifierNode(float r1, Brush r2, Shape r3) {
        this.width = r1;
        this.brush = r2;
        this.shape = r3;
        this.drawWithCacheModifierNode = delegate((DelegatableNode) DrawModifierKt.CacheDrawModifierNode(new BorderModifierNode$$ExternalSyntheticLambda4(this)));
    }

    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    public boolean isImportantForBounds() {
        return this.isImportantForBounds;
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m370getWidthD9Ej5fM() {
        return this.width;
    }

    /* JADX INFO: renamed from: setWidth-0680j_4, reason: not valid java name */
    public final void m371setWidth0680j_4(float r2) {
        if (Dp.equals-impl0(this.width, r2) == true) goto L6;
        this.width = r2;
        this.drawWithCacheModifierNode.invalidateDrawCache();
        return;
    }

    public final Brush getBrush() {
        return this.brush;
    }

    public final void setBrush(Brush r2) {
        if (Intrinsics.areEqual(this.brush, r2) == true) goto L6;
        this.brush = r2;
        this.drawWithCacheModifierNode.invalidateDrawCache();
        return;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final void setShape(Shape r2) {
        if (Intrinsics.areEqual(this.shape, r2) == true) goto L6;
        this.shape = r2;
        this.drawWithCacheModifierNode.invalidateDrawCache();
        return;
    }

    private static final DrawResult drawWithCacheModifierNode$lambda$0(BorderModifierNode r15, CacheDrawScope r16) {
        if (r16.toPx-0680j_4(r15.width) < 0.0f) goto L29;
        if (Size.getMinDimension-impl(r16.getSize-NH-jbRc()) <= 0.0f) goto L29;
        if (Dp.equals-impl0(r15.width, Dp.Companion.getHairline-D9Ej5fM()) == false) goto L9;
        float r2 = 1.0f;
    L10:
        float r4 = 2;
        float r5 = Math.min(r2, (float) Math.ceil(Size.getMinDimension-impl(r16.getSize-NH-jbRc()) / r4));
        float r3 = r5 / r4;
        long r6 = Float.floatToRawIntBits(r3);
        long r7 = Offset.constructor-impl((((long) Float.floatToRawIntBits(r3)) & 4294967295L) | (r6 << 32));
        float r8 = Float.intBitsToFloat((int) (r16.getSize-NH-jbRc() >> 32)) - r5;
        float r9 = Float.intBitsToFloat((int) (r16.getSize-NH-jbRc() & 4294967295L)) - r5;
        long r11 = Float.floatToRawIntBits(r8);
        long r10 = Size.constructor-impl((((long) Float.floatToRawIntBits(r9)) & 4294967295L) | (r11 << 32));
        if ((r4 * r5) <= Size.getMinDimension-impl(r16.getSize-NH-jbRc())) goto L13;
        boolean r12 = true;
    L14:
        Outline r13 = r15.shape.createOutline-Pq9zytI(r16.getSize-NH-jbRc(), r16.getLayoutDirection(), (Density) r16);
        if ((r13 instanceof Outline.Generic) == false) goto L19;
        return r15.drawGenericBorder(r16, r15.brush, (Outline.Generic) r13, r12, r5);
    L19:
        if ((r13 instanceof Outline.Rounded) == false) goto L23;
        return r15.m369drawRoundRectBorderJqoCqck(r16, r15.brush, (Outline.Rounded) r13, r7, r10, r12, r5);
    L23:
        if ((r13 instanceof Outline.Rectangle) == false) goto L27;
        return BorderKt.m359access$drawRectBorderNsqcLGU(r16, r15.brush, r7, r10, r12, r5);
    L27:
        throw new NoWhenBranchMatchedException();
    L13:
        r12 = false;
        goto L14
    L9:
        r2 = (float) Math.ceil(r16.toPx-0680j_4(r15.width));
    L29:
        return BorderKt.access$drawContentWithoutBorder(r16);
    }

    private final DrawResult drawGenericBorder(CacheDrawScope r40, final Brush r41, final Outline.Generic r42, boolean r43, float r44) {
        if (r43 == true) goto L5;
        ImageBitmapConfig r5 = null;
        if ((r41 instanceof SolidColor) == false) goto L9;
        int r3 = ImageBitmapConfig.Companion.getAlpha8-_sVssgQ();
        ColorFilter r14 = ColorFilter.Companion.tint-xETnrds$default(ColorFilter.Companion, Color.copy-wmQWz5c$default(((SolidColor) r41).getValue-0d7_KjU(), 1.0f, 0.0f, 0.0f, 0.0f, 14, null), 0, 2, null);
    L10:
        int r8 = r3;
        final Rect r13 = r42.getPath().getBounds();
        if (this.borderCache != null) goto L13;
        this.borderCache = new BorderCache(null, null, null, null, 15, null);
    L13:
        BorderCache r4 = this.borderCache;
        Intrinsics.checkNotNull(r4);
        Path r15 = r4.obtainPath();
        r15.reset();
        Path.addRect$default(r15, r13, null, 2, null);
        r15.op-N5in7k0(r15, r42.getPath(), PathOperation.Companion.getDifference-b3I0S0c());
        Ref.ObjectRef r11 = new Ref.ObjectRef();
        int r6 = (int) Math.ceil(r13.getRight() - r13.getLeft());
        long r9 = ((long) r6) << 32;
        final long r19 = IntSize.constructor-impl((((long) ((int) Math.ceil(r13.getBottom() - r13.getTop()))) & 4294967295L) | r9);
        BorderCache r0 = this.borderCache;
        Intrinsics.checkNotNull(r0);
        ImageBitmap r7 = BorderCache.access$getImageBitmap$p(r0);
        Canvas r10 = BorderCache.access$getCanvas$p(r0);
        if (r7 == null) goto L16;
        ImageBitmapConfig r12 = ImageBitmapConfig.box-impl(r7.getConfig-_sVssgQ());
    L17:
        int r16 = ImageBitmapConfig.Companion.getArgb8888-_sVssgQ();
        boolean r17 = false;
        if (r12 != null) goto L20;
        boolean r18 = false;
    L21:
        if (r18 == true) goto L26;
        if (r7 == null) goto L25;
        r5 = ImageBitmapConfig.box-impl(r7.getConfig-_sVssgQ());
    L25:
        if (ImageBitmapConfig.equals-impl(r8, r5) == true) goto L26;
    L27:
        if (r7 == null) goto L36;
        if (r10 == null) goto L36;
        Ref.ObjectRef r45 = r11;
        if (Float.intBitsToFloat((int) (r40.getSize-NH-jbRc() >> 32)) <= r7.getWidth()) goto L32;
    L37:
        Ref.ObjectRef r20 = r45;
        r7 = ImageBitmapKt.ImageBitmap-x__-hDU$default((int) (r19 >> 32), (int) (r19 & 4294967295L), r8, false, null, 24, null);
        BorderCache.access$setImageBitmap$p(r0, r7);
        r10 = androidx.compose.ui.graphics.CanvasKt.Canvas(r7);
        BorderCache.access$setCanvas$p(r0, r10);
    L38:
        ImageBitmap r110 = r7;
        Canvas r111 = r10;
        CanvasDrawScope r21 = BorderCache.access$getCanvasDrawScope$p(r0);
        if (r21 != null) goto L41;
        r21 = new CanvasDrawScope();
        BorderCache.access$setCanvasDrawScope$p(r0, r21);
    L41:
        CanvasDrawScope r1 = r21;
        long r22 = IntSizeKt.toSize-ozmzZPI(r19);
        LayoutDirection r23 = r40.getLayoutDirection();
        CanvasDrawScope.DrawParams r24 = r1.getDrawParams();
        Density r112 = r24.component1();
        final Ref.ObjectRef r46 = r20;
        LayoutDirection r25 = r24.component2();
        Canvas r26 = r24.component3();
        long r27 = r24.component4-NH-jbRc();
        CanvasDrawScope.DrawParams r28 = r1.getDrawParams();
        r28.setDensity((Density) r40);
        r28.setLayoutDirection(r23);
        r28.setCanvas(r111);
        r28.setSize-uvyYCjk(r22);
        r111.save();
        DrawScope r29 = (DrawScope) r1;
        DrawScope.drawRect-n-J9OG0$default(r29, Color.Companion.getBlack-0d7_KjU(), 0, r22, 0.0f, null, null, BlendMode.Companion.getClear-0nO6VwU(), 58, null);
        float r30 = -r13.getLeft();
        float r31 = -r13.getTop();
        r29.getDrawContext().getTransform().translate(r30, r31);
        final ColorFilter r210 = r14;
        DrawScope r2 = r29;
        float r113 = r31;
        float r114 = r30;
        DrawScope.drawPath-GBMwjPU$default(r2, r42.getPath(), r41, 0.0f, new Stroke(r44 * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);     // Catch: Throwable -> L57
        float r32 = 1;
        float r33 = (Float.intBitsToFloat((int) (r2.getSize-NH-jbRc() >> 32)) + r32) / Float.intBitsToFloat((int) (r2.getSize-NH-jbRc() >> 32));     // Catch: Throwable -> L57
        float r34 = (Float.intBitsToFloat((int) (r2.getSize-NH-jbRc() & 4294967295L)) + r32) / Float.intBitsToFloat((int) (r2.getSize-NH-jbRc() & 4294967295L));     // Catch: Throwable -> L57
        long r35 = r2.getCenter-F1C5BW0();     // Catch: Throwable -> L57
        DrawContext r36 = r2.getDrawContext();     // Catch: Throwable -> L57
        long r37 = r36.getSize-NH-jbRc();     // Catch: Throwable -> L57
        r36.getCanvas().save();     // Catch: Throwable -> L57
        r36.getTransform().scale-0AR0LA0(r33, r34, r35);     // Catch: Throwable -> L53
        long r115 = r37;
        DrawScope.drawPath-GBMwjPU$default(r2, r15, r41, 0.0f, null, null, BlendMode.Companion.getClear-0nO6VwU(), 28, null);     // Catch: Throwable -> L51
        r36.getCanvas().restore();     // Catch: Throwable -> L57
        r36.setSize-uvyYCjk(r115);     // Catch: Throwable -> L57
        r2.getDrawContext().getTransform().translate(-r114, -r113);
        r111.restore();
        CanvasDrawScope.DrawParams r38 = r1.getDrawParams();
        r38.setDensity(r112);
        r38.setLayoutDirection(r25);
        r38.setCanvas(r26);
        r38.setSize-uvyYCjk(r27);
        r110.prepareToDraw();
        r46.element = r110;
        return r40.onDrawWithContent(new BorderModifierNode$$ExternalSyntheticLambda3(r13, r46, r19, r210));
    L51:
        th = th;
        DrawContext r39 = r36;
    L55:
        r39.getCanvas().restore();     // Catch: Throwable -> L57
        r39.setSize-uvyYCjk(r115);     // Catch: Throwable -> L57
        throw th;     // Catch: Throwable -> L57
    L53:
        th = th;
        r39 = r36;
        r115 = r37;
    L57:
        th = th;
    L61:
        r2.getDrawContext().getTransform().translate(-r114, -r113);
        throw th;
    L59:
        th = th;
        r114 = r30;
        r113 = r31;
        r2 = r29;
        goto L61
    L32:
        if (Float.intBitsToFloat((int) (r40.getSize-NH-jbRc() & 4294967295L)) > r7.getHeight()) goto L37;
        if (r17 == false) goto L37;
        r20 = r45;
    L36:
        r45 = r11;
    L26:
        r17 = true;
        goto L27
    L20:
        r18 = ImageBitmapConfig.equals-impl0(r12.unbox-impl(), r16);
        goto L21
    L16:
        r12 = null;
        goto L17
    L9:
        r3 = ImageBitmapConfig.Companion.getArgb8888-_sVssgQ();
        r14 = null;
        goto L10
    L5:
        return r40.onDrawWithContent(new BorderModifierNode$$ExternalSyntheticLambda2(r42, r41));
    }

    private static final Unit drawGenericBorder$lambda$1(Outline.Generic r9, Brush r10, ContentDrawScope r11) {
        r11.drawContent();
        DrawScope.drawPath-GBMwjPU$default((DrawScope) r11, r9.getPath(), r10, 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    private static final Unit drawGenericBorder$lambda$8(Rect r20, Ref.ObjectRef r21, long r22, ColorFilter r24, ContentDrawScope r25) {
        r25.drawContent();
        DrawScope r1 = (DrawScope) r25;
        float r2 = r20.getLeft();
        float r3 = r20.getTop();
        r1.getDrawContext().getTransform().translate(r2, r3);
        DrawScope.drawImage-AZ2fEMs$default(r1, (ImageBitmap) r21.element, 0, r22, 0, 0, 0.0f, null, r24, 0, 0, 890, null);     // Catch: Throwable -> L8
        r1.getDrawContext().getTransform().translate(-r2, -r3);
        return Unit.INSTANCE;
    L8:
        th = th;
        r2 = r2;
        float r5 = r3;
    L12:
        r1.getDrawContext().getTransform().translate(-r2, -r5);
        throw th;
    L10:
        th = th;
        r5 = r3;
        goto L12
    }

    /* JADX INFO: renamed from: drawRoundRectBorder-JqoCqck, reason: not valid java name */
    private final DrawResult m369drawRoundRectBorderJqoCqck(CacheDrawScope r17, final Brush r18, Outline.Rounded r19, final long r20, final long r22, final boolean r24, final float r25) {
        if (RoundRectKt.isSimple(r19.getRoundRect()) == false) goto L7;
        final long r10 = r19.getRoundRect().getTopLeftCornerRadius-kKHJgLs();
        final float r0 = r25 / 2;
        final Stroke r13 = new Stroke(r25, 0.0f, 0, 0, null, 30, null);
        return r17.onDrawWithContent(new BorderModifierNode$$ExternalSyntheticLambda0(r24, r18, r10, r0, r25, r20, r22, r13));
    L7:
        if (this.borderCache != null) goto L9;
        this.borderCache = new BorderCache(null, null, null, null, 15, null);
    L9:
        BorderCache r1 = this.borderCache;
        Intrinsics.checkNotNull(r1);
        final Path r2 = BorderKt.access$createRoundRectPath(r1.obtainPath(), r19.getRoundRect(), r25, r24);
        return r17.onDrawWithContent(new BorderModifierNode$$ExternalSyntheticLambda1(r2, r18));
    }

    private static final Unit drawRoundRectBorder_JqoCqck$lambda$10(boolean r28, Brush r29, long r30, float r32, float r33, long r34, long r36, Stroke r38, ContentDrawScope r39) {
        r39.drawContent();
        if (r28 == false) goto L6;
        DrawScope.drawRoundRect-ZuiqVtQ$default((DrawScope) r39, r29, 0, 0, r30, 0.0f, null, null, 0, 246, null);
    L15:
        return Unit.INSTANCE;
    L6:
        if (Float.intBitsToFloat((int) (r30 >> 32)) >= r32) goto L13;
        DrawScope r14 = (DrawScope) r39;
        float r0 = Float.intBitsToFloat((int) (r39.getSize-NH-jbRc() >> 32)) - r33;
        float r1 = Float.intBitsToFloat((int) (r39.getSize-NH-jbRc() & 4294967295L)) - r33;
        int r2 = ClipOp.Companion.getDifference-rtfAjoo();
        DrawContext r3 = r14.getDrawContext();
        long r4 = r3.getSize-NH-jbRc();
        r3.getCanvas().save();
        r3.getTransform().clipRect-N_I0leg(r33, r33, r0, r1, r2);     // Catch: Throwable -> L10
        DrawScope.drawRoundRect-ZuiqVtQ$default(r14, r29, 0, 0, r30, 0.0f, null, null, 0, 246, null);     // Catch: Throwable -> L10
        r3.getCanvas().restore();
        r3.setSize-uvyYCjk(r4);
    L10:
        th = move-exception;
        r3.getCanvas().restore();
        r3.setSize-uvyYCjk(r4);
        throw th;
    L13:
        DrawScope.drawRoundRect-ZuiqVtQ$default((DrawScope) r39, r29, r34, r36, BorderKt.m360access$shrinkKibmq7A(r30, r32), 0.0f, (DrawStyle) r38, null, 0, 208, null);
        goto L15
    }

    private static final Unit drawRoundRectBorder_JqoCqck$lambda$11(Path r9, Brush r10, ContentDrawScope r11) {
        r11.drawContent();
        DrawScope.drawPath-GBMwjPU$default((DrawScope) r11, r9, r10, 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }
}
