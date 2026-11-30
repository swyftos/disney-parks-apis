package u8;

import android.app.Activity;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adobe.marketing.mobile.assurance.internal.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001qc.h;
import v1.v;
import w8.t;
import w8.t0;
import w8.u;

/* JADX INFO: renamed from: ic.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lu8/v1;", "navHostController", "Lcom/adobe/marketing/mobile/assurance/internal/a$b;", "sessionPhase", "", "a", "(Lu8/v1;Lcom/adobe/marketing/mobile/assurance/internal/a$b;Ln1/m;II)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceNavHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceNavHost.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,95:1\n76#2:96\n*S KotlinDebug\n*F\n+ 1 AssuranceNavHost.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavHostKt\n*L\n39#1:96\n*E\n"})
public final class v1 {

    /* JADX INFO: renamed from: ic.b$a */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function1<q1, Unit> {
        final /* synthetic */ u8.a l;
        final /* synthetic */ Activity p;

        /* JADX INFO: renamed from: ic.b$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0049a extends Lambda implements Function3<f0, m, Integer, Unit> {
            final /* synthetic */ u8.a l;
            final /* synthetic */ Activity p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0049a(u8.a aVar, Activity activity) {
                super(3);
                this.l = aVar;
                this.p = activity;
            }

            public final void a(@NotNull f0 f0Var, @Nullable m mVar, int i) {
                com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.PinConnect pinConnectB;
                Intrinsics.checkNotNullParameter(f0Var, "it");
                if (w.P()) {
                    w.Y(-940005337, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:43)");
                }
                u8.a aVar = this.l;
                u8.a.PinDestination cVar = aVar instanceof u8.a.PinDestination ? (u8.a.PinDestination) aVar : null;
                if (cVar != null && (pinConnectB = cVar.getPinConnect()) != null) {
                    mc.b.a(pinConnectB.getSessionId(), pinConnectB.getEnvironment(), mVar, 0);
                    if (w.P()) {
                        w.X();
                        return;
                    }
                    return;
                }
                Activity activity = this.p;
                if (activity != null) {
                    activity.finish();
                }
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((f0) obj, (m) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: ic.b$a$b */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class b extends Lambda implements Function3<f0, m, Integer, Unit> {
            final /* synthetic */ u8.a l;
            final /* synthetic */ Activity p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(u8.a aVar, Activity activity) {
                super(3);
                this.l = aVar;
                this.p = activity;
            }

            public final void a(@NotNull f0 f0Var, @Nullable m mVar, int i) {
                com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.QuickConnect quickConnectB;
                Intrinsics.checkNotNullParameter(f0Var, "it");
                if (w.P()) {
                    w.Y(-174861346, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:54)");
                }
                u8.a aVar = this.l;
                u8.a.QuickConnectDestination dVar = aVar instanceof u8.a.QuickConnectDestination ? (u8.a.QuickConnectDestination) aVar : null;
                if (dVar != null && (quickConnectB = dVar.getQuickConnect()) != null) {
                    h.a(quickConnectB.getEnvironment(), mVar, 0);
                    if (w.P()) {
                        w.X();
                        return;
                    }
                    return;
                }
                Activity activity = this.p;
                if (activity != null) {
                    activity.finish();
                }
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((f0) obj, (m) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: ic.b$a$c */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class c extends Lambda implements Function3<f0, m, Integer, Unit> {
            final /* synthetic */ u8.a l;
            final /* synthetic */ Activity p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(u8.a aVar, Activity activity) {
                super(3);
                this.l = aVar;
                this.p = activity;
            }

            public final void a(@NotNull f0 f0Var, @Nullable m mVar, int i) {
                Intrinsics.checkNotNullParameter(f0Var, "it");
                if (w.P()) {
                    w.Y(2039522272, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:69)");
                }
                u8.a aVar = this.l;
                u8.a.ErrorDestination bVar = aVar instanceof u8.a.ErrorDestination ? (u8.a.ErrorDestination) aVar : null;
                if (bVar == null) {
                    Activity activity = this.p;
                    if (activity != null) {
                        activity.finish();
                    }
                    if (w.P()) {
                        w.X();
                        return;
                    }
                    return;
                }
                f error = bVar.getDisconnected().getError();
                if (error == null) {
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    kc.a.a(error, mVar, 0);
                    if (w.P()) {
                        w.X();
                    }
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((f0) obj, (m) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: ic.b$a$d */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class d extends Lambda implements Function3<f0, m, Integer, Unit> {
            final /* synthetic */ Activity l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(Activity activity) {
                super(3);
                this.l = activity;
            }

            public final void a(@NotNull f0 f0Var, @Nullable m mVar, int i) {
                Intrinsics.checkNotNullParameter(f0Var, "it");
                if (w.P()) {
                    w.Y(999230433, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:81)");
                }
                Activity activity = this.l;
                if (activity != null) {
                    activity.finish();
                }
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((f0) obj, (m) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(u8.a aVar, Activity activity) {
            super(1);
            this.l = aVar;
            this.p = activity;
        }

        public final void a(@NotNull q1 q1Var) {
            Intrinsics.checkNotNullParameter(q1Var, "$this$NavHost");
            t.e(q1Var, ic.c.b.b.getPath(), (List) null, (List) null, v.c(-940005337, true, new C0049a(this.l, this.p)), 6, (Object) null);
            t.e(q1Var, u8.c.C0050c.b.getPath(), (List) null, (List) null, v.c(-174861346, true, new b(this.l, this.p)), 6, (Object) null);
            t.e(q1Var, ic.c.d.b.getPath(), (List) null, (List) null, u8.d.a.a(), 6, (Object) null);
            t.e(q1Var, ic.c.a.b.getPath(), (List) null, (List) null, v.c(2039522272, true, new c(this.l, this.p)), 6, (Object) null);
            t.e(q1Var, ic.c.e.b.getPath(), (List) null, (List) null, v.c(999230433, true, new d(this.p)), 6, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((q1) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: ic.b$b */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ u8.v1 l;
        final /* synthetic */ com.adobe.marketing.mobile.assurance.internal.a.b p;
        final /* synthetic */ int q;
        final /* synthetic */ int r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(u8.v1 v1Var, com.adobe.marketing.mobile.assurance.internal.a.b bVar, int i, int i2) {
            super(2);
            this.l = v1Var;
            this.p = bVar;
            this.q = i;
            this.r = i2;
        }

        public final void a(@Nullable m mVar, int i) {
            v1.a(this.l, this.p, mVar, b3.a(this.q | 1), this.r);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@Nullable u8.v1 v1Var, @NotNull com.adobe.marketing.mobile.assurance.internal.a.b bVar, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "sessionPhase");
        m mVarA = mVar.A(-1764799326);
        int i3 = i2 & 1;
        int i4 = i3 != 0 ? i | 2 : i;
        if ((i2 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 112) == 0) {
            i4 |= mVarA.changed(bVar) ? 32 : 16;
        }
        if (i3 == 1 && (i4 & 91) == 18 && mVarA.b()) {
            mVarA.n();
        } else {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
            } else if (i3 != 0) {
                v1Var = u.a(new l2[0], mVarA, 8);
            }
            u8.v1 v1Var2 = v1Var;
            mVarA.H();
            if (w.P()) {
                w.Y(-1764799326, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost (AssuranceNavHost.kt:33)");
            }
            Object objL = mVarA.l(AndroidCompositionLocals_androidKt.g());
            Activity activity = objL instanceof Activity ? (Activity) objL : null;
            u8.a aVarA = u8.a.INSTANCE.a(bVar);
            t0.w(v1Var2, aVarA.getRoute().getPath(), (e) null, (String) null, new a(aVarA, activity), mVarA, 8, 12);
            if (w.P()) {
                w.X();
            }
            v1Var = v1Var2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new b(v1Var, bVar, i, i2));
    }
}
