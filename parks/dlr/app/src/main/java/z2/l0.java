package z2;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u0007*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0017\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u0019\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ^\u0010+\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0001\u0010&\u001a\u00020 2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b+\u0010,J^\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0001\u0010&\u001a\u00020 2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b/\u00100JL\u00104\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b4\u00105JL\u00106\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b6\u00107JD\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u0002082\u0006\u00101\u001a\u00020\u001d2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b:\u0010;Jd\u0010D\u001a\u00020\u00072\u0006\u00109\u001a\u0002082\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020<2\u0006\u0010A\u001a\u00020>2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)2\u0006\u0010C\u001a\u00020BH\u0096\u0001¢\u0006\u0004\bD\u0010EJT\u0010H\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010G\u001a\u00020F2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bH\u0010IJT\u0010J\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010G\u001a\u00020F2\u0006\u00103\u001a\u0002022\b\b\u0001\u0010&\u001a\u00020 2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bJ\u0010KJL\u0010N\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020\u001d2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bN\u0010OJL\u0010P\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-2\u0006\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020\u001d2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bP\u0010QJd\u0010V\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-2\u0006\u0010R\u001a\u00020 2\u0006\u0010S\u001a\u00020 2\u0006\u0010U\u001a\u00020T2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bV\u0010WJD\u0010Z\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020X2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bZ\u0010[JD\u0010\\\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020X2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b\\\u0010]J\u0014\u0010_\u001a\u00020 *\u00020^H\u0097\u0001¢\u0006\u0004\b_\u0010`J\u0014\u0010b\u001a\u00020 *\u00020aH\u0097\u0001¢\u0006\u0004\bb\u0010cJ\u0014\u0010e\u001a\u00020d*\u00020^H\u0097\u0001¢\u0006\u0004\be\u0010fJ\u0014\u0010g\u001a\u00020d*\u00020aH\u0097\u0001¢\u0006\u0004\bg\u0010hJ\u0014\u0010i\u001a\u00020^*\u00020dH\u0097\u0001¢\u0006\u0004\bi\u0010jJ\u0014\u0010k\u001a\u00020^*\u00020 H\u0097\u0001¢\u0006\u0004\bk\u0010`J\u0014\u0010l\u001a\u00020^*\u00020aH\u0097\u0001¢\u0006\u0004\bl\u0010cJ\u0014\u0010m\u001a\u00020a*\u00020 H\u0097\u0001¢\u0006\u0004\bm\u0010nJ\u0014\u0010o\u001a\u00020a*\u00020^H\u0097\u0001¢\u0006\u0004\bo\u0010nJ\u0014\u0010q\u001a\u00020\u0011*\u00020pH\u0097\u0001¢\u0006\u0004\bq\u0010rJ\u0014\u0010s\u001a\u00020p*\u00020\u0011H\u0097\u0001¢\u0006\u0004\bs\u0010rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010}\u001a\u00020z8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0014\u0010M\u001a\u00020\u001d8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b~\u0010\u007fR\u0014\u0010\u0012\u001a\u00020\u00118VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bx\u0010\u007fR\u0018\u0010\u0083\u0001\u001a\u00030\u0080\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0017\u0010\u0086\u0001\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u0088\u0001\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0085\u0001¨\u0006\u0089\u0001"}, d2 = {"Lz2/l0;", "Lj2/f;", "Lj2/c;", "Lj2/a;", "canvasDrawScope", "<init>", "(Lj2/a;)V", "", "O0", "()V", "Lz2/t;", "Landroidx/compose/ui/graphics/c0;", "canvas", "Lk2/c;", "layer", "q", "(Lz2/t;Landroidx/compose/ui/graphics/c0;Lk2/c;)V", "Lh2/k;", "size", "Lz2/f1;", "coordinator", "Landroidx/compose/ui/e$c;", "drawNode", "g", "(Landroidx/compose/ui/graphics/c0;JLz2/f1;Landroidx/compose/ui/e$c;Lk2/c;)V", "j", "(Landroidx/compose/ui/graphics/c0;JLz2/f1;Lz2/t;Lk2/c;)V", "Landroidx/compose/ui/graphics/a0;", "brush", "Lh2/e;", "start", "end", "", "strokeWidth", "Landroidx/compose/ui/graphics/z1;", "cap", "Landroidx/compose/ui/graphics/l1;", "pathEffect", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/x;", "blendMode", "X1", "(Landroidx/compose/ui/graphics/a0;JJFILandroidx/compose/ui/graphics/l1;FLandroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/i0;", "color", "r0", "(JJJFILandroidx/compose/ui/graphics/l1;FLandroidx/compose/ui/graphics/j0;I)V", "topLeft", "Lj2/g;", "style", "z1", "(Landroidx/compose/ui/graphics/a0;JJFLj2/g;Landroidx/compose/ui/graphics/j0;I)V", "q0", "(JJJFLj2/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/z0;", "image", "f2", "(Landroidx/compose/ui/graphics/z0;JFLj2/g;Landroidx/compose/ui/graphics/j0;I)V", "Lx3/n;", "srcOffset", "Lx3/r;", "srcSize", "dstOffset", "dstSize", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "l1", "(Landroidx/compose/ui/graphics/z0;JJJJFLj2/g;Landroidx/compose/ui/graphics/j0;II)V", "Lh2/a;", "cornerRadius", "y0", "(Landroidx/compose/ui/graphics/a0;JJJFLj2/g;Landroidx/compose/ui/graphics/j0;I)V", "G0", "(JJJJLj2/g;FLandroidx/compose/ui/graphics/j0;I)V", "radius", "center", "b1", "(Landroidx/compose/ui/graphics/a0;FJFLj2/g;Landroidx/compose/ui/graphics/j0;I)V", "c2", "(JFJFLj2/g;Landroidx/compose/ui/graphics/j0;I)V", "startAngle", "sweepAngle", "", "useCenter", "j0", "(JFFZJJFLj2/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/k1;", "path", "F1", "(Landroidx/compose/ui/graphics/k1;JFLj2/g;Landroidx/compose/ui/graphics/j0;I)V", "c0", "(Landroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/a0;FLj2/g;Landroidx/compose/ui/graphics/j0;I)V", "Lx3/h;", "T1", "(F)F", "Lx3/v;", "v1", "(J)F", "", "r1", "(F)I", "Y1", "(J)I", "v0", "(I)F", "w0", "P", "V", "(F)J", "X0", "Lx3/k;", "K0", "(J)J", "O", "a", "Lj2/a;", "getCanvasDrawScope", "()Lj2/a;", "b", "Lz2/t;", "Lj2/d;", "D0", "()Lj2/d;", "drawContext", "I0", "()J", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "getDensity", "()F", "density", "Q1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutNodeDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n233#2:154\n305#2,15:250\n321#2,10:266\n78#3,5:155\n86#4:160\n86#4:204\n86#4:205\n86#4:206\n450#5,6:161\n460#5,2:168\n462#5,8:173\n470#5,9:184\n479#5,8:196\n450#5,6:207\n460#5,2:214\n462#5,8:219\n470#5,9:230\n479#5,8:242\n247#6:167\n247#6:213\n240#7,3:170\n243#7,3:193\n240#7,3:216\n243#7,3:239\n1107#8:181\n1085#8,2:182\n1107#8:227\n1085#8,2:228\n1#9:265\n*S KotlinDebug\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n*L\n47#1:154\n131#1:250,15\n131#1:266,10\n49#1:155,5\n64#1:160\n71#1:204\n106#1:205\n119#1:206\n64#1:161,6\n64#1:168,2\n64#1:173,8\n64#1:184,9\n64#1:196,8\n119#1:207,6\n119#1:214,2\n119#1:219,8\n119#1:230,9\n119#1:242,8\n64#1:167\n119#1:213\n64#1:170,3\n64#1:193,3\n119#1:216,3\n119#1:239,3\n64#1:181\n64#1:182,2\n119#1:227\n119#1:228,2\n*E\n"})
public final class l0 implements j2.f, j2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j2.a canvasDrawScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private t drawNode;

    public l0(@NotNull j2.a aVar) {
        this.canvasDrawScope = aVar;
    }

    @Override // j2.f
    @NotNull
    /* JADX INFO: renamed from: D0 */
    public j2.d getDrawContext() {
        return this.canvasDrawScope.getDrawContext();
    }

    @Override // j2.f
    public void F1(@NotNull androidx.compose.ui.graphics.k1 path, long color, float alpha, @NotNull j2.g style, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.F1(path, color, alpha, style, colorFilter, blendMode);
    }

    @Override // j2.f
    public void G0(long color, long topLeft, long size, long cornerRadius, @NotNull j2.g style, float alpha, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.G0(color, topLeft, size, cornerRadius, style, alpha, colorFilter, blendMode);
    }

    @Override // j2.f
    public long I0() {
        return this.canvasDrawScope.I0();
    }

    @Override // x3.d
    public long K0(long j6) {
        return this.canvasDrawScope.K0(j6);
    }

    @Override // x3.d
    public long O(long j6) {
        return this.canvasDrawScope.O(j6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    @Override // j2.c
    public void O0() throws KotlinNothingValueException {
        androidx.compose.ui.graphics.c0 c0VarD = getDrawContext().d();
        t tVar = this.drawNode;
        if (tVar == null) {
            w2.a.c("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
            throw new KotlinNothingValueException();
        }
        androidx.compose.ui.e.c cVarB = m0.b(tVar);
        if (cVarB == 0) {
            f1 f1VarK = k.k(tVar, h1.a(4));
            if (f1VarK.U2() == tVar.getNode()) {
                f1VarK = f1VarK.getWrapped();
                Intrinsics.checkNotNull(f1VarK);
            }
            f1VarK.t3(c0VarD, getDrawContext().getGraphicsLayer());
            return;
        }
        int iA = h1.a(4);
        p1.c cVar = null;
        while (cVarB != 0) {
            if (cVarB instanceof t) {
                q((t) cVarB, c0VarD, getDrawContext().getGraphicsLayer());
            } else if ((cVarB.getKindSet() & iA) != 0 && (cVarB instanceof m)) {
                androidx.compose.ui.e.c delegate = ((m) cVarB).getDelegate();
                int i6 = 0;
                cVarB = cVarB;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iA) != 0) {
                        i6++;
                        if (i6 == 1) {
                            cVarB = delegate;
                        } else {
                            if (cVar == null) {
                                cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                            }
                            if (cVarB != 0) {
                                cVar.d(cVarB);
                                cVarB = 0;
                            }
                            cVar.d(delegate);
                        }
                    }
                    delegate = delegate.getChild();
                    cVarB = cVarB;
                }
                if (i6 == 1) {
                }
            }
            cVarB = k.i(cVar);
        }
    }

    @Override // x3.l
    public float P(long j6) {
        return this.canvasDrawScope.P(j6);
    }

    @Override // x3.l
    /* JADX INFO: renamed from: Q1 */
    public float getFontScale() {
        return this.canvasDrawScope.getFontScale();
    }

    @Override // x3.d
    public float T1(float f6) {
        return this.canvasDrawScope.T1(f6);
    }

    @Override // x3.d
    public long V(float f6) {
        return this.canvasDrawScope.V(f6);
    }

    @Override // x3.l
    public long X0(float f6) {
        return this.canvasDrawScope.X0(f6);
    }

    @Override // j2.f
    public void X1(@NotNull androidx.compose.ui.graphics.a0 brush, long start, long end, float strokeWidth, int cap, @Nullable androidx.compose.ui.graphics.l1 pathEffect, float alpha, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.X1(brush, start, end, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    @Override // x3.d
    public int Y1(long j6) {
        return this.canvasDrawScope.Y1(j6);
    }

    @Override // j2.f
    public long b() {
        return this.canvasDrawScope.b();
    }

    @Override // j2.f
    public void b1(@NotNull androidx.compose.ui.graphics.a0 brush, float radius, long center, float alpha, @NotNull j2.g style, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.b1(brush, radius, center, alpha, style, colorFilter, blendMode);
    }

    @Override // j2.f
    public void c0(@NotNull androidx.compose.ui.graphics.k1 path, @NotNull androidx.compose.ui.graphics.a0 brush, float alpha, @NotNull j2.g style, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.c0(path, brush, alpha, style, colorFilter, blendMode);
    }

    @Override // j2.f
    public void c2(long color, float radius, long center, float alpha, @NotNull j2.g style, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.c2(color, radius, center, alpha, style, colorFilter, blendMode);
    }

    @Override // j2.f
    public void f2(@NotNull androidx.compose.ui.graphics.z0 image, long topLeft, float alpha, @NotNull j2.g style, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.f2(image, topLeft, alpha, style, colorFilter, blendMode);
    }

    public final void g(@NotNull androidx.compose.ui.graphics.c0 canvas, long size, @NotNull f1 coordinator, @NotNull androidx.compose.ui.e.c drawNode, @Nullable k2.c layer) {
        int iA = h1.a(4);
        androidx.compose.ui.e.c cVarI = drawNode;
        p1.c cVar = null;
        while (cVarI != null) {
            if (cVarI instanceof t) {
                j(canvas, size, coordinator, (t) cVarI, layer);
            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                int i6 = 0;
                for (androidx.compose.ui.e.c delegate = ((m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                    if ((delegate.getKindSet() & iA) != 0) {
                        i6++;
                        if (i6 == 1) {
                            cVarI = delegate;
                        } else {
                            if (cVar == null) {
                                cVar = new p1.c(new androidx.compose.ui.e.c[16], 0);
                            }
                            if (cVarI != null) {
                                cVar.d(cVarI);
                                cVarI = null;
                            }
                            cVar.d(delegate);
                        }
                    }
                }
                if (i6 == 1) {
                }
            }
            cVarI = k.i(cVar);
        }
    }

    @Override // x3.d
    public float getDensity() {
        return this.canvasDrawScope.getDensity();
    }

    @Override // j2.f
    @NotNull
    public x3.t getLayoutDirection() {
        return this.canvasDrawScope.getLayoutDirection();
    }

    public final void j(@NotNull androidx.compose.ui.graphics.c0 canvas, long size, @NotNull f1 coordinator, @NotNull t drawNode, @Nullable k2.c layer) {
        t tVar = this.drawNode;
        this.drawNode = drawNode;
        j2.a aVar = this.canvasDrawScope;
        x3.t layoutDirection = coordinator.getLayoutDirection();
        x3.d density = aVar.getDrawContext().getDensity();
        x3.t layoutDirection2 = aVar.getDrawContext().getLayoutDirection();
        androidx.compose.ui.graphics.c0 c0VarD = aVar.getDrawContext().d();
        long jB = aVar.getDrawContext().b();
        k2.c graphicsLayer = aVar.getDrawContext().getGraphicsLayer();
        j2.d drawContext = aVar.getDrawContext();
        drawContext.a(coordinator);
        drawContext.c(layoutDirection);
        drawContext.i(canvas);
        drawContext.e(size);
        drawContext.g(layer);
        canvas.u();
        try {
            drawNode.q(this);
            canvas.o();
            j2.d drawContext2 = aVar.getDrawContext();
            drawContext2.a(density);
            drawContext2.c(layoutDirection2);
            drawContext2.i(c0VarD);
            drawContext2.e(jB);
            drawContext2.g(graphicsLayer);
            this.drawNode = tVar;
        } catch (Throwable th) {
            canvas.o();
            j2.d drawContext3 = aVar.getDrawContext();
            drawContext3.a(density);
            drawContext3.c(layoutDirection2);
            drawContext3.i(c0VarD);
            drawContext3.e(jB);
            drawContext3.g(graphicsLayer);
            throw th;
        }
    }

    @Override // j2.f
    public void j0(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, @NotNull j2.g style, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.j0(color, startAngle, sweepAngle, useCenter, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    @Override // j2.f
    public void l1(@NotNull androidx.compose.ui.graphics.z0 image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, @NotNull j2.g style, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode, int filterQuality) {
        this.canvasDrawScope.l1(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, filterQuality);
    }

    public final void q(@NotNull t tVar, @NotNull androidx.compose.ui.graphics.c0 c0Var, @Nullable k2.c cVar) {
        f1 f1VarK = k.k(tVar, h1.a(4));
        f1VarK.getLayoutNode().k0().j(c0Var, x3.s.d(f1VarK.a()), f1VarK, tVar, cVar);
    }

    @Override // j2.f
    public void q0(long color, long topLeft, long size, float alpha, @NotNull j2.g style, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.q0(color, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    @Override // j2.f
    public void r0(long color, long start, long end, float strokeWidth, int cap, @Nullable androidx.compose.ui.graphics.l1 pathEffect, float alpha, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.r0(color, start, end, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    @Override // x3.d
    public int r1(float f6) {
        return this.canvasDrawScope.r1(f6);
    }

    @Override // x3.d
    public float v0(int i6) {
        return this.canvasDrawScope.v0(i6);
    }

    @Override // x3.d
    public float v1(long j6) {
        return this.canvasDrawScope.v1(j6);
    }

    @Override // x3.d
    public float w0(float f6) {
        return this.canvasDrawScope.w0(f6);
    }

    @Override // j2.f
    public void y0(@NotNull androidx.compose.ui.graphics.a0 brush, long topLeft, long size, long cornerRadius, float alpha, @NotNull j2.g style, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.y0(brush, topLeft, size, cornerRadius, alpha, style, colorFilter, blendMode);
    }

    @Override // j2.f
    public void z1(@NotNull androidx.compose.ui.graphics.a0 brush, long topLeft, long size, float alpha, @NotNull j2.g style, @Nullable androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.z1(brush, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    public /* synthetic */ l0(j2.a aVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? new j2.a() : aVar);
    }
}
