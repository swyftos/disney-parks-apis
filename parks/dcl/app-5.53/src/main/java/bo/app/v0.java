package bo.app;

import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class v0 {
    public static final a b = new a(null);
    private static final String c = BrazeLogger.getBrazeLogTag(v0.class);
    private Job a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String a(String str, String str2) {
            String strSubstring = str.substring(str2.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            return strSubstring;
        }
    }

    static final class b extends ContinuationImpl {
        Object b;
        Object c;
        Object d;
        Object e;
        Object f;
        Object g;
        /* synthetic */ Object h;
        int j;

        b(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.h = obj;
            this.j |= Integer.MIN_VALUE;
            return v0.this.a(null, null, null, this);
        }
    }

    static final class c extends Lambda implements Function0 {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Waiting to consume new line";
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
            return "Received new line: '" + this.b + '\'';
        }
    }

    static final class e extends Lambda implements Function0 {
        final /* synthetic */ Ref.ObjectRef b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Ref.ObjectRef objectRef) {
            super(0);
            this.b = objectRef;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Recorded event type: " + ((String) this.b.element);
        }
    }

    static final class f extends Lambda implements Function0 {
        final /* synthetic */ Ref.ObjectRef b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Ref.ObjectRef objectRef) {
            super(0);
            this.b = objectRef;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Recorded data type: " + ((String) this.b.element);
        }
    }

    static final class g extends Lambda implements Function0 {
        final /* synthetic */ Ref.ObjectRef b;
        final /* synthetic */ Ref.ObjectRef c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
            super(0);
            this.b = objectRef;
            this.c = objectRef2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Handling full event on blank line. lastEventType: '" + ((String) this.b.element) + "' \ndata: '" + ((String) this.c.element) + '\'';
        }
    }

    static final class h extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Got un-actionable stream line:\n" + this.b;
        }
    }

    static final class i extends Lambda implements Function0 {
        i() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Got call to endStream(). Stream job: " + v0.this.a;
        }
    }

    static final class j extends ContinuationImpl {
        Object b;
        /* synthetic */ Object c;
        int e;

        j(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return v0.this.a((Continuation) this);
        }
    }

    static final class k extends Lambda implements Function0 {
        k() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Got call to endStreamAndJoin(). Stream job: " + v0.this.a;
        }
    }

    static final class l extends Lambda implements Function0 {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str, String str2) {
            super(0);
            this.b = str;
            this.c = str2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Got event '" + this.b + "' and data: '" + this.c + '\'';
        }
    }

    static final class m extends Lambda implements Function0 {
        final /* synthetic */ JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(JSONObject jSONObject) {
            super(0);
            this.b = jSONObject;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Parsed dust message json to:\n" + JsonUtils.getPrettyPrintedString(this.b);
        }
    }

    static final class n extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to parse data line:\n" + this.b;
        }
    }

    static final class o extends Lambda implements Function0 {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(String str, String str2) {
            super(0);
            this.b = str;
            this.c = str2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not handling event: '" + this.b + "' and data: '" + this.c + '\'';
        }
    }

    static final class p extends SuspendLambda implements Function2 {
        int b;
        private /* synthetic */ Object c;
        final /* synthetic */ BufferedReader d;

        static final class a extends SuspendLambda implements Function2 {
            int b;
            private /* synthetic */ Object c;
            final /* synthetic */ BufferedReader d;
            final /* synthetic */ ProducerScope e;

            /* JADX INFO: renamed from: bo.app.v0$p$a$a, reason: collision with other inner class name */
            static final class C0030a extends Lambda implements Function0 {
                public static final C0030a b = new C0030a();

                C0030a() {
                    super(0);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Caught unexpected exception in stream producer";
                }
            }

            static final class b extends Lambda implements Function0 {
                final /* synthetic */ Exception b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(Exception exc) {
                    super(0);
                    this.b = exc;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Stream producer job cancelled " + this.b;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(BufferedReader bufferedReader, ProducerScope producerScope, Continuation continuation) {
                super(2, continuation);
                this.d = bufferedReader;
                this.e = producerScope;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation create(Object obj, Continuation continuation) {
                a aVar = new a(this.d, this.e, continuation);
                aVar.c = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:25:0x0049  */
            /* JADX WARN: Code duplicated, block: B:26:0x0057  */
            public final Object invokeSuspend(Object obj) {
                Exception exc;
                CoroutineScope coroutineScope;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.b;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.c;
                    try {
                        String line = this.d.readLine();
                        if (line == null) {
                            return Unit.INSTANCE;
                        }
                        ProducerScope producerScope = this.e;
                        this.c = coroutineScope2;
                        this.b = 1;
                        if (producerScope.send(line, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e) {
                        exc = e;
                        coroutineScope = coroutineScope2;
                        if (CoroutineScopeKt.isActive(coroutineScope)) {
                            BrazeLogger.INSTANCE.brazelog(v0.c, BrazeLogger.Priority.E, exc, C0030a.b);
                        } else {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, new b(exc), 6, (Object) null);
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    coroutineScope = (CoroutineScope) this.c;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Exception e2) {
                        exc = e2;
                        if (CoroutineScopeKt.isActive(coroutineScope)) {
                            BrazeLogger.INSTANCE.brazelog(v0.c, BrazeLogger.Priority.E, exc, C0030a.b);
                        } else {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, new b(exc), 6, (Object) null);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(BufferedReader bufferedReader, Continuation continuation) {
            super(2, continuation);
            this.d = bufferedReader;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ProducerScope producerScope, Continuation continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            p pVar = new p(this.d, continuation);
            pVar.c = obj;
            return pVar;
        }

        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                producerScope = (ProducerScope) this.c;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                producerScope = (ProducerScope) this.c;
                ResultKt.throwOnFailure(obj);
            }
            while (CoroutineScopeKt.isActive(producerScope)) {
                CoroutineDispatcher io = Dispatchers.getIO();
                a aVar = new a(this.d, producerScope, null);
                this.c = producerScope;
                this.b = 1;
                if (BuildersKt.withContext(io, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    static final class q extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Got call to startStream() for url " + this.b;
        }
    }

    static final class r extends Lambda implements Function0 {
        r() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not restarting stream since " + v0.this.a + " is still active.";
        }
    }

    static final class s extends SuspendLambda implements Function2 {
        int b;

        s(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return v0.this.new s(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                v0 v0Var = v0.this;
                this.b = 1;
                if (v0Var.a((Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    static final class t extends SuspendLambda implements Function2 {
        Object b;
        Object c;
        int d;
        private /* synthetic */ Object e;
        final /* synthetic */ Function1 g;
        final /* synthetic */ String h;

        static final class a extends Lambda implements Function0 {
            final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str) {
                super(0);
                this.b = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Starting DUST stream to " + this.b;
            }
        }

        @Instrumented
        static final class b extends SuspendLambda implements Function2 {
            int b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str, Continuation continuation) {
                super(2, continuation);
                this.c = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation create(Object obj, Continuation continuation) {
                return new b(this.c, continuation);
            }

            public final Object invokeSuspend(Object obj) throws IOException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.b != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL(this.c).openConnection());
                uRLConnectionOpenConnection.setRequestProperty("Accept", "text/event-stream");
                uRLConnectionOpenConnection.setDoInput(true);
                uRLConnectionOpenConnection.connect();
                return uRLConnectionOpenConnection;
            }
        }

        static final class c extends Lambda implements Function0 {
            final /* synthetic */ Ref.ObjectRef b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Ref.ObjectRef objectRef) {
                super(0);
                this.b = objectRef;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "DUST stream response code " + ((HttpURLConnection) this.b.element).getResponseCode();
            }
        }

        static final class d extends Lambda implements Function0 {
            public static final d b = new d();

            d() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Stream job coroutine no longer active";
            }
        }

        static final class e extends Lambda implements Function0 {
            public static final e b = new e();

            e() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Caught unexpected exception listening to DUST stream";
            }
        }

        static final class f extends Lambda implements Function0 {
            public static final f b = new f();

            f() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Stream connection job cancelled";
            }
        }

        static final class g extends Lambda implements Function0 {
            public static final g b = new g();

            g() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Closing stream connection data";
            }
        }

        static final class h extends Lambda implements Function0 {
            public static final h b = new h();

            h() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Stream job finished";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(Function1 function1, String str, Continuation continuation) {
            super(2, continuation);
            this.g = function1;
            this.h = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            t tVar = v0.this.new t(this.g, this.h, continuation);
            tVar.e = obj;
            return tVar;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:48:0x0110 A[Catch: all -> 0x001f, TryCatch #7 {all -> 0x001f, blocks: (B:7:0x001a, B:31:0x00d7, B:46:0x010a, B:48:0x0110, B:49:0x011e), top: B:60:0x001a }] */
        /* JADX WARN: Code duplicated, block: B:49:0x011e A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #7 {all -> 0x001f, blocks: (B:7:0x001a, B:31:0x00d7, B:46:0x010a, B:48:0x0110, B:49:0x011e), top: B:60:0x001a }] */
        /* JADX WARN: Code duplicated, block: B:52:0x0142 A[PHI: r0
  0x0142: PHI (r0v12 java.net.HttpURLConnection) = (r0v10 java.net.HttpURLConnection), (r0v15 java.net.HttpURLConnection) binds: [B:51:0x0140, B:33:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:58:0x016d  */
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Object objWithContext;
            CoroutineScope coroutineScope2;
            Ref.ObjectRef objectRef3;
            ReceiveChannel receiveChannelA;
            v0 v0Var;
            Function1 function1;
            CoroutineScope coroutineScope3;
            HttpURLConnection httpURLConnection;
            HttpURLConnection httpURLConnection2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.d;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.e;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, new a(this.h), 6, (Object) null);
                objectRef = new Ref.ObjectRef();
                try {
                    CoroutineDispatcher io = Dispatchers.getIO();
                    b bVar = new b(this.h, null);
                    this.e = coroutineScope;
                    this.b = objectRef;
                    this.c = objectRef;
                    this.d = 1;
                    objWithContext = BuildersKt.withContext(io, bVar, this);
                    if (objWithContext != coroutine_suspended) {
                        coroutineScope2 = coroutineScope;
                        objectRef3 = objectRef;
                        Intrinsics.checkNotNull(objWithContext, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        objectRef3.element = (HttpURLConnection) objWithContext;
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, new c(objectRef), 6, (Object) null);
                        v0 v0Var2 = v0.this;
                        InputStream inputStream = ((HttpURLConnection) objectRef.element).getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "conn.inputStream");
                        receiveChannelA = v0Var2.a(coroutineScope2, new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192));
                        v0Var = v0.this;
                        function1 = this.g;
                        this.e = coroutineScope2;
                        this.b = objectRef;
                        this.c = null;
                        this.d = 2;
                        if (v0Var.a(coroutineScope2, receiveChannelA, function1, this) != coroutine_suspended) {
                            objectRef2 = objectRef;
                            coroutineScope3 = coroutineScope2;
                            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                            BrazeLogger.brazelog$default(brazeLogger, v0.c, (BrazeLogger.Priority) null, (Throwable) null, d.b, 6, (Object) null);
                            BrazeLogger.brazelog$default(brazeLogger, v0.c, (BrazeLogger.Priority) null, (Throwable) null, g.b, 6, (Object) null);
                            httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e2) {
                    e = e2;
                    objectRef2 = objectRef;
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        BrazeLogger.INSTANCE.brazelog(v0.c, BrazeLogger.Priority.E, e, e.b);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, f.b, 6, (Object) null);
                    }
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, g.b, 6, (Object) null);
                    httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, h.b, 6, (Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, g.b, 6, (Object) null);
                    httpURLConnection = (HttpURLConnection) objectRef.element;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            }
            if (i == 1) {
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) this.c;
                Ref.ObjectRef objectRef5 = (Ref.ObjectRef) this.b;
                coroutineScope = (CoroutineScope) this.e;
                try {
                    ResultKt.throwOnFailure(obj);
                    coroutineScope2 = coroutineScope;
                    objectRef3 = objectRef4;
                    objectRef = objectRef5;
                    objWithContext = obj;
                    try {
                        Intrinsics.checkNotNull(objWithContext, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        objectRef3.element = (HttpURLConnection) objWithContext;
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, new c(objectRef), 6, (Object) null);
                        v0 v0Var3 = v0.this;
                        InputStream inputStream2 = ((HttpURLConnection) objectRef.element).getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream2, "conn.inputStream");
                        receiveChannelA = v0Var3.a(coroutineScope2, new BufferedReader(new InputStreamReader(inputStream2, Charsets.UTF_8), 8192));
                        v0Var = v0.this;
                        function1 = this.g;
                        this.e = coroutineScope2;
                        this.b = objectRef;
                        this.c = null;
                        this.d = 2;
                        if (v0Var.a(coroutineScope2, receiveChannelA, function1, this) != coroutine_suspended) {
                            objectRef2 = objectRef;
                            coroutineScope3 = coroutineScope2;
                            BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
                            BrazeLogger.brazelog$default(brazeLogger2, v0.c, (BrazeLogger.Priority) null, (Throwable) null, d.b, 6, (Object) null);
                            BrazeLogger.brazelog$default(brazeLogger2, v0.c, (BrazeLogger.Priority) null, (Throwable) null, g.b, 6, (Object) null);
                            httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                        }
                        return coroutine_suspended;
                    } catch (Exception e3) {
                        e = e3;
                        objectRef2 = objectRef;
                        coroutineScope = coroutineScope2;
                        if (CoroutineScopeKt.isActive(coroutineScope)) {
                            BrazeLogger.INSTANCE.brazelog(v0.c, BrazeLogger.Priority.E, e, e.b);
                        } else {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, f.b, 6, (Object) null);
                        }
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, g.b, 6, (Object) null);
                        httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objectRef5 = objectRef;
                        objectRef = objectRef5;
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, g.b, 6, (Object) null);
                        httpURLConnection = (HttpURLConnection) objectRef.element;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    objectRef2 = objectRef5;
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        BrazeLogger.INSTANCE.brazelog(v0.c, BrazeLogger.Priority.E, e, e.b);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, f.b, 6, (Object) null);
                    }
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, g.b, 6, (Object) null);
                    httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, h.b, 6, (Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    objectRef = objectRef5;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, g.b, 6, (Object) null);
                    httpURLConnection = (HttpURLConnection) objectRef.element;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) this.b;
                coroutineScope3 = (CoroutineScope) this.e;
                try {
                    try {
                        ResultKt.throwOnFailure(obj);
                        BrazeLogger brazeLogger3 = BrazeLogger.INSTANCE;
                        BrazeLogger.brazelog$default(brazeLogger3, v0.c, (BrazeLogger.Priority) null, (Throwable) null, d.b, 6, (Object) null);
                        BrazeLogger.brazelog$default(brazeLogger3, v0.c, (BrazeLogger.Priority) null, (Throwable) null, g.b, 6, (Object) null);
                        httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Exception e5) {
                        e = e5;
                        coroutineScope = coroutineScope3;
                        if (CoroutineScopeKt.isActive(coroutineScope)) {
                            BrazeLogger.INSTANCE.brazelog(v0.c, BrazeLogger.Priority.E, e, e.b);
                        } else {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, f.b, 6, (Object) null);
                        }
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, g.b, 6, (Object) null);
                        httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    objectRef = objectRef2;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, g.b, 6, (Object) null);
                    httpURLConnection = (HttpURLConnection) objectRef.element;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, v0.c, (BrazeLogger.Priority) null, (Throwable) null, h.b, 6, (Object) null);
            return Unit.INSTANCE;
        }
    }

    static final class u extends Lambda implements Function0 {
        u() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Started stream job " + v0.this.a;
        }
    }

    public final void b() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new i(), 3, (Object) null);
        Job job = this.a;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.a = null;
    }

    public final void a(String str, Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(function1, "ingestor");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, new q(str), 3, (Object) null);
        if (z && this.a != null) {
            BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, new r(), 3, (Object) null);
            return;
        }
        BuildersKt.runBlocking$default((CoroutineContext) null, new s(null), 1, (Object) null);
        this.a = BuildersKt.launch$default(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (CoroutineStart) null, new t(function1, str, null), 3, (Object) null);
        BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, new u(), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x007a  */
    /* JADX WARN: Code duplicated, block: B:19:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x009f  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:27:0x010e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0114  */
    /* JADX WARN: Code duplicated, block: B:30:0x0132  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x009f -> B:21:0x00a5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(kotlinx.coroutines.CoroutineScope r20, kotlinx.coroutines.channels.ReceiveChannel r21, kotlin.jvm.functions.Function1 r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bo.app.v0.a(kotlinx.coroutines.CoroutineScope, kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReceiveChannel a(CoroutineScope coroutineScope, BufferedReader bufferedReader) {
        return ProduceKt.produce$default(coroutineScope, (CoroutineContext) null, 0, new p(bufferedReader, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(50, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation continuation) {
        j jVar;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.e = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object obj = jVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.e;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, c, (BrazeLogger.Priority) null, (Throwable) null, new k(), 6, (Object) null);
            Job job = this.a;
            if (job != null) {
                jVar.b = this;
                jVar.e = 1;
                if (JobKt.cancelAndJoin(job, jVar) != coroutine_suspended) {
                    jVar.b = this;
                    jVar.e = 2;
                }
                return coroutine_suspended;
            }
            this.a = null;
            return Unit.INSTANCE;
        }
        if (i3 == 1) {
            this = (v0) jVar.b;
            ResultKt.throwOnFailure(obj);
            jVar.b = this;
            jVar.e = 2;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (v0) jVar.b;
            ResultKt.throwOnFailure(obj);
        }
        this.a = null;
        return Unit.INSTANCE;
    }

    private final void a(String str, String str2, Function1 function1) {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        String str3 = c;
        BrazeLogger.brazelog$default(brazeLogger, str3, (BrazeLogger.Priority) null, (Throwable) null, new l(str, str2), 6, (Object) null);
        if (Intrinsics.areEqual(str, "msg")) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                BrazeLogger.brazelog$default(brazeLogger, str3, (BrazeLogger.Priority) null, (Throwable) null, new m(jSONObject), 6, (Object) null);
                function1.invoke(g2.a.a(jSONObject));
                return;
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(c, BrazeLogger.Priority.E, e2, new n(str2));
                return;
            }
        }
        BrazeLogger.brazelog$default(brazeLogger, str3, (BrazeLogger.Priority) null, (Throwable) null, new o(str, str2), 6, (Object) null);
    }
}
