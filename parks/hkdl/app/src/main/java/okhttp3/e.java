package okhttp3;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import okio.g;
import p001nb.NetworkHeaders;
import p001nb.NetworkRequest;
import p001nb.NetworkResponse;
import p001nb.p;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0082@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\f*\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnb/o;", "Lokhttp3/Request;", "h", "(Lnb/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnb/p;", "Lokio/g;", "d", "(Lnb/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/Response;", "Lnb/q;", "g", "(Lokhttp3/Response;)Lnb/q;", "Lnb/n;", "Lokhttp3/Headers;", "e", "(Lnb/n;)Lokhttp3/Headers;", "f", "(Lokhttp3/Headers;)Lnb/n;", "coil-network-okhttp"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\ncoil3/network/okhttp/internal/UtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class e {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.okhttp.internal.UtilsKt", f = "utils.kt", i = {0, 0}, l = {39}, m = "readByteString", n = {"$this$readByteString", "buffer"}, s = {"L$0", "L$1"})
    static final class a extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int m;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.m |= Integer.MIN_VALUE;
            return e.d(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.okhttp.internal.UtilsKt", f = "utils.kt", i = {0, 0}, l = {32}, m = "toRequest", n = {"$this$toRequest", "request"}, s = {"L$0", "L$1"})
    static final class b extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        /* synthetic */ Object n;
        int o;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.o |= Integer.MIN_VALUE;
            return e.h(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(p pVar, Continuation<? super g> continuation) {
        a aVar;
        okio.e eVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.m = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.m;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            okio.e eVar2 = new okio.e();
            aVar.j = SpillingKt.nullOutSpilledVariable(pVar);
            aVar.k = eVar2;
            aVar.m = 1;
            if (pVar.c(eVar2, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            eVar = eVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = (okio.e) aVar.k;
            ResultKt.throwOnFailure(obj);
        }
        return eVar.g0();
    }

    private static final Headers e(NetworkHeaders networkHeaders) {
        Headers.Builder builder = new Headers.Builder();
        for (Map.Entry<String, List<String>> entry : networkHeaders.b().entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                builder.addUnsafeNonAscii(key, it.next());
            }
        }
        return builder.build();
    }

    private static final NetworkHeaders f(Headers headers) {
        NetworkHeaders.a aVar = new NetworkHeaders.a();
        Iterator it = headers.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            aVar.a((String) pair.component1(), (String) pair.component2());
        }
        return aVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkResponse g(Response response) {
        BufferedSource bufferedSourceSource;
        int iCode = response.code();
        long jSentRequestAtMillis = response.sentRequestAtMillis();
        long jReceivedResponseAtMillis = response.receivedResponseAtMillis();
        NetworkHeaders networkHeadersF = f(response.headers());
        ResponseBody responseBodyBody = response.body();
        return new NetworkResponse(iCode, jSentRequestAtMillis, jReceivedResponseAtMillis, networkHeadersF, (responseBodyBody == null || (bufferedSourceSource = responseBodyBody.source()) == null) ? null : p001nb.BufferedSource.a(bufferedSourceSource), response);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(NetworkRequest networkRequest, Continuation<? super Request> continuation) {
        b bVar;
        Request.Builder builder;
        String str;
        Request.Builder builder2;
        Request.Builder builder3;
        NetworkRequest networkRequest2;
        String str2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.o = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.o;
        RequestBody requestBodyCreate$default = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            builder = new Request.Builder();
            builder.url(networkRequest.getUrl());
            String method = networkRequest.getMethod();
            p body = networkRequest.getBody();
            if (body != null) {
                bVar.j = networkRequest;
                bVar.k = builder;
                bVar.l = builder;
                bVar.m = method;
                bVar.o = 1;
                Object objD = d(body, bVar);
                if (objD == coroutine_suspended) {
                    return coroutine_suspended;
                }
                builder3 = builder;
                obj = objD;
                networkRequest2 = networkRequest;
                str2 = method;
                builder2 = builder3;
            } else {
                str = method;
                builder2 = builder;
            }
            String str3 = str;
            networkRequest2 = networkRequest;
            str2 = str3;
            builder3 = builder;
            builder3.method(str2, requestBodyCreate$default);
            builder2.headers(e(networkRequest2.getHeaders()));
            return OkHttp3Instrumentation.build(builder2);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str2 = (String) bVar.m;
        builder3 = (Request.Builder) bVar.l;
        builder2 = (Request.Builder) bVar.k;
        networkRequest2 = (NetworkRequest) bVar.j;
        ResultKt.throwOnFailure(obj);
        g gVar = (g) obj;
        if (gVar != null) {
            requestBodyCreate$default = RequestBody.Companion.create$default(RequestBody.Companion, gVar, (MediaType) null, 1, (Object) null);
        } else {
            NetworkRequest networkRequest3 = networkRequest2;
            str = str2;
            networkRequest = networkRequest3;
            builder = builder3;
            String str4 = str;
            networkRequest2 = networkRequest;
            str2 = str4;
            builder3 = builder;
        }
        builder3.method(str2, requestBodyCreate$default);
        builder2.headers(e(networkRequest2.getHeaders()));
        return OkHttp3Instrumentation.build(builder2);
    }
}
