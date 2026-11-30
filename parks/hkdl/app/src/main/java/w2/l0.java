package w2;

import androidx.compose.ui.Modifier;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u0007*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0017\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u0019\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ^\u0010+\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0001\u0010&\u001a\u00020 2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b+\u0010,J^\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0001\u0010&\u001a\u00020 2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b/\u00100JL\u00104\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b4\u00105JL\u00106\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b6\u00107JD\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u0002082\u0006\u00101\u001a\u00020\u001d2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b:\u0010;Jd\u0010D\u001a\u00020\u00072\u0006\u00109\u001a\u0002082\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020<2\u0006\u0010A\u001a\u00020>2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)2\u0006\u0010C\u001a\u00020BH\u0096\u0001¢\u0006\u0004\bD\u0010EJT\u0010H\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010G\u001a\u00020F2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bH\u0010IJT\u0010J\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010G\u001a\u00020F2\u0006\u00103\u001a\u0002022\b\b\u0001\u0010&\u001a\u00020 2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bJ\u0010KJL\u0010N\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020\u001d2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bN\u0010OJL\u0010P\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-2\u0006\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020\u001d2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bP\u0010QJd\u0010V\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-2\u0006\u0010R\u001a\u00020 2\u0006\u0010S\u001a\u00020 2\u0006\u0010U\u001a\u00020T2\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bV\u0010WJD\u0010Z\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020X2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bZ\u0010[JD\u0010\\\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020X2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0001\u0010&\u001a\u00020 2\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b\\\u0010]J\u0014\u0010_\u001a\u00020 *\u00020^H\u0097\u0001¢\u0006\u0004\b_\u0010`J\u0014\u0010b\u001a\u00020 *\u00020aH\u0097\u0001¢\u0006\u0004\bb\u0010cJ\u0014\u0010e\u001a\u00020d*\u00020^H\u0097\u0001¢\u0006\u0004\be\u0010fJ\u0014\u0010g\u001a\u00020d*\u00020aH\u0097\u0001¢\u0006\u0004\bg\u0010hJ\u0014\u0010i\u001a\u00020^*\u00020dH\u0097\u0001¢\u0006\u0004\bi\u0010jJ\u0014\u0010k\u001a\u00020^*\u00020 H\u0097\u0001¢\u0006\u0004\bk\u0010`J\u0014\u0010l\u001a\u00020^*\u00020aH\u0097\u0001¢\u0006\u0004\bl\u0010cJ\u0014\u0010m\u001a\u00020a*\u00020 H\u0097\u0001¢\u0006\u0004\bm\u0010nJ\u0014\u0010o\u001a\u00020a*\u00020^H\u0097\u0001¢\u0006\u0004\bo\u0010nJ\u0014\u0010q\u001a\u00020\u0011*\u00020pH\u0097\u0001¢\u0006\u0004\bq\u0010rJ\u0014\u0010s\u001a\u00020p*\u00020\u0011H\u0097\u0001¢\u0006\u0004\bs\u0010rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010}\u001a\u00020z8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0014\u0010M\u001a\u00020\u001d8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b~\u0010\u007fR\u0014\u0010\u0012\u001a\u00020\u00118VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bx\u0010\u007fR\u0018\u0010\u0083\u0001\u001a\u00030\u0080\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0017\u0010\u0086\u0001\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u0088\u0001\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0085\u0001¨\u0006\u0089\u0001"}, d2 = {"Lw2/l0;", "Lg2/f;", "Lg2/c;", "Lg2/a;", "canvasDrawScope", "<init>", "(Lg2/a;)V", "", "M0", "()V", "Lw2/t;", "Landroidx/compose/ui/graphics/c0;", "canvas", "Lh2/c;", "layer", "q", "(Lw2/t;Landroidx/compose/ui/graphics/c0;Lh2/c;)V", "Le2/k;", "size", "Lw2/f1;", "coordinator", "Landroidx/compose/ui/Modifier$c;", "drawNode", "e", "(Landroidx/compose/ui/graphics/c0;JLw2/f1;Landroidx/compose/ui/Modifier$c;Lh2/c;)V", "j", "(Landroidx/compose/ui/graphics/c0;JLw2/f1;Lw2/t;Lh2/c;)V", "Landroidx/compose/ui/graphics/a0;", "brush", "Le2/e;", "start", "end", "", "strokeWidth", "Landroidx/compose/ui/graphics/z1;", "cap", "Landroidx/compose/ui/graphics/l1;", "pathEffect", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/x;", "blendMode", "Y1", "(Landroidx/compose/ui/graphics/a0;JJFILandroidx/compose/ui/graphics/l1;FLandroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/i0;", "color", "r0", "(JJJFILandroidx/compose/ui/graphics/l1;FLandroidx/compose/ui/graphics/j0;I)V", "topLeft", "Lg2/g;", "style", "G0", "(Landroidx/compose/ui/graphics/a0;JJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "S1", "(JJJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/z0;", "image", "O0", "(Landroidx/compose/ui/graphics/z0;JFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Lu3/n;", "srcOffset", "Lu3/r;", "srcSize", "dstOffset", "dstSize", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "X1", "(Landroidx/compose/ui/graphics/z0;JJJJFLg2/g;Landroidx/compose/ui/graphics/j0;II)V", "Le2/a;", "cornerRadius", "D1", "(Landroidx/compose/ui/graphics/a0;JJJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "k1", "(JJJJLg2/g;FLandroidx/compose/ui/graphics/j0;I)V", "radius", "center", "e1", "(Landroidx/compose/ui/graphics/a0;FJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "N0", "(JFJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "startAngle", "sweepAngle", "", "useCenter", "d0", "(JFFZJJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/k1;", "path", "X", "(Landroidx/compose/ui/graphics/k1;JFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "s0", "(Landroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/a0;FLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Lu3/h;", "V1", "(F)F", "Lu3/v;", "u1", "(J)F", "", "o1", "(F)I", "Z1", "(J)I", "z0", "(I)F", "A0", "M", "Q", "(F)J", "V0", "Lu3/k;", "J0", "(J)J", "L", "a", "Lg2/a;", "getCanvasDrawScope", "()Lg2/a;", "b", "Lw2/t;", "Lg2/d;", "E0", "()Lg2/d;", "drawContext", "H0", "()J", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "layoutDirection", "getDensity", "()F", "density", "R1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutNodeDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n233#2:154\n305#2,15:250\n321#2,10:266\n78#3,5:155\n86#4:160\n86#4:204\n86#4:205\n86#4:206\n450#5,6:161\n460#5,2:168\n462#5,8:173\n470#5,9:184\n479#5,8:196\n450#5,6:207\n460#5,2:214\n462#5,8:219\n470#5,9:230\n479#5,8:242\n247#6:167\n247#6:213\n240#7,3:170\n243#7,3:193\n240#7,3:216\n243#7,3:239\n1107#8:181\n1085#8,2:182\n1107#8:227\n1085#8,2:228\n1#9:265\n*S KotlinDebug\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n*L\n47#1:154\n131#1:250,15\n131#1:266,10\n49#1:155,5\n64#1:160\n71#1:204\n106#1:205\n119#1:206\n64#1:161,6\n64#1:168,2\n64#1:173,8\n64#1:184,9\n64#1:196,8\n119#1:207,6\n119#1:214,2\n119#1:219,8\n119#1:230,9\n119#1:242,8\n64#1:167\n119#1:213\n64#1:170,3\n64#1:193,3\n119#1:216,3\n119#1:239,3\n64#1:181\n64#1:182,2\n119#1:227\n119#1:228,2\n*E\n"})
public final class l0 implements g2.f, g2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g2.a canvasDrawScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private t drawNode;

    public l0(g2.a aVar) {
        this.canvasDrawScope = aVar;
    }

    @Override // u3.d
    public float A0(float f6) {
        return this.canvasDrawScope.A0(f6);
    }

    @Override // g2.f
    public void D1(androidx.compose.ui.graphics.a0 brush, long topLeft, long size, long cornerRadius, float alpha, g2.g style, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.D1(brush, topLeft, size, cornerRadius, alpha, style, colorFilter, blendMode);
    }

    @Override // g2.f
    /* JADX INFO: renamed from: E0 */
    public g2.d getDrawContext() {
        return this.canvasDrawScope.getDrawContext();
    }

    @Override // g2.f
    public void G0(androidx.compose.ui.graphics.a0 brush, long topLeft, long size, float alpha, g2.g style, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.G0(brush, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    @Override // g2.f
    public long H0() {
        return this.canvasDrawScope.H0();
    }

    @Override // u3.d
    public long J0(long j6) {
        return this.canvasDrawScope.J0(j6);
    }

    @Override // u3.d
    public long L(long j6) {
        return this.canvasDrawScope.L(j6);
    }

    @Override // u3.l
    public float M(long j6) {
        return this.canvasDrawScope.M(j6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    @Override // g2.c
    public void M0() throws KotlinNothingValueException {
        androidx.compose.ui.graphics.c0 c0VarE = getDrawContext().e();
        t tVar = this.drawNode;
        if (tVar == null) {
            t2.a.c("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
            throw new KotlinNothingValueException();
        }
        Modifier.c cVarB = m0.b(tVar);
        if (cVarB == 0) {
            f1 f1VarK = k.k(tVar, h1.a(4));
            if (f1VarK.U2() == tVar.getNode()) {
                f1VarK = f1VarK.getWrapped();
                Intrinsics.checkNotNull(f1VarK);
            }
            f1VarK.t3(c0VarE, getDrawContext().getGraphicsLayer());
            return;
        }
        int iA = h1.a(4);
        m1.c cVar = null;
        while (cVarB != 0) {
            if (cVarB instanceof t) {
                q((t) cVarB, c0VarE, getDrawContext().getGraphicsLayer());
            } else if ((cVarB.getKindSet() & iA) != 0 && (cVarB instanceof m)) {
                Modifier.c delegate = ((m) cVarB).getDelegate();
                int i6 = 0;
                cVarB = cVarB;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iA) != 0) {
                        i6++;
                        if (i6 == 1) {
                            cVarB = delegate;
                        } else {
                            if (cVar == null) {
                                cVar = new m1.c(new Modifier.c[16], 0);
                            }
                            if (cVarB != 0) {
                                cVar.c(cVarB);
                                cVarB = 0;
                            }
                            cVar.c(delegate);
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

    @Override // g2.f
    public void N0(long color, float radius, long center, float alpha, g2.g style, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.N0(color, radius, center, alpha, style, colorFilter, blendMode);
    }

    @Override // g2.f
    public void O0(androidx.compose.ui.graphics.z0 image, long topLeft, float alpha, g2.g style, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.O0(image, topLeft, alpha, style, colorFilter, blendMode);
    }

    @Override // u3.d
    public long Q(float f6) {
        return this.canvasDrawScope.Q(f6);
    }

    @Override // u3.l
    /* JADX INFO: renamed from: R1 */
    public float getFontScale() {
        return this.canvasDrawScope.getFontScale();
    }

    @Override // g2.f
    public void S1(long color, long topLeft, long size, float alpha, g2.g style, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.S1(color, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    @Override // u3.l
    public long V0(float f6) {
        return this.canvasDrawScope.V0(f6);
    }

    @Override // u3.d
    public float V1(float f6) {
        return this.canvasDrawScope.V1(f6);
    }

    @Override // g2.f
    public void X(androidx.compose.ui.graphics.k1 path, long color, float alpha, g2.g style, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.X(path, color, alpha, style, colorFilter, blendMode);
    }

    @Override // g2.f
    public void X1(androidx.compose.ui.graphics.z0 image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, g2.g style, androidx.compose.ui.graphics.j0 colorFilter, int blendMode, int filterQuality) {
        this.canvasDrawScope.X1(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, filterQuality);
    }

    @Override // g2.f
    public void Y1(androidx.compose.ui.graphics.a0 brush, long start, long end, float strokeWidth, int cap, androidx.compose.ui.graphics.l1 pathEffect, float alpha, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.Y1(brush, start, end, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    @Override // u3.d
    public int Z1(long j6) {
        return this.canvasDrawScope.Z1(j6);
    }

    @Override // g2.f
    public long b() {
        return this.canvasDrawScope.b();
    }

    @Override // g2.f
    public void d0(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, g2.g style, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.d0(color, startAngle, sweepAngle, useCenter, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    public final void e(androidx.compose.ui.graphics.c0 canvas, long size, f1 coordinator, Modifier.c drawNode, h2.c layer) {
        int iA = h1.a(4);
        Modifier.c cVarI = drawNode;
        m1.c cVar = null;
        while (cVarI != null) {
            if (cVarI instanceof t) {
                j(canvas, size, coordinator, (t) cVarI, layer);
            } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                int i6 = 0;
                for (Modifier.c delegate = ((m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                    if ((delegate.getKindSet() & iA) != 0) {
                        i6++;
                        if (i6 == 1) {
                            cVarI = delegate;
                        } else {
                            if (cVar == null) {
                                cVar = new m1.c(new Modifier.c[16], 0);
                            }
                            if (cVarI != null) {
                                cVar.c(cVarI);
                                cVarI = null;
                            }
                            cVar.c(delegate);
                        }
                    }
                }
                if (i6 == 1) {
                }
            }
            cVarI = k.i(cVar);
        }
    }

    @Override // g2.f
    public void e1(androidx.compose.ui.graphics.a0 brush, float radius, long center, float alpha, g2.g style, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.e1(brush, radius, center, alpha, style, colorFilter, blendMode);
    }

    @Override // u3.d
    public float getDensity() {
        return this.canvasDrawScope.getDensity();
    }

    @Override // g2.f
    public u3.t getLayoutDirection() {
        return this.canvasDrawScope.getLayoutDirection();
    }

    public final void j(androidx.compose.ui.graphics.c0 canvas, long size, f1 coordinator, t drawNode, h2.c layer) {
        t tVar = this.drawNode;
        this.drawNode = drawNode;
        g2.a aVar = this.canvasDrawScope;
        u3.t layoutDirection = coordinator.getLayoutDirection();
        u3.d density = aVar.getDrawContext().getDensity();
        u3.t layoutDirection2 = aVar.getDrawContext().getLayoutDirection();
        androidx.compose.ui.graphics.c0 c0VarE = aVar.getDrawContext().e();
        long jB = aVar.getDrawContext().b();
        h2.c graphicsLayer = aVar.getDrawContext().getGraphicsLayer();
        g2.d drawContext = aVar.getDrawContext();
        drawContext.d(coordinator);
        drawContext.c(layoutDirection);
        drawContext.j(canvas);
        drawContext.f(size);
        drawContext.h(layer);
        canvas.u();
        try {
            drawNode.j(this);
            canvas.n();
            g2.d drawContext2 = aVar.getDrawContext();
            drawContext2.d(density);
            drawContext2.c(layoutDirection2);
            drawContext2.j(c0VarE);
            drawContext2.f(jB);
            drawContext2.h(graphicsLayer);
            this.drawNode = tVar;
        } catch (Throwable th) {
            canvas.n();
            g2.d drawContext3 = aVar.getDrawContext();
            drawContext3.d(density);
            drawContext3.c(layoutDirection2);
            drawContext3.j(c0VarE);
            drawContext3.f(jB);
            drawContext3.h(graphicsLayer);
            throw th;
        }
    }

    @Override // g2.f
    public void k1(long color, long topLeft, long size, long cornerRadius, g2.g style, float alpha, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.k1(color, topLeft, size, cornerRadius, style, alpha, colorFilter, blendMode);
    }

    @Override // u3.d
    public int o1(float f6) {
        return this.canvasDrawScope.o1(f6);
    }

    public final void q(t tVar, androidx.compose.ui.graphics.c0 c0Var, h2.c cVar) {
        f1 f1VarK = k.k(tVar, h1.a(4));
        f1VarK.getLayoutNode().k0().j(c0Var, u3.s.d(f1VarK.a()), f1VarK, tVar, cVar);
    }

    @Override // g2.f
    public void r0(long color, long start, long end, float strokeWidth, int cap, androidx.compose.ui.graphics.l1 pathEffect, float alpha, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.r0(color, start, end, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    @Override // g2.f
    public void s0(androidx.compose.ui.graphics.k1 path, androidx.compose.ui.graphics.a0 brush, float alpha, g2.g style, androidx.compose.ui.graphics.j0 colorFilter, int blendMode) {
        this.canvasDrawScope.s0(path, brush, alpha, style, colorFilter, blendMode);
    }

    @Override // u3.d
    public float u1(long j6) {
        return this.canvasDrawScope.u1(j6);
    }

    @Override // u3.d
    public float z0(int i6) {
        return this.canvasDrawScope.z0(i6);
    }

    public /* synthetic */ l0(g2.a aVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? new g2.a() : aVar);
    }
}
