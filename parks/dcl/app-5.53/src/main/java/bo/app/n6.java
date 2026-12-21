package bo.app;

import android.content.Context;
import android.content.SharedPreferences;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.events.NoMatchingTriggerEvent;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import com.braze.support.StringUtils;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class n6 implements v2 {
    public static final a p = new a(null);
    private static final long q = TimeUnit.SECONDS.toMillis(30);
    private static final String r = BrazeLogger.getBrazeLogTag(n6.class);
    private final Context a;
    private final z1 b;
    private final i2 c;
    private i2 d;
    private final long e;
    private final SharedPreferences f;
    private final s2 g;
    private final y2 h;
    private final AtomicInteger i;
    private final Queue j;
    private final Map k;
    private long l;
    private volatile long m;
    private final ReentrantLock n;
    private final ReentrantLock o;

    public static final class a {

        /* JADX INFO: renamed from: bo.app.n6$a$a, reason: collision with other inner class name */
        static final class C0026a extends Lambda implements Function0 {
            public static final C0026a b = new C0026a();

            C0026a() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Ignoring minimum time interval between triggered actions because the trigger event is a test.";
            }
        }

        static final class b extends Lambda implements Function0 {
            final /* synthetic */ int b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(int i) {
                super(0);
                this.b = i;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Using override minimum display interval: " + this.b;
            }
        }

        static final class c extends Lambda implements Function0 {
            final /* synthetic */ long b;
            final /* synthetic */ long c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(long j, long j2) {
                super(0);
                this.b = j;
                this.c = j2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Minimum time interval requirement met for matched trigger. Action display time: " + this.b + " . Next viable display time: " + this.c;
            }
        }

        static final class d extends Lambda implements Function0 {
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ long d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(long j, long j2, long j3) {
                super(0);
                this.b = j;
                this.c = j2;
                this.d = j3;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Minimum time interval requirement and triggered action override time interval requirement of " + this.b + " not met for matched trigger. Returning null. Next viable display time: " + this.c + ". Action display time: " + this.d;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(u2 u2Var, z2 z2Var, long j, long j2) {
            long j3;
            Intrinsics.checkNotNullParameter(u2Var, "triggerEvent");
            Intrinsics.checkNotNullParameter(z2Var, "action");
            if (u2Var instanceof d6) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, n6.r, (BrazeLogger.Priority) null, (Throwable) null, C0026a.b, 6, (Object) null);
                return true;
            }
            long jNowInSeconds = DateTimeUtils.nowInSeconds() + ((long) z2Var.n().o());
            int iR = z2Var.n().r();
            if (iR != -1) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, n6.r, (BrazeLogger.Priority) null, (Throwable) null, new b(iR), 6, (Object) null);
                j3 = j + ((long) iR);
            } else {
                j3 = j + j2;
            }
            long j4 = j3;
            if (jNowInSeconds >= j4) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, n6.r, BrazeLogger.Priority.I, (Throwable) null, new c(jNowInSeconds, j4), 4, (Object) null);
                return true;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, n6.r, BrazeLogger.Priority.I, (Throwable) null, new d(j2, j4, jNowInSeconds), 4, (Object) null);
            return false;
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
            return "In flight trigger requests is empty. Executing any pending trigger events.";
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ u2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(u2 u2Var) {
            super(0);
            this.b = u2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "New incoming <" + this.b.d() + ">. Searching for matching triggers.";
        }
    }

    static final class d extends Lambda implements Function0 {
        final /* synthetic */ u2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(u2 u2Var) {
            super(0);
            this.b = u2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "No action found for " + this.b.d() + " event, publishing NoMatchingTriggerEvent";
        }
    }

    static final class e extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Found potential triggered action for incoming trigger event. Action id " + this.b.getId() + '.';
        }
    }

    static final class f extends Lambda implements Function0 {
        final /* synthetic */ u2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(u2 u2Var) {
            super(0);
            this.b = u2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to match triggered action for incoming <" + this.b.d() + ">.";
        }
    }

    static final class g extends Lambda implements Function0 {
        final /* synthetic */ u2 b;
        final /* synthetic */ Ref.ObjectRef c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(u2 u2Var, Ref.ObjectRef objectRef) {
            super(0);
            this.b = u2Var;
            this.c = objectRef;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            sb.append("\n     Found best triggered action for incoming trigger event ");
            sb.append(this.b.a() != null ? JsonUtils.getPrettyPrintedString((JSONObject) this.b.a().forJsonPut()) : "");
            sb.append(".\n     Matched Action id: ");
            sb.append(((z2) this.c.element).getId());
            sb.append(".\n                ");
            return StringsKt.trimIndent(sb.toString());
        }
    }

    static final class h extends Lambda implements Function0 {
        final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(long j) {
            super(0);
            this.b = j;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "TriggerManager lastDisplayTimeSeconds updated to " + this.b;
        }
    }

    static final class i extends SuspendLambda implements Function1 {
        int b;
        final /* synthetic */ z2 c;
        final /* synthetic */ n6 d;
        final /* synthetic */ u2 e;
        final /* synthetic */ long f;
        final /* synthetic */ long g;

        static final class a extends Lambda implements Function0 {
            final /* synthetic */ long b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(long j) {
                super(0);
                this.b = j;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Performing triggered action after a delay of " + this.b + " ms.";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(z2 z2Var, n6 n6Var, u2 u2Var, long j, long j2, Continuation continuation) {
            super(1, continuation);
            this.c = z2Var;
            this.d = n6Var;
            this.e = u2Var;
            this.f = j;
            this.g = j2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation create(Continuation continuation) {
            return new i(this.c, this.d, this.e, this.f, this.g, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, n6.r, (BrazeLogger.Priority) null, (Throwable) null, new a(this.g), 6, (Object) null);
            this.c.a(this.d.a, this.d.c, this.e, this.f);
            return Unit.INSTANCE;
        }
    }

    static final class j extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Trigger manager received reenqueue with action with id: <" + this.b.getId() + ">.";
        }
    }

    static final class k extends Lambda implements Function0 {
        final /* synthetic */ List b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(List list) {
            super(0);
            this.b = list;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Registering " + this.b.size() + " new triggered actions.";
        }
    }

    static final class l extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Registering triggered action id " + this.b.getId() + ' ';
        }
    }

    static final class m extends Lambda implements Function0 {
        public static final m b = new m();

        m() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Test triggered actions found, triggering test event.";
        }
    }

    static final class n extends Lambda implements Function0 {
        public static final n b = new n();

        n() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "No test triggered actions found.";
        }
    }

    static final class o extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Received null or blank serialized triggered action string for action id " + this.b + " from shared preferences. Not parsing.";
        }
    }

    static final class p extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Retrieving templated triggered action id " + this.b.getId() + " from local storage.";
        }
    }

    static final class q extends Lambda implements Function0 {
        public static final q b = new q();

        q() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Encountered unexpected exception while parsing stored triggered actions.";
        }
    }

    static final class r extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Trigger manager received failed triggered action with id: <" + this.b.getId() + ">. Will attempt to perform fallback triggered actions, if present.";
        }
    }

    static final class s extends Lambda implements Function0 {
        public static final s b = new s();

        s() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Triggered action has no trigger metadata and cannot fallback. Doing nothing.";
        }
    }

    static final class t extends Lambda implements Function0 {
        public static final t b = new t();

        t() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Triggered action has no fallback action to perform. Doing nothing.";
        }
    }

    static final class u extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Fallback trigger has expired. Trigger id: " + this.b.getId();
        }
    }

    static final class v extends Lambda implements Function0 {
        final /* synthetic */ z2 b;
        final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(z2 z2Var, long j) {
            super(0);
            this.b = z2Var;
            this.c = j;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Performing fallback triggered action with id: <" + this.b.getId() + "> with a delay: " + this.c + " ms";
        }
    }

    static final class w extends SuspendLambda implements Function1 {
        int b;
        final /* synthetic */ z2 c;
        final /* synthetic */ n6 d;
        final /* synthetic */ u2 e;
        final /* synthetic */ long f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(z2 z2Var, n6 n6Var, u2 u2Var, long j, Continuation continuation) {
            super(1, continuation);
            this.c = z2Var;
            this.d = n6Var;
            this.e = u2Var;
            this.f = j;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation create(Continuation continuation) {
            return new w(this.c, this.d, this.e, this.f, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.c.a(this.d.a, this.d.c, this.e, this.f);
            return Unit.INSTANCE;
        }
    }

    static final class x extends Lambda implements Function0 {
        public static final x b = new x();

        x() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Subscribing to trigger dispatch events.";
        }
    }

    public n6(Context context, z1 z1Var, i2 i2Var, i2 i2Var2, BrazeConfigurationProvider brazeConfigurationProvider, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(z1Var, "brazeManager");
        Intrinsics.checkNotNullParameter(i2Var, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(i2Var2, "externalEventPublisher");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        this.n = new ReentrantLock();
        this.o = new ReentrantLock();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.a = applicationContext;
        this.b = z1Var;
        this.c = i2Var;
        this.d = i2Var2;
        this.e = brazeConfigurationProvider.getTriggerActionMinimumTimeIntervalInSeconds();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.triggers.actions" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…xt.MODE_PRIVATE\n        )");
        this.f = sharedPreferences;
        this.g = new f6(context, str2);
        this.h = new q6(context, str, str2);
        this.k = e();
        this.i = new AtomicInteger(0);
        this.j = new ArrayDeque();
        f();
    }

    private final void f() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, BrazeLogger.Priority.V, (Throwable) null, x.b, 4, (Object) null);
        this.c.c(i6.class, new IEventSubscriber() { // from class: bo.app.n6$$ExternalSyntheticLambda0
            public final void trigger(Object obj) {
                n6.a(this.f$0, (i6) obj);
            }
        });
        this.c.c(h6.class, new IEventSubscriber() { // from class: bo.app.n6$$ExternalSyntheticLambda1
            public final void trigger(Object obj) {
                n6.a(this.f$0, (h6) obj);
            }
        });
    }

    public long c() {
        return this.m;
    }

    public y2 d() {
        return this.h;
    }

    public final Map e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ?> all = this.f.getAll();
        if (all != null && !all.isEmpty()) {
            try {
                for (String str : CollectionsKt.toSet(all.keySet())) {
                    String string = this.f.getString(str, null);
                    if (string == null || StringsKt.isBlank(string)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, BrazeLogger.Priority.W, (Throwable) null, new o(str), 4, (Object) null);
                    } else {
                        z2 z2VarB = p6.a.b(new JSONObject(string), this.b);
                        if (z2VarB != null) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, (BrazeLogger.Priority) null, (Throwable) null, new p(z2VarB), 6, (Object) null);
                            linkedHashMap.put(z2VarB.getId(), z2VarB);
                        }
                    }
                }
                return linkedHashMap;
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(r, BrazeLogger.Priority.E, e2, q.b);
            }
        }
        return linkedHashMap;
    }

    public final void b(u2 u2Var) {
        Intrinsics.checkNotNullParameter(u2Var, "triggerEvent");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, r, (BrazeLogger.Priority) null, (Throwable) null, new c(u2Var), 6, (Object) null);
        z2 z2VarC = c(u2Var);
        if (z2VarC != null) {
            b(u2Var, z2VarC);
            return;
        }
        String strD = u2Var.d();
        if (strD != null) {
            int iHashCode = strD.hashCode();
            if (iHashCode != 3417674) {
                if (iHashCode != 717572172) {
                    if (iHashCode != 1743324417 || !strD.equals("purchase")) {
                        return;
                    }
                } else if (!strD.equals("custom_event")) {
                    return;
                }
            } else if (!strD.equals("open")) {
                return;
            }
            BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, new d(u2Var), 3, (Object) null);
            i2 i2Var = this.d;
            String strD2 = u2Var.d();
            Intrinsics.checkNotNullExpressionValue(strD2, "triggerEvent.triggerEventType");
            i2Var.a(new NoMatchingTriggerEvent(strD2), NoMatchingTriggerEvent.class);
        }
    }

    public final z2 c(u2 u2Var) {
        Intrinsics.checkNotNullParameter(u2Var, TextModalViewModel.CODE_POINT_EVENT);
        ReentrantLock reentrantLock = this.n;
        reentrantLock.lock();
        try {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ArrayList arrayList = new ArrayList();
            int i2 = Integer.MIN_VALUE;
            for (z2 z2Var : this.k.values()) {
                if (z2Var.b(u2Var) && d().b(z2Var) && p.a(u2Var, z2Var, c(), this.e)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, (BrazeLogger.Priority) null, (Throwable) null, new e(z2Var), 6, (Object) null);
                    int iJ = z2Var.n().j();
                    if (iJ > i2) {
                        objectRef.element = z2Var;
                        i2 = iJ;
                    }
                    arrayList.add(z2Var);
                }
            }
            Object obj = objectRef.element;
            if (obj == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, (BrazeLogger.Priority) null, (Throwable) null, new f(u2Var), 6, (Object) null);
                reentrantLock.unlock();
                return null;
            }
            arrayList.remove(obj);
            ((z2) objectRef.element).a(new o6(arrayList));
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, (BrazeLogger.Priority) null, (Throwable) null, new g(u2Var, objectRef), 6, (Object) null);
            z2 z2Var2 = (z2) objectRef.element;
            reentrantLock.unlock();
            return z2Var2;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(z2 z2Var) {
        Intrinsics.checkNotNullParameter(z2Var, "action");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, (BrazeLogger.Priority) null, (Throwable) null, new j(z2Var), 6, (Object) null);
        a(this.l);
        this.l = 0L;
        d().c(z2Var);
    }

    @Override // bo.app.v2
    public void a(long j2) {
        this.l = this.m;
        this.m = j2;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new h(j2), 3, (Object) null);
    }

    @Override // bo.app.x2
    public void a(List list) {
        Intrinsics.checkNotNullParameter(list, "triggeredActions");
        d6 d6Var = new d6();
        ReentrantLock reentrantLock = this.n;
        reentrantLock.lock();
        try {
            this.k.clear();
            SharedPreferences.Editor editorClear = this.f.edit().clear();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, (BrazeLogger.Priority) null, (Throwable) null, new k(list), 6, (Object) null);
            Iterator it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                z2 z2Var = (z2) it.next();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, (BrazeLogger.Priority) null, (Throwable) null, new l(z2Var), 6, (Object) null);
                this.k.put(z2Var.getId(), z2Var);
                editorClear.putString(z2Var.getId(), String.valueOf(z2Var.forJsonPut()));
                if (z2Var.b(d6Var)) {
                    z = true;
                }
            }
            editorClear.apply();
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            d().a(list);
            this.g.a(list);
            if (z) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, BrazeLogger.Priority.I, (Throwable) null, m.b, 4, (Object) null);
                a(d6Var);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, (BrazeLogger.Priority) null, (Throwable) null, n.b, 6, (Object) null);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void b() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            if (this.i.get() > 0) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, r, (BrazeLogger.Priority) null, (Throwable) null, b.b, 6, (Object) null);
            while (!this.j.isEmpty()) {
                u2 u2Var = (u2) this.j.poll();
                if (u2Var != null) {
                    Intrinsics.checkNotNullExpressionValue(u2Var, "poll()");
                    b(u2Var);
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(u2 u2Var, z2 z2Var) {
        Intrinsics.checkNotNullParameter(u2Var, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(z2Var, "action");
        z2Var.a(this.g.a(z2Var));
        q2 q2VarN = z2Var.n();
        long jE = q2VarN.k() != -1 ? u2Var.e() + ((long) q2VarN.k()) : -1L;
        long millis = TimeUnit.SECONDS.toMillis(q2VarN.o());
        BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(millis), (CoroutineContext) null, new i(z2Var, this, u2Var, jE, millis, null), 2, (Object) null);
    }

    @Override // bo.app.v2
    public void a(u2 u2Var) {
        Intrinsics.checkNotNullParameter(u2Var, "triggerEvent");
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            this.j.add(u2Var);
            if (this.i.get() == 0) {
                b();
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // bo.app.v2
    public void a(u2 u2Var, z2 z2Var) {
        Intrinsics.checkNotNullParameter(u2Var, "triggerEvent");
        Intrinsics.checkNotNullParameter(z2Var, "failedAction");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        String str = r;
        BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, new r(z2Var), 6, (Object) null);
        o6 o6VarC = z2Var.c();
        if (o6VarC == null) {
            BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, s.b, 6, (Object) null);
            return;
        }
        z2 z2VarA = o6VarC.a();
        if (z2VarA == null) {
            BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, t.b, 6, (Object) null);
            return;
        }
        z2VarA.a(o6VarC);
        z2VarA.a(this.g.a(z2VarA));
        long jE = u2Var.e();
        q2 q2VarN = z2VarA.n();
        long jK = q2VarN.k();
        long millis = TimeUnit.SECONDS.toMillis(q2VarN.o());
        long j2 = jK != -1 ? jK + jE : jE + millis + q;
        if (j2 < DateTimeUtils.nowInMilliseconds()) {
            BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, new u(z2VarA), 6, (Object) null);
            a(u2Var, z2VarA);
        } else {
            long jMax = Math.max(0L, (millis + jE) - DateTimeUtils.nowInMilliseconds());
            BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, new v(z2VarA, jMax), 6, (Object) null);
            BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(jMax), (CoroutineContext) null, new w(z2VarA, this, u2Var, j2, null), 2, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(n6 n6Var, i6 i6Var) {
        Intrinsics.checkNotNullParameter(n6Var, "this$0");
        Intrinsics.checkNotNullParameter(i6Var, "it");
        n6Var.i.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(n6 n6Var, h6 h6Var) {
        Intrinsics.checkNotNullParameter(n6Var, "this$0");
        Intrinsics.checkNotNullParameter(h6Var, "it");
        n6Var.i.decrementAndGet();
        n6Var.b();
    }
}
