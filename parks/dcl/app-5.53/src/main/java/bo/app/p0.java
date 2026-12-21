package bo.app;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.braze.Braze;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.events.IEventSubscriber;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class p0 implements f2 {
    public static final a l = new a(null);
    private final w6 a;
    private final d2 b;
    private final BrazeConfigurationProvider c;
    private final f5 d;
    private final h5 e;
    private final j0 f;
    private final e2 g;
    private final Channel h;
    private final ConcurrentHashMap i;
    private final ConcurrentHashMap j;
    private final AtomicInteger k;

    public static final class a {

        /* JADX INFO: renamed from: bo.app.p0$a$a, reason: collision with other inner class name */
        static final class C0028a extends Lambda implements Function0 {
            final /* synthetic */ f5 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0028a(f5 f5Var) {
                super(0);
                this.b = f5Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Adding SDK Auth token to request '" + this.b.a() + '\'';
            }
        }

        static final class b extends Lambda implements Function0 {
            public static final b b = new b();

            b() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "SDK Auth is disabled, not adding signature to request";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(BrazeConfigurationProvider brazeConfigurationProvider, f5 f5Var, a2 a2Var, String str) {
            Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter(f5Var, "sdkAuthenticationCache");
            Intrinsics.checkNotNullParameter(a2Var, "brazeRequest");
            Intrinsics.checkNotNullParameter(str, "deviceId");
            a2Var.c(str);
            a2Var.g(brazeConfigurationProvider.getBrazeApiKey().toString());
            a2Var.b("29.0.1");
            a2Var.a(Long.valueOf(DateTimeUtils.nowInSeconds()));
            if (!brazeConfigurationProvider.isSdkAuthenticationEnabled()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, b.b, 2, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new C0028a(f5Var), 2, (Object) null);
                a2Var.e(f5Var.a());
            }
        }

        private a() {
        }
    }

    static final class b extends Lambda implements Function0 {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Network requests are offline, not adding request to queue.";
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ a2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a2 a2Var) {
            super(0);
            this.b = a2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "A maximum of 5 invalid api key errors reached. Device data will remain unaffected after dropping this request " + this.b;
        }
    }

    static final class d extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Added request to dispatcher with parameters: \n" + this.b;
        }
    }

    static final class e extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Could not add request to dispatcher as queue is full or closed. Marking as complete. Incoming Request: \n" + this.b;
        }
    }

    static final class f extends Lambda implements Function0 {
        final /* synthetic */ x1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(x1 x1Var) {
            super(0);
            this.b = x1Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Event dispatched: " + this.b.forJsonPut() + " with uid: " + this.b.t();
        }
    }

    static final class g extends Lambda implements Function0 {
        public static final g b = new g();

        g() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Max number of events per dispatch reached: 32 . No more events will be included in this dispatch";
        }
    }

    static final class h extends Lambda implements Function0 {
        public static final h b = new h();

        h() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Flushing pending events to dispatcher map";
        }
    }

    static final class i extends ContinuationImpl {
        Object b;
        /* synthetic */ Object c;
        int e;

        i(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return p0.this.a((Continuation) this);
        }
    }

    public p0(w6 w6Var, d2 d2Var, BrazeConfigurationProvider brazeConfigurationProvider, f5 f5Var, h5 h5Var, j0 j0Var, e2 e2Var, i2 i2Var) {
        Intrinsics.checkNotNullParameter(w6Var, "userCache");
        Intrinsics.checkNotNullParameter(d2Var, "deviceDataProvider");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(f5Var, "sdkAuthenticationCache");
        Intrinsics.checkNotNullParameter(h5Var, "sdkMetadataCache");
        Intrinsics.checkNotNullParameter(j0Var, "deviceCache");
        Intrinsics.checkNotNullParameter(e2Var, "deviceIdProvider");
        Intrinsics.checkNotNullParameter(i2Var, "internalEventPublisher");
        this.a = w6Var;
        this.b = d2Var;
        this.c = brazeConfigurationProvider;
        this.d = f5Var;
        this.e = h5Var;
        this.f = j0Var;
        this.g = e2Var;
        this.h = ChannelKt.Channel$default(1000, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        this.i = new ConcurrentHashMap();
        this.j = new ConcurrentHashMap();
        this.k = new AtomicInteger(0);
        i2Var.c(h3.class, new IEventSubscriber() { // from class: bo.app.p0$$ExternalSyntheticLambda0
            public final void trigger(Object obj) {
                p0.a(this.f$0, (h3) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(p0 p0Var, h3 h3Var) {
        Intrinsics.checkNotNullParameter(p0Var, "this$0");
        Intrinsics.checkNotNullParameter(h3Var, "it");
        p0Var.k.incrementAndGet();
    }

    public synchronized void b(x1 x1Var) {
        Intrinsics.checkNotNullParameter(x1Var, TextModalViewModel.CODE_POINT_EVENT);
        this.j.putIfAbsent(x1Var.t(), x1Var);
    }

    public final boolean c() {
        return Braze.Companion.getOutboundNetworkRequestsOffline();
    }

    public final a2 d() {
        a2 a2Var = (a2) ChannelResult.getOrNull-impl(this.h.tryReceive-PtdJZtk());
        if (a2Var == null) {
            return null;
        }
        b(a2Var);
        return a2Var;
    }

    public final synchronized k a() throws Throwable {
        p0 p0Var;
        try {
            Collection collectionValues = this.i.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "brazeEventMap.values");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    p0Var = this;
                    break;
                }
                x1 x1Var = (x1) it.next();
                Intrinsics.checkNotNullExpressionValue(x1Var, TextModalViewModel.CODE_POINT_EVENT);
                linkedHashSet.add(x1Var);
                collectionValues.remove(x1Var);
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                p0Var = this;
                try {
                    BrazeLogger.brazelog$default(brazeLogger, p0Var, (BrazeLogger.Priority) null, (Throwable) null, new f(x1Var), 3, (Object) null);
                    if (linkedHashSet.size() >= 32) {
                        BrazeLogger.brazelog$default(brazeLogger, p0Var, BrazeLogger.Priority.I, (Throwable) null, g.b, 2, (Object) null);
                        break;
                    }
                    this = p0Var;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            }
            k kVar = new k(linkedHashSet);
            return kVar;
        } catch (Throwable th3) {
            th = th3;
            p0Var = this;
        }
    }

    public final boolean b() {
        return !this.h.isEmpty();
    }

    public final synchronized a2 b(a2 a2Var) {
        try {
            Intrinsics.checkNotNullParameter(a2Var, "brazeRequest");
            l.a(this.c, this.d, a2Var, this.g.getDeviceId());
            if (a2Var.h()) {
                a(a2Var);
            }
            if (a2Var instanceof l4) {
                a2Var.a(this.b.b());
            }
        } catch (Throwable th) {
            throw th;
        }
        return a2Var;
    }

    public synchronized void a(p5 p5Var) throws Throwable {
        try {
            try {
                Intrinsics.checkNotNullParameter(p5Var, AssuranceConstants.SocketURLKeys.SESSION_ID);
                ConcurrentHashMap concurrentHashMap = this.j;
                if (concurrentHashMap.isEmpty()) {
                    return;
                }
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, h.b, 3, (Object) null);
                Collection collectionValues = concurrentHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "events.values");
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((x1) it.next()).a(p5Var);
                }
                this.i.putAll(concurrentHashMap);
                Set setKeySet = concurrentHashMap.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "events.keys");
                Iterator it2 = setKeySet.iterator();
                while (it2.hasNext()) {
                    this.j.remove((String) it2.next());
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // bo.app.f2
    public synchronized void a(x1 x1Var) {
        Intrinsics.checkNotNullParameter(x1Var, TextModalViewModel.CODE_POINT_EVENT);
        this.i.putIfAbsent(x1Var.t(), x1Var);
    }

    public void a(i2 i2Var, a2 a2Var) {
        Intrinsics.checkNotNullParameter(i2Var, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(a2Var, "request");
        if (c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, b.b, 2, (Object) null);
            return;
        }
        if (this.k.get() >= 5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, new c(a2Var), 2, (Object) null);
            return;
        }
        String prettyPrintedString = JsonUtils.getPrettyPrintedString(a2Var.e());
        a2Var.a(i2Var);
        if (ChannelResult.isSuccess-impl(this.h.trySend-JP2dKIU(a2Var))) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new d(prettyPrintedString), 2, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.E, (Throwable) null, new e(prettyPrintedString), 2, (Object) null);
            a2Var.b(i2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Continuation continuation) {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.e = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objReceive = iVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar.e;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objReceive);
            Channel channel = this.h;
            iVar.b = this;
            iVar.e = 1;
            objReceive = channel.receive(iVar);
            if (objReceive == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (p0) iVar.b;
            ResultKt.throwOnFailure(objReceive);
        }
        return this.b((a2) objReceive);
    }

    public final synchronized void a(a2 a2Var) {
        try {
            Intrinsics.checkNotNullParameter(a2Var, "brazeRequest");
            a2Var.d(this.b.a());
            a2Var.a(this.c.getSdkFlavor());
            a2Var.f(this.b.c());
            i0 i0VarA = this.b.a(this.f);
            a2Var.a(i0VarA);
            if (i0VarA != null && i0VarA.w()) {
                this.a.b(NotificationSubscriptionType.OPTED_IN);
            }
            if (i0VarA != null && i0VarA.u()) {
                this.a.g();
            }
            a2Var.a((z3) this.a.a());
            k kVarA = a();
            a2Var.a(kVarA);
            if (kVarA.a()) {
                a2Var.a(this.e.b(this.c.getSdkMetadata()));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
