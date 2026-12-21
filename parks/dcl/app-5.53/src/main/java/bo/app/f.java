package bo.app;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.BrazeDateFormat;
import com.braze.events.IEventSubscriber;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class f implements f2 {
    public static final a k = new a(null);
    private static final String l = BrazeLogger.getBrazeLogTag(f.class);
    private final BrazeConfigurationProvider a;
    private final o2 b;
    private final p0 c;
    private final l5 d;
    private final boolean e;
    private final ReentrantLock f;
    private final e6 g;
    private final x0 h;
    private volatile boolean i;
    private volatile Job j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[n0.b.values().length];
            try {
                iArr[n0.b.ADD_PENDING_BRAZE_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n0.b.ADD_BRAZE_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n0.b.FLUSH_PENDING_BRAZE_EVENTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n0.b.ADD_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ a2 b;
        final /* synthetic */ f c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a2 a2Var, f fVar) {
            super(0);
            this.b = a2Var;
            this.c = fVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Invoked addRequest for (hc: " + this.b.hashCode() + ")\n" + this.c.g;
        }
    }

    static final class d extends SuspendLambda implements Function2 {
        int b;
        private /* synthetic */ Object c;

        static final class a extends Lambda implements Function0 {
            final /* synthetic */ a2 b;
            final /* synthetic */ long c;
            final /* synthetic */ f d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(a2 a2Var, long j, f fVar) {
                super(0);
                this.b = a2Var;
                this.c = j;
                this.d = fVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Delaying next request after (hc: " + this.b.hashCode() + ") until next token is available in " + this.c + "ms - '" + DateTimeUtils.formatDateFromMillis$default(DateTimeUtils.nowInMilliseconds() + this.c, (BrazeDateFormat) null, (TimeZone) null, 3, (Object) null) + "'\n" + this.d.g;
            }
        }

        static final class b extends Lambda implements Function0 {
            final /* synthetic */ a2 b;
            final /* synthetic */ f c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a2 a2Var, f fVar) {
                super(0);
                this.b = a2Var;
                this.c = fVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "The next request after (hc: " + this.b.hashCode() + ") can proceed without delaying - " + this.c.g;
            }
        }

        static final class c extends Lambda implements Function0 {
            final /* synthetic */ Exception b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Exception exc) {
                super(0);
                this.b = exc;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Automatic thread interrupted! This is usually the result of calling changeUser(). [" + this.b + ']';
            }
        }

        d(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            d dVar = f.this.new d(continuation);
            dVar.c = obj;
            return dVar;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: Exception -> 0x0028, TRY_ENTER, TryCatch #0 {Exception -> 0x0028, blocks: (B:7:0x0013, B:19:0x003a, B:22:0x004b, B:24:0x005a, B:26:0x0066, B:28:0x0072, B:31:0x009c, B:12:0x0024), top: B:36:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x004a  */
        /* JADX WARN: Code duplicated, block: B:22:0x004b A[Catch: Exception -> 0x0028, PHI: r4 r15
  0x004b: PHI (r4v1 kotlinx.coroutines.CoroutineScope) = (r4v2 kotlinx.coroutines.CoroutineScope), (r4v6 kotlinx.coroutines.CoroutineScope) binds: [B:20:0x0048, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x004b: PHI (r15v2 java.lang.Object) = (r15v8 java.lang.Object), (r15v0 java.lang.Object) binds: [B:20:0x0048, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0028, blocks: (B:7:0x0013, B:19:0x003a, B:22:0x004b, B:24:0x005a, B:26:0x0066, B:28:0x0072, B:31:0x009c, B:12:0x0024), top: B:36:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x005a A[Catch: Exception -> 0x0028, TryCatch #0 {Exception -> 0x0028, blocks: (B:7:0x0013, B:19:0x003a, B:22:0x004b, B:24:0x005a, B:26:0x0066, B:28:0x0072, B:31:0x009c, B:12:0x0024), top: B:36:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00c4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0058 -> B:17:0x0034). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0064 -> B:17:0x0034). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0099 -> B:17:0x0034). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x009c -> B:17:0x0034). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00b2 -> B:17:0x0034). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x005a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r14.b
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L2c
                if (r0 == r3) goto L1f
                if (r0 != r2) goto L17
                java.lang.Object r0 = r14.c
                r4 = r0
                kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L28
                goto L34
            L17:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1f:
                java.lang.Object r0 = r14.c
                r4 = r0
                kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L28
                goto L4b
            L28:
                r0 = move-exception
                r15 = r0
                goto Lb2
            L2c:
                kotlin.ResultKt.throwOnFailure(r15)
                java.lang.Object r15 = r14.c
                r4 = r15
                kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            L34:
                boolean r15 = kotlinx.coroutines.CoroutineScopeKt.isActive(r4)
                if (r15 == 0) goto Lc4
                bo.app.f r15 = bo.app.f.this     // Catch: java.lang.Exception -> L28
                bo.app.p0 r15 = bo.app.f.a(r15)     // Catch: java.lang.Exception -> L28
                r14.c = r4     // Catch: java.lang.Exception -> L28
                r14.b = r3     // Catch: java.lang.Exception -> L28
                java.lang.Object r15 = r15.a(r14)     // Catch: java.lang.Exception -> L28
                if (r15 != r1) goto L4b
                goto L9b
            L4b:
                bo.app.a2 r15 = (bo.app.a2) r15     // Catch: java.lang.Exception -> L28
                bo.app.f r0 = bo.app.f.this     // Catch: java.lang.Exception -> L28
                bo.app.f.a(r0, r15)     // Catch: java.lang.Exception -> L28
                bo.app.f r0 = bo.app.f.this     // Catch: java.lang.Exception -> L28
                boolean r0 = bo.app.f.b(r0, r15)     // Catch: java.lang.Exception -> L28
                if (r0 != 0) goto L34
                bo.app.f r0 = bo.app.f.this     // Catch: java.lang.Exception -> L28
                bo.app.l5 r0 = bo.app.f.b(r0)     // Catch: java.lang.Exception -> L28
                boolean r0 = r0.D()     // Catch: java.lang.Exception -> L28
                if (r0 == 0) goto L34
                bo.app.f r0 = bo.app.f.this     // Catch: java.lang.Exception -> L28
                bo.app.e6 r0 = bo.app.f.c(r0)     // Catch: java.lang.Exception -> L28
                boolean r0 = r0.a()     // Catch: java.lang.Exception -> L28
                if (r0 != 0) goto L9c
                bo.app.f r0 = bo.app.f.this     // Catch: java.lang.Exception -> L28
                bo.app.e6 r0 = bo.app.f.c(r0)     // Catch: java.lang.Exception -> L28
                long r5 = r0.b()     // Catch: java.lang.Exception -> L28
                com.braze.support.BrazeLogger r7 = com.braze.support.BrazeLogger.INSTANCE     // Catch: java.lang.Exception -> L28
                java.lang.String r8 = bo.app.f.a()     // Catch: java.lang.Exception -> L28
                com.braze.support.BrazeLogger$Priority r9 = com.braze.support.BrazeLogger.Priority.V     // Catch: java.lang.Exception -> L28
                bo.app.f$d$a r11 = new bo.app.f$d$a     // Catch: java.lang.Exception -> L28
                bo.app.f r0 = bo.app.f.this     // Catch: java.lang.Exception -> L28
                r11.<init>(r15, r5, r0)     // Catch: java.lang.Exception -> L28
                r12 = 4
                r13 = 0
                r10 = 0
                com.braze.support.BrazeLogger.brazelog$default(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L28
                r14.c = r4     // Catch: java.lang.Exception -> L28
                r14.b = r2     // Catch: java.lang.Exception -> L28
                java.lang.Object r15 = kotlinx.coroutines.DelayKt.delay(r5, r14)     // Catch: java.lang.Exception -> L28
                if (r15 != r1) goto L34
            L9b:
                return r1
            L9c:
                com.braze.support.BrazeLogger r5 = com.braze.support.BrazeLogger.INSTANCE     // Catch: java.lang.Exception -> L28
                java.lang.String r6 = bo.app.f.a()     // Catch: java.lang.Exception -> L28
                com.braze.support.BrazeLogger$Priority r7 = com.braze.support.BrazeLogger.Priority.V     // Catch: java.lang.Exception -> L28
                bo.app.f$d$b r9 = new bo.app.f$d$b     // Catch: java.lang.Exception -> L28
                bo.app.f r0 = bo.app.f.this     // Catch: java.lang.Exception -> L28
                r9.<init>(r15, r0)     // Catch: java.lang.Exception -> L28
                r10 = 4
                r11 = 0
                r8 = 0
                com.braze.support.BrazeLogger.brazelog$default(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L28
                goto L34
            Lb2:
                com.braze.support.BrazeLogger r0 = com.braze.support.BrazeLogger.INSTANCE
                java.lang.String r5 = bo.app.f.a()
                com.braze.support.BrazeLogger$Priority r6 = com.braze.support.BrazeLogger.Priority.V
                bo.app.f$d$c r7 = new bo.app.f$d$c
                r7.<init>(r15)
                r0.brazelog(r5, r6, r15, r7)
                goto L34
            Lc4:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: bo.app.f.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class e extends Lambda implements Function0 {
        public static final e b = new e();

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Automatic request execution start was previously requested, continuing without action.";
        }
    }

    public f(BrazeConfigurationProvider brazeConfigurationProvider, final i2 i2Var, o2 o2Var, p0 p0Var, l5 l5Var, boolean z) {
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "appConfigurationProvider");
        Intrinsics.checkNotNullParameter(i2Var, "internalIEventMessenger");
        Intrinsics.checkNotNullParameter(o2Var, "requestExecutor");
        Intrinsics.checkNotNullParameter(p0Var, "dispatchManager");
        Intrinsics.checkNotNullParameter(l5Var, "serverConfigStorageProvider");
        this.a = brazeConfigurationProvider;
        this.b = o2Var;
        this.c = p0Var;
        this.d = l5Var;
        this.e = z;
        this.f = new ReentrantLock();
        this.g = new e6(l5Var.n(), l5Var.o());
        this.h = new x0(i2Var, z);
        i2Var.c(n0.class, new IEventSubscriber() { // from class: bo.app.f$$ExternalSyntheticLambda0
            public final void trigger(Object obj) throws Throwable {
                f.a(this.f$0, i2Var, (n0) obj);
            }
        });
    }

    public final void d() {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            if (this.i) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, l, (BrazeLogger.Priority) null, (Throwable) null, e.b, 6, (Object) null);
                return;
            }
            this.j = c();
            this.i = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    private final Job c() {
        return BuildersKt.launch$default(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (CoroutineStart) null, new d(null), 3, (Object) null);
    }

    private final h0 b() {
        return new h0(this.d, this.a.getBaseUrlForRequests(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c(a2 a2Var) {
        return a2Var.c() || this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(f fVar, i2 i2Var, n0 n0Var) throws Throwable {
        Intrinsics.checkNotNullParameter(fVar, "this$0");
        Intrinsics.checkNotNullParameter(i2Var, "$internalIEventMessenger");
        Intrinsics.checkNotNullParameter(n0Var, "<name for destructuring parameter 0>");
        n0.b bVarA = n0Var.a();
        x1 x1VarB = n0Var.b();
        p5 p5VarC = n0Var.c();
        a2 a2VarD = n0Var.d();
        int i = b.a[bVarA.ordinal()];
        if (i == 1) {
            if (x1VarB != null) {
                fVar.b(x1VarB);
            }
        } else if (i == 2) {
            if (x1VarB != null) {
                fVar.a(x1VarB);
            }
        } else if (i == 3) {
            if (p5VarC != null) {
                fVar.a(p5VarC);
            }
        } else if (i == 4 && a2VarD != null) {
            fVar.a(i2Var, a2VarD);
        }
    }

    public void b(x1 x1Var) {
        Intrinsics.checkNotNullParameter(x1Var, TextModalViewModel.CODE_POINT_EVENT);
        this.c.b(x1Var);
    }

    private final void b(a2 a2Var) {
        if (c(a2Var)) {
            this.h.b(a2Var);
        } else {
            this.b.b(a2Var);
        }
    }

    @Override // bo.app.f2
    public void a(x1 x1Var) {
        Intrinsics.checkNotNullParameter(x1Var, TextModalViewModel.CODE_POINT_EVENT);
        this.c.a(x1Var);
    }

    public void a(i2 i2Var, a2 a2Var) {
        Intrinsics.checkNotNullParameter(i2Var, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(a2Var, "request");
        this.c.a(i2Var, a2Var);
        if (c(a2Var) || !this.d.D()) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, l, BrazeLogger.Priority.V, (Throwable) null, new c(a2Var, this), 4, (Object) null);
    }

    public void a(p5 p5Var) throws Throwable {
        Intrinsics.checkNotNullParameter(p5Var, AssuranceConstants.SocketURLKeys.SESSION_ID);
        this.c.a(p5Var);
    }

    public final void a(i2 i2Var) {
        Intrinsics.checkNotNullParameter(i2Var, "eventMessenger");
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            Job job = this.j;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.j = null;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            if (!this.c.b()) {
                this.c.a(i2Var, b());
            }
            a2 a2VarD = this.c.d();
            if (a2VarD != null) {
                b(a2VarD);
            }
            b(this.c.b(b()));
            i2Var.a();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(a2 a2Var) {
        if (c(a2Var)) {
            this.h.a(a2Var);
        } else {
            this.b.a(a2Var);
        }
    }
}
