package bc;

import android.app.Activity;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.navigation.f0;
import androidx.navigation.m2;
import androidx.navigation.q1;
import androidx.navigation.v1;
import com.adobe.marketing.mobile.assurance.internal.f;
import java.util.List;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import p000jc.h;
import q8.s;
import q8.s0;
import q8.t;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/v1;", "navHostController", "Lcom/adobe/marketing/mobile/assurance/internal/a$b;", "sessionPhase", "", "a", "(Landroidx/navigation/v1;Lcom/adobe/marketing/mobile/assurance/internal/a$b;Landroidx/compose/runtime/Composer;II)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceNavHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceNavHost.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,95:1\n76#2:96\n*S KotlinDebug\n*F\n+ 1 AssuranceNavHost.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavHostKt\n*L\n39#1:96\n*E\n"})
public final class b {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function1<q1, Unit> {
        final /* synthetic */ bc.a a;
        final /* synthetic */ Activity b;

        /* JADX INFO: renamed from: bc.b$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0014a extends Lambda implements Function3<f0, Composer, Integer, Unit> {
            final /* synthetic */ bc.a a;
            final /* synthetic */ Activity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0014a(bc.a aVar, Activity activity) {
                super(3);
                this.a = aVar;
                this.b = activity;
            }

            public final void a(f0 f0Var, Composer composer, int i) {
                com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.PinConnect pinConnectB;
                Intrinsics.checkNotNullParameter(f0Var, "it");
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-940005337, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:43)");
                }
                bc.a aVar = this.a;
                bc.a.PinDestination cVar = aVar instanceof bc.a.PinDestination ? (bc.a.PinDestination) aVar : null;
                if (cVar != null && (pinConnectB = cVar.getPinConnect()) != null) {
                    fc.b.a(pinConnectB.getSessionId(), pinConnectB.getEnvironment(), composer, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                        return;
                    }
                    return;
                }
                Activity activity = this.b;
                if (activity != null) {
                    activity.finish();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((f0) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: bc.b$a$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0015b extends Lambda implements Function3<f0, Composer, Integer, Unit> {
            final /* synthetic */ bc.a a;
            final /* synthetic */ Activity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0015b(bc.a aVar, Activity activity) {
                super(3);
                this.a = aVar;
                this.b = activity;
            }

            public final void a(f0 f0Var, Composer composer, int i) {
                com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.QuickConnect quickConnectB;
                Intrinsics.checkNotNullParameter(f0Var, "it");
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-174861346, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:54)");
                }
                bc.a aVar = this.a;
                bc.a.QuickConnectDestination dVar = aVar instanceof bc.a.QuickConnectDestination ? (bc.a.QuickConnectDestination) aVar : null;
                if (dVar != null && (quickConnectB = dVar.getQuickConnect()) != null) {
                    h.a(quickConnectB.getEnvironment(), composer, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                        return;
                    }
                    return;
                }
                Activity activity = this.b;
                if (activity != null) {
                    activity.finish();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((f0) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class c extends Lambda implements Function3<f0, Composer, Integer, Unit> {
            final /* synthetic */ bc.a a;
            final /* synthetic */ Activity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(bc.a aVar, Activity activity) {
                super(3);
                this.a = aVar;
                this.b = activity;
            }

            public final void a(f0 f0Var, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(f0Var, "it");
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(2039522272, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:69)");
                }
                bc.a aVar = this.a;
                bc.a.ErrorDestination bVar = aVar instanceof bc.a.ErrorDestination ? (bc.a.ErrorDestination) aVar : null;
                if (bVar == null) {
                    Activity activity = this.b;
                    if (activity != null) {
                        activity.finish();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                        return;
                    }
                    return;
                }
                f error = bVar.getDisconnected().getError();
                if (error == null) {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    dc.a.a(error, composer, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((f0) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class d extends Lambda implements Function3<f0, Composer, Integer, Unit> {
            final /* synthetic */ Activity a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(Activity activity) {
                super(3);
                this.a = activity;
            }

            public final void a(f0 f0Var, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(f0Var, "it");
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(999230433, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:81)");
                }
                Activity activity = this.a;
                if (activity != null) {
                    activity.finish();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((f0) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(bc.a aVar, Activity activity) {
            super(1);
            this.a = aVar;
            this.b = activity;
        }

        public final void a(q1 q1Var) {
            Intrinsics.checkNotNullParameter(q1Var, "$this$NavHost");
            s.e(q1Var, bc.c.b.b.getPath(), (List) null, (List) null, v.c(-940005337, true, new C0014a(this.a, this.b)), 6, (Object) null);
            s.e(q1Var, bc.c.C0017c.b.getPath(), (List) null, (List) null, v.c(-174861346, true, new C0015b(this.a, this.b)), 6, (Object) null);
            s.e(q1Var, bc.c.d.b.getPath(), (List) null, (List) null, bc.d.a.a(), 6, (Object) null);
            s.e(q1Var, bc.c.a.b.getPath(), (List) null, (List) null, v.c(2039522272, true, new c(this.a, this.b)), 6, (Object) null);
            s.e(q1Var, bc.c.e.b.getPath(), (List) null, (List) null, v.c(999230433, true, new d(this.b)), 6, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((q1) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: bc.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0016b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ v1 a;
        final /* synthetic */ com.adobe.marketing.mobile.assurance.internal.a.b b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0016b(v1 v1Var, com.adobe.marketing.mobile.assurance.internal.a.b bVar, int i, int i2) {
            super(2);
            this.a = v1Var;
            this.b = bVar;
            this.c = i;
            this.d = i2;
        }

        public final void a(Composer composer, int i) {
            b.a(this.a, this.b, composer, k2.a(this.c | 1), this.d);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(v1 v1Var, com.adobe.marketing.mobile.assurance.internal.a.b bVar, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "sessionPhase");
        Composer composerD = composer.D(-1764799326);
        int i3 = i2 & 1;
        int i4 = i3 != 0 ? i | 2 : i;
        if ((i2 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 112) == 0) {
            i4 |= composerD.changed(bVar) ? 32 : 16;
        }
        if (i3 == 1 && (i4 & 91) == 18 && composerD.c()) {
            composerD.r();
        } else {
            composerD.S();
            if ((i & 1) != 0 && !composerD.s()) {
                composerD.r();
            } else if (i3 != 0) {
                v1Var = t.a(new m2[0], composerD, 8);
            }
            v1 v1Var2 = v1Var;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1764799326, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost (AssuranceNavHost.kt:33)");
            }
            Object objP = composerD.p(AndroidCompositionLocals_androidKt.g());
            Activity activity = objP instanceof Activity ? (Activity) objP : null;
            bc.a aVarA = bc.a.INSTANCE.a(bVar);
            s0.w(v1Var2, aVarA.getRoute().getPath(), (Modifier) null, (String) null, new a(aVarA, activity), composerD, 8, 12);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            v1Var = v1Var2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new C0016b(v1Var, bVar, i, i2));
    }
}
