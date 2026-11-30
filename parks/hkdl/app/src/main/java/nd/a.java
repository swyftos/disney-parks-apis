package nd;

import android.content.res.Configuration;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.e2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import b1.g2;
import b1.h2;
import b1.m2;
import c0.l0;
import e0.m;
import e2.f;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.l3;
import k1.n3;
import k1.o1;
import k1.q3;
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
import q2.a0;
import q2.j0;
import q2.p;
import q2.t0;
import u2.w;
import u3.h;
import u3.n;
import u3.o;
import u3.t;
import w2.g;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\nH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lmd/d;", "settings", "Lk1/n3;", "Landroidx/compose/ui/graphics/z0;", "graphic", "Le2/e;", "offset", "Lkotlin/Function0;", "", "onClick", "Lkotlin/Function1;", "onDragFinished", "a", "(Lmd/d;Lk1/n3;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingButton.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n*L\n1#1,149:1\n76#2:150\n76#2:153\n76#2:179\n76#2:187\n76#2:195\n76#2:224\n1#3:151\n154#4:152\n154#4:154\n154#4:159\n154#4:167\n154#4:175\n154#4:266\n174#4:267\n25#5:155\n25#5:163\n25#5:171\n25#5:180\n25#5:188\n25#5:196\n25#5:203\n25#5:210\n460#5,13:236\n36#5:250\n83#5,3:257\n36#5:268\n473#5,3:275\n1114#6,3:156\n1117#6,3:160\n1114#6,3:164\n1117#6,3:168\n1114#6,3:172\n1117#6,3:176\n1114#6,6:181\n1114#6,6:189\n1114#6,6:197\n1114#6,6:204\n1114#6,6:211\n1114#6,6:251\n1114#6,6:260\n1114#6,6:269\n67#7,6:217\n73#7:249\n77#7:279\n75#8:223\n76#8,11:225\n89#8:278\n*S KotlinDebug\n*F\n+ 1 FloatingButton.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonKt\n*L\n61#1:150\n62#1:153\n71#1:179\n72#1:187\n73#1:195\n89#1:224\n61#1:152\n62#1:154\n65#1:159\n66#1:167\n67#1:175\n132#1:266\n134#1:267\n65#1:155\n66#1:163\n67#1:171\n71#1:180\n72#1:188\n73#1:196\n74#1:203\n86#1:210\n89#1:236,13\n102#1:250\n108#1:257,3\n133#1:268\n89#1:275,3\n65#1:156,3\n65#1:160,3\n66#1:164,3\n66#1:168,3\n67#1:172,3\n67#1:176,3\n71#1:181,6\n72#1:189,6\n73#1:197,6\n74#1:204,6\n86#1:211,6\n102#1:251,6\n108#1:260,6\n133#1:269,6\n89#1:217,6\n89#1:249\n89#1:279\n89#1:223\n89#1:225,11\n89#1:278\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: nd.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0076a extends Lambda implements Function1<u3.d, n> {
        final /* synthetic */ o1<e2.e> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0076a(o1<e2.e> o1Var) {
            super(1);
            this.a = o1Var;
        }

        public final long a(u3.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "$this$offset");
            return o.a(MathKt.roundToInt(e2.e.m(((e2.e) this.a.getValue()).t())), MathKt.roundToInt(e2.e.n(((e2.e) this.a.getValue()).t())));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return n.c(a((u3.d) obj));
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$2$1", f = "FloatingButton.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<j0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ Function1<e2.e, Unit> l;
        final /* synthetic */ o1<e2.e> m;
        final /* synthetic */ o1<h> n;
        final /* synthetic */ float o;
        final /* synthetic */ o1<h> p;
        final /* synthetic */ float q;

        /* JADX INFO: renamed from: nd.a$b$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0077a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function1<e2.e, Unit> a;
            final /* synthetic */ o1<e2.e> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0077a(Function1<? super e2.e, Unit> function1, o1<e2.e> o1Var) {
                super(0);
                this.a = function1;
                this.b = o1Var;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m236invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m236invoke() {
                this.a.invoke(this.b.getValue());
            }
        }

        /* JADX INFO: renamed from: nd.a$b$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @SourceDebugExtension({"SMAP\nFloatingButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingButton.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonKt$FloatingButton$1$2$1$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,149:1\n58#2:150\n58#2:151\n*S KotlinDebug\n*F\n+ 1 FloatingButton.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonKt$FloatingButton$1$2$1$2\n*L\n123#1:150\n124#1:151\n*E\n"})
        static final class C0078b extends Lambda implements Function2<a0, e2.e, Unit> {
            final /* synthetic */ o1<e2.e> a;
            final /* synthetic */ j0 b;
            final /* synthetic */ o1<h> c;
            final /* synthetic */ float d;
            final /* synthetic */ o1<h> e;
            final /* synthetic */ float f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0078b(o1<e2.e> o1Var, j0 j0Var, o1<h> o1Var2, float f, o1<h> o1Var3, float f2) {
                super(2);
                this.a = o1Var;
                this.b = j0Var;
                this.c = o1Var2;
                this.d = f;
                this.e = o1Var3;
                this.f = f2;
            }

            public final void a(a0 a0Var, long j) {
                Intrinsics.checkNotNullParameter(a0Var, "change");
                p.e(a0Var);
                this.a.setValue(e2.e.d(f.a(RangesKt.coerceIn(e2.e.m(((e2.e) this.a.getValue()).t()) + e2.e.m(j), 0.0f, this.b.V1(h.h(((h) this.c.getValue()).o() - this.d))), RangesKt.coerceIn(e2.e.n(((e2.e) this.a.getValue()).t()) + e2.e.n(j), 0.0f, this.b.V1(h.h(((h) this.e.getValue()).o() - this.f))))));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((a0) obj, ((e2.e) obj2).t());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1<? super e2.e, Unit> function1, o1<e2.e> o1Var, o1<h> o1Var2, float f, o1<h> o1Var3, float f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.l = function1;
            this.m = o1Var;
            this.n = o1Var2;
            this.o = f;
            this.p = o1Var3;
            this.q = f2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            return create(j0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.l, this.m, this.n, this.o, this.p, this.q, continuation);
            bVar.k = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                j0 j0Var = (j0) this.k;
                C0077a c0077a = new C0077a(this.l, this.m);
                C0078b c0078b = new C0078b(this.m, j0Var, this.n, this.o, this.p, this.q);
                this.j = 1;
                if (l0.p(j0Var, (Function1) null, c0077a, (Function0) null, c0078b, this, 5, (Object) null) == coroutine_suspended) {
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
        final /* synthetic */ Function0<Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function0<Unit> function0) {
            super(0);
            this.a = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m237invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m237invoke() {
            this.a.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ n3<z0> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(n3<? extends z0> n3Var) {
            super(2);
            this.a = n3Var;
        }

        public final void a(Composer composer, int i) {
            if ((i & 11) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1818417068, i, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButton.<anonymous>.<anonymous> (FloatingButton.kt:135)");
            }
            d1.f((z0) this.a.getValue(), "Floating Button", v2.a(g3.C(androidx.compose.foundation.h.d(Modifier.a, i0.b.h(), (x1) null, 2, (Object) null), (y1.e) null, false, 3, (Object) null), "floatingButtonGraphic"), (y1.e) null, (u2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, 0, composer, 56, 248);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ md.d a;
        final /* synthetic */ n3<z0> b;
        final /* synthetic */ long c;
        final /* synthetic */ Function0<Unit> d;
        final /* synthetic */ Function1<e2.e, Unit> e;
        final /* synthetic */ int f;
        final /* synthetic */ int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(md.d dVar, n3<? extends z0> n3Var, long j, Function0<Unit> function0, Function1<? super e2.e, Unit> function1, int i, int i2) {
            super(2);
            this.a = dVar;
            this.b = n3Var;
            this.c = j;
            this.d = function0;
            this.e = function1;
            this.f = i;
            this.g = i2;
        }

        public final void a(Composer composer, int i) {
            a.a(this.a, this.b, this.c, this.d, this.e, composer, k2.a(this.f | 1), this.g);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(md.d dVar, n3<? extends z0> n3Var, long j, Function0<Unit> function0, Function1<? super e2.e, Unit> function1, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(dVar, "settings");
        Intrinsics.checkNotNullParameter(n3Var, "graphic");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(function1, "onDragFinished");
        Composer composerD = composer.D(-1368059556);
        long jB = (i2 & 4) != 0 ? e2.e.b.b() : j;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1368059556, i, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButton (FloatingButton.kt:52)");
        }
        o1 o1VarI = d0.i(h.e(h.h(((Configuration) composerD.p(AndroidCompositionLocals_androidKt.f())).screenHeightDp)), (l3) null, 2, (Object) null);
        o1 o1VarI2 = d0.i(h.e(h.h(((Configuration) composerD.p(AndroidCompositionLocals_androidKt.f())).screenWidthDp)), (l3) null, 2, (Object) null);
        composerD.N(-492369756);
        Object objO = composerD.O();
        Composer.a aVar = Composer.a;
        if (objO == aVar.a()) {
            objO = h.e(h.h(dVar.getHeight()));
            composerD.I(objO);
        }
        composerD.Z();
        float fO = ((h) objO).o();
        composerD.N(-492369756);
        Object objO2 = composerD.O();
        if (objO2 == aVar.a()) {
            objO2 = h.e(h.h(dVar.getWidth()));
            composerD.I(objO2);
        }
        composerD.Z();
        float fO2 = ((h) objO2).o();
        composerD.N(-492369756);
        Object objO3 = composerD.O();
        if (objO3 == aVar.a()) {
            objO3 = h.e(h.h(4));
            composerD.I(objO3);
        }
        composerD.Z();
        float fO3 = ((h) objO3).o();
        composerD.N(1952321679);
        u3.d dVar2 = (u3.d) composerD.p(g1.f());
        composerD.N(-492369756);
        Object objO4 = composerD.O();
        if (objO4 == aVar.a()) {
            objO4 = Float.valueOf(dVar2.V1(((h) o1VarI2.getValue()).o()));
            composerD.I(objO4);
        }
        composerD.Z();
        float fFloatValue = ((Number) objO4).floatValue();
        composerD.Z();
        composerD.N(1952321764);
        u3.d dVar3 = (u3.d) composerD.p(g1.f());
        composerD.N(-492369756);
        Object objO5 = composerD.O();
        if (objO5 == aVar.a()) {
            objO5 = Float.valueOf(dVar3.V1(fO2));
            composerD.I(objO5);
        }
        composerD.Z();
        float fFloatValue2 = ((Number) objO5).floatValue();
        composerD.Z();
        composerD.N(1952321845);
        u3.d dVar4 = (u3.d) composerD.p(g1.f());
        composerD.N(-492369756);
        Object objO6 = composerD.O();
        if (objO6 == aVar.a()) {
            objO6 = Float.valueOf(dVar4.V1(fO3));
            composerD.I(objO6);
        }
        composerD.Z();
        float fFloatValue3 = ((Number) objO6).floatValue();
        composerD.Z();
        composerD.N(-492369756);
        Object objO7 = composerD.O();
        if (objO7 == aVar.a()) {
            objO7 = e2.e.d(e2.e.j(jB, e2.e.b.b()) ? f.a((fFloatValue - fFloatValue2) - fFloatValue3, 0.0f) : jB);
            composerD.I(objO7);
        }
        composerD.Z();
        long jT = ((e2.e) objO7).t();
        composerD.N(-492369756);
        Object objO8 = composerD.O();
        if (objO8 == aVar.a()) {
            o1 o1VarI3 = d0.i(e2.e.d(jT), (l3) null, 2, (Object) null);
            composerD.I(o1VarI3);
            objO8 = o1VarI3;
        }
        composerD.Z();
        o1 o1Var = (o1) objO8;
        Modifier.a aVar2 = Modifier.a;
        Modifier modifierA = v2.a(androidx.compose.foundation.h.d(g3.w(g3.i(aVar2, ((h) o1VarI.getValue()).o()), ((h) o1VarI2.getValue()).o()), i0.b.h(), (x1) null, 2, (Object) null), "floatingButtonArea");
        composerD.N(733328855);
        u2.d0 d0VarK = androidx.compose.foundation.layout.p.k(y1.e.a.o(), false, composerD, 0);
        composerD.N(-1323940314);
        u3.d dVar5 = (u3.d) composerD.p(g1.f());
        t tVar = (t) composerD.p(g1.l());
        h3 h3Var = (h3) composerD.p(g1.s());
        g.a aVar3 = g.y0;
        Function0 function0A = aVar3.a();
        Function3 function3B = w.b(modifierA);
        if (composerD.E() == null) {
            k1.g.d();
        }
        composerD.n();
        if (composerD.C()) {
            composerD.V(function0A);
        } else {
            composerD.j();
        }
        composerD.U();
        Composer composerA = q3.a(composerD);
        long j2 = jB;
        q3.b(composerA, d0VarK, aVar3.e());
        q3.b(composerA, dVar5, aVar3.c());
        q3.b(composerA, tVar, aVar3.d());
        q3.b(composerA, h3Var, aVar3.h());
        composerD.y();
        function3B.invoke(f3.a(f3.b(composerD)), composerD, 0);
        composerD.N(2058660585);
        v vVar = v.a;
        Modifier modifierC = g3.C(o2.n(g3.w(g3.i(aVar2, fO), fO2), fO3), (y1.e) null, false, 3, (Object) null);
        composerD.N(1157296644);
        boolean zChanged = composerD.changed(o1Var);
        Object objO9 = composerD.O();
        if (zChanged || objO9 == aVar.a()) {
            objO9 = new C0076a(o1Var);
            composerD.I(objO9);
        }
        composerD.Z();
        Modifier modifierC2 = e2.c(modifierC, (Function1) objO9);
        Unit unit = Unit.INSTANCE;
        Object[] objArr = {function1, o1Var, o1VarI2, h.e(fO2), o1VarI, h.e(fO)};
        composerD.N(-568225417);
        boolean zChanged2 = false;
        for (int i3 = 0; i3 < 6; i3++) {
            zChanged2 |= composerD.changed(objArr[i3]);
        }
        Object objO10 = composerD.O();
        if (zChanged2 || objO10 == Composer.a.a()) {
            objO10 = new b(function1, o1Var, o1VarI2, fO2, o1VarI, fO, null);
            composerD.I(objO10);
        }
        composerD.Z();
        Modifier modifierA2 = v2.a(t0.e(modifierC2, unit, (Function2) objO10), "floatingButton");
        float f = 0;
        h2 h2VarA = g2.a.a(h.h(f), h.h(f), 0.0f, 0.0f, composerD, (g2.b << 12) | 54, 12);
        n0.g gVarD = n0.h.d(h.h(dVar.getCornerRadius()));
        long jH = i0.b.h();
        composerD.N(1157296644);
        boolean zChanged3 = composerD.changed(function0);
        Object objO11 = composerD.O();
        if (zChanged3 || objO11 == Composer.a.a()) {
            objO11 = new c(function0);
            composerD.I(objO11);
        }
        composerD.Z();
        m2.f((Function0) objO11, modifierA2, (m) null, gVarD, jH, 0L, h2VarA, s1.v.b(composerD, -1818417068, true, new d(n3Var)), composerD, 12607488, 36);
        composerD.Z();
        composerD.l();
        composerD.Z();
        composerD.Z();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new e(dVar, n3Var, j2, function0, function1, i, i2));
    }
}
