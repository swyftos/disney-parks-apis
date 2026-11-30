package h2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.r1;
import androidx.compose.ui.graphics.x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.s;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\n*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\u001b\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001b\u0010$J@\u0010/\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\n0+¢\u0006\u0002\b-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u00103\u001a\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u001e\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00103R\u0018\u0010G\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR*\u0010U\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\b<\u0010TR*\u0010[\u001a\u00020V2\u0006\u0010O\u001a\u00020V8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bP\u0010Y\"\u0004\b>\u0010ZR.\u0010a\u001a\u0004\u0018\u00010\\2\b\u0010O\u001a\u0004\u0018\u00010\\8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b@\u0010_\"\u0004\bD\u0010`R*\u0010g\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bc\u00103\u001a\u0004\bd\u0010;\"\u0004\be\u0010fR*\u0010k\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010Q\u001a\u0004\bi\u0010S\"\u0004\bj\u0010TR*\u0010n\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bl\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bm\u0010TR*\u0010r\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bo\u0010Q\u001a\u0004\bp\u0010S\"\u0004\bq\u0010TR*\u0010u\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bs\u0010Q\u001a\u0004\bt\u0010S\"\u0004\bE\u0010TR*\u0010v\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bt\u0010Q\u001a\u0004\bQ\u0010S\"\u0004\bh\u0010TR*\u0010y\u001a\u00020w2\u0006\u0010O\u001a\u00020w8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bp\u00103\u001a\u0004\bx\u0010;\"\u0004\b\u001c\u0010fR*\u0010{\u001a\u00020w2\u0006\u0010O\u001a\u00020w8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00103\u001a\u0004\bs\u0010;\"\u0004\bz\u0010fR*\u0010~\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b|\u0010Q\u001a\u0004\b}\u0010S\"\u0004\b]\u0010TR+\u0010\u0080\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u007f\u0010Q\u001a\u0004\b\u007f\u0010S\"\u0004\bc\u0010TR-\u0010\u0082\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0005\b\u0081\u0001\u0010Q\u001a\u0005\b\u0081\u0001\u0010S\"\u0004\bl\u0010TR+\u0010\u0083\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010Q\u001a\u0004\bH\u0010S\"\u0004\bW\u0010TR-\u0010\u0086\u0001\u001a\u00020\u00162\u0006\u0010O\u001a\u00020\u00168\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\b\u001c\u0010L\u001a\u0005\b\u0084\u0001\u0010\u0018\"\u0005\bK\u0010\u0085\u0001R\u0017\u0010\u0087\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010LR\u0018\u0010\u0089\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010LR,\u0010\u000f\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020\u000e8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\bz\u0010X\u001a\u0005\b\u008a\u0001\u0010Y\"\u0005\b\u008b\u0001\u0010ZR&\u0010\u008c\u0001\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0004\b/\u0010L\u001a\u0005\b\u008c\u0001\u0010\u0018\"\u0006\b\u008d\u0001\u0010\u0085\u0001R6\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00012\t\u0010O\u001a\u0005\u0018\u00010\u008e\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0005\b9\u0010\u0091\u0001\"\u0006\b\u0088\u0001\u0010\u0092\u0001R\u0015\u0010\u0093\u0001\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010\u0018¨\u0006\u0094\u0001"}, d2 = {"Lh2/f;", "Lh2/d;", "", "ownerId", "Landroidx/compose/ui/graphics/d0;", "canvasHolder", "Lg2/a;", "canvasDrawScope", "<init>", "(JLandroidx/compose/ui/graphics/d0;Lg2/a;)V", "", "R", "()V", "Landroid/graphics/RenderNode;", "Lh2/b;", "compositingStrategy", "S", "(Landroid/graphics/RenderNode;I)V", "X", "Landroid/graphics/Paint;", "U", "()Landroid/graphics/Paint;", "", "V", "()Z", "W", "", "x", "y", "Lu3/r;", "size", "M", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", "(Landroid/graphics/Outline;J)V", "Lu3/d;", "density", "Lu3/t;", "layoutDirection", "Lh2/c;", "layer", "Lkotlin/Function1;", "Lg2/f;", "Lkotlin/ExtensionFunctionType;", "block", "C", "(Lu3/d;Lu3/t;Lh2/c;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/c0;", "canvas", "J", "(Landroidx/compose/ui/graphics/c0;)V", "Landroid/graphics/Matrix;", "t", "()Landroid/graphics/Matrix;", "K", "b", "getOwnerId", "()J", "c", "Landroidx/compose/ui/graphics/d0;", "d", "Lg2/a;", "e", "Landroid/graphics/RenderNode;", "renderNode", "Le2/k;", "f", "g", "Landroid/graphics/Paint;", "layerPaint", "h", "Landroid/graphics/Matrix;", "matrix", "i", "Z", "outlineIsProvided", "", "value", "j", "F", "a", "()F", "(F)V", "alpha", "Landroidx/compose/ui/graphics/x;", "k", "I", "()I", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/j0;", "l", "Landroidx/compose/ui/graphics/j0;", "()Landroidx/compose/ui/graphics/j0;", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "Le2/e;", "m", "getPivotOffset-F1C5BW0", "P", "(J)V", "pivotOffset", "n", "D", "z", "scaleX", "o", "E", "scaleY", "p", "s", "H", "translationX", "q", "r", "translationY", "shadowElevation", "Landroidx/compose/ui/graphics/i0;", "N", "ambientShadowColor", "B", "spotShadowColor", "u", "G", "rotationX", "v", "rotationY", "w", "rotationZ", "cameraDistance", "T", "(Z)V", "clip", "clipToBounds", "A", "clipToOutline", "L", "Q", "isInvalidated", "O", "Landroidx/compose/ui/graphics/r1;", "renderEffect", "Landroidx/compose/ui/graphics/r1;", "()Landroidx/compose/ui/graphics/r1;", "(Landroidx/compose/ui/graphics/r1;)V", "hasDisplayList", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGraphicsLayerV29.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerV29.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV29\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,298:1\n1#2:299\n278#3:300\n65#4:301\n69#4:304\n60#5:302\n70#5:305\n85#5:308\n90#5:310\n22#6:303\n22#6:306\n54#7:307\n59#7:309\n41#8,5:311\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerV29.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV29\n*L\n86#1:300\n89#1:301\n90#1:304\n89#1:302\n90#1:305\n222#1:308\n222#1:310\n89#1:303\n90#1:306\n222#1:307\n222#1:309\n243#1:311,5\n*E\n"})
public final class f implements d {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean clipToOutline;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int compositingStrategy;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean isInvalidated;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long ownerId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final d0 canvasHolder;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final g2.a canvasDrawScope;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final RenderNode renderNode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Paint layerPaint;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Matrix matrix;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean outlineIsProvided;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int blendMode;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private j0 colorFilter;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private long pivotOffset;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private float scaleX;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private float scaleY;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private float shadowElevation;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private long ambientShadowColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private long spotShadowColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private float rotationX;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private float rotationY;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private float rotationZ;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private float cameraDistance;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean clip;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean clipToBounds;

    public f(long j6, d0 d0Var, g2.a aVar) {
        this.ownerId = j6;
        this.canvasHolder = d0Var;
        this.canvasDrawScope = aVar;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.renderNode = renderNode;
        this.size = e2.k.INSTANCE.b();
        renderNode.setClipToBounds(false);
        b.Companion companion = b.INSTANCE;
        S(renderNode, companion.a());
        this.alpha = 1.0f;
        this.blendMode = x.INSTANCE.B();
        this.pivotOffset = e2.e.INSTANCE.b();
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        i0.Companion companion2 = i0.INSTANCE;
        this.ambientShadowColor = companion2.a();
        this.spotShadowColor = companion2.a();
        this.cameraDistance = 8.0f;
        this.compositingStrategy = companion.a();
        this.isInvalidated = true;
    }

    private final void R() {
        boolean z6 = false;
        boolean z7 = getClip() && !this.outlineIsProvided;
        if (getClip() && this.outlineIsProvided) {
            z6 = true;
        }
        if (z7 != this.clipToBounds) {
            this.clipToBounds = z7;
            this.renderNode.setClipToBounds(z7);
        }
        if (z6 != this.clipToOutline) {
            this.clipToOutline = z6;
            this.renderNode.setClipToOutline(z6);
        }
    }

    private final void S(RenderNode renderNode, int i6) {
        b.Companion companion = b.INSTANCE;
        if (b.e(i6, companion.c())) {
            renderNode.setUseCompositingLayer(true, this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        } else if (b.e(i6, companion.b())) {
            renderNode.setUseCompositingLayer(false, this.layerPaint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint U() {
        Paint paint = this.layerPaint;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.layerPaint = paint2;
        return paint2;
    }

    private final boolean V() {
        if (b.e(getCompositingStrategy(), b.INSTANCE.c()) || W()) {
            return true;
        }
        b();
        return false;
    }

    private final boolean W() {
        return (x.G(getBlendMode(), x.INSTANCE.B()) && getColorFilter() == null) ? false : true;
    }

    private final void X() {
        if (V()) {
            S(this.renderNode, b.INSTANCE.c());
        } else {
            S(this.renderNode, getCompositingStrategy());
        }
    }

    @Override // h2.d
    public void A(r1 r1Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            k.f16555a.a(this.renderNode, r1Var);
        }
    }

    @Override // h2.d
    public void B(long j6) {
        this.spotShadowColor = j6;
        this.renderNode.setSpotShadowColor(k0.k(j6));
    }

    @Override // h2.d
    public void C(u3.d density, t layoutDirection, c layer, Function1<? super g2.f, Unit> block) {
        RecordingCanvas recordingCanvasBeginRecording = this.renderNode.beginRecording();
        try {
            d0 d0Var = this.canvasHolder;
            Canvas canvasA = d0Var.getAndroidCanvas().getInternalCanvas();
            d0Var.getAndroidCanvas().b(recordingCanvasBeginRecording);
            androidx.compose.ui.graphics.b androidCanvas = d0Var.getAndroidCanvas();
            g2.d drawContext = this.canvasDrawScope.getDrawContext();
            drawContext.d(density);
            drawContext.c(layoutDirection);
            drawContext.h(layer);
            drawContext.f(this.size);
            drawContext.j(androidCanvas);
            block.invoke(this.canvasDrawScope);
            d0Var.getAndroidCanvas().b(canvasA);
            this.renderNode.endRecording();
            O(false);
        } catch (Throwable th) {
            this.renderNode.endRecording();
            throw th;
        }
    }

    @Override // h2.d
    /* JADX INFO: renamed from: D, reason: from getter */
    public float getScaleX() {
        return this.scaleX;
    }

    @Override // h2.d
    public void E(float f6) {
        this.scaleY = f6;
        this.renderNode.setScaleY(f6);
    }

    @Override // h2.d
    /* JADX INFO: renamed from: F, reason: from getter */
    public float getShadowElevation() {
        return this.shadowElevation;
    }

    @Override // h2.d
    /* JADX INFO: renamed from: G, reason: from getter */
    public float getRotationX() {
        return this.rotationX;
    }

    @Override // h2.d
    public void H(float f6) {
        this.translationX = f6;
        this.renderNode.setTranslationX(f6);
    }

    @Override // h2.d
    /* JADX INFO: renamed from: I, reason: from getter */
    public float getScaleY() {
        return this.scaleY;
    }

    @Override // h2.d
    public void J(c0 canvas) {
        androidx.compose.ui.graphics.c.d(canvas).drawRenderNode(this.renderNode);
    }

    @Override // h2.d
    public void K() {
        this.renderNode.discardDisplayList();
    }

    @Override // h2.d
    /* JADX INFO: renamed from: L, reason: from getter */
    public int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    @Override // h2.d
    public void M(int x6, int y6, long size) {
        this.renderNode.setPosition(x6, y6, ((int) (size >> 32)) + x6, ((int) (4294967295L & size)) + y6);
        this.size = s.d(size);
    }

    @Override // h2.d
    /* JADX INFO: renamed from: N, reason: from getter */
    public long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    @Override // h2.d
    public void O(boolean z6) {
        this.isInvalidated = z6;
    }

    @Override // h2.d
    public void P(long j6) {
        this.pivotOffset = j6;
        if ((9223372034707292159L & j6) == 9205357640488583168L) {
            this.renderNode.resetPivot();
        } else {
            this.renderNode.setPivotX(Float.intBitsToFloat((int) (j6 >> 32)));
            this.renderNode.setPivotY(Float.intBitsToFloat((int) (j6 & 4294967295L)));
        }
    }

    @Override // h2.d
    public void Q(int i6) {
        this.compositingStrategy = i6;
        X();
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public boolean getClip() {
        return this.clip;
    }

    @Override // h2.d
    /* JADX INFO: renamed from: a, reason: from getter */
    public float getAlpha() {
        return this.alpha;
    }

    @Override // h2.d
    public r1 b() {
        return null;
    }

    @Override // h2.d
    public void c(float f6) {
        this.alpha = f6;
        this.renderNode.setAlpha(f6);
    }

    @Override // h2.d
    public void d(int i6) {
        this.blendMode = i6;
        U().setBlendMode(androidx.compose.ui.graphics.a.a(i6));
        X();
    }

    @Override // h2.d
    /* JADX INFO: renamed from: e, reason: from getter */
    public j0 getColorFilter() {
        return this.colorFilter;
    }

    @Override // h2.d
    public void f(j0 j0Var) {
        this.colorFilter = j0Var;
        U().setColorFilter(j0Var != null ? androidx.compose.ui.graphics.d.b(j0Var) : null);
        X();
    }

    @Override // h2.d
    public void g(float f6) {
        this.translationY = f6;
        this.renderNode.setTranslationY(f6);
    }

    @Override // h2.d
    /* JADX INFO: renamed from: h, reason: from getter */
    public float getCameraDistance() {
        return this.cameraDistance;
    }

    @Override // h2.d
    public void i(boolean z6) {
        this.clip = z6;
        R();
    }

    @Override // h2.d
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getBlendMode() {
        return this.blendMode;
    }

    @Override // h2.d
    public void k(float f6) {
        this.cameraDistance = f6;
        this.renderNode.setCameraDistance(f6);
    }

    @Override // h2.d
    public void l(float f6) {
        this.rotationX = f6;
        this.renderNode.setRotationX(f6);
    }

    @Override // h2.d
    public void m(float f6) {
        this.rotationY = f6;
        this.renderNode.setRotationY(f6);
    }

    @Override // h2.d
    public void n(float f6) {
        this.shadowElevation = f6;
        this.renderNode.setElevation(f6);
    }

    @Override // h2.d
    public void o(float f6) {
        this.rotationZ = f6;
        this.renderNode.setRotationZ(f6);
    }

    @Override // h2.d
    public boolean p() {
        return this.renderNode.hasDisplayList();
    }

    @Override // h2.d
    /* JADX INFO: renamed from: q, reason: from getter */
    public long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    @Override // h2.d
    /* JADX INFO: renamed from: r, reason: from getter */
    public float getTranslationY() {
        return this.translationY;
    }

    @Override // h2.d
    /* JADX INFO: renamed from: s, reason: from getter */
    public float getTranslationX() {
        return this.translationX;
    }

    @Override // h2.d
    public Matrix t() {
        Matrix matrix = this.matrix;
        if (matrix == null) {
            matrix = new Matrix();
            this.matrix = matrix;
        }
        this.renderNode.getMatrix(matrix);
        return matrix;
    }

    @Override // h2.d
    /* JADX INFO: renamed from: v, reason: from getter */
    public float getRotationY() {
        return this.rotationY;
    }

    @Override // h2.d
    /* JADX INFO: renamed from: w, reason: from getter */
    public float getRotationZ() {
        return this.rotationZ;
    }

    @Override // h2.d
    public void x(Outline outline, long outlineSize) {
        this.renderNode.setOutline(outline);
        this.outlineIsProvided = outline != null;
        R();
    }

    @Override // h2.d
    public void y(long j6) {
        this.ambientShadowColor = j6;
        this.renderNode.setAmbientShadowColor(k0.k(j6));
    }

    @Override // h2.d
    public void z(float f6) {
        this.scaleX = f6;
        this.renderNode.setScaleX(f6);
    }

    public /* synthetic */ f(long j6, d0 d0Var, g2.a aVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, (i6 & 2) != 0 ? new d0() : d0Var, (i6 & 4) != 0 ? new g2.a() : aVar);
    }
}
