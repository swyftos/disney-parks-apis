package bo.app;

import android.app.AlarmManager;
import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.managers.BrazeGeofenceManager;
import com.braze.support.BrazeLogger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class x6 implements a3 {
    private final com.braze.managers.a A;
    private final j1 B;
    private final p1 C;
    private final a0 D;
    private final o2 E;
    private final String a;
    private final String b;
    private final g5 c;
    private final y0 d;
    private final l5 e;
    public w6 f;
    public j0 g;
    private final e1 h;
    private final t0 i;
    private final f j;
    private final v5 k;
    private final b1 l;
    private final d1 m;
    private final g0 n;
    private final t o;
    private final u5 p;
    private final f1 q;
    private final g1 r;
    private final n4 s;
    private final f5 t;
    private final p u;
    private final m4 v;
    private final h5 w;
    private final z1 x;
    private final n6 y;
    private final BrazeGeofenceManager z;

    static final class a extends SuspendLambda implements Function2 {
        int b;
        private /* synthetic */ Object c;

        /* JADX INFO: renamed from: bo.app.x6$a$a, reason: collision with other inner class name */
        static final class C0031a extends Lambda implements Function0 {
            public static final C0031a b = new C0031a();

            C0031a() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "User cache was locked, waiting.";
            }
        }

        static final class b extends Lambda implements Function0 {
            public static final b b = new b();

            b() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "User cache notified. Continuing UserDependencyManager shutdown";
            }
        }

        static final class c extends Lambda implements Function0 {
            public static final c b = new c();

            c() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Device cache was locked, waiting.";
            }
        }

        static final class d extends Lambda implements Function0 {
            public static final d b = new d();

            d() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Device cache notified. Continuing UserDependencyManager shutdown";
            }
        }

        static final class e extends Lambda implements Function0 {
            public static final e b = new e();

            e() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Exception while shutting down dispatch manager. Continuing.";
            }
        }

        static final class f extends Lambda implements Function0 {
            public static final f b = new f();

            f() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Exception while stopping data sync. Continuing.";
            }
        }

        a(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = x6.this.new a(continuation);
            aVar.c = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.c;
            try {
                if (x6.this.i().b()) {
                    BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                    BrazeLogger.brazelog$default(brazeLogger, coroutineScope, BrazeLogger.Priority.I, (Throwable) null, C0031a.b, 2, (Object) null);
                    x6.this.i().c();
                    BrazeLogger.brazelog$default(brazeLogger, coroutineScope, (BrazeLogger.Priority) null, (Throwable) null, b.b, 3, (Object) null);
                }
                if (x6.this.j().b()) {
                    BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
                    BrazeLogger.brazelog$default(brazeLogger2, coroutineScope, BrazeLogger.Priority.I, (Throwable) null, c.b, 2, (Object) null);
                    x6.this.j().c();
                    BrazeLogger.brazelog$default(brazeLogger2, coroutineScope, (BrazeLogger.Priority) null, (Throwable) null, d.b, 3, (Object) null);
                }
                x6.this.g().a(x6.this.e());
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(coroutineScope, BrazeLogger.Priority.W, e2, e.b);
            }
            try {
                x6.this.k().g();
            } catch (Exception e3) {
                BrazeLogger.INSTANCE.brazelog(coroutineScope, BrazeLogger.Priority.W, e3, f.b);
            }
            x6.this.e().a(new w(), w.class);
            return Unit.INSTANCE;
        }
    }

    public x6(Context context, t3 t3Var, BrazeConfigurationProvider brazeConfigurationProvider, i2 i2Var, e2 e2Var, l2 l2Var, k4 k4Var, boolean z, boolean z2, d2 d2Var) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(t3Var, "offlineUserStorageProvider");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(i2Var, "externalEventPublisher");
        Intrinsics.checkNotNullParameter(e2Var, "deviceIdProvider");
        Intrinsics.checkNotNullParameter(l2Var, "registrationDataProvider");
        Intrinsics.checkNotNullParameter(k4Var, "pushDeliveryManager");
        Intrinsics.checkNotNullParameter(d2Var, "deviceDataProvider");
        String strA = t3Var.a();
        this.a = strA;
        String string = brazeConfigurationProvider.getBrazeApiKey().toString();
        this.b = string;
        g5 g5Var = new g5(context);
        this.c = g5Var;
        y0 y0Var = new y0(context);
        this.d = y0Var;
        this.e = new l5(context, string);
        this.h = new e1(g5Var);
        this.i = new t0(l(), e(), context, strA, string);
        v5 v5Var = new v5(context, strA, string);
        this.k = v5Var;
        b1 b1Var = new b1(v5Var, e());
        this.l = b1Var;
        this.n = new g0(context, e(), new f0(context), l());
        e1 e1VarE = e();
        Object systemService = context.getSystemService("alarm");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        this.o = new t(context, b1Var, e1VarE, i2Var, (AlarmManager) systemService, brazeConfigurationProvider.getSessionTimeoutSeconds(), brazeConfigurationProvider.isSessionStartBasedTimeoutEnabled());
        u5 u5Var = new u5(context, strA, string);
        this.p = u5Var;
        f1 f1Var = new f1(u5Var, e());
        this.q = f1Var;
        this.r = new g1(f1Var);
        this.s = new n4(context, string, strA, e(), l());
        this.t = new f5(context, strA, string);
        this.u = new p(context, e(), l());
        this.v = new m4(context, string, strA);
        h5 h5Var = new h5(context, strA, string);
        this.w = h5Var;
        this.x = new o(context, strA, string, v(), e(), brazeConfigurationProvider, l(), m(), z2, u(), g5Var, n(), k4Var, d());
        this.y = new n6(context, f(), e(), i2Var, brazeConfigurationProvider, strA, string);
        this.z = new BrazeGeofenceManager(context, string, f(), brazeConfigurationProvider, l(), e());
        this.A = new com.braze.managers.a(context, f(), brazeConfigurationProvider);
        this.B = new j1(context, string, strA, e(), i2Var, l(), f());
        this.C = new p1(context, strA, f());
        this.D = new a0(context, strA, string, f(), null, 16, null);
        x4 x4Var = new x4(v1.a(), e(), i2Var, c(), l(), q(), f(), y0Var, k());
        this.E = x4Var;
        if (Intrinsics.areEqual(strA, "")) {
            a(new w6(context, l2Var, g5Var, null, null, 24, null));
            a(new j0(context, null, null, 6, null));
        } else {
            a(new w6(context, l2Var, g5Var, strA, string));
            a(new j0(context, strA, string));
        }
        p0 p0Var = new p0(i(), d2Var, brazeConfigurationProvider, h(), h5Var, j(), e2Var, e());
        k().a(z2);
        this.j = new f(brazeConfigurationProvider, e(), x4Var, p0Var, l(), z);
        this.m = new d1(context, o(), g(), f(), i(), j(), r(), r().d(), m(), p(), i2Var, brazeConfigurationProvider, q(), h5Var, l(), s(), k4Var);
    }

    public void a(w6 w6Var) {
        Intrinsics.checkNotNullParameter(w6Var, "<set-?>");
        this.f = w6Var;
    }

    @Override // bo.app.a3
    public t0 b() {
        return this.i;
    }

    @Override // bo.app.a3
    public p1 c() {
        return this.C;
    }

    @Override // bo.app.a3
    public m4 d() {
        return this.v;
    }

    @Override // bo.app.a3
    public e1 e() {
        return this.h;
    }

    @Override // bo.app.a3
    public z1 f() {
        return this.x;
    }

    @Override // bo.app.a3
    public f g() {
        return this.j;
    }

    @Override // bo.app.a3
    public f5 h() {
        return this.t;
    }

    @Override // bo.app.a3
    public w6 i() {
        w6 w6Var = this.f;
        if (w6Var != null) {
            return w6Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userCache");
        return null;
    }

    @Override // bo.app.a3
    public j0 j() {
        j0 j0Var = this.g;
        if (j0Var != null) {
            return j0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceCache");
        return null;
    }

    @Override // bo.app.a3
    public g0 k() {
        return this.n;
    }

    @Override // bo.app.a3
    public l5 l() {
        return this.e;
    }

    @Override // bo.app.a3
    public g1 m() {
        return this.r;
    }

    @Override // bo.app.a3
    public n4 n() {
        return this.s;
    }

    @Override // bo.app.a3
    public com.braze.managers.a o() {
        return this.A;
    }

    @Override // bo.app.a3
    public BrazeGeofenceManager p() {
        return this.z;
    }

    @Override // bo.app.a3
    public a0 q() {
        return this.D;
    }

    @Override // bo.app.a3
    public n6 r() {
        return this.y;
    }

    @Override // bo.app.a3
    public j1 s() {
        return this.B;
    }

    @Override // bo.app.a3
    public d1 t() {
        return this.m;
    }

    public p u() {
        return this.u;
    }

    public t v() {
        return this.o;
    }

    public void a(j0 j0Var) {
        Intrinsics.checkNotNullParameter(j0Var, "<set-?>");
        this.g = j0Var;
    }

    @Override // bo.app.a3
    public void a() {
        BuildersKt.launch$default(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (CoroutineStart) null, new a(null), 3, (Object) null);
    }
}
