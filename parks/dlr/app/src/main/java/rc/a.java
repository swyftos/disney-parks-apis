package rc;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.u;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import c1.f0;
import c1.j0;
import c1.oa;
import com.adobe.marketing.mobile.assurance.internal.w0;
import j3.g3;
import j3.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.y3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import u3.k;
import u3.l;
import u3.q;
import u3.s;
import v1.v;
import x2.d0;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a%\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0016\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"", "a", "(Ln1/m;I)V", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "onClick", "b", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Lcom/adobe/marketing/mobile/assurance/internal/j;", "Landroidx/compose/ui/graphics/i0;", "e", "(Lcom/adobe/marketing/mobile/assurance/internal/j;)J", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceStatusScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceStatusScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/status/AssuranceStatusScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,198:1\n76#2:199\n76#2:200\n76#2:208\n76#2:224\n76#2:258\n76#2:302\n76#2:346\n76#2:396\n25#3:201\n25#3:209\n460#3,13:236\n460#3,13:270\n473#3,3:284\n25#3:289\n460#3,13:314\n36#3:328\n473#3,3:335\n460#3,13:358\n473#3,3:374\n473#3,3:379\n36#3:385\n460#3,13:408\n473#3,3:422\n1114#4,6:202\n1114#4,6:210\n1114#4,6:290\n1114#4,6:329\n1114#4,6:386\n154#5:216\n154#5:217\n154#5:372\n154#5:373\n154#5:384\n154#5:392\n75#6,5:218\n80#6:249\n75#6,5:296\n80#6:327\n84#6:339\n84#6:383\n75#7:223\n76#7,11:225\n75#7:257\n76#7,11:259\n89#7:287\n75#7:301\n76#7,11:303\n89#7:338\n75#7:345\n76#7,11:347\n89#7:377\n89#7:382\n75#7:395\n76#7,11:397\n89#7:425\n66#8,7:250\n73#8:283\n77#8:288\n76#9,5:340\n81#9:371\n85#9:378\n79#9,2:393\n81#9:421\n85#9:426\n*S KotlinDebug\n*F\n+ 1 AssuranceStatusScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/status/AssuranceStatusScreenKt\n*L\n62#1:199\n63#1:200\n66#1:208\n70#1:224\n79#1:258\n89#1:302\n119#1:346\n162#1:396\n64#1:201\n67#1:209\n70#1:236,13\n79#1:270,13\n79#1:284,3\n85#1:289\n89#1:314,13\n104#1:328\n89#1:335,3\n119#1:358,13\n119#1:374,3\n70#1:379,3\n167#1:385\n162#1:408,13\n162#1:422,3\n64#1:202,6\n67#1:210,6\n85#1:290,6\n104#1:329,6\n167#1:386,6\n74#1:216\n76#1:217\n137#1:372\n138#1:373\n165#1:384\n169#1:392\n70#1:218,5\n70#1:249\n89#1:296,5\n89#1:327\n89#1:339\n70#1:383\n70#1:223\n70#1:225,11\n79#1:257\n79#1:259,11\n79#1:287\n89#1:301\n89#1:303,11\n89#1:338\n119#1:345\n119#1:347,11\n119#1:377\n70#1:382\n162#1:395\n162#1:397,11\n162#1:425\n79#1:250,7\n79#1:283\n79#1:288\n119#1:340,5\n119#1:371\n119#1:378\n162#1:393,2\n162#1:421\n162#1:426\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: rc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0081a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0081a(Activity activity) {
            super(0);
            this.l = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m241invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m241invoke() {
            this.l.finish();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function1<LazyListScope, Unit> {
        final /* synthetic */ v4<List<com.adobe.marketing.mobile.assurance.internal.a.StatusLog>> l;

        /* JADX INFO: renamed from: rc.a$b$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0082a extends Lambda implements Function4<i0.h, Integer, m, Integer, Unit> {
            final /* synthetic */ v4<List<com.adobe.marketing.mobile.assurance.internal.a.StatusLog>> l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0082a(v4<? extends List<com.adobe.marketing.mobile.assurance.internal.a.StatusLog>> v4Var) {
                super(4);
                this.l = v4Var;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void a(@NotNull i0.h hVar, int i, @Nullable m mVar, int i2) throws NoWhenBranchMatchedException {
                m mVar2;
                int i3;
                Intrinsics.checkNotNullParameter(hVar, "$this$items");
                if ((i2 & 112) == 0) {
                    mVar2 = mVar;
                    i3 = (mVar2.w(i) ? 32 : 16) | i2;
                } else {
                    mVar2 = mVar;
                    i3 = i2;
                }
                if ((i3 & 721) == 144 && mVar2.b()) {
                    mVar2.n();
                    return;
                }
                if (w.P()) {
                    w.Y(1424914109, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.status.AssuranceStatusScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AssuranceStatusScreen.kt:104)");
                }
                String message = ((com.adobe.marketing.mobile.assurance.internal.a.StatusLog) ((List) this.l.getValue()).get(i)).getMessage();
                long jE = a.e(((com.adobe.marketing.mobile.assurance.internal.a.StatusLog) ((List) this.l.getValue()).get(i)).getLevel());
                androidx.compose.ui.e eVarA = x2.a(androidx.compose.ui.e.a, "logEntry");
                sc.a aVar = sc.a.a;
                oa.l(message, eVarA, 0L, 0L, (z) null, (e0) null, aVar.d().a().getFamily(), 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(jE, x3.w.i(aVar.d().a().getSize().getSmall()), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j) null, (l) null, 0L, (s) null, (o0) null, (u3.h) null, (u3.f) null, (u3.e) null, 4194300, (DefaultConstructorMarker) null), mVar2, 1572912, 0, 65468);
                if (w.P()) {
                    w.X();
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
                a((i0.h) obj, ((Number) obj2).intValue(), (m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(v4<? extends List<com.adobe.marketing.mobile.assurance.internal.a.StatusLog>> v4Var) {
            super(1);
            this.l = v4Var;
        }

        public final void a(@NotNull LazyListScope lazyListScope) {
            Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
            LazyListScope.items$default(lazyListScope, ((List) this.l.getValue()).size(), (Function1) null, (Function1) null, v.c(1424914109, true, new C0082a(this.l)), 6, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((LazyListScope) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function0<Unit> {
        public static final c l = new c();

        c() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m242invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m242invoke() {
            com.adobe.marketing.mobile.assurance.internal.d.appState.a();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Activity activity) {
            super(0);
            this.l = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m243invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m243invoke() {
            w0 w0VarB = com.adobe.marketing.mobile.assurance.internal.d.a.b();
            if (w0VarB != null) {
                w0VarB.c();
            }
            this.l.finish();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i) {
            super(2);
            this.l = i;
        }

        public final void a(@Nullable m mVar, int i) {
            a.a(mVar, b3.a(this.l | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class f extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i) {
            super(2);
            this.l = i;
        }

        public final void a(@Nullable m mVar, int i) {
            a.a(mVar, b3.a(this.l | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Function0<Unit> function0) {
            super(0);
            this.l = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m244invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m244invoke() {
            this.l.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class h extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ androidx.compose.ui.e l;
        final /* synthetic */ Function0<Unit> p;
        final /* synthetic */ int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(androidx.compose.ui.e eVar, Function0<Unit> function0, int i) {
            super(2);
            this.l = eVar;
            this.p = function0;
            this.q = i;
        }

        public final void a(@Nullable m mVar, int i) {
            a.b(this.l, this.p, mVar, b3.a(this.q | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class i {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.adobe.marketing.mobile.assurance.internal.j.values().length];
            try {
                iArr[com.adobe.marketing.mobile.assurance.internal.j.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.adobe.marketing.mobile.assurance.internal.j.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.adobe.marketing.mobile.assurance.internal.j.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.adobe.marketing.mobile.assurance.internal.j.CRITICAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public static final void a(@Nullable m mVar, int i2) {
        m mVarA = mVar.A(2092925300);
        if (i2 == 0 && mVarA.b()) {
            mVarA.n();
        } else {
            if (w.P()) {
                w.Y(2092925300, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.status.AssuranceStatusScreen (AssuranceStatusScreen.kt:60)");
            }
            Activity activityA = u8.e.a((Context) mVarA.l(AndroidCompositionLocals_androidKt.g()));
            if (activityA == null) {
                if (w.P()) {
                    w.X();
                }
                w3 w3VarC = mVarA.C();
                if (w3VarC == null) {
                    return;
                }
                w3VarC.a(new f(i2));
                return;
            }
            mVarA.L(-1501704512);
            Configuration configuration = (Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f());
            mVarA.L(-492369756);
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = Boolean.valueOf((configuration.uiMode & 15) == 4);
                mVarA.G(objN);
            }
            mVarA.X();
            boolean zBooleanValue = ((Boolean) objN).booleanValue();
            mVarA.X();
            mVarA.L(-1501704337);
            Configuration configuration2 = (Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f());
            mVarA.L(-492369756);
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                int i3 = configuration2.orientation;
                objN2 = Boolean.valueOf(i3 == 2 || i3 == 0);
                mVarA.G(objN2);
            }
            mVarA.X();
            boolean zBooleanValue2 = ((Boolean) objN2).booleanValue();
            mVarA.X();
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = i3.f(aVar2, 0.0f, 1, (Object) null);
            sc.a aVar3 = sc.a.a;
            androidx.compose.ui.e eVarA = x2.a(p2.p(androidx.compose.foundation.h.d(eVarF, aVar3.a(), (x1) null, 2, (Object) null), x3.h.h(8), 0.0f, 2, (Object) null), "statusView");
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.f fVarR = jVar.r(x3.h.h(24));
            mVarA.L(-483455358);
            b2.e.a aVar4 = b2.e.a;
            d0 d0VarA = c0.a(fVarR, aVar4.k(), mVarA, 6);
            mVarA.L(-1323940314);
            x3.d dVar = (x3.d) mVarA.l(g1.f());
            t tVar = (t) mVarA.l(g1.l());
            j3 j3Var = (j3) mVarA.l(g1.s());
            z2.g.a aVar5 = z2.g.k0;
            Function0 function0A = aVar5.a();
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
            z4.b(mVarA2, d0VarA, aVar5.e());
            z4.b(mVarA2, dVar, aVar5.c());
            z4.b(mVarA2, tVar, aVar5.d());
            z4.b(mVarA2, j3Var, aVar5.h());
            mVarA.v();
            function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            g0 g0Var = g0.a;
            mVarA.L(733328855);
            d0 d0VarK = androidx.compose.foundation.layout.q.k(aVar4.o(), false, mVarA, 0);
            mVarA.L(-1323940314);
            x3.d dVar2 = (x3.d) mVarA.l(g1.f());
            t tVar2 = (t) mVarA.l(g1.l());
            j3 j3Var2 = (j3) mVarA.l(g1.s());
            Function0 function0A2 = aVar5.a();
            Function3 function3B2 = x2.w.b(aVar2);
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarK, aVar5.e());
            z4.b(mVarA3, dVar2, aVar5.c());
            z4.b(mVarA3, tVar2, aVar5.d());
            z4.b(mVarA3, j3Var2, aVar5.h());
            mVarA.v();
            function3B2.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            jc.a.a(mVarA, 0);
            b(wVar.h(aVar2, aVar4.n()), new C0081a(activityA), mVarA, 0);
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            mVarA.L(-492369756);
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = com.adobe.marketing.mobile.assurance.internal.d.appState.c();
                mVarA.G(objN3);
            }
            mVarA.X();
            v4 v4Var = (v4) objN3;
            androidx.compose.foundation.layout.j.f fVarE = jVar.e();
            androidx.compose.ui.e eVarA2 = x2.a(androidx.compose.foundation.h.d(i3.c(i3.h(aVar2, 0.0f, 1, (Object) null), (zBooleanValue || zBooleanValue2) ? 0.7f : 0.9f), aVar3.c(), (x1) null, 2, (Object) null), "logsPanel");
            mVarA.L(-483455358);
            d0 d0VarA2 = c0.a(fVarE, aVar4.k(), mVarA, 6);
            mVarA.L(-1323940314);
            x3.d dVar3 = (x3.d) mVarA.l(g1.f());
            t tVar3 = (t) mVarA.l(g1.l());
            j3 j3Var3 = (j3) mVarA.l(g1.s());
            Function0 function0A3 = aVar5.a();
            Function3 function3B3 = x2.w.b(eVarA2);
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarA2, aVar5.e());
            z4.b(mVarA4, dVar3, aVar5.c());
            z4.b(mVarA4, tVar3, aVar5.d());
            z4.b(mVarA4, j3Var3, aVar5.h());
            mVarA.v();
            function3B3.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            androidx.compose.ui.e eVarA3 = x2.a(p2.n(i3.d(i3.h(aVar2, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), aVar3.b().b().getSmall()), "logsContent");
            mVarA.L(1157296644);
            boolean zChanged = mVarA.changed(v4Var);
            Object objN4 = mVarA.N();
            if (zChanged || objN4 == aVar.a()) {
                objN4 = new b(v4Var);
                mVarA.G(objN4);
            }
            mVarA.X();
            LazyDslKt.LazyColumn(eVarA3, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (d0.w0) null, false, (Function1) objN4, mVarA, 6, 254);
            mVarA = mVarA;
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            androidx.compose.foundation.layout.j.f fVarH = jVar.h();
            androidx.compose.ui.e eVarH = i3.h(aVar2, 0.0f, 1, (Object) null);
            mVarA.L(693286680);
            d0 d0VarB = c3.b(fVarH, aVar4.l(), mVarA, 6);
            mVarA.L(-1323940314);
            x3.d dVar4 = (x3.d) mVarA.l(g1.f());
            t tVar4 = (t) mVarA.l(g1.l());
            j3 j3Var4 = (j3) mVarA.l(g1.s());
            Function0 function0A4 = aVar5.a();
            Function3 function3B4 = x2.w.b(eVarH);
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A4);
            } else {
                mVarA.g();
            }
            mVarA.S();
            m mVarA5 = z4.a(mVarA);
            z4.b(mVarA5, d0VarB, aVar5.e());
            z4.b(mVarA5, dVar4, aVar5.c());
            z4.b(mVarA5, tVar4, aVar5.d());
            z4.b(mVarA5, j3Var4, aVar5.h());
            mVarA.v();
            function3B4.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            androidx.compose.ui.e eVarA4 = x2.a(aVar2, "clearLogButton");
            c cVar = c.l;
            rc.b bVar = rc.b.a;
            j0.h(cVar, eVarA4, false, (f0.m) null, (c1.g0) null, (x1) null, (androidx.compose.foundation.t) null, (c1.e0) null, (s2) null, bVar.a(), mVarA, 805306422, 508);
            androidx.compose.ui.e eVarA5 = x2.a(aVar2, "statusDisconnectButton");
            float fH = x3.h.h(2);
            i0.a aVar6 = i0.b;
            j0.g(new d(activityA), eVarA5, false, (f0.m) null, (c1.g0) null, o0.h.d(x3.h.h(20)), u.a(fH, aVar6.h()), f0.a.h(aVar6.i(), aVar6.k(), 0L, mVarA, (f0.l << 9) | 54, 4), (s2) null, bVar.b(), mVarA, 806879280, 284);
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            mVarA.X();
            mVarA.i();
            mVarA.X();
            mVarA.X();
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC2 = mVarA.C();
        if (w3VarC2 == null) {
            return;
        }
        w3VarC2.a(new e(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(androidx.compose.ui.e eVar, Function0<Unit> function0, m mVar, int i2) {
        int i3;
        m mVar2;
        m mVarA = mVar.A(-322146224);
        if ((i2 & 14) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && mVarA.b()) {
            mVarA.n();
            mVar2 = mVarA;
        } else {
            if (w.P()) {
                w.Y(-322146224, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.status.CloseButton (AssuranceStatusScreen.kt:160)");
            }
            androidx.compose.ui.e eVarC = i3.C(i3.r(f2.e.a(androidx.compose.ui.e.a, o0.h.g()), x3.h.h(32)), (b2.e) null, false, 3, (Object) null);
            mVarA.L(1157296644);
            boolean zChanged = mVarA.changed(function0);
            Object objN = mVarA.N();
            if (zChanged || objN == m.a.a()) {
                objN = new g(function0);
                mVarA.G(objN);
            }
            mVarA.X();
            androidx.compose.ui.e eVarH = androidx.compose.foundation.z.h(eVarC, false, (String) null, (g3.j) null, (Function0) objN, 7, (Object) null);
            float fH = x3.h.h(1);
            i0.a aVar = i0.b;
            androidx.compose.ui.e eVarA = x2.a(androidx.compose.foundation.layout.k.b(androidx.compose.foundation.m.g(eVarH, u.a(fH, aVar.k()), o0.h.g()), 1.0f, false, 2, (Object) null).then(eVar), "statusCloseButton");
            androidx.compose.foundation.layout.j.f fVarE = androidx.compose.foundation.layout.j.a.e();
            b2.e.c cVarI = b2.e.a.i();
            mVarA.L(693286680);
            d0 d0VarB = c3.b(fVarE, cVarI, mVarA, 54);
            mVarA.L(-1323940314);
            x3.d dVar = (x3.d) mVarA.l(g1.f());
            t tVar = (t) mVarA.l(g1.l());
            j3 j3Var = (j3) mVarA.l(g1.s());
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, dVar, aVar2.c());
            z4.b(mVarA2, tVar, aVar2.d());
            z4.b(mVarA2, j3Var, aVar2.h());
            mVarA.v();
            function3B.invoke(y3.a(y3.b(mVarA)), mVarA, 0);
            mVarA.L(2058660585);
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            mVar2 = mVarA;
            oa.l("✕", (androidx.compose.ui.e) null, 0L, 0L, (z) null, (e0) null, n3.m.b.d(), 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(aVar.k(), x3.w.i(14), (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j) null, (l) null, 0L, (s) null, (o0) null, (u3.h) null, (u3.f) null, (u3.e) null, 4194300, (DefaultConstructorMarker) null), mVar2, 6, 1572864, 65470);
            mVar2.X();
            mVar2.i();
            mVar2.X();
            mVar2.X();
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new h(eVar, function0, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long e(com.adobe.marketing.mobile.assurance.internal.j jVar) throws NoWhenBranchMatchedException {
        int i2 = i.a[jVar.ordinal()];
        if (i2 == 1) {
            return i0.b.g();
        }
        if (i2 == 2) {
            return i0.b.d();
        }
        if (i2 == 3) {
            return i0.b.l();
        }
        if (i2 == 4) {
            return i0.b.h();
        }
        throw new NoWhenBranchMatchedException();
    }
}
