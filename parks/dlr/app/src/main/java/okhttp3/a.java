package okhttp3;

import apptentive.com.android.feedback.Apptentive;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002ub.NetworkRequest;
import p002ub.NetworkResponse;
import p002ub.i;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JQ\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u000721\u0010\u0010\u001a-\b\u0001\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\tH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001f"}, d2 = {"Lxb/a;", "Lub/i;", "Lokhttp3/Call$Factory;", "callFactory", "c", "(Lokhttp3/Call$Factory;)Lokhttp3/Call$Factory;", "T", "Lub/o;", "request", "Lkotlin/Function2;", "Lub/q;", "Lkotlin/ParameterName;", "name", "response", "Lkotlin/coroutines/Continuation;", "", "block", "e", "(Lokhttp3/Call$Factory;Lub/o;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lokhttp3/Call$Factory;", "coil-network-okhttp"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@JvmInline
@Instrumented
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Call.Factory callFactory;

    /* JADX INFO: renamed from: xb.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.network.okhttp.internal.CallFactoryNetworkClient", f = "utils.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, 1, 1, 1, 2, 2, 2, 2, 2}, l = {24, 24, 25}, m = "executeRequest-impl", n = {"arg0", "request", "block", "arg0", "request", "block", "arg0", "request", "block", "response", "$i$a$-use-CallFactoryNetworkClient$executeRequest$2"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4", "I$0"})
    static final class C0105a<T> extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        int t;
        /* synthetic */ Object u;
        int v;

        C0105a(Continuation<? super C0105a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.u = obj;
            this.v |= Integer.MIN_VALUE;
            return a.e(null, null, null, this);
        }
    }

    private /* synthetic */ a(Call.Factory factory) {
        this.callFactory = factory;
    }

    public static final /* synthetic */ a b(Call.Factory factory) {
        return new a(factory);
    }

    @NotNull
    public static Call.Factory c(@NotNull Call.Factory factory) {
        return factory;
    }

    public static boolean d(Call.Factory factory, Object obj) {
        return (obj instanceof a) && Intrinsics.areEqual(factory, ((a) obj).getCallFactory());
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static <T> Object e(Call.Factory factory, @NotNull NetworkRequest networkRequest, @NotNull Function2<? super NetworkResponse, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        C0105a c0105a;
        Call.Factory factory2;
        Function2<? super NetworkResponse, ? super Continuation<? super T>, ? extends Object> function3;
        Call.Factory factory3;
        Closeable closeable;
        Closeable closeable2;
        Object objInvoke;
        if (continuation instanceof C0105a) {
            c0105a = (C0105a) continuation;
            int i = c0105a.v;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0105a.v = i - Integer.MIN_VALUE;
            } else {
                c0105a = new C0105a(continuation);
            }
        } else {
            c0105a = new C0105a(continuation);
        }
        Object objH = c0105a.u;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0105a.v;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objH);
            c0105a.o = SpillingKt.nullOutSpilledVariable(factory);
            c0105a.p = SpillingKt.nullOutSpilledVariable(networkRequest);
            c0105a.q = function2;
            c0105a.r = factory;
            c0105a.v = 1;
            objH = e.h(networkRequest, c0105a);
            if (objH != coroutine_suspended) {
                factory2 = factory;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable2 = (Closeable) c0105a.r;
                try {
                    ResultKt.throwOnFailure(objH);
                    CloseableKt.closeFinally(closeable2, (Throwable) null);
                    return objH;
                } catch (Throwable th) {
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(closeable2, th);
                        throw th2;
                    }
                }
            }
            function3 = (Function2) c0105a.q;
            networkRequest = (NetworkRequest) c0105a.p;
            factory3 = (Call.Factory) c0105a.o;
            ResultKt.throwOnFailure(objH);
            closeable = (Closeable) objH;
            try {
                Response response = (Response) closeable;
                NetworkResponse networkResponseG = e.g(response);
                c0105a.o = SpillingKt.nullOutSpilledVariable(factory3);
                c0105a.p = SpillingKt.nullOutSpilledVariable(networkRequest);
                c0105a.q = SpillingKt.nullOutSpilledVariable(function3);
                c0105a.r = closeable;
                c0105a.s = SpillingKt.nullOutSpilledVariable(response);
                c0105a.t = 0;
                c0105a.v = 3;
                objInvoke = function3.invoke(networkResponseG, c0105a);
                if (objInvoke != coroutine_suspended) {
                    objH = objInvoke;
                    closeable2 = closeable;
                    CloseableKt.closeFinally(closeable2, (Throwable) null);
                    return objH;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                closeable2 = closeable;
                throw th;
            }
        }
        factory = (Call.Factory) c0105a.r;
        function2 = (Function2) c0105a.q;
        networkRequest = (NetworkRequest) c0105a.p;
        factory2 = (Call.Factory) c0105a.o;
        ResultKt.throwOnFailure(objH);
        Request request = (Request) objH;
        Call callNewCall = !(factory instanceof OkHttpClient) ? factory.newCall(request) : OkHttp3Instrumentation.newCall((OkHttpClient) factory, request);
        c0105a.o = SpillingKt.nullOutSpilledVariable(factory2);
        c0105a.p = SpillingKt.nullOutSpilledVariable(networkRequest);
        c0105a.q = function2;
        c0105a.r = null;
        c0105a.v = 2;
        objH = Call.a(callNewCall, c0105a);
        if (objH != coroutine_suspended) {
            function3 = function2;
            factory3 = factory2;
            closeable = (Closeable) objH;
            Response response2 = (Response) closeable;
            NetworkResponse networkResponseG2 = e.g(response2);
            c0105a.o = SpillingKt.nullOutSpilledVariable(factory3);
            c0105a.p = SpillingKt.nullOutSpilledVariable(networkRequest);
            c0105a.q = SpillingKt.nullOutSpilledVariable(function3);
            c0105a.r = closeable;
            c0105a.s = SpillingKt.nullOutSpilledVariable(response2);
            c0105a.t = 0;
            c0105a.v = 3;
            objInvoke = function3.invoke(networkResponseG2, c0105a);
            if (objInvoke != coroutine_suspended) {
                objH = objInvoke;
                closeable2 = closeable;
                CloseableKt.closeFinally(closeable2, (Throwable) null);
                return objH;
            }
        }
        return coroutine_suspended;
    }

    public static int f(Call.Factory factory) {
        return factory.hashCode();
    }

    public static String g(Call.Factory factory) {
        return "CallFactoryNetworkClient(callFactory=" + factory + ')';
    }

    @Override // p002ub.i
    @Nullable
    public <T> Object a(@NotNull NetworkRequest networkRequest, @NotNull Function2<? super NetworkResponse, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return e(this.callFactory, networkRequest, function2, continuation);
    }

    public boolean equals(Object other) {
        return d(this.callFactory, other);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ Call.Factory getCallFactory() {
        return this.callFactory;
    }

    public int hashCode() {
        return f(this.callFactory);
    }

    public String toString() {
        return g(this.callFactory);
    }
}
