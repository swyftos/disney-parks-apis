package androidx.compose.foundation;

import androidx.compose.ui.graphics.SolidColor;
import g2.Stroke;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0014\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001b\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010(\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R*\u00104\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\f\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010A\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Landroidx/compose/foundation/s;", "Lw2/m;", "Lw2/c2;", "Lu3/h;", "widthParameter", "Landroidx/compose/ui/graphics/a0;", "brushParameter", "Landroidx/compose/ui/graphics/x1;", "shapeParameter", "<init>", "(FLandroidx/compose/ui/graphics/a0;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lc2/d;", "brush", "Landroidx/compose/ui/graphics/g1$a;", "outline", "", "fillArea", "", "strokeWidth", "Lc2/i;", "X2", "(Lc2/d;Landroidx/compose/ui/graphics/a0;Landroidx/compose/ui/graphics/g1$a;ZF)Lc2/i;", "Landroidx/compose/ui/graphics/g1$c;", "Le2/e;", "topLeft", "Le2/k;", "borderSize", "a3", "(Lc2/d;Landroidx/compose/ui/graphics/a0;Landroidx/compose/ui/graphics/g1$c;JJZF)Lc2/i;", "Ld3/f0;", "", "D0", "(Ld3/f0;)V", "c", "Z", "q2", "()Z", "shouldAutoInvalidate", "d", "S0", "isImportantForBounds", "Landroidx/compose/foundation/j;", "e", "Landroidx/compose/foundation/j;", "borderCache", "value", "f", "F", "getWidth-D9Ej5fM", "()F", "f3", "(F)V", "width", "g", "Landroidx/compose/ui/graphics/a0;", "getBrush", "()Landroidx/compose/ui/graphics/a0;", "e3", "(Landroidx/compose/ui/graphics/a0;)V", "h", "Landroidx/compose/ui/graphics/x1;", "getShape", "()Landroidx/compose/ui/graphics/x1;", "B0", "(Landroidx/compose/ui/graphics/x1;)V", "shape", "Lc2/c;", "i", "Lc2/c;", "drawWithCacheModifierNode", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Border.kt\nandroidx/compose/foundation/BorderCache\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 11 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 14 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,477:1\n57#2,6:478\n30#3:484\n80#4:485\n60#4:498\n70#4:502\n85#4:508\n90#4:510\n60#4:538\n70#4:541\n53#4,3:577\n60#4:581\n70#4:584\n53#4,3:586\n60#4:597\n60#4:600\n70#4:603\n374#5,11:486\n385#5:500\n386#5,4:503\n390#5,2:511\n388#5,6:513\n396#5,3:520\n401#5,2:532\n403#5:565\n404#5,2:574\n57#6:497\n61#6:501\n57#6:537\n61#6:540\n57#6:580\n61#6:583\n57#6:599\n61#6:602\n22#7:499\n22#7:539\n22#7:582\n22#7:598\n22#7:601\n22#7:604\n54#8:507\n59#8:509\n1#9:519\n536#10,9:523\n545#10,8:566\n120#11,3:534\n167#11,6:542\n249#11,14:548\n124#11,3:562\n120#11,7:589\n209#11:605\n249#11,14:606\n30#12:576\n33#13:585\n48#14:596\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n*L\n245#1:478,6\n245#1:484\n245#1:485\n252#1:498\n252#1:502\n252#1:508\n252#1:510\n267#1:538\n267#1:541\n174#1:577,3\n175#1:581\n175#1:584\n175#1:586,3\n308#1:597\n316#1:600\n317#1:603\n252#1:486,11\n252#1:500\n252#1:503,4\n252#1:511,2\n252#1:513,6\n252#1:520,3\n252#1:532,2\n252#1:565\n252#1:574,2\n252#1:497\n252#1:501\n267#1:537\n267#1:540\n175#1:580\n175#1:583\n316#1:599\n317#1:602\n252#1:499\n267#1:539\n175#1:582\n308#1:598\n316#1:601\n317#1:604\n252#1:507\n252#1:509\n252#1:519\n252#1:523,9\n252#1:566,8\n255#1:534,3\n267#1:542,6\n267#1:548,14\n255#1:562,3\n281#1:589,7\n313#1:605\n313#1:606,14\n174#1:576\n175#1:585\n308#1:596\n*E\n"})
public final class s extends w2.m implements w2.c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean isImportantForBounds;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private BorderCache borderCache;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float width;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.ui.graphics.a0 brush;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.ui.graphics.x1 shape;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final c2.c drawWithCacheModifierNode;

    public /* synthetic */ s(float f6, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.graphics.x1 x1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, a0Var, x1Var);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:42:0x0154  */
    private final c2.i X2(c2.d dVar, final androidx.compose.ui.graphics.a0 a0Var, final androidx.compose.ui.graphics.g1.a aVar, boolean z6, float f6) throws Throwable {
        int iB;
        androidx.compose.ui.graphics.j0 j0VarB;
        boolean z7;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        g2.a aVar2;
        g2.a aVar3;
        float f7;
        float f8;
        float f9;
        float f10;
        g2.a aVar4;
        g2.d drawContext;
        long jB;
        g2.d dVar2;
        long j6;
        if (z6) {
            return dVar.q(new Function1() { // from class: androidx.compose.foundation.q
                public final Object invoke(Object obj) {
                    return s.Y2(aVar, a0Var, (g2.c) obj);
                }
            });
        }
        if (a0Var instanceof SolidColor) {
            iB = androidx.compose.ui.graphics.a1.INSTANCE.a();
            j0VarB = androidx.compose.ui.graphics.j0.Companion.b(androidx.compose.ui.graphics.j0.INSTANCE, androidx.compose.ui.graphics.i0.p(((SolidColor) a0Var).getValue(), 1.0f, 0.0f, 0.0f, 0.0f, 14, null), 0, 2, null);
        } else {
            iB = androidx.compose.ui.graphics.a1.INSTANCE.b();
            j0VarB = null;
        }
        int i6 = iB;
        final e2.g bounds = aVar.getPath().getBounds();
        if (this.borderCache == null) {
            this.borderCache = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = this.borderCache;
        Intrinsics.checkNotNull(borderCache);
        androidx.compose.ui.graphics.k1 k1VarG = borderCache.g();
        k1VarG.reset();
        androidx.compose.ui.graphics.k1.r(k1VarG, bounds, null, 2, null);
        k1VarG.v(k1VarG, aVar.getPath(), androidx.compose.ui.graphics.o1.INSTANCE.a());
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final long jC = u3.r.c((((long) ((int) Math.ceil(bounds.getBottom() - bounds.getTop()))) & 4294967295L) | (((long) ((int) Math.ceil(bounds.getRight() - bounds.getLeft()))) << 32));
        BorderCache borderCache2 = this.borderCache;
        Intrinsics.checkNotNull(borderCache2);
        androidx.compose.ui.graphics.z0 z0VarB = borderCache2.imageBitmap;
        androidx.compose.ui.graphics.c0 c0VarA = borderCache2.canvas;
        androidx.compose.ui.graphics.a1 a1VarF = z0VarB != null ? androidx.compose.ui.graphics.a1.f(z0VarB.b()) : null;
        if (!(a1VarF == null ? false : androidx.compose.ui.graphics.a1.i(a1VarF.getValue(), androidx.compose.ui.graphics.a1.INSTANCE.b()))) {
            z7 = androidx.compose.ui.graphics.a1.h(i6, z0VarB != null ? androidx.compose.ui.graphics.a1.f(z0VarB.b()) : null);
        }
        try {
            try {
                try {
                    try {
                        if (z0VarB != null && c0VarA != null) {
                            objectRef = objectRef3;
                            if (Float.intBitsToFloat((int) (dVar.b() >> 32)) <= z0VarB.getWidth() && Float.intBitsToFloat((int) (dVar.b() & 4294967295L)) <= z0VarB.getHeight() && z7) {
                                objectRef2 = objectRef;
                            }
                            androidx.compose.ui.graphics.z0 z0Var = z0VarB;
                            androidx.compose.ui.graphics.c0 c0Var = c0VarA;
                            aVar2 = borderCache2.canvasDrawScope;
                            if (aVar2 == null) {
                                aVar2 = new g2.a();
                                borderCache2.canvasDrawScope = aVar2;
                            }
                            aVar3 = aVar2;
                            long jD = u3.s.d(jC);
                            u3.t layoutDirection = dVar.getLayoutDirection();
                            g2.a.DrawParams drawParams = aVar3.getDrawParams();
                            u3.d density = drawParams.getDensity();
                            u3.t layoutDirection2 = drawParams.getLayoutDirection();
                            final Ref.ObjectRef objectRef4 = objectRef2;
                            androidx.compose.ui.graphics.c0 canvas = drawParams.getCanvas();
                            long size = drawParams.getSize();
                            g2.a.DrawParams drawParams2 = aVar3.getDrawParams();
                            drawParams2.j(dVar);
                            drawParams2.k(layoutDirection);
                            drawParams2.i(c0Var);
                            drawParams2.l(jD);
                            c0Var.u();
                            long jA = androidx.compose.ui.graphics.i0.INSTANCE.a();
                            androidx.compose.ui.graphics.x.Companion companion = androidx.compose.ui.graphics.x.INSTANCE;
                            g2.f.L1(aVar3, jA, 0L, jD, 0.0f, null, null, companion.a(), 58, null);
                            f7 = -bounds.getLeft();
                            f8 = -bounds.getTop();
                            aVar3.getDrawContext().getTransform().d(f7, f8);
                            f10 = f8;
                            f9 = f7;
                            aVar4 = aVar3;
                            final androidx.compose.ui.graphics.j0 j0Var = j0VarB;
                            g2.f.b1(aVar4, aVar.getPath(), a0Var, 0.0f, new Stroke(f6 * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                            float f11 = 1;
                            float fIntBitsToFloat = (Float.intBitsToFloat((int) (aVar4.b() >> 32)) + f11) / Float.intBitsToFloat((int) (aVar4.b() >> 32));
                            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (aVar4.b() & 4294967295L)) + f11) / Float.intBitsToFloat((int) (aVar4.b() & 4294967295L));
                            long jH0 = aVar4.H0();
                            drawContext = aVar4.getDrawContext();
                            jB = drawContext.b();
                            drawContext.e().u();
                            drawContext.getTransform().f(fIntBitsToFloat, fIntBitsToFloat2, jH0);
                            j6 = jB;
                            g2.f.b1(aVar4, k1VarG, a0Var, 0.0f, null, null, companion.a(), 28, null);
                            drawContext.e().n();
                            drawContext.f(j6);
                            aVar4.getDrawContext().getTransform().d(-f9, -f10);
                            c0Var.n();
                            g2.a.DrawParams drawParams3 = aVar4.getDrawParams();
                            drawParams3.j(density);
                            drawParams3.k(layoutDirection2);
                            drawParams3.i(canvas);
                            drawParams3.l(size);
                            z0Var.a();
                            objectRef4.element = z0Var;
                            return dVar.q(new Function1() { // from class: androidx.compose.foundation.r
                                public final Object invoke(Object obj) {
                                    return s.Z2(bounds, objectRef4, jC, j0Var, (g2.c) obj);
                                }
                            });
                        }
                        objectRef = objectRef3;
                        g2.f.b1(aVar4, k1VarG, a0Var, 0.0f, null, null, companion.a(), 28, null);
                        drawContext.e().n();
                        drawContext.f(j6);
                        aVar4.getDrawContext().getTransform().d(-f9, -f10);
                        c0Var.n();
                        g2.a.DrawParams drawParams4 = aVar4.getDrawParams();
                        drawParams4.j(density);
                        drawParams4.k(layoutDirection2);
                        drawParams4.i(canvas);
                        drawParams4.l(size);
                        z0Var.a();
                        objectRef4.element = z0Var;
                        return dVar.q(new Function1() { // from class: androidx.compose.foundation.r
                            public final Object invoke(Object obj) {
                                return s.Z2(bounds, objectRef4, jC, j0Var, (g2.c) obj);
                            }
                        });
                    } catch (Throwable th) {
                        th = th;
                        dVar2 = drawContext;
                        dVar2.e().n();
                        dVar2.f(j6);
                        throw th;
                    }
                    drawContext.getTransform().f(fIntBitsToFloat, fIntBitsToFloat2, jH0);
                    j6 = jB;
                } catch (Throwable th2) {
                    th = th2;
                    dVar2 = drawContext;
                    j6 = jB;
                }
                g2.f.b1(aVar4, aVar.getPath(), a0Var, 0.0f, new Stroke(f6 * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                float f12 = 1;
                float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (aVar4.b() >> 32)) + f12) / Float.intBitsToFloat((int) (aVar4.b() >> 32));
                float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (aVar4.b() & 4294967295L)) + f12) / Float.intBitsToFloat((int) (aVar4.b() & 4294967295L));
                long jH1 = aVar4.H0();
                drawContext = aVar4.getDrawContext();
                jB = drawContext.b();
                drawContext.e().u();
            } catch (Throwable th3) {
                th = th3;
                aVar4.getDrawContext().getTransform().d(-f9, -f10);
                throw th;
            }
            f10 = f8;
            f9 = f7;
            aVar4 = aVar3;
            final androidx.compose.ui.graphics.j0 j0Var2 = j0VarB;
        } catch (Throwable th4) {
            th = th4;
            f9 = f7;
            f10 = f8;
            aVar4 = aVar3;
        }
        objectRef2 = objectRef;
        z0VarB = androidx.compose.ui.graphics.b1.b((int) (jC >> 32), (int) (jC & 4294967295L), i6, false, null, 24, null);
        borderCache2.imageBitmap = z0VarB;
        c0VarA = androidx.compose.ui.graphics.e0.a(z0VarB);
        borderCache2.canvas = c0VarA;
        androidx.compose.ui.graphics.z0 z0Var2 = z0VarB;
        androidx.compose.ui.graphics.c0 c0Var2 = c0VarA;
        aVar2 = borderCache2.canvasDrawScope;
        if (aVar2 == null) {
            aVar2 = new g2.a();
            borderCache2.canvasDrawScope = aVar2;
        }
        aVar3 = aVar2;
        long jD2 = u3.s.d(jC);
        u3.t layoutDirection3 = dVar.getLayoutDirection();
        g2.a.DrawParams drawParams5 = aVar3.getDrawParams();
        u3.d density2 = drawParams5.getDensity();
        u3.t layoutDirection4 = drawParams5.getLayoutDirection();
        final Ref.ObjectRef objectRef5 = objectRef2;
        androidx.compose.ui.graphics.c0 canvas2 = drawParams5.getCanvas();
        long size2 = drawParams5.getSize();
        g2.a.DrawParams drawParams6 = aVar3.getDrawParams();
        drawParams6.j(dVar);
        drawParams6.k(layoutDirection3);
        drawParams6.i(c0Var2);
        drawParams6.l(jD2);
        c0Var2.u();
        long jA2 = androidx.compose.ui.graphics.i0.INSTANCE.a();
        androidx.compose.ui.graphics.x.Companion companion2 = androidx.compose.ui.graphics.x.INSTANCE;
        g2.f.L1(aVar3, jA2, 0L, jD2, 0.0f, null, null, companion2.a(), 58, null);
        f7 = -bounds.getLeft();
        f8 = -bounds.getTop();
        aVar3.getDrawContext().getTransform().d(f7, f8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y2(androidx.compose.ui.graphics.g1.a aVar, androidx.compose.ui.graphics.a0 a0Var, g2.c cVar) {
        cVar.M0();
        g2.f.b1(cVar, aVar.getPath(), a0Var, 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(e2.g gVar, Ref.ObjectRef objectRef, long j6, androidx.compose.ui.graphics.j0 j0Var, g2.c cVar) {
        cVar.M0();
        float left = gVar.getLeft();
        float top = gVar.getTop();
        cVar.getDrawContext().getTransform().d(left, top);
        try {
            g2.f.t1(cVar, (androidx.compose.ui.graphics.z0) objectRef.element, 0L, j6, 0L, 0L, 0.0f, null, j0Var, 0, 0, 890, null);
            return Unit.INSTANCE;
        } finally {
            cVar.getDrawContext().getTransform().d(-left, -top);
        }
    }

    private final c2.i a3(c2.d dVar, final androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.graphics.g1.c cVar, final long j6, final long j7, final boolean z6, final float f6) {
        if (e2.j.h(cVar.getRoundRect())) {
            final long topLeftCornerRadius = cVar.getRoundRect().getTopLeftCornerRadius();
            final float f7 = f6 / 2;
            final Stroke stroke = new Stroke(f6, 0.0f, 0, 0, null, 30, null);
            return dVar.q(new Function1() { // from class: androidx.compose.foundation.o
                public final Object invoke(Object obj) {
                    return s.b3(z6, a0Var, topLeftCornerRadius, f7, f6, j6, j7, stroke, (g2.c) obj);
                }
            });
        }
        if (this.borderCache == null) {
            this.borderCache = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = this.borderCache;
        Intrinsics.checkNotNull(borderCache);
        final androidx.compose.ui.graphics.k1 k1VarL = m.l(borderCache.g(), cVar.getRoundRect(), f6, z6);
        return dVar.q(new Function1() { // from class: androidx.compose.foundation.p
            public final Object invoke(Object obj) {
                return s.c3(k1VarL, a0Var, (g2.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b3(boolean z6, androidx.compose.ui.graphics.a0 a0Var, long j6, float f6, float f7, long j7, long j8, Stroke stroke, g2.c cVar) {
        cVar.M0();
        if (z6) {
            g2.f.w1(cVar, a0Var, 0L, 0L, j6, 0.0f, null, null, 0, 246, null);
        } else if (Float.intBitsToFloat((int) (j6 >> 32)) < f6) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.b() >> 32)) - f7;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.b() & 4294967295L)) - f7;
            int iA = androidx.compose.ui.graphics.h0.INSTANCE.a();
            g2.d drawContext = cVar.getDrawContext();
            long jB = drawContext.b();
            drawContext.e().u();
            try {
                drawContext.getTransform().c(f7, f7, fIntBitsToFloat, fIntBitsToFloat2, iA);
                g2.f.w1(cVar, a0Var, 0L, 0L, j6, 0.0f, null, null, 0, 246, null);
            } finally {
                drawContext.e().n();
                drawContext.f(jB);
            }
        } else {
            g2.f.w1(cVar, a0Var, j7, j8, m.q(j6, f6), 0.0f, stroke, null, 0, 208, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c3(androidx.compose.ui.graphics.k1 k1Var, androidx.compose.ui.graphics.a0 a0Var, g2.c cVar) {
        cVar.M0();
        g2.f.b1(cVar, k1Var, a0Var, 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final c2.i d3(s sVar, c2.d dVar) throws NoWhenBranchMatchedException {
        if (dVar.V1(sVar.width) < 0.0f || e2.k.h(dVar.b()) <= 0.0f) {
            return m.m(dVar);
        }
        float f6 = 2;
        float fMin = Math.min(u3.h.l(sVar.width, u3.h.INSTANCE.a()) ? 1.0f : (float) Math.ceil(dVar.V1(sVar.width)), (float) Math.ceil(e2.k.h(dVar.b()) / f6));
        float f7 = fMin / f6;
        long jE = e2.e.e((((long) Float.floatToRawIntBits(f7)) & 4294967295L) | (((long) Float.floatToRawIntBits(f7)) << 32));
        long jD = e2.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.b() & 4294967295L)) - fMin)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.b() >> 32)) - fMin)) << 32));
        boolean z6 = f6 * fMin > e2.k.h(dVar.b());
        androidx.compose.ui.graphics.g1 g1VarA = sVar.shape.a(dVar.b(), dVar.getLayoutDirection(), dVar);
        if (g1VarA instanceof androidx.compose.ui.graphics.g1.a) {
            return sVar.X2(dVar, sVar.brush, (androidx.compose.ui.graphics.g1.a) g1VarA, z6, fMin);
        }
        if (g1VarA instanceof androidx.compose.ui.graphics.g1.c) {
            return sVar.a3(dVar, sVar.brush, (androidx.compose.ui.graphics.g1.c) g1VarA, jE, jD, z6, fMin);
        }
        if (g1VarA instanceof androidx.compose.ui.graphics.g1.b) {
            return m.o(dVar, sVar.brush, jE, jD, z6, fMin);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void B0(androidx.compose.ui.graphics.x1 x1Var) {
        if (Intrinsics.areEqual(this.shape, x1Var)) {
            return;
        }
        this.shape = x1Var;
        this.drawWithCacheModifierNode.B1();
    }

    @Override // w2.c2
    public void D0(p004d3.f0 f0Var) {
    }

    @Override // w2.c2
    /* JADX INFO: renamed from: S0, reason: from getter */
    public boolean getIsImportantForBounds() {
        return this.isImportantForBounds;
    }

    public final void e3(androidx.compose.ui.graphics.a0 a0Var) {
        if (Intrinsics.areEqual(this.brush, a0Var)) {
            return;
        }
        this.brush = a0Var;
        this.drawWithCacheModifierNode.B1();
    }

    public final void f3(float f6) {
        if (u3.h.l(this.width, f6)) {
            return;
        }
        this.width = f6;
        this.drawWithCacheModifierNode.B1();
    }

    @Override // androidx.compose.ui.Modifier.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    private s(float f6, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.graphics.x1 x1Var) {
        this.width = f6;
        this.brush = a0Var;
        this.shape = x1Var;
        this.drawWithCacheModifierNode = (c2.c) M2(androidx.compose.ui.draw.b.a(new Function1() { // from class: androidx.compose.foundation.n
            public final Object invoke(Object obj) {
                return s.d3(this.f4010a, (c2.d) obj);
            }
        }));
    }
}
