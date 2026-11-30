package a1;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.h3;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.q3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0015\u001a\u00020\u000b*\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u001a\u001a\u00020\u0019*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010 \u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0001¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"La1/r;", "offsetProvider", "", "isStartHandle", "Lr3/i;", "direction", "handlesCrossed", "Lu3/k;", "minTouchTargetSize", "", "lineHeight", "Landroidx/compose/ui/Modifier;", "modifier", "", "g", "(La1/r;ZLr3/i;ZJFLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function0;", "iconVisible", "isLeft", "h", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "m", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Z)Landroidx/compose/ui/Modifier;", "Lc2/d;", "radius", "Landroidx/compose/ui/graphics/z0;", "l", "(Lc2/d;F)Landroidx/compose/ui/graphics/z0;", "positionProvider", "Ly1/e;", "handleReferencePoint", "content", "e", "(La1/r;Ly1/e;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,231:1\n1282#2,6:232\n1282#2,6:268\n75#3:238\n33#4:239\n33#4:252\n53#5,3:240\n53#5,3:253\n53#5,3:257\n536#6,9:243\n545#6,8:260\n30#7:256\n273#7:274\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n*L\n72#1:232,6\n222#1:268,6\n84#1:238\n201#1:239\n208#1:252\n201#1:240,3\n208#1:253,3\n210#1:257,3\n197#1:243,9\n197#1:260,8\n210#1:256\n79#1:274\n*E\n"})
public final class g {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h3 f50a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f51b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f52c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Modifier f53d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r f54e;

        /* JADX INFO: renamed from: a1.g$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$SelectionHandle$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,231:1\n363#2:232\n99#3:233\n97#3,8:234\n106#3:278\n80#4,6:242\n87#4,3:257\n90#4,2:266\n94#4:277\n391#5,9:248\n400#5:268\n401#5,2:275\n4360#6,6:260\n1282#7,6:269\n1282#7,6:279\n273#8:285\n273#8:286\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$SelectionHandle$1$1\n*L\n87#1:232\n97#1:233\n97#1:234,8\n97#1:278\n97#1:242,6\n97#1:257,3\n97#1:266,2\n97#1:277\n97#1:248,9\n97#1:268\n97#1:275,2\n97#1:260,6\n107#1:269,6\n114#1:279,6\n107#1:285\n114#1:286\n*E\n"})
        static final class C0000a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f55a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f56b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Modifier f57c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ r f58d;

            C0000a(long j6, boolean z6, Modifier modifier, r rVar) {
                this.f55a = j6;
                this.f56b = z6;
                this.f57c = modifier;
                this.f58d = rVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean d(r rVar) {
                return (rVar.a() & 9223372034707292159L) != 9205357640488583168L;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean e(r rVar) {
                return (rVar.a() & 9223372034707292159L) != 9205357640488583168L;
            }

            public final void c(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1260045569, i6, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous>.<anonymous> (AndroidSelectionHandles.android.kt:86)");
                }
                if (this.f55a != 9205357640488583168L) {
                    composer.v(3458246);
                    androidx.compose.foundation.layout.i.e eVarB = this.f56b ? androidx.compose.foundation.layout.i.a.f3449a.b() : androidx.compose.foundation.layout.i.a.f3449a.a();
                    Modifier modifierP = g3.p(this.f57c, u3.k.h(this.f55a), u3.k.g(this.f55a), 0.0f, 0.0f, 12, null);
                    final r rVar = this.f58d;
                    boolean z6 = this.f56b;
                    u2.d0 d0VarB = b3.b(eVarB, y1.e.INSTANCE.l(), composer, 0);
                    int iHashCode = Long.hashCode(p008k1.g.b(composer, 0));
                    p008k1.c0 c0VarI = composer.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composer, modifierP);
                    w2.g.Companion companion = w2.g.INSTANCE;
                    Function0<w2.g> function0A = companion.a();
                    if (composer.E() == null) {
                        p008k1.g.d();
                    }
                    composer.n();
                    if (composer.getInserting()) {
                        composer.V(function0A);
                    } else {
                        composer.j();
                    }
                    Composer composerA = q3.a(composer);
                    q3.b(composerA, d0VarB, companion.e());
                    q3.b(composerA, c0VarI, companion.g());
                    Function2<w2.g, Integer, Unit> function2B = companion.b();
                    if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, companion.f());
                    f3 f3Var = f3.f3382a;
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    boolean zR = composer.R(rVar);
                    Object objO = composer.O();
                    if (zR || objO == Composer.INSTANCE.a()) {
                        objO = new Function0() { // from class: a1.e
                            public final Object invoke() {
                                return Boolean.valueOf(g.a.C0000a.d(rVar));
                            }
                        };
                        composer.I(objO);
                    }
                    g.h(companion2, (Function0) objO, z6, composer, 6);
                    composer.l();
                    composer.t();
                } else {
                    composer.v(4389176);
                    Modifier modifier = this.f57c;
                    boolean zR2 = composer.R(this.f58d);
                    final r rVar2 = this.f58d;
                    Object objO2 = composer.O();
                    if (zR2 || objO2 == Composer.INSTANCE.a()) {
                        objO2 = new Function0() { // from class: a1.f
                            public final Object invoke() {
                                return Boolean.valueOf(g.a.C0000a.e(rVar2));
                            }
                        };
                        composer.I(objO2);
                    }
                    g.h(modifier, (Function0) objO2, this.f56b, composer, 0);
                    composer.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                c((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        a(h3 h3Var, long j6, boolean z6, Modifier modifier, r rVar) {
            this.f50a = h3Var;
            this.f51b = j6;
            this.f52c = z6;
            this.f53d = modifier;
            this.f54e = rVar;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1365123137, i6, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:85)");
            }
            p008k1.b0.c(androidx.compose.ui.platform.g1.s().d(this.f50a), s1.v.e(1260045569, true, new C0000a(this.f51b, this.f52c, this.f53d, this.f54e), composer, 54), composer, p008k1.h2.f19058i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$drawSelectionHandle$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,231:1\n75#2:232\n1282#3,6:233\n167#4,6:239\n249#4,14:245\n57#5:259\n60#6:260\n22#7:261\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$drawSelectionHandle$1\n*L\n130#1:232\n131#1:233,6\n140#1:239,6\n140#1:245,14\n132#1:259\n132#1:260\n132#1:261\n*E\n"})
    static final class b implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f59a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f60b;

        b(Function0<Boolean> function0, boolean z6) {
            this.f59a = function0;
            this.f60b = z6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final c2.i d(long j6, final Function0 function0, final boolean z6, c2.d dVar) {
            final androidx.compose.ui.graphics.z0 z0VarL = g.l(dVar, Float.intBitsToFloat((int) (dVar.b() >> 32)) / 2.0f);
            final androidx.compose.ui.graphics.j0 j0VarB = androidx.compose.ui.graphics.j0.Companion.b(androidx.compose.ui.graphics.j0.INSTANCE, j6, 0, 2, null);
            return dVar.q(new Function1() { // from class: a1.h
                public final Object invoke(Object obj) {
                    return g.b.e(function0, z6, z0VarL, j0VarB, (g2.c) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(Function0 function0, boolean z6, androidx.compose.ui.graphics.z0 z0Var, androidx.compose.ui.graphics.j0 j0Var, g2.c cVar) {
            cVar.M0();
            if (!((Boolean) function0.invoke()).booleanValue()) {
                return Unit.INSTANCE;
            }
            if (z6) {
                long jH0 = cVar.H0();
                g2.d drawContext = cVar.getDrawContext();
                long jB = drawContext.b();
                drawContext.e().u();
                try {
                    drawContext.getTransform().f(-1.0f, 1.0f, jH0);
                    g2.f.f2(cVar, z0Var, 0L, 0.0f, null, j0Var, 0, 46, null);
                } finally {
                    drawContext.e().n();
                    drawContext.f(jB);
                }
            } else {
                g2.f.f2(cVar, z0Var, 0L, 0.0f, null, j0Var, 0, 46, null);
            }
            return Unit.INSTANCE;
        }

        public final Modifier c(Modifier modifier, Composer composer, int i6) {
            composer.v(-196777734);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-196777734, i6, -1, "androidx.compose.foundation.text.selection.drawSelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:129)");
            }
            final long selectionHandleColor = ((SelectionColors) composer.p(q2.c())).getSelectionHandleColor();
            boolean zA = composer.A(selectionHandleColor) | composer.changed(this.f59a) | composer.w(this.f60b);
            final Function0<Boolean> function0 = this.f59a;
            final boolean z6 = this.f60b;
            Object objO = composer.O();
            if (zA || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: a1.i
                    public final Object invoke(Object obj) {
                        return g.b.d(selectionHandleColor, function0, z6, (c2.d) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierC = androidx.compose.ui.draw.b.c(modifier, (Function1) objO);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return modifierC;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return c((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    public static final void e(final r rVar, final y1.e eVar, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-1090171650);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? composerD.changed(rVar) : composerD.R(rVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(eVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function2) ? 256 : 128;
        }
        boolean z6 = false;
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1090171650, i7, -1, "androidx.compose.foundation.text.selection.HandlePopup (AndroidSelectionHandles.android.kt:219)");
            }
            boolean z7 = (i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32;
            if ((i7 & 14) == 4 || ((i7 & 8) != 0 && composerD.changed(rVar))) {
                z6 = true;
            }
            boolean z8 = z7 | z6;
            Object objO = composerD.O();
            if (z8 || objO == Composer.INSTANCE.a()) {
                objO = new o(eVar, rVar);
                composerD.I(objO);
            }
            androidx.compose.ui.window.b.a((o) objO, null, new androidx.compose.ui.window.r(false, false, false, (androidx.compose.ui.window.s) null, true, false, 15, (DefaultConstructorMarker) null), function2, composerD, ((i7 << 3) & 7168) | 384, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: a1.a
                public final Object invoke(Object obj, Object obj2) {
                    return g.f(rVar, eVar, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(r rVar, y1.e eVar, Function2 function2, int i6, Composer composer, int i7) {
        e(rVar, eVar, function2, composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void g(final r rVar, final boolean z6, final r3.i iVar, boolean z7, long j6, final float f6, final Modifier modifier, Composer composer, final int i6, final int i7) {
        int i8;
        boolean z8;
        long jA;
        Composer composerD = composer.D(-466280168);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? composerD.changed(rVar) : composerD.R(rVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.w(z6) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.z(iVar.ordinal()) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
            z8 = z7;
        } else {
            z8 = z7;
            if ((i6 & 3072) == 0) {
                i8 |= composerD.w(z8) ? 2048 : 1024;
            }
        }
        if ((i6 & 24576) == 0) {
            jA = j6;
            i8 |= ((i7 & 16) == 0 && composerD.A(jA)) ? 16384 : 8192;
        } else {
            jA = j6;
        }
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            i8 |= composerD.changed(modifier) ? 1048576 : 524288;
        }
        if (composerD.g((533651 & i8) != 533650, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i7 & 16) != 0) {
                    i8 &= -57345;
                }
            } else if ((i7 & 16) != 0) {
                jA = u3.k.INSTANCE.a();
                i8 &= -57345;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-466280168, i8, -1, "androidx.compose.foundation.text.selection.SelectionHandle (AndroidSelectionHandles.android.kt:65)");
            }
            final boolean zF = q0.f(z6, iVar, z7);
            y1.a aVar = y1.a.f23718a;
            y1.e eVarD = zF ? aVar.d() : aVar.c();
            int i9 = i8 & 14;
            boolean zW = ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) | (i9 == 4 || ((i8 & 8) != 0 && composerD.R(rVar))) | composerD.w(zF);
            Object objO = composerD.O();
            if (zW || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: a1.b
                    public final Object invoke(Object obj) {
                        return g.j(rVar, z6, zF, (p004d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            long j7 = jA;
            e(rVar, eVarD, s1.v.e(1365123137, true, new a((h3) composerD.p(androidx.compose.ui.platform.g1.s()), j7, zF, p004d3.u.f(modifier, false, (Function1) objO, 1, null), rVar), composerD, 54), composerD, i9 | 384);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            jA = j7;
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final boolean z9 = z8;
            final long j8 = jA;
            d3VarF.a(new Function2() { // from class: a1.c
                public final Object invoke(Object obj, Object obj2) {
                    return g.k(rVar, z6, iVar, z9, j8, f6, modifier, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void h(final Modifier modifier, final Function0<Boolean> function0, final boolean z6, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(2111672474);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.w(z6) ? 256 : 128;
        }
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2111672474, i7, -1, "androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:123)");
            }
            j3.a(m(g3.t(modifier, q0.c(), q0.b()), function0, z6), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: a1.d
                public final Object invoke(Object obj, Object obj2) {
                    return g.i(modifier, function0, z6, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Modifier modifier, Function0 function0, boolean z6, int i6, Composer composer, int i7) {
        h(modifier, function0, z6, composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(r rVar, boolean z6, boolean z7, p004d3.f0 f0Var) {
        long jA = rVar.a();
        f0Var.c(q0.d(), new SelectionHandleInfo(z6 ? p009o0.y1.SelectionStart : p009o0.y1.SelectionEnd, jA, z7 ? o0.Left : o0.Right, (9223372034707292159L & jA) != 9205357640488583168L, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(r rVar, boolean z6, r3.i iVar, boolean z7, long j6, float f6, Modifier modifier, int i6, int i7, Composer composer, int i8) {
        g(rVar, z6, iVar, z7, j6, f6, modifier, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.graphics.z0 l(c2.d dVar, float f6) {
        int iCeil = ((int) Math.ceil(f6)) * 2;
        n nVar = n.f134a;
        androidx.compose.ui.graphics.z0 z0VarC = nVar.c();
        androidx.compose.ui.graphics.c0 c0VarA = nVar.a();
        g2.a aVarB = nVar.b();
        if (z0VarC == null || c0VarA == null || iCeil > z0VarC.getWidth() || iCeil > z0VarC.getHeight()) {
            z0VarC = androidx.compose.ui.graphics.b1.b(iCeil, iCeil, androidx.compose.ui.graphics.a1.INSTANCE.a(), false, null, 24, null);
            nVar.f(z0VarC);
            c0VarA = androidx.compose.ui.graphics.e0.a(z0VarC);
            nVar.d(c0VarA);
        }
        androidx.compose.ui.graphics.z0 z0Var = z0VarC;
        androidx.compose.ui.graphics.c0 c0Var = c0VarA;
        if (aVarB == null) {
            aVarB = new g2.a();
            nVar.e(aVarB);
        }
        g2.a aVar = aVarB;
        u3.t layoutDirection = dVar.getLayoutDirection();
        float width = z0Var.getWidth();
        long jD = e2.k.d((((long) Float.floatToRawIntBits(z0Var.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32));
        g2.a.DrawParams drawParams = aVar.getDrawParams();
        u3.d density = drawParams.getDensity();
        u3.t layoutDirection2 = drawParams.getLayoutDirection();
        androidx.compose.ui.graphics.c0 canvas = drawParams.getCanvas();
        long size = drawParams.getSize();
        g2.a.DrawParams drawParams2 = aVar.getDrawParams();
        drawParams2.j(dVar);
        drawParams2.k(layoutDirection);
        drawParams2.i(c0Var);
        drawParams2.l(jD);
        c0Var.u();
        g2.f.L1(aVar, androidx.compose.ui.graphics.i0.INSTANCE.a(), 0L, aVar.b(), 0.0f, null, null, androidx.compose.ui.graphics.x.INSTANCE.a(), 58, null);
        g2.f.L1(aVar, androidx.compose.ui.graphics.k0.d(4278190080L), e2.e.INSTANCE.c(), e2.k.d((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L)), 0.0f, null, null, 0, 120, null);
        g2.f.g2(aVar, androidx.compose.ui.graphics.k0.d(4278190080L), f6, e2.e.e((((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32)), 0.0f, null, null, 0, 120, null);
        c0Var.n();
        g2.a.DrawParams drawParams3 = aVar.getDrawParams();
        drawParams3.j(density);
        drawParams3.k(layoutDirection2);
        drawParams3.i(canvas);
        drawParams3.l(size);
        return z0Var;
    }

    public static final Modifier m(Modifier modifier, Function0<Boolean> function0, boolean z6) {
        return androidx.compose.ui.c.c(modifier, null, new b(function0, z6), 1, null);
    }
}
