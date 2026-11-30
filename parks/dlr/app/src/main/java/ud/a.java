package ud;

import android.content.res.Configuration;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.f2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import c1.h3;
import c1.n3;
import d0.l0;
import h2.f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.y3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t2.a0;
import t2.j0;
import t2.p;
import t2.t0;
import v1.v;
import x2.d0;
import x3.h;
import x3.n;
import x3.o;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\nH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Ltd/d;", "settings", "Ln1/v4;", "Landroidx/compose/ui/graphics/z0;", "graphic", "Lh2/e;", "offset", "Lkotlin/Function0;", "", "onClick", "Lkotlin/Function1;", "onDragFinished", "a", "(Ltd/d;Ln1/v4;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingButton.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n*L\n1#1,149:1\n76#2:150\n76#2:153\n76#2:179\n76#2:187\n76#2:195\n76#2:224\n1#3:151\n154#4:152\n154#4:154\n154#4:159\n154#4:167\n154#4:175\n154#4:266\n174#4:267\n25#5:155\n25#5:163\n25#5:171\n25#5:180\n25#5:188\n25#5:196\n25#5:203\n25#5:210\n460#5,13:236\n36#5:250\n83#5,3:257\n36#5:268\n473#5,3:275\n1114#6,3:156\n1117#6,3:160\n1114#6,3:164\n1117#6,3:168\n1114#6,3:172\n1117#6,3:176\n1114#6,6:181\n1114#6,6:189\n1114#6,6:197\n1114#6,6:204\n1114#6,6:211\n1114#6,6:251\n1114#6,6:260\n1114#6,6:269\n67#7,6:217\n73#7:249\n77#7:279\n75#8:223\n76#8,11:225\n89#8:278\n*S KotlinDebug\n*F\n+ 1 FloatingButton.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonKt\n*L\n61#1:150\n62#1:153\n71#1:179\n72#1:187\n73#1:195\n89#1:224\n61#1:152\n62#1:154\n65#1:159\n66#1:167\n67#1:175\n132#1:266\n134#1:267\n65#1:155\n66#1:163\n67#1:171\n71#1:180\n72#1:188\n73#1:196\n74#1:203\n86#1:210\n89#1:236,13\n102#1:250\n108#1:257,3\n133#1:268\n89#1:275,3\n65#1:156,3\n65#1:160,3\n66#1:164,3\n66#1:168,3\n67#1:172,3\n67#1:176,3\n71#1:181,6\n72#1:189,6\n73#1:197,6\n74#1:204,6\n86#1:211,6\n102#1:251,6\n108#1:260,6\n133#1:269,6\n89#1:217,6\n89#1:249\n89#1:279\n89#1:223\n89#1:225,11\n89#1:278\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: ud.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0095a extends Lambda implements Function1<x3.d, n> {
        final /* synthetic */ b2<h2.e> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0095a(b2<h2.e> b2Var) {
            super(1);
            this.l = b2Var;
        }

        public final long a(@NotNull x3.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "$this$offset");
            return o.a(MathKt.roundToInt(h2.e.m(((h2.e) this.l.getValue()).t())), MathKt.roundToInt(h2.e.n(((h2.e) this.l.getValue()).t())));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return n.c(a((x3.d) obj));
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$2$1", f = "FloatingButton.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<j0, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ Function1<h2.e, Unit> q;
        final /* synthetic */ b2<h2.e> r;
        final /* synthetic */ b2<h> s;
        final /* synthetic */ float t;
        final /* synthetic */ b2<h> u;
        final /* synthetic */ float v;

        /* JADX INFO: renamed from: ud.a$b$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0096a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function1<h2.e, Unit> l;
            final /* synthetic */ b2<h2.e> p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0096a(Function1<? super h2.e, Unit> function1, b2<h2.e> b2Var) {
                super(0);
                this.l = function1;
                this.p = b2Var;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m248invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m248invoke() {
                this.l.invoke(this.p.getValue());
            }
        }

        /* JADX INFO: renamed from: ud.a$b$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @SourceDebugExtension({"SMAP\nFloatingButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingButton.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonKt$FloatingButton$1$2$1$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,149:1\n58#2:150\n58#2:151\n*S KotlinDebug\n*F\n+ 1 FloatingButton.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonKt$FloatingButton$1$2$1$2\n*L\n123#1:150\n124#1:151\n*E\n"})
        static final class C0097b extends Lambda implements Function2<a0, h2.e, Unit> {
            final /* synthetic */ b2<h2.e> l;
            final /* synthetic */ j0 p;
            final /* synthetic */ b2<h> q;
            final /* synthetic */ float r;
            final /* synthetic */ b2<h> s;
            final /* synthetic */ float t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0097b(b2<h2.e> b2Var, j0 j0Var, b2<h> b2Var2, float f, b2<h> b2Var3, float f2) {
                super(2);
                this.l = b2Var;
                this.p = j0Var;
                this.q = b2Var2;
                this.r = f;
                this.s = b2Var3;
                this.t = f2;
            }

            public final void a(@NotNull a0 a0Var, long j) {
                Intrinsics.checkNotNullParameter(a0Var, "change");
                p.e(a0Var);
                this.l.setValue(h2.e.d(f.a(RangesKt.coerceIn(h2.e.m(((h2.e) this.l.getValue()).t()) + h2.e.m(j), 0.0f, this.p.T1(h.h(((h) this.q.getValue()).o() - this.r))), RangesKt.coerceIn(h2.e.n(((h2.e) this.l.getValue()).t()) + h2.e.n(j), 0.0f, this.p.T1(h.h(((h) this.s.getValue()).o() - this.t))))));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((a0) obj, ((h2.e) obj2).t());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1<? super h2.e, Unit> function1, b2<h2.e> b2Var, b2<h> b2Var2, float f, b2<h> b2Var3, float f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = function1;
            this.r = b2Var;
            this.s = b2Var2;
            this.t = f;
            this.u = b2Var3;
            this.v = f2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull j0 j0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(j0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.q, this.r, this.s, this.t, this.u, this.v, continuation);
            bVar.p = obj;
            return bVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                j0 j0Var = (j0) this.p;
                C0096a c0096a = new C0096a(this.q, this.r);
                C0097b c0097b = new C0097b(this.r, j0Var, this.s, this.t, this.u, this.v);
                this.o = 1;
                if (l0.p(j0Var, (Function1) null, c0096a, (Function0) null, c0097b, this, 5, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function0<Unit> function0) {
            super(0);
            this.l = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m249invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m249invoke() {
            this.l.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ v4<z0> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(v4<? extends z0> v4Var) {
            super(2);
            this.l = v4Var;
        }

        public final void a(@Nullable m mVar, int i) {
            if ((i & 11) == 2 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1818417068, i, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButton.<anonymous>.<anonymous> (FloatingButton.kt:135)");
            }
            d1.g((z0) this.l.getValue(), "Floating Button", x2.a(i3.C(androidx.compose.foundation.h.d(androidx.compose.ui.e.a, i0.b.i(), (x1) null, 2, (Object) null), (b2.e) null, false, 3, (Object) null), "floatingButtonGraphic"), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, 0, mVar, 56, 248);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ td.d l;
        final /* synthetic */ v4<z0> p;
        final /* synthetic */ long q;
        final /* synthetic */ Function0<Unit> r;
        final /* synthetic */ Function1<h2.e, Unit> s;
        final /* synthetic */ int t;
        final /* synthetic */ int u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(td.d dVar, v4<? extends z0> v4Var, long j, Function0<Unit> function0, Function1<? super h2.e, Unit> function1, int i, int i2) {
            super(2);
            this.l = dVar;
            this.p = v4Var;
            this.q = j;
            this.r = function0;
            this.s = function1;
            this.t = i;
            this.u = i2;
        }

        public final void a(@Nullable m mVar, int i) {
            a.a(this.l, this.p, this.q, this.r, this.s, mVar, b3.a(this.t | 1), this.u);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull td.d dVar, @NotNull v4<? extends z0> v4Var, long j, @NotNull Function0<Unit> function0, @NotNull Function1<? super h2.e, Unit> function1, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(dVar, "settings");
        Intrinsics.checkNotNullParameter(v4Var, "graphic");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(function1, "onDragFinished");
        m mVarA = mVar.A(-1368059556);
        long jB = (i2 & 4) != 0 ? h2.e.b.b() : j;
        if (w.P()) {
            w.Y(-1368059556, i, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButton (FloatingButton.kt:52)");
        }
        b2 b2VarI = j4.i(h.e(h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenHeightDp)), (i4) null, 2, (Object) null);
        b2 b2VarI2 = j4.i(h.e(h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp)), (i4) null, 2, (Object) null);
        mVarA.L(-492369756);
        Object objN = mVarA.N();
        m.a aVar = m.a;
        if (objN == aVar.a()) {
            objN = h.e(h.h(dVar.getHeight()));
            mVarA.G(objN);
        }
        mVarA.X();
        float fO = ((h) objN).o();
        mVarA.L(-492369756);
        Object objN2 = mVarA.N();
        if (objN2 == aVar.a()) {
            objN2 = h.e(h.h(dVar.getWidth()));
            mVarA.G(objN2);
        }
        mVarA.X();
        float fO2 = ((h) objN2).o();
        mVarA.L(-492369756);
        Object objN3 = mVarA.N();
        if (objN3 == aVar.a()) {
            objN3 = h.e(h.h(4));
            mVarA.G(objN3);
        }
        mVarA.X();
        float fO3 = ((h) objN3).o();
        mVarA.L(1952321679);
        x3.d dVar2 = (x3.d) mVarA.l(g1.f());
        mVarA.L(-492369756);
        Object objN4 = mVarA.N();
        if (objN4 == aVar.a()) {
            objN4 = Float.valueOf(dVar2.T1(((h) b2VarI2.getValue()).o()));
            mVarA.G(objN4);
        }
        mVarA.X();
        float fFloatValue = ((Number) objN4).floatValue();
        mVarA.X();
        mVarA.L(1952321764);
        x3.d dVar3 = (x3.d) mVarA.l(g1.f());
        mVarA.L(-492369756);
        Object objN5 = mVarA.N();
        if (objN5 == aVar.a()) {
            objN5 = Float.valueOf(dVar3.T1(fO2));
            mVarA.G(objN5);
        }
        mVarA.X();
        float fFloatValue2 = ((Number) objN5).floatValue();
        mVarA.X();
        mVarA.L(1952321845);
        x3.d dVar4 = (x3.d) mVarA.l(g1.f());
        mVarA.L(-492369756);
        Object objN6 = mVarA.N();
        if (objN6 == aVar.a()) {
            objN6 = Float.valueOf(dVar4.T1(fO3));
            mVarA.G(objN6);
        }
        mVarA.X();
        float fFloatValue3 = ((Number) objN6).floatValue();
        mVarA.X();
        mVarA.L(-492369756);
        Object objN7 = mVarA.N();
        if (objN7 == aVar.a()) {
            objN7 = h2.e.d(h2.e.j(jB, h2.e.b.b()) ? f.a((fFloatValue - fFloatValue2) - fFloatValue3, 0.0f) : jB);
            mVarA.G(objN7);
        }
        mVarA.X();
        long jT = ((h2.e) objN7).t();
        mVarA.L(-492369756);
        Object objN8 = mVarA.N();
        if (objN8 == aVar.a()) {
            b2 b2VarI3 = j4.i(h2.e.d(jT), (i4) null, 2, (Object) null);
            mVarA.G(b2VarI3);
            objN8 = b2VarI3;
        }
        mVarA.X();
        b2 b2Var = (b2) objN8;
        androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
        androidx.compose.ui.e eVarA = x2.a(androidx.compose.foundation.h.d(i3.w(i3.i(aVar2, ((h) b2VarI.getValue()).o()), ((h) b2VarI2.getValue()).o()), i0.b.i(), (x1) null, 2, (Object) null), "floatingButtonArea");
        mVarA.L(733328855);
        d0 d0VarK = q.k(b2.e.a.o(), false, mVarA, 0);
        mVarA.L(-1323940314);
        x3.d dVar5 = (x3.d) mVarA.l(g1.f());
        t tVar = (t) mVarA.l(g1.l());
        j3 j3Var = (j3) mVarA.l(g1.s());
        g.a aVar3 = g.k0;
        Function0 function0A = aVar3.a();
        Function3 function3B = x2.w.b(eVarA);
        if (mVarA.B() == null) {
            n1.h.d();
        }
        mVarA.k();
        if (mVarA.z()) {
            mVarA.T(function0A);
        } else {
            mVarA.g();
        }
        mVarA.S();
        m mVarA2 = z4.a(mVarA);
        long j2 = jB;
        z4.b(mVarA2, d0VarK, aVar3.e());
        z4.b(mVarA2, dVar5, aVar3.c());
        z4.b(mVarA2, tVar, aVar3.d());
        z4.b(mVarA2, j3Var, aVar3.h());
        mVarA.v();
        function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
        mVarA.L(2058660585);
        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
        androidx.compose.ui.e eVarC = i3.C(p2.n(i3.w(i3.i(aVar2, fO), fO2), fO3), (b2.e) null, false, 3, (Object) null);
        mVarA.L(1157296644);
        boolean zChanged = mVarA.changed(b2Var);
        Object objN9 = mVarA.N();
        if (zChanged || objN9 == aVar.a()) {
            objN9 = new C0095a(b2Var);
            mVarA.G(objN9);
        }
        mVarA.X();
        androidx.compose.ui.e eVarC2 = f2.c(eVarC, (Function1) objN9);
        Unit unit = Unit.INSTANCE;
        Object[] objArr = {function1, b2Var, b2VarI2, h.e(fO2), b2VarI, h.e(fO)};
        mVarA.L(-568225417);
        boolean zChanged2 = false;
        for (int i3 = 0; i3 < 6; i3++) {
            zChanged2 |= mVarA.changed(objArr[i3]);
        }
        Object objN10 = mVarA.N();
        if (zChanged2 || objN10 == m.a.a()) {
            objN10 = new b(function1, b2Var, b2VarI2, fO2, b2VarI, fO, null);
            mVarA.G(objN10);
        }
        mVarA.X();
        androidx.compose.ui.e eVarA2 = x2.a(t0.e(eVarC2, unit, (Function2) objN10), "floatingButton");
        float f = 0;
        c1.i3 i3VarA = h3.a.a(h.h(f), h.h(f), 0.0f, 0.0f, mVarA, (h3.b << 12) | 54, 12);
        o0.g gVarD = o0.h.d(h.h(dVar.getCornerRadius()));
        long jI = i0.b.i();
        mVarA.L(1157296644);
        boolean zChanged3 = mVarA.changed(function0);
        Object objN11 = mVarA.N();
        if (zChanged3 || objN11 == m.a.a()) {
            objN11 = new c(function0);
            mVarA.G(objN11);
        }
        mVarA.X();
        n3.f((Function0) objN11, eVarA2, (f0.m) null, gVarD, jI, 0L, i3VarA, v.b(mVarA, -1818417068, true, new d(v4Var)), mVarA, 12607488, 36);
        mVarA.X();
        mVarA.i();
        mVarA.X();
        mVarA.X();
        if (w.P()) {
            w.X();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new e(dVar, v4Var, j2, function0, function1, i, i2));
    }
}
