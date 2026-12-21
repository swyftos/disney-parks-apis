package bo.app;

import android.content.Context;
import com.braze.Braze;
import com.braze.BrazeInternal;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.FeatureFlagsUpdatedEvent;
import com.braze.events.IEventSubscriber;
import com.braze.events.InAppMessageEvent;
import com.braze.managers.BrazeGeofenceManager;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class d1 {
    private final Context a;
    private final k2 b;
    private final f2 c;
    public final z1 d;
    private final w6 e;
    private final j0 f;
    private final v2 g;
    private final y2 h;
    private final g1 i;
    private final BrazeGeofenceManager j;
    private final i2 k;
    private final BrazeConfigurationProvider l;
    private final a0 m;
    private final h5 n;
    private l5 o;
    private final j1 p;
    private final k4 q;
    public final AtomicBoolean r;
    private final AtomicBoolean s;
    private j6 t;
    private Job u;
    private final AtomicBoolean v;
    private final AtomicBoolean w;
    private final AtomicBoolean x;
    private final AtomicBoolean y;
    private final AtomicBoolean z;

    static final class a extends Lambda implements Function0 {
        public static final a b = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to request a content card refresh.";
        }
    }

    static final class b extends Lambda implements Function0 {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to log error.";
        }
    }

    static final class c extends Lambda implements Function0 {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Requesting Content Card refresh on session created event due to configuration.";
        }
    }

    static final class d extends Lambda implements Function0 {
        public static final d b = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Content Cards already initialized. Not retrieving.";
        }
    }

    static final class e extends Lambda implements Function0 {
        public static final e b = new e();

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Starting DUST subscription due to configuration.";
        }
    }

    static final class f extends Lambda implements Function0 {
        public static final f b = new f();

        f() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "DUST initial subscription already started. Not starting again.";
        }
    }

    static final class g extends Lambda implements Function0 {
        public static final g b = new g();

        g() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Requesting Feature Flags refresh on session created event due to configuration.";
        }
    }

    static final class h extends Lambda implements Function0 {
        public static final h b = new h();

        h() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Feature Flags already initialized. Not retrieving.";
        }
    }

    static final class i extends Lambda implements Function0 {
        public static final i b = new i();

        i() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Requesting Push Max request on session created event due to configuration.";
        }
    }

    static final class j extends Lambda implements Function0 {
        public static final j b = new j();

        j() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Push Max already requested for this session. Not requesting again.";
        }
    }

    static final class k extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Could not publish in-app message with trigger action id: " + this.b.getId();
        }
    }

    static final class l extends Lambda implements Function0 {
        public static final l b = new l();

        l() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Performing push delivery event flush";
        }
    }

    static final class m extends Lambda implements Function0 {
        public static final m b = new m();

        m() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Requesting feed refresh in next sync";
        }
    }

    static final class n extends Lambda implements Function0 {
        public static final n b = new n();

        n() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Requesting trigger refresh in next sync";
        }
    }

    static final class o extends Lambda implements Function0 {
        final /* synthetic */ long b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(long j, int i) {
            super(0);
            this.b = j;
            this.c = i;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "ContentCardRetryEvent received. timeInMS: " + this.b + ", retryCount: " + this.c;
        }
    }

    static final class p extends SuspendLambda implements Function1 {
        int b;
        final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(int i, Continuation continuation) {
            super(1, continuation);
            this.d = i;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation create(Continuation continuation) {
            return d1.this.new p(this.d, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d1 d1Var = d1.this;
            z1.a(d1Var.d, d1Var.m.e(), d1.this.m.f(), this.d, false, 8, null);
            return Unit.INSTANCE;
        }
    }

    static final class q extends Lambda implements Function0 {
        public static final q b = new q();

        q() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Session created event for new session received.";
        }
    }

    static final class r extends Lambda implements Function0 {
        public static final r b = new r();

        r() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Requesting Braze Geofence refresh on session created event due to configuration.";
        }
    }

    static final class s extends Lambda implements Function0 {
        public static final s b = new s();

        s() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not automatically requesting Braze Geofence refresh on session created event due to configuration.";
        }
    }

    static final class t extends Lambda implements Function0 {
        public static final t b = new t();

        t() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Session start event for new session received.";
        }
    }

    static final class u extends Lambda implements Function0 {
        public static final u b = new u();

        u() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not automatically requesting Content Card refresh on session created event due to server configuration.";
        }
    }

    static final class v extends Lambda implements Function0 {
        public static final v b = new v();

        v() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not automatically requesting Feature Flags refresh on session created event due to server configuration.";
        }
    }

    static final class w extends Lambda implements Function0 {
        public static final w b = new w();

        w() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not automatically requesting Push Max on session created event due to server configuration.";
        }
    }

    static final class x extends Lambda implements Function0 {
        public static final x b = new x();

        x() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not automatically starting DUST subscription on session created event due to server configuration.";
        }
    }

    static final class y extends Lambda implements Function0 {
        public static final y b = new y();

        y() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to log the storage exception.";
        }
    }

    static final class z extends Lambda implements Function0 {
        public static final z b = new z();

        z() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Requesting trigger update due to trigger-eligible push click event";
        }
    }

    public d1(Context context, k2 k2Var, f2 f2Var, z1 z1Var, w6 w6Var, j0 j0Var, v2 v2Var, y2 y2Var, g1 g1Var, BrazeGeofenceManager brazeGeofenceManager, i2 i2Var, BrazeConfigurationProvider brazeConfigurationProvider, a0 a0Var, h5 h5Var, l5 l5Var, j1 j1Var, k4 k4Var) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(k2Var, "locationManager");
        Intrinsics.checkNotNullParameter(f2Var, "dispatchManager");
        Intrinsics.checkNotNullParameter(z1Var, "brazeManager");
        Intrinsics.checkNotNullParameter(w6Var, "userCache");
        Intrinsics.checkNotNullParameter(j0Var, "deviceCache");
        Intrinsics.checkNotNullParameter(v2Var, "triggerManager");
        Intrinsics.checkNotNullParameter(y2Var, "triggerReEligibilityManager");
        Intrinsics.checkNotNullParameter(g1Var, "eventStorageManager");
        Intrinsics.checkNotNullParameter(brazeGeofenceManager, "geofenceManager");
        Intrinsics.checkNotNullParameter(i2Var, "externalEventPublisher");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(a0Var, "contentCardsStorageProvider");
        Intrinsics.checkNotNullParameter(h5Var, "sdkMetadataCache");
        Intrinsics.checkNotNullParameter(l5Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(j1Var, "featureFlagsManager");
        Intrinsics.checkNotNullParameter(k4Var, "pushDeliveryManager");
        this.a = context;
        this.b = k2Var;
        this.c = f2Var;
        this.d = z1Var;
        this.e = w6Var;
        this.f = j0Var;
        this.g = v2Var;
        this.h = y2Var;
        this.i = g1Var;
        this.j = brazeGeofenceManager;
        this.k = i2Var;
        this.l = brazeConfigurationProvider;
        this.m = a0Var;
        this.n = h5Var;
        this.o = l5Var;
        this.p = j1Var;
        this.q = k4Var;
        this.r = new AtomicBoolean(false);
        this.s = new AtomicBoolean(false);
        this.v = new AtomicBoolean(false);
        this.w = new AtomicBoolean(false);
        this.x = new AtomicBoolean(false);
        this.y = new AtomicBoolean(false);
        this.z = new AtomicBoolean(false);
    }

    private final IEventSubscriber b() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda6
            public final void trigger(Object obj) {
                d1.a(this.f$0, (v) obj);
            }
        };
    }

    private final IEventSubscriber h() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda15
            public final void trigger(Object obj) {
                d1.a(this.f$0, (m3) obj);
            }
        };
    }

    private final IEventSubscriber i() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda3
            public final void trigger(Object obj) {
                d1.a(this.f$0, (x) obj);
            }
        };
    }

    private final IEventSubscriber n() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda14
            public final void trigger(Object obj) {
                d1.a(this.f$0, (w5) obj);
            }
        };
    }

    private final IEventSubscriber p() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda18
            public final void trigger(Object obj) {
                d1.a(this.f$0, (l6) obj);
            }
        };
    }

    private final IEventSubscriber q() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda11
            public final void trigger(Object obj) {
                d1.a(this.f$0, (s6) obj);
            }
        };
    }

    private final void s() {
        if (!this.w.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, d.b, 3, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c.b, 3, (Object) null);
            z1.a(this.d, this.m.e(), this.m.f(), 0, false, 12, null);
        }
    }

    private final void t() {
        if (!this.z.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, f.b, 3, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, e.b, 3, (Object) null);
            this.d.d();
        }
    }

    private final void u() {
        if (!this.x.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, h.b, 3, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, g.b, 3, (Object) null);
            this.p.a();
        }
    }

    private final void v() {
        if (!this.y.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, j.b, 3, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, i.b, 3, (Object) null);
            this.d.h();
        }
    }

    private final void w() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, l.b, 3, (Object) null);
        z1.a(this.d, 0L, 1, (Object) null);
    }

    public final IEventSubscriber c() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda7
            public final void trigger(Object obj) throws Throwable {
                d1.a(this.f$0, (o0) obj);
            }
        };
    }

    public final IEventSubscriber d() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda12
            public final void trigger(Object obj) {
                d1.a(this.f$0, (q0) obj);
            }
        };
    }

    public final IEventSubscriber e() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda0
            public final void trigger(Object obj) {
                d1.a(this.f$0, (k1) obj);
            }
        };
    }

    public final IEventSubscriber f() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda17
            public final void trigger(Object obj) {
                d1.a(this.f$0, (t1) obj);
            }
        };
    }

    public final IEventSubscriber g() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda2
            public final void trigger(Object obj) {
                d1.a(this.f$0, (d3) obj);
            }
        };
    }

    public final IEventSubscriber j() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda4
            public final void trigger(Object obj) {
                d1.a(this.f$0, (k5) obj);
            }
        };
    }

    public final IEventSubscriber k() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda13
            public final void trigger(Object obj) throws Throwable {
                d1.a(this.f$0, (o5) obj);
            }
        };
    }

    public final IEventSubscriber l() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda1
            public final void trigger(Object obj) {
                d1.a(this.f$0, (q5) obj);
            }
        };
    }

    public final IEventSubscriber m() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda10
            public final void trigger(Object obj) {
                d1.a(this.f$0, (r5) obj);
            }
        };
    }

    public final IEventSubscriber o() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda5
            public final void trigger(Object obj) {
                d1.a(this.f$0, (j6) obj);
            }
        };
    }

    public final IEventSubscriber r() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda9
            public final void trigger(Object obj) {
                d1.a(this.f$0, (u6) obj);
            }
        };
    }

    public final void x() {
        j6 j6Var;
        if (!this.s.compareAndSet(true, false) || (j6Var = this.t) == null) {
            return;
        }
        this.g.a(new h4(j6Var.a(), j6Var.b()));
        this.t = null;
    }

    public final void y() {
        if (this.r.compareAndSet(true, false)) {
            this.g.a(new v3());
        }
    }

    public final void z() {
        y3.a aVar = new y3.a(null, null, null, null, 15, null);
        if (this.d.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, m.b, 3, (Object) null);
            aVar.d();
            this.d.a(false);
        }
        if (this.d.b()) {
            this.r.set(true);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, n.b, 3, (Object) null);
            aVar.e();
            this.d.b(false);
        }
        Boolean boolC = aVar.c();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolC, bool) || Intrinsics.areEqual(aVar.b(), bool)) {
            this.d.a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, q0 q0Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(q0Var, "<name for destructuring parameter 0>");
        a2 a2VarA = q0Var.a();
        i0 i0VarB = a2VarA.b();
        if (i0VarB != null) {
            d1Var.f.a((Object) i0VarB, true);
        }
        z3 z3VarD = a2VarA.d();
        if (z3VarD != null) {
            d1Var.e.a((Object) z3VarD, true);
        }
        bo.app.k kVarG = a2VarA.g();
        if (kVarG != null) {
            d1Var.i.a(kVarG.b());
        }
        y3 y3VarF = a2VarA.f();
        if (y3VarF != null && y3VarF.x()) {
            d1Var.d.b(false);
        }
        EnumSet enumSetJ = a2VarA.j();
        if (enumSetJ != null) {
            d1Var.n.a(enumSetJ);
        }
        y3 y3VarF2 = a2VarA.f();
        if (y3VarF2 != null && y3VarF2.v()) {
            d1Var.o.G();
        }
        if (a2VarA instanceof l4) {
            d1Var.q.a(((l4) a2VarA).t());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, o0 o0Var) throws Throwable {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(o0Var, "<name for destructuring parameter 0>");
        a2 a2VarA = o0Var.a();
        y3 y3VarF = a2VarA.f();
        if (y3VarF != null && y3VarF.x()) {
            d1Var.y();
            d1Var.x();
            d1Var.d.b(true);
        }
        i0 i0VarB = a2VarA.b();
        if (i0VarB != null) {
            d1Var.f.a((Object) i0VarB, false);
        }
        z3 z3VarD = a2VarA.d();
        if (z3VarD != null) {
            d1Var.e.a((Object) z3VarD, false);
            if (z3VarD.v().has("push_token")) {
                d1Var.e.g();
                d1Var.f.e();
            }
        }
        bo.app.k kVarG = a2VarA.g();
        if (kVarG != null) {
            Iterator it = kVarG.b().iterator();
            while (it.hasNext()) {
                d1Var.c.a((x1) it.next());
            }
        }
        y3 y3VarF2 = a2VarA.f();
        if (y3VarF2 != null && y3VarF2.v()) {
            d1Var.o.G();
        }
        if (a2VarA instanceof l4) {
            d1Var.q.b(((l4) a2VarA).t());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, o5 o5Var) throws Throwable {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(o5Var, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, d1Var, (BrazeLogger.Priority) null, (Throwable) null, q.b, 3, (Object) null);
        d1Var.b.a();
        x1 x1VarA = bo.app.j.h.a(o5Var.a().s());
        if (x1VarA != null) {
            x1VarA.a(o5Var.a().s());
        }
        if (x1VarA != null) {
            d1Var.d.a(x1VarA);
        }
        d1Var.d.b(true);
        d1Var.d.a(true);
        d1Var.e.g();
        d1Var.f.e();
        d1Var.w();
        if (d1Var.l.isAutomaticGeofenceRequestsEnabled()) {
            BrazeLogger.brazelog$default(brazeLogger, d1Var, (BrazeLogger.Priority) null, (Throwable) null, r.b, 3, (Object) null);
            BrazeInternal.requestGeofenceRefresh(d1Var.a, false);
        } else {
            BrazeLogger.brazelog$default(brazeLogger, d1Var, (BrazeLogger.Priority) null, (Throwable) null, s.b, 3, (Object) null);
        }
        d1Var.p.i();
        d1Var.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, r5 r5Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(r5Var, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, d1Var, (BrazeLogger.Priority) null, (Throwable) null, t.b, 3, (Object) null);
        d1Var.v.set(true);
        if (d1Var.o.x()) {
            d1Var.s();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, d1Var, (BrazeLogger.Priority) null, (Throwable) null, u.b, 3, (Object) null);
        }
        if (d1Var.o.A()) {
            d1Var.u();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, d1Var, (BrazeLogger.Priority) null, (Throwable) null, v.b, 3, (Object) null);
        }
        if (d1Var.o.E()) {
            d1Var.v();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, d1Var, (BrazeLogger.Priority) null, (Throwable) null, w.b, 3, (Object) null);
        }
        if (d1Var.o.y()) {
            d1Var.t();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, d1Var, (BrazeLogger.Priority) null, (Throwable) null, x.b, 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, m3 m3Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(m3Var, "it");
        d1Var.d.b(true);
        d1Var.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, q5 q5Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(q5Var, "message");
        d1Var.a(q5Var);
        Braze.Companion.getInstance(d1Var.a).requestImmediateDataFlush();
        d1Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, k5 k5Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(k5Var, "<name for destructuring parameter 0>");
        j5 j5VarA = k5Var.a();
        d1Var.j.configureFromServerConfig(j5VarA);
        if (d1Var.v.get()) {
            if (j5VarA.z()) {
                d1Var.s();
            }
            if (j5VarA.l()) {
                d1Var.u();
            }
            if (j5VarA.w()) {
                d1Var.v();
            }
            if (j5VarA.A()) {
                d1Var.t();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, t1 t1Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(t1Var, "<name for destructuring parameter 0>");
        d1Var.j.registerGeofences(t1Var.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, k1 k1Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(k1Var, "<name for destructuring parameter 0>");
        d1Var.k.a(d1Var.p.a(k1Var.a()), FeatureFlagsUpdatedEvent.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, j6 j6Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(j6Var, "message");
        d1Var.s.set(true);
        d1Var.t = j6Var;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, d1Var, BrazeLogger.Priority.I, (Throwable) null, z.b, 2, (Object) null);
        d1Var.d.a(new y3.a(null, null, null, null, 15, null).e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, u6 u6Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(u6Var, "<name for destructuring parameter 0>");
        d1Var.g.a(u6Var.a());
        d1Var.y();
        d1Var.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, l6 l6Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(l6Var, "<name for destructuring parameter 0>");
        d1Var.g.a(l6Var.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, d3 d3Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(d3Var, "<name for destructuring parameter 0>");
        u2 u2VarA = d3Var.a();
        z2 z2VarB = d3Var.b();
        IInAppMessage iInAppMessageC = d3Var.c();
        String strD = d3Var.d();
        synchronized (d1Var.h) {
            try {
                if (d1Var.h.b(z2VarB)) {
                    d1Var.k.a(new InAppMessageEvent(u2VarA, z2VarB, iInAppMessageC, strD), InAppMessageEvent.class);
                    d1Var.h.a(z2VarB, DateTimeUtils.nowInSeconds());
                    d1Var.g.a(DateTimeUtils.nowInSeconds());
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, d1Var, (BrazeLogger.Priority) null, (Throwable) null, new k(z2VarB), 3, (Object) null);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, s6 s6Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(s6Var, "<name for destructuring parameter 0>");
        d1Var.g.a(s6Var.a(), s6Var.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, bo.app.x xVar) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(xVar, "<name for destructuring parameter 0>");
        long jA = xVar.a();
        int iB = xVar.b();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, d1Var, BrazeLogger.Priority.V, (Throwable) null, new o(jA, iB), 2, (Object) null);
        Job job = d1Var.u;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        d1Var.u = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(jA), (CoroutineContext) null, d1Var.new p(iB, null), 2, (Object) null);
    }

    private final IEventSubscriber a() {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda16
            public final void trigger(Object obj) {
                d1.a(this.f$0, (w) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, bo.app.w wVar) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(wVar, "it");
        Job job = d1Var.u;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        d1Var.u = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, w5 w5Var) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(w5Var, "storageException");
        try {
            d1Var.d.b(w5Var);
        } catch (Exception e2) {
            BrazeLogger.INSTANCE.brazelog(d1Var, BrazeLogger.Priority.E, e2, y.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, bo.app.v vVar) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        Intrinsics.checkNotNullParameter(vVar, "it");
        try {
            z1.a(d1Var.d, d1Var.m.e(), d1Var.m.f(), 0, false, 4, null);
        } catch (Exception e2) {
            BrazeLogger.INSTANCE.brazelog(d1Var, BrazeLogger.Priority.E, e2, a.b);
        }
    }

    public final void a(i2 i2Var) {
        Intrinsics.checkNotNullParameter(i2Var, "eventMessenger");
        i2Var.c(o0.class, c());
        i2Var.c(q0.class, d());
        i2Var.c(o5.class, k());
        i2Var.c(r5.class, m());
        i2Var.c(q5.class, l());
        i2Var.c(j6.class, o());
        i2Var.c(k5.class, j());
        i2Var.c(Throwable.class, a((Semaphore) null));
        i2Var.c(w5.class, n());
        i2Var.c(u6.class, r());
        i2Var.c(m3.class, h());
        i2Var.c(t1.class, f());
        i2Var.c(k1.class, e());
        i2Var.c(l6.class, p());
        i2Var.c(d3.class, g());
        i2Var.c(s6.class, q());
        i2Var.c(bo.app.x.class, i());
        i2Var.c(bo.app.w.class, a());
        i2Var.c(bo.app.v.class, b());
    }

    public final IEventSubscriber a(final Semaphore semaphore) {
        return new IEventSubscriber() { // from class: bo.app.d1$$ExternalSyntheticLambda8
            public final void trigger(Object obj) {
                d1.a(this.f$0, semaphore, (Throwable) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d1 d1Var, Semaphore semaphore, Throwable th) {
        Intrinsics.checkNotNullParameter(d1Var, "this$0");
        if (th != null) {
            try {
                d1Var.d.a(th);
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(d1Var, BrazeLogger.Priority.E, e2, b.b);
                if (semaphore == null) {
                    return;
                }
            } finally {
                if (semaphore != null) {
                    semaphore.release();
                }
            }
        }
    }

    private final void a(q5 q5Var) {
        n5 n5VarA = q5Var.a();
        x1 x1VarA = bo.app.j.h.a(n5VarA.v());
        if (x1VarA != null) {
            x1VarA.a(n5VarA.s());
            this.d.a(x1VarA);
        }
    }
}
