package androidx.compose.foundation;

import androidx.compose.ui.graphics.SolidColor;
import j2.Stroke;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0014\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001b\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010(\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R*\u00104\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\f\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010A\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Landroidx/compose/foundation/s;", "Lz2/m;", "Lz2/c2;", "Lx3/h;", "widthParameter", "Landroidx/compose/ui/graphics/a0;", "brushParameter", "Landroidx/compose/ui/graphics/x1;", "shapeParameter", "<init>", "(FLandroidx/compose/ui/graphics/a0;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lf2/d;", "brush", "Landroidx/compose/ui/graphics/g1$a;", "outline", "", "fillArea", "", "strokeWidth", "Lf2/i;", "X2", "(Lf2/d;Landroidx/compose/ui/graphics/a0;Landroidx/compose/ui/graphics/g1$a;ZF)Lf2/i;", "Landroidx/compose/ui/graphics/g1$c;", "Lh2/e;", "topLeft", "Lh2/k;", "borderSize", "a3", "(Lf2/d;Landroidx/compose/ui/graphics/a0;Landroidx/compose/ui/graphics/g1$c;JJZF)Lf2/i;", "Lg3/g0;", "", "C0", "(Lg3/g0;)V", "c", "Z", "q2", "()Z", "shouldAutoInvalidate", "d", "S0", "isImportantForBounds", "Landroidx/compose/foundation/j;", "e", "Landroidx/compose/foundation/j;", "borderCache", "value", "f", "F", "getWidth-D9Ej5fM", "()F", "f3", "(F)V", "width", "g", "Landroidx/compose/ui/graphics/a0;", "getBrush", "()Landroidx/compose/ui/graphics/a0;", "e3", "(Landroidx/compose/ui/graphics/a0;)V", "h", "Landroidx/compose/ui/graphics/x1;", "getShape", "()Landroidx/compose/ui/graphics/x1;", "z0", "(Landroidx/compose/ui/graphics/x1;)V", "shape", "Lf2/c;", "i", "Lf2/c;", "drawWithCacheModifierNode", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Border.kt\nandroidx/compose/foundation/BorderCache\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 11 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 14 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,477:1\n57#2,6:478\n30#3:484\n80#4:485\n60#4:498\n70#4:502\n85#4:508\n90#4:510\n60#4:538\n70#4:541\n53#4,3:577\n60#4:581\n70#4:584\n53#4,3:586\n60#4:597\n60#4:600\n70#4:603\n374#5,11:486\n385#5:500\n386#5,4:503\n390#5,2:511\n388#5,6:513\n396#5,3:520\n401#5,2:532\n403#5:565\n404#5,2:574\n57#6:497\n61#6:501\n57#6:537\n61#6:540\n57#6:580\n61#6:583\n57#6:599\n61#6:602\n22#7:499\n22#7:539\n22#7:582\n22#7:598\n22#7:601\n22#7:604\n54#8:507\n59#8:509\n1#9:519\n536#10,9:523\n545#10,8:566\n120#11,3:534\n167#11,6:542\n249#11,14:548\n124#11,3:562\n120#11,7:589\n209#11:605\n249#11,14:606\n30#12:576\n33#13:585\n48#14:596\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n*L\n245#1:478,6\n245#1:484\n245#1:485\n252#1:498\n252#1:502\n252#1:508\n252#1:510\n267#1:538\n267#1:541\n174#1:577,3\n175#1:581\n175#1:584\n175#1:586,3\n308#1:597\n316#1:600\n317#1:603\n252#1:486,11\n252#1:500\n252#1:503,4\n252#1:511,2\n252#1:513,6\n252#1:520,3\n252#1:532,2\n252#1:565\n252#1:574,2\n252#1:497\n252#1:501\n267#1:537\n267#1:540\n175#1:580\n175#1:583\n316#1:599\n317#1:602\n252#1:499\n267#1:539\n175#1:582\n308#1:598\n316#1:601\n317#1:604\n252#1:507\n252#1:509\n252#1:519\n252#1:523,9\n252#1:566,8\n255#1:534,3\n267#1:542,6\n267#1:548,14\n255#1:562,3\n281#1:589,7\n313#1:605\n313#1:606,14\n174#1:576\n175#1:585\n308#1:596\n*E\n"})
public final class s extends z2.m implements z2.c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean isImportantForBounds;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private BorderCache borderCache;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float width;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.compose.ui.graphics.a0 brush;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.compose.ui.graphics.x1 shape;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f2.c drawWithCacheModifierNode;

    public /* synthetic */ s(float f6, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.graphics.x1 x1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, a0Var, x1Var);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:42:0x0154  */
    private final f2.i X2(f2.d dVar, final androidx.compose.ui.graphics.a0 a0Var, final androidx.compose.ui.graphics.g1.a aVar, boolean z5, float f6) throws Throwable {
        int iB;
        androidx.compose.ui.graphics.j0 j0VarB;
        boolean z6;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        j2.a aVar2;
        j2.a aVar3;
        float f7;
        float f8;
        float f9;
        float f10;
        j2.a aVar4;
        j2.d drawContext;
        long jB;
        j2.d dVar2;
        long j6;
        if (z5) {
            return dVar.q(new Function1() { // from class: androidx.compose.foundation.q
                public final Object invoke(Object obj) {
                    return s.Y2(aVar, a0Var, (j2.c) obj);
                }
            });
        }
        if (a0Var instanceof SolidColor) {
            iB = androidx.compose.ui.graphics.a1.INSTANCE.a();
            j0VarB = androidx.compose.ui.graphics.j0.Companion.b(androidx.compose.ui.graphics.j0.INSTANCE, androidx.compose.ui.graphics.i0.q(((SolidColor) a0Var).getValue(), 1.0f, 0.0f, 0.0f, 0.0f, 14, null), 0, 2, null);
        } else {
            iB = androidx.compose.ui.graphics.a1.INSTANCE.b();
            j0VarB = null;
        }
        int i6 = iB;
        final h2.g bounds = aVar.getPath().getBounds();
        if (this.borderCache == null) {
            this.borderCache = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = this.borderCache;
        Intrinsics.checkNotNull(borderCache);
        androidx.compose.ui.graphics.k1 k1VarG = borderCache.g();
        k1VarG.reset();
        androidx.compose.ui.graphics.k1.e(k1VarG, bounds, null, 2, null);
        k1VarG.w(k1VarG, aVar.getPath(), androidx.compose.ui.graphics.o1.INSTANCE.a());
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final long jC = x3.r.c((((long) ((int) Math.ceil(bounds.getBottom() - bounds.getTop()))) & 4294967295L) | (((long) ((int) Math.ceil(bounds.getRight() - bounds.getLeft()))) << 32));
        BorderCache borderCache2 = this.borderCache;
        Intrinsics.checkNotNull(borderCache2);
        androidx.compose.ui.graphics.z0 z0VarB = borderCache2.imageBitmap;
        androidx.compose.ui.graphics.c0 c0VarA = borderCache2.canvas;
        androidx.compose.ui.graphics.a1 a1VarF = z0VarB != null ? androidx.compose.ui.graphics.a1.f(z0VarB.b()) : null;
        if (!(a1VarF == null ? false : androidx.compose.ui.graphics.a1.i(a1VarF.getValue(), androidx.compose.ui.graphics.a1.INSTANCE.b()))) {
            z6 = androidx.compose.ui.graphics.a1.h(i6, z0VarB != null ? androidx.compose.ui.graphics.a1.f(z0VarB.b()) : null);
        }
        try {
            try {
                try {
                    try {
                        if (z0VarB != null && c0VarA != null) {
                            objectRef = objectRef3;
                            if (Float.intBitsToFloat((int) (dVar.b() >> 32)) <= z0VarB.getWidth() && Float.intBitsToFloat((int) (dVar.b() & 4294967295L)) <= z0VarB.getHeight() && z6) {
                                objectRef2 = objectRef;
                            }
                            androidx.compose.ui.graphics.z0 z0Var = z0VarB;
                            androidx.compose.ui.graphics.c0 c0Var = c0VarA;
                            aVar2 = borderCache2.canvasDrawScope;
                            if (aVar2 == null) {
                                aVar2 = new j2.a();
                                borderCache2.canvasDrawScope = aVar2;
                            }
                            aVar3 = aVar2;
                            long jD = x3.s.d(jC);
                            x3.t layoutDirection = dVar.getLayoutDirection();
                            j2.a.DrawParams drawParams = aVar3.getDrawParams();
                            x3.d density = drawParams.getDensity();
                            x3.t layoutDirection2 = drawParams.getLayoutDirection();
                            final Ref.ObjectRef objectRef4 = objectRef2;
                            androidx.compose.ui.graphics.c0 canvas = drawParams.getCanvas();
                            long size = drawParams.getSize();
                            j2.a.DrawParams drawParams2 = aVar3.getDrawParams();
                            drawParams2.j(dVar);
                            drawParams2.k(layoutDirection);
                            drawParams2.i(c0Var);
                            drawParams2.l(jD);
                            c0Var.u();
                            long jA = androidx.compose.ui.graphics.i0.INSTANCE.a();
                            androidx.compose.ui.graphics.x.Companion companion = androidx.compose.ui.graphics.x.INSTANCE;
                            j2.f.O1(aVar3, jA, 0L, jD, 0.0f, null, null, companion.a(), 58, null);
                            f7 = -bounds.getLeft();
                            f8 = -bounds.getTop();
                            aVar3.getDrawContext().getTransform().d(f7, f8);
                            f10 = f8;
                            f9 = f7;
                            aVar4 = aVar3;
                            final androidx.compose.ui.graphics.j0 j0Var = j0VarB;
                            j2.f.a1(aVar4, aVar.getPath(), a0Var, 0.0f, new Stroke(f6 * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                            float f11 = 1;
                            float fIntBitsToFloat = (Float.intBitsToFloat((int) (aVar4.b() >> 32)) + f11) / Float.intBitsToFloat((int) (aVar4.b() >> 32));
                            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (aVar4.b() & 4294967295L)) + f11) / Float.intBitsToFloat((int) (aVar4.b() & 4294967295L));
                            long jI0 = aVar4.I0();
                            drawContext = aVar4.getDrawContext();
                            jB = drawContext.b();
                            drawContext.d().u();
                            drawContext.getTransform().f(fIntBitsToFloat, fIntBitsToFloat2, jI0);
                            j6 = jB;
                            j2.f.a1(aVar4, k1VarG, a0Var, 0.0f, null, null, companion.a(), 28, null);
                            drawContext.d().o();
                            drawContext.e(j6);
                            aVar4.getDrawContext().getTransform().d(-f9, -f10);
                            c0Var.o();
                            j2.a.DrawParams drawParams3 = aVar4.getDrawParams();
                            drawParams3.j(density);
                            drawParams3.k(layoutDirection2);
                            drawParams3.i(canvas);
                            drawParams3.l(size);
                            z0Var.a();
                            objectRef4.element = z0Var;
                            return dVar.q(new Function1() { // from class: androidx.compose.foundation.r
                                public final Object invoke(Object obj) {
                                    return s.Z2(bounds, objectRef4, jC, j0Var, (j2.c) obj);
                                }
                            });
                        }
                        objectRef = objectRef3;
                        j2.f.a1(aVar4, k1VarG, a0Var, 0.0f, null, null, companion.a(), 28, null);
                        drawContext.d().o();
                        drawContext.e(j6);
                        aVar4.getDrawContext().getTransform().d(-f9, -f10);
                        c0Var.o();
                        j2.a.DrawParams drawParams4 = aVar4.getDrawParams();
                        drawParams4.j(density);
                        drawParams4.k(layoutDirection2);
                        drawParams4.i(canvas);
                        drawParams4.l(size);
                        z0Var.a();
                        objectRef4.element = z0Var;
                        return dVar.q(new Function1() { // from class: androidx.compose.foundation.r
                            public final Object invoke(Object obj) {
                                return s.Z2(bounds, objectRef4, jC, j0Var, (j2.c) obj);
                            }
                        });
                    } catch (Throwable th) {
                        th = th;
                        dVar2 = drawContext;
                        dVar2.d().o();
                        dVar2.e(j6);
                        throw th;
                    }
                    drawContext.getTransform().f(fIntBitsToFloat, fIntBitsToFloat2, jI0);
                    j6 = jB;
                } catch (Throwable th2) {
                    th = th2;
                    dVar2 = drawContext;
                    j6 = jB;
                }
                j2.f.a1(aVar4, aVar.getPath(), a0Var, 0.0f, new Stroke(f6 * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                float f12 = 1;
                float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (aVar4.b() >> 32)) + f12) / Float.intBitsToFloat((int) (aVar4.b() >> 32));
                float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (aVar4.b() & 4294967295L)) + f12) / Float.intBitsToFloat((int) (aVar4.b() & 4294967295L));
                long jI1 = aVar4.I0();
                drawContext = aVar4.getDrawContext();
                jB = drawContext.b();
                drawContext.d().u();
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
            aVar2 = new j2.a();
            borderCache2.canvasDrawScope = aVar2;
        }
        aVar3 = aVar2;
        long jD2 = x3.s.d(jC);
        x3.t layoutDirection3 = dVar.getLayoutDirection();
        j2.a.DrawParams drawParams5 = aVar3.getDrawParams();
        x3.d density2 = drawParams5.getDensity();
        x3.t layoutDirection4 = drawParams5.getLayoutDirection();
        final Ref.ObjectRef objectRef5 = objectRef2;
        androidx.compose.ui.graphics.c0 canvas2 = drawParams5.getCanvas();
        long size2 = drawParams5.getSize();
        j2.a.DrawParams drawParams6 = aVar3.getDrawParams();
        drawParams6.j(dVar);
        drawParams6.k(layoutDirection3);
        drawParams6.i(c0Var2);
        drawParams6.l(jD2);
        c0Var2.u();
        long jA2 = androidx.compose.ui.graphics.i0.INSTANCE.a();
        androidx.compose.ui.graphics.x.Companion companion2 = androidx.compose.ui.graphics.x.INSTANCE;
        j2.f.O1(aVar3, jA2, 0L, jD2, 0.0f, null, null, companion2.a(), 58, null);
        f7 = -bounds.getLeft();
        f8 = -bounds.getTop();
        aVar3.getDrawContext().getTransform().d(f7, f8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y2(androidx.compose.ui.graphics.g1.a aVar, androidx.compose.ui.graphics.a0 a0Var, j2.c cVar) {
        cVar.O0();
        j2.f.a1(cVar, aVar.getPath(), a0Var, 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(h2.g gVar, Ref.ObjectRef objectRef, long j6, androidx.compose.ui.graphics.j0 j0Var, j2.c cVar) {
        cVar.O0();
        float left = gVar.getLeft();
        float top = gVar.getTop();
        cVar.getDrawContext().getTransform().d(left, top);
        try {
            j2.f.U(cVar, (androidx.compose.ui.graphics.z0) objectRef.element, 0L, j6, 0L, 0L, 0.0f, null, j0Var, 0, 0, 890, null);
            return Unit.INSTANCE;
        } finally {
            cVar.getDrawContext().getTransform().d(-left, -top);
        }
    }

    private final f2.i a3(f2.d dVar, final androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.graphics.g1.c cVar, final long j6, final long j7, final boolean z5, final float f6) {
        if (h2.j.h(cVar.getRoundRect())) {
            final long topLeftCornerRadius = cVar.getRoundRect().getTopLeftCornerRadius();
            final float f7 = f6 / 2;
            final Stroke stroke = new Stroke(f6, 0.0f, 0, 0, null, 30, null);
            return dVar.q(new Function1() { // from class: androidx.compose.foundation.o
                public final Object invoke(Object obj) {
                    return s.b3(z5, a0Var, topLeftCornerRadius, f7, f6, j6, j7, stroke, (j2.c) obj);
                }
            });
        }
        if (this.borderCache == null) {
            this.borderCache = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = this.borderCache;
        Intrinsics.checkNotNull(borderCache);
        final androidx.compose.ui.graphics.k1 k1VarL = m.l(borderCache.g(), cVar.getRoundRect(), f6, z5);
        return dVar.q(new Function1() { // from class: androidx.compose.foundation.p
            public final Object invoke(Object obj) {
                return s.c3(k1VarL, a0Var, (j2.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b3(boolean z5, androidx.compose.ui.graphics.a0 a0Var, long j6, float f6, float f7, long j7, long j8, Stroke stroke, j2.c cVar) {
        cVar.O0();
        if (z5) {
            j2.f.F0(cVar, a0Var, 0L, 0L, j6, 0.0f, null, null, 0, 246, null);
        } else if (Float.intBitsToFloat((int) (j6 >> 32)) < f6) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.b() >> 32)) - f7;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.b() & 4294967295L)) - f7;
            int iA = androidx.compose.ui.graphics.h0.INSTANCE.a();
            j2.d drawContext = cVar.getDrawContext();
            long jB = drawContext.b();
            drawContext.d().u();
            try {
                drawContext.getTransform().c(f7, f7, fIntBitsToFloat, fIntBitsToFloat2, iA);
                j2.f.F0(cVar, a0Var, 0L, 0L, j6, 0.0f, null, null, 0, 246, null);
            } finally {
                drawContext.d().o();
                drawContext.e(jB);
            }
        } else {
            j2.f.F0(cVar, a0Var, j7, j8, m.q(j6, f6), 0.0f, stroke, null, 0, 208, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c3(androidx.compose.ui.graphics.k1 k1Var, androidx.compose.ui.graphics.a0 a0Var, j2.c cVar) {
        cVar.O0();
        j2.f.a1(cVar, k1Var, a0Var, 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final f2.i d3(s sVar, f2.d dVar) throws NoWhenBranchMatchedException {
        if (dVar.T1(sVar.width) < 0.0f || h2.k.j(dVar.b()) <= 0.0f) {
            return m.m(dVar);
        }
        float f6 = 2;
        float fMin = Math.min(x3.h.j(sVar.width, x3.h.INSTANCE.a()) ? 1.0f : (float) Math.ceil(dVar.T1(sVar.width)), (float) Math.ceil(h2.k.j(dVar.b()) / f6));
        float f7 = fMin / f6;
        long jE = h2.e.e((((long) Float.floatToRawIntBits(f7)) & 4294967295L) | (((long) Float.floatToRawIntBits(f7)) << 32));
        long jD = h2.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.b() & 4294967295L)) - fMin)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.b() >> 32)) - fMin)) << 32));
        boolean z5 = f6 * fMin > h2.k.j(dVar.b());
        androidx.compose.ui.graphics.g1 g1VarA = sVar.shape.a(dVar.b(), dVar.getLayoutDirection(), dVar);
        if (g1VarA instanceof androidx.compose.ui.graphics.g1.a) {
            return sVar.X2(dVar, sVar.brush, (androidx.compose.ui.graphics.g1.a) g1VarA, z5, fMin);
        }
        if (g1VarA instanceof androidx.compose.ui.graphics.g1.c) {
            return sVar.a3(dVar, sVar.brush, (androidx.compose.ui.graphics.g1.c) g1VarA, jE, jD, z5, fMin);
        }
        if (g1VarA instanceof androidx.compose.ui.graphics.g1.b) {
            return m.o(dVar, sVar.brush, jE, jD, z5, fMin);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // z2.c2
    public void C0(@NotNull p002g3.g0 g0Var) {
    }

    @Override // z2.c2
    /* JADX INFO: renamed from: S0, reason: from getter */
    public boolean getIsImportantForBounds() {
        return this.isImportantForBounds;
    }

    public final void e3(@NotNull androidx.compose.ui.graphics.a0 a0Var) {
        if (Intrinsics.areEqual(this.brush, a0Var)) {
            return;
        }
        this.brush = a0Var;
        this.drawWithCacheModifierNode.B1();
    }

    public final void f3(float f6) {
        if (x3.h.j(this.width, f6)) {
            return;
        }
        this.width = f6;
        this.drawWithCacheModifierNode.B1();
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    public final void z0(@NotNull androidx.compose.ui.graphics.x1 x1Var) {
        if (Intrinsics.areEqual(this.shape, x1Var)) {
            return;
        }
        this.shape = x1Var;
        this.drawWithCacheModifierNode.B1();
    }

    private s(float f6, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.graphics.x1 x1Var) {
        this.width = f6;
        this.brush = a0Var;
        this.shape = x1Var;
        this.drawWithCacheModifierNode = (f2.c) M2(androidx.compose.ui.draw.b.a(new Function1() { // from class: androidx.compose.foundation.n
            public final Object invoke(Object obj) {
                return s.d3(this.f4199a, (f2.d) obj);
            }
        }));
    }
}
