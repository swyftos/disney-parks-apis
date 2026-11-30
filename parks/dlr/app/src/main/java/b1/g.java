package b1;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.ui.platform.j3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0015\u001a\u00020\u000b*\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u001a\u001a\u00020\u0019*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010 \u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0001¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lb1/r;", "offsetProvider", "", "isStartHandle", "Lu3/i;", "direction", "handlesCrossed", "Lx3/k;", "minTouchTargetSize", "", "lineHeight", "Landroidx/compose/ui/e;", "modifier", "", "g", "(Lb1/r;ZLu3/i;ZJFLandroidx/compose/ui/e;Ln1/m;II)V", "Lkotlin/Function0;", "iconVisible", "isLeft", "h", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;ZLn1/m;I)V", "m", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Z)Landroidx/compose/ui/e;", "Lf2/d;", "radius", "Landroidx/compose/ui/graphics/z0;", "l", "(Lf2/d;F)Landroidx/compose/ui/graphics/z0;", "positionProvider", "Lb2/e;", "handleReferencePoint", "content", "e", "(Lb1/r;Lb2/e;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,231:1\n1282#2,6:232\n1282#2,6:268\n75#3:238\n33#4:239\n33#4:252\n53#5,3:240\n53#5,3:253\n53#5,3:257\n536#6,9:243\n545#6,8:260\n30#7:256\n273#7:274\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n*L\n72#1:232,6\n222#1:268,6\n84#1:238\n201#1:239\n208#1:252\n201#1:240,3\n208#1:253,3\n210#1:257,3\n197#1:243,9\n197#1:260,8\n210#1:256\n79#1:274\n*E\n"})
public final class g {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j3 f8046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f8047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f8048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f8049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r f8050e;

        /* JADX INFO: renamed from: b1.g$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$SelectionHandle$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,231:1\n363#2:232\n99#3:233\n97#3,8:234\n106#3:278\n80#4,6:242\n87#4,3:257\n90#4,2:266\n94#4:277\n391#5,9:248\n400#5:268\n401#5,2:275\n4360#6,6:260\n1282#7,6:269\n1282#7,6:279\n273#8:285\n273#8:286\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$SelectionHandle$1$1\n*L\n87#1:232\n97#1:233\n97#1:234,8\n97#1:278\n97#1:242,6\n97#1:257,3\n97#1:266,2\n97#1:277\n97#1:248,9\n97#1:268\n97#1:275,2\n97#1:260,6\n107#1:269,6\n114#1:279,6\n107#1:285\n114#1:286\n*E\n"})
        static final class C0106a implements Function2<p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f8051a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f8052b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.e f8053c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ r f8054d;

            C0106a(long j6, boolean z5, androidx.compose.ui.e eVar, r rVar) {
                this.f8051a = j6;
                this.f8052b = z5;
                this.f8053c = eVar;
                this.f8054d = rVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean d(r rVar) {
                return (rVar.a() & 9223372034707292159L) != 9205357640488583168L;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean e(r rVar) {
                return (rVar.a() & 9223372034707292159L) != 9205357640488583168L;
            }

            public final void c(p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1260045569, i6, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous>.<anonymous> (AndroidSelectionHandles.android.kt:86)");
                }
                if (this.f8051a != 9205357640488583168L) {
                    mVar.s(3458246);
                    androidx.compose.foundation.layout.j.e eVarB = this.f8052b ? androidx.compose.foundation.layout.j.a.f3646a.b() : androidx.compose.foundation.layout.j.a.f3646a.a();
                    androidx.compose.ui.e eVarP = i3.p(this.f8053c, x3.k.j(this.f8051a), x3.k.i(this.f8051a), 0.0f, 0.0f, 12, null);
                    final r rVar = this.f8054d;
                    boolean z5 = this.f8052b;
                    x2.d0 d0VarB = c3.b(eVarB, b2.e.INSTANCE.l(), mVar, 0);
                    int iHashCode = Long.hashCode(p008n1.h.b(mVar, 0));
                    p008n1.i0 i0VarF = mVar.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarP);
                    z2.g.Companion companion = z2.g.INSTANCE;
                    Function0<z2.g> function0A = companion.a();
                    if (mVar.B() == null) {
                        p008n1.h.d();
                    }
                    mVar.k();
                    if (mVar.getInserting()) {
                        mVar.T(function0A);
                    } else {
                        mVar.g();
                    }
                    p008n1.m mVarA = z4.a(mVar);
                    z4.b(mVarA, d0VarB, companion.e());
                    z4.b(mVarA, i0VarF, companion.g());
                    Function2<z2.g, Integer, Unit> function2B = companion.b();
                    if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, companion.f());
                    g3 g3Var = g3.f3574a;
                    androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
                    boolean zP = mVar.P(rVar);
                    Object objN = mVar.N();
                    if (zP || objN == p008n1.m.INSTANCE.a()) {
                        objN = new Function0() { // from class: b1.e
                            public final Object invoke() {
                                return Boolean.valueOf(g.a.C0106a.d(rVar));
                            }
                        };
                        mVar.G(objN);
                    }
                    g.h(companion2, (Function0) objN, z5, mVar, 6);
                    mVar.i();
                    mVar.q();
                } else {
                    mVar.s(4389176);
                    androidx.compose.ui.e eVar = this.f8053c;
                    boolean zP2 = mVar.P(this.f8054d);
                    final r rVar2 = this.f8054d;
                    Object objN2 = mVar.N();
                    if (zP2 || objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = new Function0() { // from class: b1.f
                            public final Object invoke() {
                                return Boolean.valueOf(g.a.C0106a.e(rVar2));
                            }
                        };
                        mVar.G(objN2);
                    }
                    g.h(eVar, (Function0) objN2, this.f8052b, mVar, 0);
                    mVar.q();
                }
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                c((p008n1.m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        a(j3 j3Var, long j6, boolean z5, androidx.compose.ui.e eVar, r rVar) {
            this.f8046a = j3Var;
            this.f8047b = j6;
            this.f8048c = z5;
            this.f8049d = eVar;
            this.f8050e = rVar;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1365123137, i6, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:85)");
            }
            p008n1.h0.c(androidx.compose.ui.platform.g1.s().d(this.f8046a), v1.v.e(1260045569, true, new C0106a(this.f8047b, this.f8048c, this.f8049d, this.f8050e), mVar, 54), mVar, x2.f19849i | 48);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$drawSelectionHandle$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,231:1\n75#2:232\n1282#3,6:233\n167#4,6:239\n249#4,14:245\n57#5:259\n60#6:260\n22#7:261\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$drawSelectionHandle$1\n*L\n130#1:232\n131#1:233,6\n140#1:239,6\n140#1:245,14\n132#1:259\n132#1:260\n132#1:261\n*E\n"})
    static final class b implements Function3<androidx.compose.ui.e, p008n1.m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f8055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f8056b;

        b(Function0<Boolean> function0, boolean z5) {
            this.f8055a = function0;
            this.f8056b = z5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final f2.i d(long j6, final Function0 function0, final boolean z5, f2.d dVar) {
            final androidx.compose.ui.graphics.z0 z0VarL = g.l(dVar, Float.intBitsToFloat((int) (dVar.b() >> 32)) / 2.0f);
            final androidx.compose.ui.graphics.j0 j0VarB = androidx.compose.ui.graphics.j0.Companion.b(androidx.compose.ui.graphics.j0.INSTANCE, j6, 0, 2, null);
            return dVar.q(new Function1() { // from class: b1.h
                public final Object invoke(Object obj) {
                    return g.b.e(function0, z5, z0VarL, j0VarB, (j2.c) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(Function0 function0, boolean z5, androidx.compose.ui.graphics.z0 z0Var, androidx.compose.ui.graphics.j0 j0Var, j2.c cVar) {
            cVar.O0();
            if (!((Boolean) function0.invoke()).booleanValue()) {
                return Unit.INSTANCE;
            }
            if (z5) {
                long jI0 = cVar.I0();
                j2.d drawContext = cVar.getDrawContext();
                long jB = drawContext.b();
                drawContext.d().u();
                try {
                    drawContext.getTransform().f(-1.0f, 1.0f, jI0);
                    j2.f.J(cVar, z0Var, 0L, 0.0f, null, j0Var, 0, 46, null);
                } finally {
                    drawContext.d().o();
                    drawContext.e(jB);
                }
            } else {
                j2.f.J(cVar, z0Var, 0L, 0.0f, null, j0Var, 0, 46, null);
            }
            return Unit.INSTANCE;
        }

        public final androidx.compose.ui.e c(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            mVar.s(-196777734);
            if (p008n1.w.P()) {
                p008n1.w.Y(-196777734, i6, -1, "androidx.compose.foundation.text.selection.drawSelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:129)");
            }
            final long selectionHandleColor = ((SelectionColors) mVar.l(q2.c())).getSelectionHandleColor();
            boolean zX = mVar.x(selectionHandleColor) | mVar.changed(this.f8055a) | mVar.t(this.f8056b);
            final Function0<Boolean> function0 = this.f8055a;
            final boolean z5 = this.f8056b;
            Object objN = mVar.N();
            if (zX || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: b1.i
                    public final Object invoke(Object obj) {
                        return g.b.d(selectionHandleColor, function0, z5, (f2.d) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarC = androidx.compose.ui.draw.b.c(eVar, (Function1) objN);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return eVarC;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return c((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    public static final void e(@NotNull final r rVar, @NotNull final b2.e eVar, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-1090171650);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? mVarA.changed(rVar) : mVarA.P(rVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function2) ? 256 : 128;
        }
        boolean z5 = false;
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1090171650, i7, -1, "androidx.compose.foundation.text.selection.HandlePopup (AndroidSelectionHandles.android.kt:219)");
            }
            boolean z6 = (i7 & 112) == 32;
            if ((i7 & 14) == 4 || ((i7 & 8) != 0 && mVarA.changed(rVar))) {
                z5 = true;
            }
            boolean z7 = z6 | z5;
            Object objN = mVarA.N();
            if (z7 || objN == p008n1.m.INSTANCE.a()) {
                objN = new o(eVar, rVar);
                mVarA.G(objN);
            }
            androidx.compose.ui.window.b.a((o) objN, null, new androidx.compose.ui.window.r(false, false, false, (androidx.compose.ui.window.s) null, true, false, 15, (DefaultConstructorMarker) null), function2, mVarA, ((i7 << 3) & 7168) | 384, 2);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: b1.a
                public final Object invoke(Object obj, Object obj2) {
                    return g.f(rVar, eVar, function2, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(r rVar, b2.e eVar, Function2 function2, int i6, p008n1.m mVar, int i7) {
        e(rVar, eVar, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void g(@NotNull final r rVar, final boolean z5, @NotNull final u3.i iVar, boolean z6, long j6, final float f6, @NotNull final androidx.compose.ui.e eVar, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        boolean z7;
        long jA;
        p008n1.m mVarA = mVar.A(-466280168);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? mVarA.changed(rVar) : mVarA.P(rVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.t(z5) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.w(iVar.ordinal()) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
            z7 = z6;
        } else {
            z7 = z6;
            if ((i6 & 3072) == 0) {
                i8 |= mVarA.t(z7) ? 2048 : 1024;
            }
        }
        if ((i6 & 24576) == 0) {
            jA = j6;
            i8 |= ((i7 & 16) == 0 && mVarA.x(jA)) ? 16384 : 8192;
        } else {
            jA = j6;
        }
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            i8 |= mVarA.changed(eVar) ? 1048576 : 524288;
        }
        if (mVarA.e((533651 & i8) != 533650, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i7 & 16) != 0) {
                    i8 &= -57345;
                }
            } else if ((i7 & 16) != 0) {
                jA = x3.k.INSTANCE.a();
                i8 &= -57345;
            }
            mVarA.H();
            if (p008n1.w.P()) {
                p008n1.w.Y(-466280168, i8, -1, "androidx.compose.foundation.text.selection.SelectionHandle (AndroidSelectionHandles.android.kt:65)");
            }
            final boolean zF = q0.f(z5, iVar, z6);
            b2.a aVar = b2.a.f8345a;
            b2.e eVarD = zF ? aVar.d() : aVar.c();
            int i9 = i8 & 14;
            boolean zT = ((i8 & 112) == 32) | (i9 == 4 || ((i8 & 8) != 0 && mVarA.P(rVar))) | mVarA.t(zF);
            Object objN = mVarA.N();
            if (zT || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: b1.b
                    public final Object invoke(Object obj) {
                        return g.j(rVar, z5, zF, (p002g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            long j7 = jA;
            e(rVar, eVarD, v1.v.e(1365123137, true, new a((j3) mVarA.l(androidx.compose.ui.platform.g1.s()), j7, zF, p002g3.u.f(eVar, false, (Function1) objN, 1, null), rVar), mVarA, 54), mVarA, i9 | 384);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            jA = j7;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final boolean z8 = z7;
            final long j8 = jA;
            w3VarC.a(new Function2() { // from class: b1.c
                public final Object invoke(Object obj, Object obj2) {
                    return g.k(rVar, z5, iVar, z8, j8, f6, eVar, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void h(@NotNull final androidx.compose.ui.e eVar, @NotNull final Function0<Boolean> function0, final boolean z5, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(2111672474);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.t(z5) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(2111672474, i7, -1, "androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:123)");
            }
            l3.a(m(i3.t(eVar, q0.c(), q0.b()), function0, z5), mVarA, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: b1.d
                public final Object invoke(Object obj, Object obj2) {
                    return g.i(eVar, function0, z5, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.e eVar, Function0 function0, boolean z5, int i6, p008n1.m mVar, int i7) {
        h(eVar, function0, z5, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(r rVar, boolean z5, boolean z6, p002g3.g0 g0Var) {
        long jA = rVar.a();
        g0Var.d(q0.d(), new SelectionHandleInfo(z5 ? p009p0.y1.SelectionStart : p009p0.y1.SelectionEnd, jA, z6 ? o0.Left : o0.Right, (9223372034707292159L & jA) != 9205357640488583168L, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(r rVar, boolean z5, u3.i iVar, boolean z6, long j6, float f6, androidx.compose.ui.e eVar, int i6, int i7, p008n1.m mVar, int i8) {
        g(rVar, z5, iVar, z6, j6, f6, eVar, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final androidx.compose.ui.graphics.z0 l(@NotNull f2.d dVar, float f6) {
        int iCeil = ((int) Math.ceil(f6)) * 2;
        n nVar = n.f8130a;
        androidx.compose.ui.graphics.z0 z0VarC = nVar.c();
        androidx.compose.ui.graphics.c0 c0VarA = nVar.a();
        j2.a aVarB = nVar.b();
        if (z0VarC == null || c0VarA == null || iCeil > z0VarC.getWidth() || iCeil > z0VarC.getHeight()) {
            z0VarC = androidx.compose.ui.graphics.b1.b(iCeil, iCeil, androidx.compose.ui.graphics.a1.INSTANCE.a(), false, null, 24, null);
            nVar.f(z0VarC);
            c0VarA = androidx.compose.ui.graphics.e0.a(z0VarC);
            nVar.d(c0VarA);
        }
        androidx.compose.ui.graphics.z0 z0Var = z0VarC;
        androidx.compose.ui.graphics.c0 c0Var = c0VarA;
        if (aVarB == null) {
            aVarB = new j2.a();
            nVar.e(aVarB);
        }
        j2.a aVar = aVarB;
        x3.t layoutDirection = dVar.getLayoutDirection();
        float width = z0Var.getWidth();
        long jD = h2.k.d((((long) Float.floatToRawIntBits(z0Var.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32));
        j2.a.DrawParams drawParams = aVar.getDrawParams();
        x3.d density = drawParams.getDensity();
        x3.t layoutDirection2 = drawParams.getLayoutDirection();
        androidx.compose.ui.graphics.c0 canvas = drawParams.getCanvas();
        long size = drawParams.getSize();
        j2.a.DrawParams drawParams2 = aVar.getDrawParams();
        drawParams2.j(dVar);
        drawParams2.k(layoutDirection);
        drawParams2.i(c0Var);
        drawParams2.l(jD);
        c0Var.u();
        j2.f.O1(aVar, androidx.compose.ui.graphics.i0.INSTANCE.a(), 0L, aVar.b(), 0.0f, null, null, androidx.compose.ui.graphics.x.INSTANCE.a(), 58, null);
        j2.f.O1(aVar, androidx.compose.ui.graphics.k0.d(4278190080L), h2.e.INSTANCE.c(), h2.k.d((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L)), 0.0f, null, null, 0, 120, null);
        j2.f.i0(aVar, androidx.compose.ui.graphics.k0.d(4278190080L), f6, h2.e.e((((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32)), 0.0f, null, null, 0, 120, null);
        c0Var.o();
        j2.a.DrawParams drawParams3 = aVar.getDrawParams();
        drawParams3.j(density);
        drawParams3.k(layoutDirection2);
        drawParams3.i(canvas);
        drawParams3.l(size);
        return z0Var;
    }

    @NotNull
    public static final androidx.compose.ui.e m(@NotNull androidx.compose.ui.e eVar, @NotNull Function0<Boolean> function0, boolean z5) {
        return androidx.compose.ui.c.c(eVar, null, new b(function0, z5), 1, null);
    }
}
