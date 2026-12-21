package bo.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.braze.Braze;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.support.BrazeLogger;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class g0 {
    public static final c o = new c(null);
    private final Context a;
    private final i2 b;
    private final f0 c;
    private BroadcastReceiver d;
    private ConnectivityManager.NetworkCallback e;
    private final i1 f;
    private s5 g;
    private long h;
    private volatile boolean i;
    private final ConnectivityManager j;
    private q3 k;
    private Job l;
    private int m;
    private boolean n;

    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
            super.onCapabilitiesChanged(network, networkCapabilities);
            g0.this.a(networkCapabilities);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(network, "network");
            super.onLost(network);
            Network activeNetwork = g0.this.j.getActiveNetwork();
            g0 g0Var = g0.this;
            g0Var.a(g0Var.j.getNetworkCapabilities(activeNetwork));
        }
    }

    public static final class b extends BroadcastReceiver {

        static final class a extends SuspendLambda implements Function2 {
            int b;
            private /* synthetic */ Object c;
            final /* synthetic */ g0 d;
            final /* synthetic */ Intent e;
            final /* synthetic */ BroadcastReceiver.PendingResult f;

            /* JADX INFO: renamed from: bo.app.g0$b$a$a, reason: collision with other inner class name */
            static final class C0016a extends Lambda implements Function0 {
                public static final C0016a b = new C0016a();

                C0016a() {
                    super(0);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Retrieving connectivity event data in background";
                }
            }

            /* JADX INFO: renamed from: bo.app.g0$b$a$b, reason: collision with other inner class name */
            static final class C0017b extends Lambda implements Function0 {
                public static final C0017b b = new C0017b();

                C0017b() {
                    super(0);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Failed to process connectivity event.";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g0 g0Var, Intent intent, BroadcastReceiver.PendingResult pendingResult, Continuation continuation) {
                super(2, continuation);
                this.d = g0Var;
                this.e = intent;
                this.f = pendingResult;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation create(Object obj, Continuation continuation) {
                a aVar = new a(this.d, this.e, this.f, continuation);
                aVar.c = obj;
                return aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.b != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.c;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, coroutineScope, BrazeLogger.Priority.V, (Throwable) null, C0016a.b, 2, (Object) null);
                try {
                    q3 q3Var = this.d.k;
                    g0 g0Var = this.d;
                    g0Var.k = com.braze.support.a.a(this.e, g0Var.j);
                    if (q3Var != this.d.k) {
                        this.d.b.a(new r3(q3Var, this.d.k), r3.class);
                    }
                    this.d.d();
                } catch (Exception e) {
                    BrazeLogger.INSTANCE.brazelog(coroutineScope, BrazeLogger.Priority.E, e, C0017b.b);
                    g0 g0Var2 = this.d;
                    g0Var2.a(g0Var2.b, e);
                }
                this.f.finish();
                return Unit.INSTANCE;
            }
        }

        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            BuildersKt.launch$default(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (CoroutineStart) null, new a(g0.this, intent, goAsync(), null), 3, (Object) null);
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[q3.values().length];
            try {
                iArr[q3.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q3.BAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q3.GREAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[q3.GOOD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    static final class e extends Lambda implements Function0 {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Received successful request flush. Default flush interval reset to " + g0.this.b();
        }
    }

    static final class f extends Lambda implements Function0 {
        final /* synthetic */ long b;
        final /* synthetic */ g0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(long j, g0 g0Var) {
            super(0);
            this.b = j;
            this.c = g0Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Kicking off the Sync Job. initialDelaysMs: " + this.b + ": currentIntervalMs " + this.c.b() + " ms";
        }
    }

    static final class g extends SuspendLambda implements Function2 {
        long b;
        int c;
        private /* synthetic */ Object d;
        final /* synthetic */ long f;

        static final class a extends Lambda implements Function0 {
            public static final a b = new a();

            a() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Requesting data flush from automatic sync policy";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(long j, Continuation continuation) {
            super(2, continuation);
            this.f = j;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            g gVar = g0.this.new g(this.f, continuation);
            gVar.d = obj;
            return gVar;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x005e  */
        /* JADX WARN: Code duplicated, block: B:22:0x0088  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(r3, r12) == r0) goto L20;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0068 -> B:7:0x0017). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.c;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.d;
                long jB = g0.this.b();
                long j2 = this.f;
                this.d = coroutineScope;
                this.b = jB;
                this.c = 1;
                if (DelayKt.delay(j2, this) != coroutine_suspended) {
                    j = jB;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                j = this.b;
                coroutineScope = (CoroutineScope) this.d;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.b;
                coroutineScope = (CoroutineScope) this.d;
                ResultKt.throwOnFailure(obj);
            }
            CoroutineScope coroutineScope2 = coroutineScope;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, coroutineScope2, BrazeLogger.Priority.V, (Throwable) null, a.b, 2, (Object) null);
            Braze.Companion.getInstance(g0.this.a).requestImmediateDataFlush();
            coroutineScope = coroutineScope2;
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                return Unit.INSTANCE;
            }
            this.d = coroutineScope;
            this.b = j;
            this.c = 2;
            Braze.Companion.getInstance(g0.this.a).requestImmediateDataFlush();
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                return Unit.INSTANCE;
            }
            this.d = coroutineScope;
            this.b = j;
            this.c = 2;
        }
    }

    static final class h extends Lambda implements Function0 {
        h() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Data flush interval is " + g0.this.b() + " ms. Not scheduling a proceeding data flush.";
        }
    }

    static final class i extends Lambda implements Function0 {
        public static final i b = new i();

        i() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to log throwable.";
        }
    }

    static final class j extends Lambda implements Function0 {
        j() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "recalculateDispatchState called with session state: " + g0.this.g + " lastNetworkLevel: " + g0.this.k;
        }
    }

    static final class k extends Lambda implements Function0 {
        k() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Flush interval was too low (" + g0.this.b() + "), moving to minimum of 1000 ms";
        }
    }

    static final class l extends Lambda implements Function0 {
        l() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "currentIntervalMs: " + g0.this.b();
        }
    }

    static final class m extends Lambda implements Function0 {
        final /* synthetic */ long b;
        final /* synthetic */ g0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(long j, g0 g0Var) {
            super(0);
            this.b = j;
            this.c = g0Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Data flush interval has changed from " + this.b + " ms to " + this.c.b() + " ms after connectivity state change to: " + this.c.k + " and session state: " + this.c.g;
        }
    }

    static final class n extends Lambda implements Function0 {
        final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(long j) {
            super(0);
            this.b = j;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Posting new sync runnable with delay " + this.b + " ms";
        }
    }

    static final class o extends Lambda implements Function0 {
        public static final o b = new o();

        o() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "The data sync policy is already running. Ignoring request.";
        }
    }

    static final class p extends Lambda implements Function0 {
        public static final p b = new p();

        p() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Data sync started";
        }
    }

    static final class q extends Lambda implements Function0 {
        public static final q b = new q();

        q() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "The data sync policy is not running. Ignoring request.";
        }
    }

    static final class r extends Lambda implements Function0 {
        public static final r b = new r();

        r() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Data sync stopped";
        }
    }

    static final class s extends Lambda implements Function0 {
        public static final s b = new s();

        s() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to unregister Connectivity callback";
        }
    }

    public g0(Context context, i2 i2Var, f0 f0Var, l5 l5Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(i2Var, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(f0Var, "dataSyncConfigurationProvider");
        Intrinsics.checkNotNullParameter(l5Var, "serverConfigStorageProvider");
        this.a = context;
        this.b = i2Var;
        this.c = f0Var;
        int iK = l5Var.k();
        this.f = new i1(l5Var.j(), (int) TimeUnit.SECONDS.toMillis(10L), iK, l5Var.l());
        this.g = s5.NO_SESSION;
        this.h = -1L;
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.j = (ConnectivityManager) systemService;
        this.k = q3.NONE;
        this.e = new a();
        a(i2Var);
    }

    public final synchronized boolean f() throws Throwable {
        g0 g0Var;
        try {
            try {
                if (this.i) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, o.b, 3, (Object) null);
                    return false;
                }
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, p.b, 3, (Object) null);
                    e();
                    b(this.h);
                    this.i = true;
                    return true;
                } catch (Throwable th) {
                    th = th;
                    g0Var = this;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            g0Var = this;
        }
        Throwable th4 = th;
        throw th4;
    }

    public final synchronized boolean g() {
        if (!this.i) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, q.b, 3, (Object) null);
            return false;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, r.b, 3, (Object) null);
        a();
        h();
        this.i = false;
        return true;
    }

    public final long b() {
        return this.h;
    }

    public final boolean c() {
        return this.f.c();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d() throws NoWhenBranchMatchedException {
        long jA;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, new j(), 2, (Object) null);
        long j2 = this.h;
        if (this.g == s5.NO_SESSION || this.n || this.m >= 50) {
            this.h = -1L;
        } else {
            int i2 = d.a[this.k.ordinal()];
            if (i2 == 1) {
                jA = -1;
            } else if (i2 == 2) {
                jA = this.c.a();
            } else if (i2 == 3) {
                jA = this.c.c();
            } else {
                if (i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                jA = this.c.b();
            }
            this.h = jA;
            if (jA != -1 && jA < 1000) {
                BrazeLogger.brazelog$default(brazeLogger, this, BrazeLogger.Priority.W, (Throwable) null, new k(), 2, (Object) null);
                this.h = 1000L;
            }
        }
        BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, new l(), 2, (Object) null);
        if (j2 != this.h) {
            BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, new m(j2, this), 3, (Object) null);
            b(this.h);
        }
    }

    public final void h() {
        try {
            ConnectivityManager connectivityManager = this.j;
            ConnectivityManager.NetworkCallback networkCallback = this.e;
            if (networkCallback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connectivityNetworkCallback");
                networkCallback = null;
            }
            connectivityManager.unregisterNetworkCallback(networkCallback);
        } catch (Exception e2) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, s.b);
        }
    }

    private final void b(long j2) {
        a();
        if (this.h >= 1000) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new n(j2), 3, (Object) null);
            this.l = a(j2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e() throws NoWhenBranchMatchedException {
        ConnectivityManager connectivityManager = this.j;
        ConnectivityManager.NetworkCallback networkCallback = this.e;
        if (networkCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectivityNetworkCallback");
            networkCallback = null;
        }
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
        a(this.j.getNetworkCapabilities(this.j.getActiveNetwork()));
    }

    public final synchronized void a(boolean z) {
        try {
            this.n = z;
            d();
            if (z) {
                g();
            } else {
                f();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final Job a(long j2) {
        if (this.h >= 1000) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new f(j2, this), 2, (Object) null);
            return BuildersKt.launch$default(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (CoroutineStart) null, new g(j2, null), 3, (Object) null);
        }
        Braze.Companion.getInstance(this.a).requestImmediateDataFlush();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new h(), 3, (Object) null);
        return null;
    }

    private final void a() {
        Job job = this.l;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(i2 i2Var, Throwable th) {
        try {
            i2Var.a(th, Throwable.class);
        } catch (Exception e2) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, i.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(NetworkCapabilities networkCapabilities) throws NoWhenBranchMatchedException {
        q3 q3Var = this.k;
        q3 q3VarA = com.braze.support.a.a(networkCapabilities);
        this.k = q3VarA;
        if (q3Var != q3VarA) {
            this.b.a(new r3(q3Var, q3VarA), r3.class);
        }
        d();
    }

    public final void a(i2 i2Var) {
        Intrinsics.checkNotNullParameter(i2Var, "eventManager");
        i2Var.c(r5.class, new IEventSubscriber() { // from class: bo.app.g0$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                g0.a(this.f$0, (r5) obj);
            }
        });
        i2Var.c(t5.class, new IEventSubscriber() { // from class: bo.app.g0$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                g0.a(this.f$0, (t5) obj);
            }
        });
        i2Var.c(z4.class, new IEventSubscriber() { // from class: bo.app.g0$$ExternalSyntheticLambda2
            public final void trigger(Object obj) {
                g0.a(this.f$0, (z4) obj);
            }
        });
        i2Var.c(a5.class, new IEventSubscriber() { // from class: bo.app.g0$$ExternalSyntheticLambda3
            public final void trigger(Object obj) {
                g0.a(this.f$0, (a5) obj);
            }
        });
        i2Var.c(m5.class, new IEventSubscriber() { // from class: bo.app.g0$$ExternalSyntheticLambda4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                g0.a(this.f$0, (m5) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(g0 g0Var, r5 r5Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(g0Var, "this$0");
        Intrinsics.checkNotNullParameter(r5Var, "it");
        g0Var.g = s5.OPEN_SESSION;
        g0Var.m = 0;
        g0Var.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(g0 g0Var, t5 t5Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(g0Var, "this$0");
        Intrinsics.checkNotNullParameter(t5Var, "it");
        g0Var.g = s5.NO_SESSION;
        g0Var.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(g0 g0Var, z4 z4Var) {
        Intrinsics.checkNotNullParameter(g0Var, "this$0");
        Intrinsics.checkNotNullParameter(z4Var, "it");
        long j2 = g0Var.h;
        g0Var.b(j2 + ((long) g0Var.f.a((int) j2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(g0 g0Var, a5 a5Var) {
        g0 g0Var2;
        Intrinsics.checkNotNullParameter(g0Var, "this$0");
        Intrinsics.checkNotNullParameter(a5Var, "it");
        if (g0Var.f.c()) {
            g0Var.f.b();
            g0Var2 = g0Var;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, g0Var2, (BrazeLogger.Priority) null, (Throwable) null, g0Var.new e(), 3, (Object) null);
            g0Var2.b(g0Var2.h);
        } else {
            g0Var2 = g0Var;
        }
        g0Var2.m = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(g0 g0Var, m5 m5Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(g0Var, "this$0");
        Intrinsics.checkNotNullParameter(m5Var, "<name for destructuring parameter 0>");
        if (m5Var.a() instanceof e5) {
            g0Var.m++;
            g0Var.d();
        }
    }
}
