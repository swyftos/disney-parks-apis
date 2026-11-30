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
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Border.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ,\u0010\u001e\u001a\u00020\u001f*\u00020 2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002JF\u0010'\u001a\u00020\u001f*\u00020 2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R,\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006/"}, d2 = {"Landroidx/compose/foundation/BorderModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "widthParameter", "Landroidx/compose/ui/unit/Dp;", "brushParameter", "Landroidx/compose/ui/graphics/Brush;", "shapeParameter", "Landroidx/compose/ui/graphics/Shape;", "(FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "borderCache", "Landroidx/compose/foundation/BorderCache;", "value", "brush", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "setBrush", "(Landroidx/compose/ui/graphics/Brush;)V", "drawWithCacheModifierNode", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "shape", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "width", "getWidth-D9Ej5fM", "()F", "setWidth-0680j_4", "(F)V", CoreConstants.Wrapper.Type.FLUTTER, "drawGenericBorder", "Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/draw/CacheDrawScope;", "outline", "Landroidx/compose/ui/graphics/Outline$Generic;", "fillArea", "", "strokeWidth", "", "drawRoundRectBorder", "Landroidx/compose/ui/graphics/Outline$Rounded;", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "borderSize", "Landroidx/compose/ui/geometry/Size;", "drawRoundRectBorder-JqoCqck", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Outline$Rounded;JJZF)Landroidx/compose/ui/draw/DrawResult;", "foundation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Border.kt\nandroidx/compose/foundation/BorderCache\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 11 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,468:1\n56#2,6:469\n30#3:475\n80#4:476\n60#4:489\n70#4:493\n85#4:499\n90#4:501\n60#4:529\n70#4:532\n365#5,11:477\n376#5:491\n377#5,4:494\n381#5,2:502\n379#5,6:504\n387#5,3:511\n392#5,2:523\n394#5:556\n395#5,2:565\n57#6:488\n61#6:492\n57#6:528\n61#6:531\n22#7:490\n22#7:530\n54#8:498\n59#8:500\n1#9:510\n536#10,9:514\n545#10,8:557\n120#11,3:525\n167#11,6:533\n249#11,14:539\n124#11,3:553\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n*L\n240#1:469,6\n240#1:475\n240#1:476\n247#1:489\n247#1:493\n247#1:499\n247#1:501\n262#1:529\n262#1:532\n247#1:477,11\n247#1:491\n247#1:494,4\n247#1:502,2\n247#1:504,6\n247#1:511,3\n247#1:523,2\n247#1:556\n247#1:565,2\n247#1:488\n247#1:492\n262#1:528\n262#1:531\n247#1:490\n262#1:530\n247#1:498\n247#1:500\n247#1:510\n247#1:514,9\n247#1:557,8\n250#1:525,3\n262#1:533,6\n262#1:539,14\n250#1:553,3\n*E\n"})
public final class BorderModifierNode extends DelegatingNode {
    private BorderCache borderCache;
    private Brush brush;
    private final CacheDrawModifierNode drawWithCacheModifierNode;
    private Shape shape;
    private float width;

    public /* synthetic */ BorderModifierNode(float f, Brush brush, Shape shape, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, brush, shape);
    }

    private BorderModifierNode(float f, Brush brush, Shape shape) {
        this.width = f;
        this.brush = brush;
        this.shape = shape;
        this.drawWithCacheModifierNode = (CacheDrawModifierNode) delegate(DrawModifierKt.CacheDrawModifierNode(new Function1<CacheDrawScope, DrawResult>() { // from class: androidx.compose.foundation.BorderModifierNode$drawWithCacheModifierNode$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final DrawResult invoke(CacheDrawScope cacheDrawScope) {
                if (cacheDrawScope.mo206toPx0680j_4(this.this$0.getWidth()) < 0.0f || Size.m1165getMinDimensionimpl(cacheDrawScope.m1051getSizeNHjbRc()) <= 0.0f) {
                    return BorderKt.drawContentWithoutBorder(cacheDrawScope);
                }
                float f2 = 2;
                float fMin = Math.min(Dp.m2447equalsimpl0(this.this$0.getWidth(), Dp.INSTANCE.m2452getHairlineD9Ej5fM()) ? 1.0f : (float) Math.ceil(cacheDrawScope.mo206toPx0680j_4(this.this$0.getWidth())), (float) Math.ceil(Size.m1165getMinDimensionimpl(cacheDrawScope.m1051getSizeNHjbRc()) / f2));
                float f3 = fMin / f2;
                long jM1127constructorimpl = Offset.m1127constructorimpl((((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (((long) Float.floatToRawIntBits(f3)) << 32));
                long jM1161constructorimpl = Size.m1161constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cacheDrawScope.m1051getSizeNHjbRc() & 4294967295L)) - fMin)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cacheDrawScope.m1051getSizeNHjbRc() >> 32)) - fMin)) << 32));
                boolean z = f2 * fMin > Size.m1165getMinDimensionimpl(cacheDrawScope.m1051getSizeNHjbRc());
                Outline outlineMo123createOutlinePq9zytI = this.this$0.getShape().mo123createOutlinePq9zytI(cacheDrawScope.m1051getSizeNHjbRc(), cacheDrawScope.getLayoutDirection(), cacheDrawScope);
                if (outlineMo123createOutlinePq9zytI instanceof Outline.Generic) {
                    BorderModifierNode borderModifierNode = this.this$0;
                    return borderModifierNode.drawGenericBorder(cacheDrawScope, borderModifierNode.getBrush(), (Outline.Generic) outlineMo123createOutlinePq9zytI, z, fMin);
                }
                if (outlineMo123createOutlinePq9zytI instanceof Outline.Rounded) {
                    BorderModifierNode borderModifierNode2 = this.this$0;
                    return borderModifierNode2.m96drawRoundRectBorderJqoCqck(cacheDrawScope, borderModifierNode2.getBrush(), (Outline.Rounded) outlineMo123createOutlinePq9zytI, jM1127constructorimpl, jM1161constructorimpl, z, fMin);
                }
                if (outlineMo123createOutlinePq9zytI instanceof Outline.Rectangle) {
                    return BorderKt.m93drawRectBorderNsqcLGU(cacheDrawScope, this.this$0.getBrush(), jM1127constructorimpl, jM1161constructorimpl, z, fMin);
                }
                throw new NoWhenBranchMatchedException();
            }
        }));
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name and from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: setWidth-0680j_4, reason: not valid java name */
    public final void m98setWidth0680j_4(float f) {
        if (Dp.m2447equalsimpl0(this.width, f)) {
            return;
        }
        this.width = f;
        this.drawWithCacheModifierNode.invalidateDrawCache();
    }

    public final Brush getBrush() {
        return this.brush;
    }

    public final void setBrush(Brush brush) {
        if (Intrinsics.areEqual(this.brush, brush)) {
            return;
        }
        this.brush = brush;
        this.drawWithCacheModifierNode.invalidateDrawCache();
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final void setShape(Shape shape) {
        if (Intrinsics.areEqual(this.shape, shape)) {
            return;
        }
        this.shape = shape;
        this.drawWithCacheModifierNode.invalidateDrawCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:42:0x0154  */
    /* JADX WARN: Type inference failed for: r11v2, types: [T, androidx.compose.ui.graphics.ImageBitmap] */
    public final DrawResult drawGenericBorder(CacheDrawScope cacheDrawScope, final Brush brush, final Outline.Generic generic, boolean z, float f) throws Throwable {
        int iM1317getArgb8888_sVssgQ;
        ColorFilter colorFilterM1283tintxETnrds$default;
        boolean z2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        CanvasDrawScope canvasDrawScope;
        CanvasDrawScope canvasDrawScope2;
        float f2;
        float f3;
        float f4;
        float f5;
        CanvasDrawScope canvasDrawScope3;
        DrawContext drawContext;
        long jMo1455getSizeNHjbRc;
        DrawContext drawContext2;
        long j;
        if (z) {
            return cacheDrawScope.onDrawWithContent(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode.drawGenericBorder.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                    invoke2(contentDrawScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ContentDrawScope contentDrawScope) {
                    contentDrawScope.drawContent();
                    DrawScope.m1469drawPathGBMwjPU$default(contentDrawScope, generic.getPath(), brush, 0.0f, null, null, 0, 60, null);
                }
            });
        }
        if (brush instanceof SolidColor) {
            iM1317getArgb8888_sVssgQ = ImageBitmapConfig.INSTANCE.m1316getAlpha8_sVssgQ();
            colorFilterM1283tintxETnrds$default = ColorFilter.Companion.m1283tintxETnrds$default(ColorFilter.INSTANCE, Color.m1262copywmQWz5c$default(((SolidColor) brush).getValue(), 1.0f, 0.0f, 0.0f, 0.0f, 14, null), 0, 2, null);
        } else {
            iM1317getArgb8888_sVssgQ = ImageBitmapConfig.INSTANCE.m1317getArgb8888_sVssgQ();
            colorFilterM1283tintxETnrds$default = null;
        }
        int i = iM1317getArgb8888_sVssgQ;
        final Rect bounds = generic.getPath().getBounds();
        if (this.borderCache == null) {
            this.borderCache = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = this.borderCache;
        Intrinsics.checkNotNull(borderCache);
        Path pathObtainPath = borderCache.obtainPath();
        pathObtainPath.reset();
        Path.addRect$default(pathObtainPath, bounds, null, 2, null);
        pathObtainPath.mo1209opN5in7k0(pathObtainPath, generic.getPath(), PathOperation.INSTANCE.m1356getDifferenceb3I0S0c());
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final long jM2495constructorimpl = IntSize.m2495constructorimpl((((long) ((int) Math.ceil(bounds.getBottom() - bounds.getTop()))) & 4294967295L) | (((long) ((int) Math.ceil(bounds.getRight() - bounds.getLeft()))) << 32));
        BorderCache borderCache2 = this.borderCache;
        Intrinsics.checkNotNull(borderCache2);
        ImageBitmap imageBitmapM1322ImageBitmapx__hDU$default = borderCache2.imageBitmap;
        Canvas Canvas = borderCache2.canvas;
        ImageBitmapConfig imageBitmapConfigM1309boximpl = imageBitmapM1322ImageBitmapx__hDU$default != null ? ImageBitmapConfig.m1309boximpl(imageBitmapM1322ImageBitmapx__hDU$default.mo1185getConfig_sVssgQ()) : null;
        if (!(imageBitmapConfigM1309boximpl == null ? false : ImageBitmapConfig.m1312equalsimpl0(imageBitmapConfigM1309boximpl.getValue(), ImageBitmapConfig.INSTANCE.m1317getArgb8888_sVssgQ()))) {
            z2 = ImageBitmapConfig.m1311equalsimpl(i, imageBitmapM1322ImageBitmapx__hDU$default != null ? ImageBitmapConfig.m1309boximpl(imageBitmapM1322ImageBitmapx__hDU$default.mo1185getConfig_sVssgQ()) : null);
        }
        try {
            try {
                try {
                    try {
                        if (imageBitmapM1322ImageBitmapx__hDU$default != null && Canvas != null) {
                            objectRef = objectRef3;
                            if (Float.intBitsToFloat((int) (cacheDrawScope.m1051getSizeNHjbRc() >> 32)) <= imageBitmapM1322ImageBitmapx__hDU$default.getWidth() && Float.intBitsToFloat((int) (cacheDrawScope.m1051getSizeNHjbRc() & 4294967295L)) <= imageBitmapM1322ImageBitmapx__hDU$default.getHeight() && z2) {
                                objectRef2 = objectRef;
                            }
                            ?? r11 = imageBitmapM1322ImageBitmapx__hDU$default;
                            Canvas canvas = Canvas;
                            canvasDrawScope = borderCache2.canvasDrawScope;
                            if (canvasDrawScope == null) {
                                canvasDrawScope = new CanvasDrawScope();
                                borderCache2.canvasDrawScope = canvasDrawScope;
                            }
                            canvasDrawScope2 = canvasDrawScope;
                            long jM2504toSizeozmzZPI = IntSizeKt.m2504toSizeozmzZPI(jM2495constructorimpl);
                            LayoutDirection layoutDirection = cacheDrawScope.getLayoutDirection();
                            CanvasDrawScope.DrawParams drawParams = canvasDrawScope2.getDrawParams();
                            Density density = drawParams.getDensity();
                            LayoutDirection layoutDirection2 = drawParams.getLayoutDirection();
                            final Ref.ObjectRef objectRef4 = objectRef2;
                            Canvas canvas2 = drawParams.getCanvas();
                            long size = drawParams.getSize();
                            CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope2.getDrawParams();
                            drawParams2.setDensity(cacheDrawScope);
                            drawParams2.setLayoutDirection(layoutDirection);
                            drawParams2.setCanvas(canvas);
                            drawParams2.m1454setSizeuvyYCjk(jM2504toSizeozmzZPI);
                            canvas.save();
                            long jM1273getBlack0d7_KjU = Color.INSTANCE.m1273getBlack0d7_KjU();
                            BlendMode.Companion companion = BlendMode.INSTANCE;
                            DrawScope.m1472drawRectnJ9OG0$default(canvasDrawScope2, jM1273getBlack0d7_KjU, 0L, jM2504toSizeozmzZPI, 0.0f, null, null, companion.m1217getClear0nO6VwU(), 58, null);
                            f2 = -bounds.getLeft();
                            f3 = -bounds.getTop();
                            canvasDrawScope2.getDrawContext().getTransform().translate(f2, f3);
                            f5 = f3;
                            f4 = f2;
                            canvasDrawScope3 = canvasDrawScope2;
                            final ColorFilter colorFilter = colorFilterM1283tintxETnrds$default;
                            DrawScope.m1469drawPathGBMwjPU$default(canvasDrawScope3, generic.getPath(), brush, 0.0f, new Stroke(f * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                            float f6 = 1;
                            float fIntBitsToFloat = (Float.intBitsToFloat((int) (canvasDrawScope3.mo1476getSizeNHjbRc() >> 32)) + f6) / Float.intBitsToFloat((int) (canvasDrawScope3.mo1476getSizeNHjbRc() >> 32));
                            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (canvasDrawScope3.mo1476getSizeNHjbRc() & 4294967295L)) + f6) / Float.intBitsToFloat((int) (canvasDrawScope3.mo1476getSizeNHjbRc() & 4294967295L));
                            long jMo1475getCenterF1C5BW0 = canvasDrawScope3.mo1475getCenterF1C5BW0();
                            drawContext = canvasDrawScope3.getDrawContext();
                            jMo1455getSizeNHjbRc = drawContext.mo1455getSizeNHjbRc();
                            drawContext.getCanvas().save();
                            drawContext.getTransform().mo1461scale0AR0LA0(fIntBitsToFloat, fIntBitsToFloat2, jMo1475getCenterF1C5BW0);
                            j = jMo1455getSizeNHjbRc;
                            DrawScope.m1469drawPathGBMwjPU$default(canvasDrawScope3, pathObtainPath, brush, 0.0f, null, null, companion.m1217getClear0nO6VwU(), 28, null);
                            drawContext.getCanvas().restore();
                            drawContext.mo1456setSizeuvyYCjk(j);
                            canvasDrawScope3.getDrawContext().getTransform().translate(-f4, -f5);
                            canvas.restore();
                            CanvasDrawScope.DrawParams drawParams3 = canvasDrawScope3.getDrawParams();
                            drawParams3.setDensity(density);
                            drawParams3.setLayoutDirection(layoutDirection2);
                            drawParams3.setCanvas(canvas2);
                            drawParams3.m1454setSizeuvyYCjk(size);
                            r11.prepareToDraw();
                            objectRef4.element = r11;
                            return cacheDrawScope.onDrawWithContent(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode.drawGenericBorder.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                                    invoke2(contentDrawScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(ContentDrawScope contentDrawScope) {
                                    contentDrawScope.drawContent();
                                    float left = bounds.getLeft();
                                    float top = bounds.getTop();
                                    Ref.ObjectRef<ImageBitmap> objectRef5 = objectRef4;
                                    long j2 = jM2495constructorimpl;
                                    ColorFilter colorFilter2 = colorFilter;
                                    contentDrawScope.getDrawContext().getTransform().translate(left, top);
                                    try {
                                        DrawScope.m1465drawImageAZ2fEMs$default(contentDrawScope, objectRef5.element, 0L, j2, 0L, 0L, 0.0f, null, colorFilter2, 0, 0, 890, null);
                                    } finally {
                                        contentDrawScope.getDrawContext().getTransform().translate(-left, -top);
                                    }
                                }
                            });
                        }
                        objectRef = objectRef3;
                        DrawScope.m1469drawPathGBMwjPU$default(canvasDrawScope3, pathObtainPath, brush, 0.0f, null, null, companion.m1217getClear0nO6VwU(), 28, null);
                        drawContext.getCanvas().restore();
                        drawContext.mo1456setSizeuvyYCjk(j);
                        canvasDrawScope3.getDrawContext().getTransform().translate(-f4, -f5);
                        canvas.restore();
                        CanvasDrawScope.DrawParams drawParams4 = canvasDrawScope3.getDrawParams();
                        drawParams4.setDensity(density);
                        drawParams4.setLayoutDirection(layoutDirection2);
                        drawParams4.setCanvas(canvas2);
                        drawParams4.m1454setSizeuvyYCjk(size);
                        r11.prepareToDraw();
                        objectRef4.element = r11;
                        return cacheDrawScope.onDrawWithContent(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode.drawGenericBorder.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                                invoke2(contentDrawScope);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(ContentDrawScope contentDrawScope) {
                                contentDrawScope.drawContent();
                                float left = bounds.getLeft();
                                float top = bounds.getTop();
                                Ref.ObjectRef<ImageBitmap> objectRef5 = objectRef4;
                                long j2 = jM2495constructorimpl;
                                ColorFilter colorFilter2 = colorFilter;
                                contentDrawScope.getDrawContext().getTransform().translate(left, top);
                                try {
                                    DrawScope.m1465drawImageAZ2fEMs$default(contentDrawScope, objectRef5.element, 0L, j2, 0L, 0L, 0.0f, null, colorFilter2, 0, 0, 890, null);
                                } finally {
                                    contentDrawScope.getDrawContext().getTransform().translate(-left, -top);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        th = th;
                        drawContext2 = drawContext;
                        drawContext2.getCanvas().restore();
                        drawContext2.mo1456setSizeuvyYCjk(j);
                        throw th;
                    }
                    drawContext.getTransform().mo1461scale0AR0LA0(fIntBitsToFloat, fIntBitsToFloat2, jMo1475getCenterF1C5BW0);
                    j = jMo1455getSizeNHjbRc;
                } catch (Throwable th2) {
                    th = th2;
                    drawContext2 = drawContext;
                    j = jMo1455getSizeNHjbRc;
                }
                DrawScope.m1469drawPathGBMwjPU$default(canvasDrawScope3, generic.getPath(), brush, 0.0f, new Stroke(f * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                float f7 = 1;
                float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (canvasDrawScope3.mo1476getSizeNHjbRc() >> 32)) + f7) / Float.intBitsToFloat((int) (canvasDrawScope3.mo1476getSizeNHjbRc() >> 32));
                float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (canvasDrawScope3.mo1476getSizeNHjbRc() & 4294967295L)) + f7) / Float.intBitsToFloat((int) (canvasDrawScope3.mo1476getSizeNHjbRc() & 4294967295L));
                long jMo1475getCenterF1C5BW1 = canvasDrawScope3.mo1475getCenterF1C5BW0();
                drawContext = canvasDrawScope3.getDrawContext();
                jMo1455getSizeNHjbRc = drawContext.mo1455getSizeNHjbRc();
                drawContext.getCanvas().save();
            } catch (Throwable th3) {
                th = th3;
                canvasDrawScope3.getDrawContext().getTransform().translate(-f4, -f5);
                throw th;
            }
            f5 = f3;
            f4 = f2;
            canvasDrawScope3 = canvasDrawScope2;
            final ColorFilter colorFilter2 = colorFilterM1283tintxETnrds$default;
        } catch (Throwable th4) {
            th = th4;
            f4 = f2;
            f5 = f3;
            canvasDrawScope3 = canvasDrawScope2;
        }
        objectRef2 = objectRef;
        imageBitmapM1322ImageBitmapx__hDU$default = ImageBitmapKt.m1322ImageBitmapx__hDU$default((int) (jM2495constructorimpl >> 32), (int) (jM2495constructorimpl & 4294967295L), i, false, null, 24, null);
        borderCache2.imageBitmap = imageBitmapM1322ImageBitmapx__hDU$default;
        Canvas = androidx.compose.ui.graphics.CanvasKt.Canvas(imageBitmapM1322ImageBitmapx__hDU$default);
        borderCache2.canvas = Canvas;
        ?? r12 = imageBitmapM1322ImageBitmapx__hDU$default;
        Canvas canvas3 = Canvas;
        canvasDrawScope = borderCache2.canvasDrawScope;
        if (canvasDrawScope == null) {
            canvasDrawScope = new CanvasDrawScope();
            borderCache2.canvasDrawScope = canvasDrawScope;
        }
        canvasDrawScope2 = canvasDrawScope;
        long jM2504toSizeozmzZPI2 = IntSizeKt.m2504toSizeozmzZPI(jM2495constructorimpl);
        LayoutDirection layoutDirection3 = cacheDrawScope.getLayoutDirection();
        CanvasDrawScope.DrawParams drawParams5 = canvasDrawScope2.getDrawParams();
        Density density2 = drawParams5.getDensity();
        LayoutDirection layoutDirection4 = drawParams5.getLayoutDirection();
        final Ref.ObjectRef<ImageBitmap> objectRef5 = objectRef2;
        Canvas canvas4 = drawParams5.getCanvas();
        long size2 = drawParams5.getSize();
        CanvasDrawScope.DrawParams drawParams6 = canvasDrawScope2.getDrawParams();
        drawParams6.setDensity(cacheDrawScope);
        drawParams6.setLayoutDirection(layoutDirection3);
        drawParams6.setCanvas(canvas3);
        drawParams6.m1454setSizeuvyYCjk(jM2504toSizeozmzZPI2);
        canvas3.save();
        long jM1273getBlack0d7_KjU2 = Color.INSTANCE.m1273getBlack0d7_KjU();
        BlendMode.Companion companion2 = BlendMode.INSTANCE;
        DrawScope.m1472drawRectnJ9OG0$default(canvasDrawScope2, jM1273getBlack0d7_KjU2, 0L, jM2504toSizeozmzZPI2, 0.0f, null, null, companion2.m1217getClear0nO6VwU(), 58, null);
        f2 = -bounds.getLeft();
        f3 = -bounds.getTop();
        canvasDrawScope2.getDrawContext().getTransform().translate(f2, f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawRoundRectBorder-JqoCqck, reason: not valid java name */
    public final DrawResult m96drawRoundRectBorderJqoCqck(CacheDrawScope cacheDrawScope, final Brush brush, Outline.Rounded rounded, final long j, final long j2, final boolean z, final float f) {
        if (RoundRectKt.isSimple(rounded.getRoundRect())) {
            final long topLeftCornerRadius = rounded.getRoundRect().getTopLeftCornerRadius();
            final float f2 = f / 2;
            final Stroke stroke = new Stroke(f, 0.0f, 0, 0, null, 30, null);
            return cacheDrawScope.onDrawWithContent(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                    invoke2(contentDrawScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ContentDrawScope contentDrawScope) {
                    contentDrawScope.drawContent();
                    if (!z) {
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (topLeftCornerRadius >> 32));
                        float f3 = f2;
                        if (fIntBitsToFloat < f3) {
                            float f4 = f;
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (contentDrawScope.mo1476getSizeNHjbRc() >> 32)) - f;
                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (contentDrawScope.mo1476getSizeNHjbRc() & 4294967295L)) - f;
                            int iM1256getDifferencertfAjoo = ClipOp.INSTANCE.m1256getDifferencertfAjoo();
                            Brush brush2 = brush;
                            long j3 = topLeftCornerRadius;
                            DrawContext drawContext = contentDrawScope.getDrawContext();
                            long jMo1455getSizeNHjbRc = drawContext.mo1455getSizeNHjbRc();
                            drawContext.getCanvas().save();
                            try {
                                drawContext.getTransform().mo1458clipRectN_I0leg(f4, f4, fIntBitsToFloat2, fIntBitsToFloat3, iM1256getDifferencertfAjoo);
                                DrawScope.m1473drawRoundRectZuiqVtQ$default(contentDrawScope, brush2, 0L, 0L, j3, 0.0f, null, null, 0, 246, null);
                                return;
                            } finally {
                                drawContext.getCanvas().restore();
                                drawContext.mo1456setSizeuvyYCjk(jMo1455getSizeNHjbRc);
                            }
                        }
                        DrawScope.m1473drawRoundRectZuiqVtQ$default(contentDrawScope, brush, j, j2, BorderKt.m94shrinkKibmq7A(topLeftCornerRadius, f3), 0.0f, stroke, null, 0, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, null);
                        return;
                    }
                    DrawScope.m1473drawRoundRectZuiqVtQ$default(contentDrawScope, brush, 0L, 0L, topLeftCornerRadius, 0.0f, null, null, 0, 246, null);
                }
            });
        }
        if (this.borderCache == null) {
            this.borderCache = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = this.borderCache;
        Intrinsics.checkNotNull(borderCache);
        final Path pathCreateRoundRectPath = BorderKt.createRoundRectPath(borderCache.obtainPath(), rounded.getRoundRect(), f, z);
        return cacheDrawScope.onDrawWithContent(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                invoke2(contentDrawScope);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ContentDrawScope contentDrawScope) {
                contentDrawScope.drawContent();
                DrawScope.m1469drawPathGBMwjPU$default(contentDrawScope, pathCreateRoundRectPath, brush, 0.0f, null, null, 0, 60, null);
            }
        });
    }
}
