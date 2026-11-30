package kc;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.u;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import b1.x;
import b1.y5;
import com.adobe.marketing.mobile.assurance.internal.w0;
import e0.m;
import g3.i0;
import g3.z2;
import java.util.List;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.n3;
import k1.q3;
import k3.d0;
import k3.l;
import k3.y;
import k3.z;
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
import r3.j;
import r3.k;
import r3.q;
import r3.s;
import s1.v;
import u3.t;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a%\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0016\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "onClick", "b", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lcom/adobe/marketing/mobile/assurance/internal/j;", "Landroidx/compose/ui/graphics/i0;", "e", "(Lcom/adobe/marketing/mobile/assurance/internal/j;)J", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceStatusScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceStatusScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/status/AssuranceStatusScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,198:1\n76#2:199\n76#2:200\n76#2:208\n76#2:224\n76#2:258\n76#2:302\n76#2:346\n76#2:396\n25#3:201\n25#3:209\n460#3,13:236\n460#3,13:270\n473#3,3:284\n25#3:289\n460#3,13:314\n36#3:328\n473#3,3:335\n460#3,13:358\n473#3,3:374\n473#3,3:379\n36#3:385\n460#3,13:408\n473#3,3:422\n1114#4,6:202\n1114#4,6:210\n1114#4,6:290\n1114#4,6:329\n1114#4,6:386\n154#5:216\n154#5:217\n154#5:372\n154#5:373\n154#5:384\n154#5:392\n75#6,5:218\n80#6:249\n75#6,5:296\n80#6:327\n84#6:339\n84#6:383\n75#7:223\n76#7,11:225\n75#7:257\n76#7,11:259\n89#7:287\n75#7:301\n76#7,11:303\n89#7:338\n75#7:345\n76#7,11:347\n89#7:377\n89#7:382\n75#7:395\n76#7,11:397\n89#7:425\n66#8,7:250\n73#8:283\n77#8:288\n76#9,5:340\n81#9:371\n85#9:378\n79#9,2:393\n81#9:421\n85#9:426\n*S KotlinDebug\n*F\n+ 1 AssuranceStatusScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/status/AssuranceStatusScreenKt\n*L\n62#1:199\n63#1:200\n66#1:208\n70#1:224\n79#1:258\n89#1:302\n119#1:346\n162#1:396\n64#1:201\n67#1:209\n70#1:236,13\n79#1:270,13\n79#1:284,3\n85#1:289\n89#1:314,13\n104#1:328\n89#1:335,3\n119#1:358,13\n119#1:374,3\n70#1:379,3\n167#1:385\n162#1:408,13\n162#1:422,3\n64#1:202,6\n67#1:210,6\n85#1:290,6\n104#1:329,6\n167#1:386,6\n74#1:216\n76#1:217\n137#1:372\n138#1:373\n165#1:384\n169#1:392\n70#1:218,5\n70#1:249\n89#1:296,5\n89#1:327\n89#1:339\n70#1:383\n70#1:223\n70#1:225,11\n79#1:257\n79#1:259,11\n79#1:287\n89#1:301\n89#1:303,11\n89#1:338\n119#1:345\n119#1:347,11\n119#1:377\n70#1:382\n162#1:395\n162#1:397,11\n162#1:425\n79#1:250,7\n79#1:283\n79#1:288\n119#1:340,5\n119#1:371\n119#1:378\n162#1:393,2\n162#1:421\n162#1:426\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: kc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0062a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0062a(Activity activity) {
            super(0);
            this.a = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m229invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m229invoke() {
            this.a.finish();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function1<LazyListScope, Unit> {
        final /* synthetic */ n3<List<com.adobe.marketing.mobile.assurance.internal.a.StatusLog>> a;

        /* JADX INFO: renamed from: kc.a$b$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0063a extends Lambda implements Function4<h0.h, Integer, Composer, Integer, Unit> {
            final /* synthetic */ n3<List<com.adobe.marketing.mobile.assurance.internal.a.StatusLog>> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0063a(n3<? extends List<com.adobe.marketing.mobile.assurance.internal.a.StatusLog>> n3Var) {
                super(4);
                this.a = n3Var;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void a(h0.h hVar, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
                Composer composer2;
                int i3;
                Intrinsics.checkNotNullParameter(hVar, "$this$items");
                if ((i2 & 112) == 0) {
                    composer2 = composer;
                    i3 = (composer2.z(i) ? 32 : 16) | i2;
                } else {
                    composer2 = composer;
                    i3 = i2;
                }
                if ((i3 & 721) == 144 && composer2.c()) {
                    composer2.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1424914109, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.status.AssuranceStatusScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AssuranceStatusScreen.kt:104)");
                }
                String message = ((com.adobe.marketing.mobile.assurance.internal.a.StatusLog) ((List) this.a.getValue()).get(i)).getMessage();
                long jE = a.e(((com.adobe.marketing.mobile.assurance.internal.a.StatusLog) ((List) this.a.getValue()).get(i)).getLevel());
                Modifier modifierA = v2.a(Modifier.a, "logEntry");
                lc.a aVar = lc.a.a;
                y5.l(message, modifierA, 0L, 0L, (y) null, (d0) null, aVar.d().a().getFamily(), 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(jE, w.f(aVar.d().a().getSize().getSmall()), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (j) null, (r3.l) null, 0L, (s) null, (i0) null, (r3.h) null, (r3.f) null, (r3.e) null, 4194300, (DefaultConstructorMarker) null), composer2, 1572912, 0, 65468);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
                a((h0.h) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(n3<? extends List<com.adobe.marketing.mobile.assurance.internal.a.StatusLog>> n3Var) {
            super(1);
            this.a = n3Var;
        }

        public final void a(LazyListScope lazyListScope) {
            Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
            LazyListScope.items$default(lazyListScope, ((List) this.a.getValue()).size(), (Function1) null, (Function1) null, v.c(1424914109, true, new C0063a(this.a)), 6, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((LazyListScope) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function0<Unit> {
        public static final c a = new c();

        c() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m230invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m230invoke() {
            com.adobe.marketing.mobile.assurance.internal.d.appState.a();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Activity activity) {
            super(0);
            this.a = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m231invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m231invoke() {
            w0 w0VarB = com.adobe.marketing.mobile.assurance.internal.d.a.b();
            if (w0VarB != null) {
                w0VarB.c();
            }
            this.a.finish();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i) {
            super(2);
            this.a = i;
        }

        public final void a(Composer composer, int i) {
            a.a(composer, k2.a(this.a | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class f extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i) {
            super(2);
            this.a = i;
        }

        public final void a(Composer composer, int i) {
            a.a(composer, k2.a(this.a | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Function0<Unit> function0) {
            super(0);
            this.a = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m232invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m232invoke() {
            this.a.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class h extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Modifier a;
        final /* synthetic */ Function0<Unit> b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Modifier modifier, Function0<Unit> function0, int i) {
            super(2);
            this.a = modifier;
            this.b = function0;
            this.c = i;
        }

        public final void a(Composer composer, int i) {
            a.b(this.a, this.b, composer, k2.a(this.c | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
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

    public static final void a(Composer composer, int i2) {
        Composer composerD = composer.D(2092925300);
        if (i2 == 0 && composerD.c()) {
            composerD.r();
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2092925300, i2, -1, "com.adobe.marketing.mobile.assurance.internal.ui.status.AssuranceStatusScreen (AssuranceStatusScreen.kt:60)");
            }
            Activity activityA = bc.e.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g()));
            if (activityA == null) {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3 d3VarF = composerD.F();
                if (d3VarF == null) {
                    return;
                }
                d3VarF.a(new f(i2));
                return;
            }
            composerD.N(-1501704512);
            Configuration configuration = (Configuration) composerD.p(AndroidCompositionLocals_androidKt.f());
            composerD.N(-492369756);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = Boolean.valueOf((configuration.uiMode & 15) == 4);
                composerD.I(objO);
            }
            composerD.Z();
            boolean zBooleanValue = ((Boolean) objO).booleanValue();
            composerD.Z();
            composerD.N(-1501704337);
            Configuration configuration2 = (Configuration) composerD.p(AndroidCompositionLocals_androidKt.f());
            composerD.N(-492369756);
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                int i3 = configuration2.orientation;
                objO2 = Boolean.valueOf(i3 == 2 || i3 == 0);
                composerD.I(objO2);
            }
            composerD.Z();
            boolean zBooleanValue2 = ((Boolean) objO2).booleanValue();
            composerD.Z();
            Modifier.a aVar2 = Modifier.a;
            Modifier modifierF = g3.f(aVar2, 0.0f, 1, (Object) null);
            lc.a aVar3 = lc.a.a;
            Modifier modifierA = v2.a(o2.p(androidx.compose.foundation.h.d(modifierF, aVar3.a(), (x1) null, 2, (Object) null), u3.h.h(8), 0.0f, 2, (Object) null), "statusView");
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.f fVarR = iVar.r(u3.h.h(24));
            composerD.N(-483455358);
            y1.e.a aVar4 = y1.e.a;
            u2.d0 d0VarA = b0.a(fVarR, aVar4.k(), composerD, 6);
            composerD.N(-1323940314);
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar = (t) composerD.p(g1.l());
            h3 h3Var = (h3) composerD.p(g1.s());
            w2.g.a aVar5 = w2.g.y0;
            Function0 function0A = aVar5.a();
            Function3 function3B = u2.w.b(modifierA);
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
            q3.b(composerA, d0VarA, aVar5.e());
            q3.b(composerA, dVar, aVar5.c());
            q3.b(composerA, tVar, aVar5.d());
            q3.b(composerA, h3Var, aVar5.h());
            composerD.y();
            function3B.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            f0 f0Var = f0.a;
            composerD.N(733328855);
            u2.d0 d0VarK = p.k(aVar4.o(), false, composerD, 0);
            composerD.N(-1323940314);
            u3.d dVar2 = (u3.d) composerD.p(g1.f());
            t tVar2 = (t) composerD.p(g1.l());
            h3 h3Var2 = (h3) composerD.p(g1.s());
            Function0 function0A2 = aVar5.a();
            Function3 function3B2 = u2.w.b(aVar2);
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerD.U();
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarK, aVar5.e());
            q3.b(composerA2, dVar2, aVar5.c());
            q3.b(composerA2, tVar2, aVar5.d());
            q3.b(composerA2, h3Var2, aVar5.h());
            composerD.y();
            function3B2.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            cc.a.a(composerD, 0);
            b(vVar.k(aVar2, aVar4.n()), new C0062a(activityA), composerD, 0);
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            composerD.N(-492369756);
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = com.adobe.marketing.mobile.assurance.internal.d.appState.c();
                composerD.I(objO3);
            }
            composerD.Z();
            n3 n3Var = (n3) objO3;
            androidx.compose.foundation.layout.i.f fVarE = iVar.e();
            Modifier modifierA2 = v2.a(androidx.compose.foundation.h.d(g3.c(g3.h(aVar2, 0.0f, 1, (Object) null), (zBooleanValue || zBooleanValue2) ? 0.7f : 0.9f), aVar3.c(), (x1) null, 2, (Object) null), "logsPanel");
            composerD.N(-483455358);
            u2.d0 d0VarA2 = b0.a(fVarE, aVar4.k(), composerD, 6);
            composerD.N(-1323940314);
            u3.d dVar3 = (u3.d) composerD.p(g1.f());
            t tVar3 = (t) composerD.p(g1.l());
            h3 h3Var3 = (h3) composerD.p(g1.s());
            Function0 function0A3 = aVar5.a();
            Function3 function3B3 = u2.w.b(modifierA2);
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            composerD.U();
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarA2, aVar5.e());
            q3.b(composerA3, dVar3, aVar5.c());
            q3.b(composerA3, tVar3, aVar5.d());
            q3.b(composerA3, h3Var3, aVar5.h());
            composerD.y();
            function3B3.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            Modifier modifierA3 = v2.a(o2.n(g3.d(g3.h(aVar2, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null), aVar3.b().b().getSmall()), "logsContent");
            composerD.N(1157296644);
            boolean zChanged = composerD.changed(n3Var);
            Object objO4 = composerD.O();
            if (zChanged || objO4 == aVar.a()) {
                objO4 = new b(n3Var);
                composerD.I(objO4);
            }
            composerD.Z();
            LazyDslKt.LazyColumn(modifierA3, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (c0.w0) null, false, (Function1) objO4, composerD, 6, 254);
            composerD = composerD;
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            androidx.compose.foundation.layout.i.f fVarH = iVar.h();
            Modifier modifierH = g3.h(aVar2, 0.0f, 1, (Object) null);
            composerD.N(693286680);
            u2.d0 d0VarB = b3.b(fVarH, aVar4.l(), composerD, 6);
            composerD.N(-1323940314);
            u3.d dVar4 = (u3.d) composerD.p(g1.f());
            t tVar4 = (t) composerD.p(g1.l());
            h3 h3Var4 = (h3) composerD.p(g1.s());
            Function0 function0A4 = aVar5.a();
            Function3 function3B4 = u2.w.b(modifierH);
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A4);
            } else {
                composerD.j();
            }
            composerD.U();
            Composer composerA4 = q3.a(composerD);
            q3.b(composerA4, d0VarB, aVar5.e());
            q3.b(composerA4, dVar4, aVar5.c());
            q3.b(composerA4, tVar4, aVar5.d());
            q3.b(composerA4, h3Var4, aVar5.h());
            composerD.y();
            function3B4.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            androidx.compose.foundation.layout.f3 f3Var = androidx.compose.foundation.layout.f3.a;
            Modifier modifierA4 = v2.a(aVar2, "clearLogButton");
            c cVar = c.a;
            kc.b bVar = kc.b.a;
            b1.b0.h(cVar, modifierA4, false, (m) null, (b1.y) null, (x1) null, (androidx.compose.foundation.t) null, (b1.w) null, (r2) null, bVar.a(), composerD, 805306422, 508);
            Modifier modifierA5 = v2.a(aVar2, "statusDisconnectButton");
            float fH = u3.h.h(2);
            androidx.compose.ui.graphics.i0.a aVar6 = androidx.compose.ui.graphics.i0.b;
            b1.b0.g(new d(activityA), modifierA5, false, (m) null, (b1.y) null, n0.h.d(u3.h.h(20)), u.a(fH, aVar6.g()), x.a.h(aVar6.h(), aVar6.j(), 0L, composerD, (x.l << 9) | 54, 4), (r2) null, bVar.b(), composerD, 806879280, 284);
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            composerD.Z();
            composerD.l();
            composerD.Z();
            composerD.Z();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF2 = composerD.F();
        if (d3VarF2 == null) {
            return;
        }
        d3VarF2.a(new e(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Modifier modifier, Function0<Unit> function0, Composer composer, int i2) {
        int i3;
        Composer composer2;
        Composer composerD = composer.D(-322146224);
        if ((i2 & 14) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && composerD.c()) {
            composerD.r();
            composer2 = composerD;
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-322146224, i3, -1, "com.adobe.marketing.mobile.assurance.internal.ui.status.CloseButton (AssuranceStatusScreen.kt:160)");
            }
            Modifier modifierC = g3.C(g3.r(c2.e.a(Modifier.a, n0.h.g()), u3.h.h(32)), (y1.e) null, false, 3, (Object) null);
            composerD.N(1157296644);
            boolean zChanged = composerD.changed(function0);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new g(function0);
                composerD.I(objO);
            }
            composerD.Z();
            Modifier modifierH = androidx.compose.foundation.z.h(modifierC, false, (String) null, (d3.j) null, (Function0) objO, 7, (Object) null);
            float fH = u3.h.h(1);
            androidx.compose.ui.graphics.i0.a aVar = androidx.compose.ui.graphics.i0.b;
            Modifier modifierA = v2.a(androidx.compose.foundation.layout.j.b(androidx.compose.foundation.m.g(modifierH, u.a(fH, aVar.j()), n0.h.g()), 1.0f, false, 2, (Object) null).then(modifier), "statusCloseButton");
            androidx.compose.foundation.layout.i.f fVarE = androidx.compose.foundation.layout.i.a.e();
            y1.e.c cVarI = y1.e.a.i();
            composerD.N(693286680);
            u2.d0 d0VarB = b3.b(fVarE, cVarI, composerD, 54);
            composerD.N(-1323940314);
            u3.d dVar = (u3.d) composerD.p(g1.f());
            t tVar = (t) composerD.p(g1.l());
            h3 h3Var = (h3) composerD.p(g1.s());
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            Function3 function3B = u2.w.b(modifierA);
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, dVar, aVar2.c());
            q3.b(composerA, tVar, aVar2.d());
            q3.b(composerA, h3Var, aVar2.h());
            composerD.y();
            function3B.invoke(f3.a(f3.b(composerD)), composerD, 0);
            composerD.N(2058660585);
            androidx.compose.foundation.layout.f3 f3Var = androidx.compose.foundation.layout.f3.a;
            composer2 = composerD;
            y5.l("✕", (Modifier) null, 0L, 0L, (y) null, (d0) null, l.b.d(), 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, new z2(aVar.j(), w.f(14), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (k) null, (v1) null, (j) null, (r3.l) null, 0L, (s) null, (i0) null, (r3.h) null, (r3.f) null, (r3.e) null, 4194300, (DefaultConstructorMarker) null), composer2, 6, 1572864, 65470);
            composer2.Z();
            composer2.l();
            composer2.Z();
            composer2.Z();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composer2.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new h(modifier, function0, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long e(com.adobe.marketing.mobile.assurance.internal.j jVar) throws NoWhenBranchMatchedException {
        int i2 = i.a[jVar.ordinal()];
        if (i2 == 1) {
            return androidx.compose.ui.graphics.i0.b.f();
        }
        if (i2 == 2) {
            return androidx.compose.ui.graphics.i0.b.d();
        }
        if (i2 == 3) {
            return androidx.compose.ui.graphics.i0.b.k();
        }
        if (i2 == 4) {
            return androidx.compose.ui.graphics.i0.b.g();
        }
        throw new NoWhenBranchMatchedException();
    }
}
