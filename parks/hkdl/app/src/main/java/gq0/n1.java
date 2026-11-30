package gq0;

import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.InMobileNetworkException;
import com.inmobile.InvalidResponseException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.mime.MimeTypes;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/inmobile/sse/networking/NetworkRequestService;", "", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lkotlinx/coroutines/p0;)V", "", "serverUrl", "", "data", "sendBytes", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/OkHttpClient;", "getClient$sse_stNormalRelease", "()Lokhttp3/OkHttpClient;", "setClient$sse_stNormalRelease", "(Lokhttp3/OkHttpClient;)V", "Lokhttp3/Headers;", "headers", "Lokhttp3/Headers;", "Lkotlinx/coroutines/p0;", "getScope", "()Lkotlinx/coroutines/p0;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class n1 {
    public static final a d;
    public static int e = 94;
    public static int f = 0;
    public static int g = 1;
    public static int h = 2;
    private final kotlinx.coroutines.p0 a;
    private final Headers b;
    private OkHttpClient c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/networking/NetworkRequestService$Companion;", "", "<init>", "()V", "", "REST_DEFAULT_CALL_TIMEOUT_SECONDS", "J", "REST_DEFAULT_CONNECT_TIMEOUT_SECONDS", "REST_DEFAULT_READ_TIMEOUT_SECONDS", "REST_DEFAULT_WRITE_TIMEOUT_SECONDS", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)[B"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.networking.NetworkRequestService$sendBytes$2", f = "NetworkRequestService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @Instrumented
    @SourceDebugExtension({"SMAP\nNetworkRequestService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkRequestService.kt\ncom/inmobile/sse/networking/NetworkRequestService$sendBytes$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super byte[]>, Object> {
        public int j;
        private /* synthetic */ Object k;
        public final /* synthetic */ byte[] m;
        public final /* synthetic */ String n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(byte[] bArr, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.m = bArr;
            this.n = str;
        }

        public static int k() {
            return 0;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 2;
        }

        public static int o() {
            return 58;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = n1.this.new b(this.m, this.n, continuation);
            int iO = o();
            int iM = (iO * (m() + iO)) % n();
            int iO2 = o();
            int iM2 = (iO2 * (m() + iO2)) % n();
            bVar.k = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super byte[]> continuation) {
            Object objL = l(p0Var, continuation);
            int iO = ((o() + m()) * o()) % n();
            k();
            return objL;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM21constructorimpl;
            byte[] bArrBytes;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            n1 n1Var = n1.this;
            byte[] bArr = this.m;
            String str = this.n;
            try {
                Result.Companion companion = Result.INSTANCE;
                MultipartBody.Builder builder = new MultipartBody.Builder(null, 1, null);
                builder.addPart(n1.b(n1Var), RequestBody.INSTANCE.create(bArr, MediaType.INSTANCE.parse(MimeTypes.OCTET_STREAM), 0, bArr.length));
                builder.setType(MultipartBody.FORM);
                MultipartBody multipartBodyBuild = builder.build();
                Request.Builder builder2 = new Request.Builder();
                builder2.url(str);
                builder2.post(multipartBodyBuild);
                Request requestBuild = OkHttp3Instrumentation.build(builder2);
                OkHttpClient okHttpClientE = n1Var.e();
                Response responseExecute = (okHttpClientE == null ? okHttpClientE.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClientE, requestBuild)).execute();
                try {
                    if (!responseExecute.getIsSuccessful()) {
                        int iCode = responseExecute.code();
                        ResponseBody responseBodyBody = responseExecute.body();
                        throw new InMobileNetworkException("SERVER_ERROR", "Invalid response from the server: Code " + iCode + ": " + (responseBodyBody != null ? responseBodyBody.string() : null));
                    }
                    ResponseBody responseBodyBody2 = responseExecute.body();
                    if (responseBodyBody2 != null && (bArrBytes = responseBodyBody2.bytes()) != null) {
                        if (bArrBytes.length == 0) {
                            bArrBytes = null;
                        }
                        if (bArrBytes != null) {
                            CloseableKt.closeFinally(responseExecute, null);
                            objM21constructorimpl = Result.m21constructorimpl(bArrBytes);
                            Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                            if (thM24exceptionOrNullimpl == null) {
                                int iO = o();
                                int iM = (iO * (m() + iO)) % n();
                                return objM21constructorimpl;
                            }
                            if (thM24exceptionOrNullimpl instanceof InMobileException) {
                                throw thM24exceptionOrNullimpl;
                            }
                            rrdmyaixwdidvtq.v0.b(thM24exceptionOrNullimpl);
                            throw new InMobileFailedException("TRANSPORT_ERROR", "Failed to communicate with the server: " + thM24exceptionOrNullimpl.getClass() + ": " + thM24exceptionOrNullimpl.getMessage());
                        }
                    }
                    throw new InvalidResponseException("Invalid response from the server, response body is null or empty", (String) null, 2, (DefaultConstructorMarker) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(responseExecute, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                Object objCreateFailure = ResultKt.createFailure(th3);
                int iO2 = o();
                int iM2 = (iO2 * (m() + iO2)) % n();
                objM21constructorimpl = Result.m21constructorimpl(objCreateFailure);
            }
        }

        public final Object l(kotlinx.coroutines.p0 p0Var, Continuation<? super byte[]> continuation) {
            b bVar = (b) create(p0Var, continuation);
            if (((o() + m()) * o()) % n() != k()) {
                int iO = ((o() + m()) * o()) % n();
                k();
            }
            return bVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        a aVar = new a(null);
        int iH = (h() + g) * h();
        int i = h;
        if (iH % i != f) {
            e = 56;
            f = 88;
        }
        d = aVar;
        int i2 = e;
        if ((i2 * (g + i2)) % i != 0) {
            e = 77;
            f = 31;
        }
    }

    public n1(kotlinx.coroutines.p0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = new Headers.Builder().add(HttpHeaders.CONTENT_DISPOSITION, "form-data; filename=\"file.txt\"; name=\"payload\"").build();
        Interceptor interceptor = new Interceptor() { // from class: gq0.m1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return n1.c(chain);
            }
        };
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.callTimeout(300L, timeUnit).connectTimeout(60L, timeUnit).readTimeout(300L, timeUnit).writeTimeout(300L, timeUnit).addInterceptor(interceptor);
        y0.a.a(builderAddInterceptor);
        this.c = builderAddInterceptor.build();
    }

    public static final /* synthetic */ Headers b(n1 n1Var) {
        int i = e;
        if ((i * (g + i)) % h != 0) {
            e = h();
            f = h();
        }
        int i2 = e;
        if ((i2 * (g() + i2)) % h != 0) {
            e = 30;
            f = 84;
        }
        return n1Var.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Response c(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        HttpUrl httpUrlBuild = chain.request().url().newBuilder().build();
        int iH = h();
        if ((iH * (g() + iH)) % h != 0) {
            e = h();
            f = 49;
        }
        int i = e;
        if ((i * (g() + i)) % h != 0) {
            e = 45;
            f = 77;
        }
        Request.Builder builderUrl = chain.request().newBuilder().url(httpUrlBuild);
        return chain.proceed(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl));
    }

    public static int f() {
        return 2;
    }

    public static int g() {
        return 1;
    }

    public static int h() {
        return 50;
    }

    public final Object d(String str, byte[] bArr, Continuation<? super byte[]> continuation) {
        int i = e;
        if (((g + i) * i) % h != f) {
            if (((h() + g) * h()) % f() != f) {
                e = 71;
                f = 31;
            }
            e = 31;
            f = h();
        }
        return kotlinx.coroutines.i.g(kotlinx.coroutines.g1.b(), new b(bArr, str, null), continuation);
    }

    public final OkHttpClient e() {
        OkHttpClient okHttpClient = this.c;
        int i = e;
        int iG = i * (g() + i);
        int i2 = h;
        if (iG % i2 != 0) {
            int i3 = e;
            if (((g + i3) * i3) % i2 != f) {
                e = 79;
                f = 90;
            }
            e = 82;
            f = 52;
        }
        return okHttpClient;
    }
}
