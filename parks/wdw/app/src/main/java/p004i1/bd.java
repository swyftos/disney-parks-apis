package p004i1;

import a0.g0;
import a0.k;
import a0.l;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.platform.g1;
import h2.e;
import j1.a2;
import j1.b2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p008n1.b3;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import v1.v;
import x1.z;
import x2.d0;
import x3.d;
import x3.h;
import x3.y;
import z2.g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aB\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aW\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00130\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010 \u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/foundation/layout/f0;", "Lkotlin/Function0;", "", "content", "g", "(Landroidx/compose/foundation/layout/f0;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Li1/gd;", "sheetState", "Ld0/j1;", "orientation", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "velocity", "onFling", "Ls2/a;", "f", "(Li1/gd;Ld0/j1;Lkotlin/jvm/functions/Function1;)Ls2/a;", "", "skipPartiallyExpanded", "Li1/id;", "confirmValueChange", "initialValue", "skipHiddenState", "Lx3/h;", "positionalThreshold", "velocityThreshold", "k", "(ZLkotlin/jvm/functions/Function1;Li1/id;ZFFLn1/m;II)Li1/gd;", "a", "F", "DragHandleVerticalPadding", "La0/k;", "b", "La0/k;", "BottomSheetAnimationSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,548:1\n189#2:549\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n1282#7,6:591\n1282#7,6:598\n1282#7,6:604\n1282#7,6:610\n75#8:597\n1#9:616\n113#10:617\n*S KotlinDebug\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt\n*L\n434#1:549\n436#1:550\n436#1:551,9\n436#1:590\n436#1:560,6\n436#1:575,3\n436#1:584,2\n436#1:589\n436#1:566,9\n436#1:586,3\n436#1:578,6\n510#1:591,6\n517#1:598,6\n518#1:604,6\n531#1:610,6\n516#1:597\n543#1:617\n*E\n"})
public final class bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f12298a = h.h(22);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final k<Float> f12299b = l.l(300, 0, g0.d(), 2, null);

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"i1/bd$a", "Ls2/a;", "", "Lh2/e;", "b", "(F)J", "Lx3/y;", "c", "(J)F", "a", "available", "Ls2/e;", "source", "P1", "(JI)J", "consumed", "g0", "(JJI)J", "E0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,548:1\n30#2:549\n53#3,3:550\n60#3:554\n70#3:557\n65#4:553\n69#4:556\n22#5:555\n*S KotlinDebug\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n*L\n494#1:549\n494#1:550,3\n503#1:554\n503#1:557\n503#1:553\n503#1:556\n503#1:555\n*E\n"})
    public static final class a implements s2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ gd f12300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f12301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j1 f12302c;

        /* JADX WARN: Multi-variable type inference failed */
        a(gd gdVar, Function1<? super Float, Unit> function1, j1 j1Var) {
            this.f12300a = gdVar;
            this.f12301b = function1;
            this.f12302c = j1Var;
        }

        @JvmName(name = "offsetToFloat")
        private final float a(long j6) {
            return Float.intBitsToFloat((int) (this.f12302c == j1.Horizontal ? j6 >> 32 : j6 & 4294967295L));
        }

        private final long b(float f6) {
            j1 j1Var = this.f12302c;
            float f7 = j1Var == j1.Horizontal ? f6 : 0.0f;
            if (j1Var != j1.Vertical) {
                f6 = 0.0f;
            }
            return e.e((((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (((long) Float.floatToRawIntBits(f7)) << 32));
        }

        @JvmName(name = "velocityToFloat")
        private final float c(long j6) {
            return this.f12302c == j1.Horizontal ? y.h(j6) : y.i(j6);
        }

        @Override // s2.a
        public Object E0(long j6, Continuation<? super y> continuation) {
            float fC = c(j6);
            float fR = this.f12300a.r();
            float fE = this.f12300a.h().p().e();
            if (fC >= 0.0f || fR <= fE) {
                j6 = y.INSTANCE.a();
            } else {
                this.f12301b.invoke(Boxing.boxFloat(fC));
            }
            return y.b(j6);
        }

        @Override // s2.a
        public Object M(long j6, long j7, Continuation<? super y> continuation) {
            this.f12301b.invoke(Boxing.boxFloat(c(j7)));
            return y.b(j7);
        }

        @Override // s2.a
        public long P1(long available, int source) {
            float fA = a(available);
            return (fA >= 0.0f || !s2.e.e(source, s2.e.INSTANCE.c())) ? e.INSTANCE.c() : b(this.f12300a.h().o(fA));
        }

        @Override // s2.a
        public long g0(long consumed, long available, int source) {
            return s2.e.e(source, s2.e.INSTANCE.c()) ? b(this.f12300a.h().o(a(available))) : e.INSTANCE.c();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<ui, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f12303a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f12304a;

            a(String str) {
                this.f12304a = str;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-999924215, i6, -1, "androidx.compose.material3.DragHandleWithTooltip.<anonymous>.<anonymous>.<anonymous> (SheetDefaults.kt:439)");
                }
                jg.j(this.f12304a, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 262142);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        b(String str) {
            this.f12303a = str;
        }

        public final void a(ui uiVar, m mVar, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = i6 | ((i6 & 8) == 0 ? mVar.changed(uiVar) : mVar.P(uiVar) ? 4 : 2);
            } else {
                i7 = i6;
            }
            if (!mVar.e((i7 & 19) != 18, i7 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(2059851063, i7, -1, "androidx.compose.material3.DragHandleWithTooltip.<anonymous>.<anonymous> (SheetDefaults.kt:439)");
            }
            ri.g(uiVar, null, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, v.e(-999924215, true, new a(this.f12303a), mVar, 54), mVar, (i7 & 14) | 805306368, 255);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((ui) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public static final s2.a f(@NotNull gd gdVar, @NotNull j1 j1Var, @NotNull Function1<? super Float, Unit> function1) {
        return new a(gdVar, function1, j1Var);
    }

    public static final void g(@NotNull final f0 f0Var, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6) {
        int i7;
        m mVarA = mVar.A(1033612924);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(f0Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function2) ? 32 : 16;
        }
        int i8 = i7;
        if (mVarA.e((i8 & 19) != 18, i8 & 1)) {
            if (w.P()) {
                w.Y(1033612924, i8, -1, "androidx.compose.material3.DragHandleWithTooltip (SheetDefaults.kt:432)");
            }
            a2.Companion companion = a2.INSTANCE;
            String strB = b2.b(a2.a(wa.m3c_bottom_sheet_drag_handle_description), mVarA, 0);
            androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
            b2.e.Companion companion3 = b2.e.INSTANCE;
            androidx.compose.ui.e eVarB = f0Var.b(companion2, companion3.g());
            d0 d0VarI = q.i(companion3.o(), false);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, eVarB);
            g.Companion companion4 = g.INSTANCE;
            Function0<g> function0A = companion4.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, companion4.e());
            z4.b(mVarA2, i0VarF, companion4.g());
            Function2<g, Integer, Unit> function2B = companion4.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion4.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
            ri.j(ki.f13546a.e(ii.INSTANCE.a(), 0.0f, mVarA, 390, 2), v.e(2059851063, true, new b(strB), mVarA, 54), ri.v(false, false, null, mVarA, 0, 7), null, null, false, false, false, function2, mVarA, ((i8 << 21) & 234881024) | 48, 248);
            mVarA = mVarA;
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.ad
                public final Object invoke(Object obj, Object obj2) {
                    return bd.h(f0Var, function2, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(f0 f0Var, Function2 function2, int i6, m mVar, int i7) {
        g(f0Var, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final gd k(boolean z5, @Nullable Function1<? super id, Boolean> function1, @Nullable id idVar, boolean z6, float f6, float f7, @Nullable m mVar, int i6, int i7) {
        final Function1<? super id, Boolean> function2;
        final boolean z7 = (i7 & 1) != 0 ? false : z5;
        if ((i7 & 2) != 0) {
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.wc
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(bd.m((id) obj));
                    }
                };
                mVar.G(objN);
            }
            function2 = (Function1) objN;
        } else {
            function2 = function1;
        }
        final id idVar2 = (i7 & 4) != 0 ? id.Hidden : idVar;
        final boolean z8 = (i7 & 8) != 0 ? false : z6;
        final float fI = (i7 & 16) != 0 ? l0.f13562a.i() : f6;
        final float fL = (i7 & 32) != 0 ? l0.f13562a.l() : f7;
        if (w.P()) {
            w.Y(-20307384, i6, -1, "androidx.compose.material3.rememberSheetState (SheetDefaults.kt:514)");
        }
        final d dVar = (d) mVar.l(g1.f());
        boolean z9 = true;
        boolean zChanged = mVar.changed(dVar) | ((((57344 & i6) ^ 24576) > 16384 && mVar.u(fI)) || (i6 & 24576) == 16384);
        Object objN2 = mVar.N();
        if (zChanged || objN2 == m.INSTANCE.a()) {
            objN2 = new Function0() { // from class: i1.xc
                public final Object invoke() {
                    return Float.valueOf(bd.n(dVar, fI));
                }
            };
            mVar.G(objN2);
        }
        final Function0<Float> function0 = (Function0) objN2;
        boolean zChanged2 = mVar.changed(dVar) | ((((458752 & i6) ^ 196608) > 131072 && mVar.u(fL)) || (i6 & 196608) == 131072);
        Object objN3 = mVar.N();
        if (zChanged2 || objN3 == m.INSTANCE.a()) {
            objN3 = new Function0() { // from class: i1.yc
                public final Object invoke() {
                    return Float.valueOf(bd.o(dVar, fL));
                }
            };
            mVar.G(objN3);
        }
        final Function0<Float> function3 = (Function0) objN3;
        Object[] objArr = {Boolean.valueOf(z7), function2, Boolean.valueOf(z8)};
        z<gd, id> zVarC = gd.f12949h.c(z7, function0, function3, function2, z8);
        boolean zChanged3 = ((((i6 & 112) ^ 48) > 32 && mVar.changed(function2)) || (i6 & 48) == 32) | ((((i6 & 14) ^ 6) > 4 && mVar.t(z7)) || (i6 & 6) == 4) | mVar.changed(function0) | mVar.changed(function3) | ((((i6 & 896) ^ 384) > 256 && mVar.w(idVar2.ordinal())) || (i6 & 384) == 256);
        if ((((i6 & 7168) ^ 3072) <= 2048 || !mVar.t(z8)) && (i6 & 3072) != 2048) {
            z9 = false;
        }
        boolean z10 = zChanged3 | z9;
        Object objN4 = mVar.N();
        if (z10 || objN4 == m.INSTANCE.a()) {
            objN4 = new Function0() { // from class: i1.zc
                public final Object invoke() {
                    return bd.l(z7, function0, function3, idVar2, function2, z8);
                }
            };
            mVar.G(objN4);
        }
        gd gdVar = (gd) x1.h.i(objArr, zVarC, (Function0) objN4, mVar, 0);
        if (w.P()) {
            w.X();
        }
        return gdVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gd l(boolean z5, Function0 function0, Function0 function1, id idVar, Function1 function2, boolean z6) {
        return new gd(z5, function0, function1, idVar, function2, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(id idVar) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float n(d dVar, float f6) {
        return dVar.T1(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float o(d dVar, float f6) {
        return dVar.T1(f6);
    }
}
