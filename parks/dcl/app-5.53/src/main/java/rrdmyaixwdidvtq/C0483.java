package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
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

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕΰϕΰϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/inmobile/sse/networking/NetworkRequestService;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "", "serverUrl", "", "data", "sendBytes", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/OkHttpClient;", "getClient$sse_stNormalRelease", "()Lokhttp3/OkHttpClient;", "setClient$sse_stNormalRelease", "(Lokhttp3/OkHttpClient;)V", "Lokhttp3/Headers;", "headers", "Lokhttp3/Headers;", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class C0483 {

    /* JADX INFO: renamed from: о043E043E043Eоо043E, reason: contains not printable characters */
    public static final C0484 f1972043E043E043E043E;

    /* JADX INFO: renamed from: ё045104510451ё04510451, reason: contains not printable characters */
    public static int f197304510451045104510451 = 2;

    /* JADX INFO: renamed from: ё0451ё0451ё04510451, reason: contains not printable characters */
    public static int f19740451045104510451 = 0;

    /* JADX INFO: renamed from: ёё04510451ё04510451, reason: contains not printable characters */
    public static int f19750451045104510451 = 1;

    /* JADX INFO: renamed from: ёёё0451ё04510451, reason: contains not printable characters */
    public static int f1976045104510451 = 94;

    /* JADX INFO: renamed from: о043Eоо043Eо043E, reason: contains not printable characters */
    private final Headers f1977043E043E043E;

    /* JADX INFO: renamed from: оо043Eо043Eо043E, reason: contains not printable characters */
    private OkHttpClient f1978043E043E043E;

    /* JADX INFO: renamed from: оооо043Eо043E, reason: contains not printable characters */
    private final CoroutineScope f1979043E043E;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕΰϕΰϕ$ϕΰϕΰϕΰϕ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/networking/NetworkRequestService$Companion;", "", "()V", "REST_DEFAULT_CALL_TIMEOUT_SECONDS", "", "REST_DEFAULT_CONNECT_TIMEOUT_SECONDS", "REST_DEFAULT_READ_TIMEOUT_SECONDS", "REST_DEFAULT_WRITE_TIMEOUT_SECONDS", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0484 {
        private C0484() {
        }

        public /* synthetic */ C0484(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕΰϕΰϕ$ϕϕΰΰϕΰϕ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.networking.NetworkRequestService$sendBytes$2", f = "NetworkRequestService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @Instrumented
    @SourceDebugExtension({"SMAP\nNetworkRequestService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkRequestService.kt\ncom/inmobile/sse/networking/NetworkRequestService$sendBytes$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
    public static final class C0485 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: о043E043E043E043Eо043E, reason: contains not printable characters */
        public int f1980043E043E043E043E043E;

        /* JADX INFO: renamed from: о043E043Eоо043E043E, reason: contains not printable characters */
        public final /* synthetic */ String f1981043E043E043E043E;

        /* JADX INFO: renamed from: оо043Eоо043E043E, reason: contains not printable characters */
        public final /* synthetic */ byte[] f1983043E043E043E;

        /* JADX INFO: renamed from: ооооо043E043E, reason: contains not printable characters */
        private /* synthetic */ Object f1984043E043E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0485(byte[] bArr, String str, Continuation<? super C0485> continuation) {
            super(2, continuation);
            this.f1983043E043E043E = bArr;
            this.f1981043E043E043E043E = str;
        }

        /* JADX INFO: renamed from: Џ040FЏЏЏЏЏ, reason: contains not printable characters */
        public static int m3991040F() {
            return 0;
        }

        /* JADX INFO: renamed from: ё0451ё0451045104510451, reason: contains not printable characters */
        public static int m399204510451045104510451() {
            return 1;
        }

        /* JADX INFO: renamed from: ёё04510451045104510451, reason: contains not printable characters */
        public static int m399304510451045104510451() {
            return 2;
        }

        /* JADX INFO: renamed from: ёёё0451045104510451, reason: contains not printable characters */
        public static int m39940451045104510451() {
            return 58;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0485 c0485 = C0483.this.new C0485(this.f1983043E043E043E, this.f1981043E043E043E043E, continuation);
            int iM39940451045104510451 = m39940451045104510451();
            int iM399204510451045104510451 = (iM39940451045104510451 * (m399204510451045104510451() + iM39940451045104510451)) % m399304510451045104510451();
            int iM39940451045104510452 = m39940451045104510451();
            int iM399204510451045104510452 = (iM39940451045104510452 * (m399204510451045104510451() + iM39940451045104510452)) % m399304510451045104510451();
            c0485.f1984043E043E = obj;
            return c0485;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Object objM3995042404240424 = m3995042404240424((CoroutineScope) obj, (Continuation) obj2);
            int iM39940451045104510451 = ((m39940451045104510451() + m399204510451045104510451()) * m39940451045104510451()) % m399304510451045104510451();
            m3991040F();
            return objM3995042404240424;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object obj2;
            byte[] bArrBytes;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1980043E043E043E043E043E != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0483 c0483 = C0483.this;
            byte[] bArr = this.f1983043E043E043E;
            String str = this.f1981043E043E043E043E;
            try {
                Result.Companion companion = Result.Companion;
                MultipartBody.Builder builder = new MultipartBody.Builder((String) null, 1, (DefaultConstructorMarker) null);
                builder.addPart(C0483.m39840424042404240424(c0483), RequestBody.Companion.create(bArr, MediaType.Companion.parse("application/octet-stream"), 0, bArr.length));
                builder.setType(MultipartBody.FORM);
                MultipartBody multipartBodyBuild = builder.build();
                Request.Builder builder2 = new Request.Builder();
                builder2.url(str);
                builder2.post(multipartBodyBuild);
                Request requestBuild = OkHttp3Instrumentation.build(builder2);
                OkHttpClient okHttpClientM39900424 = c0483.m39900424();
                Response responseExecute = (okHttpClientM39900424 == null ? okHttpClientM39900424.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClientM39900424, requestBuild)).execute();
                try {
                    if (!responseExecute.isSuccessful()) {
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
                            CloseableKt.closeFinally(responseExecute, (Throwable) null);
                            obj2 = Result.constructor-impl(bArrBytes);
                            Throwable th = Result.exceptionOrNull-impl(obj2);
                            if (th == null) {
                                int iM39940451045104510451 = m39940451045104510451();
                                int iM399204510451045104510451 = (iM39940451045104510451 * (m399204510451045104510451() + iM39940451045104510451)) % m399304510451045104510451();
                                return obj2;
                            }
                            if (th instanceof InMobileException) {
                                throw th;
                            }
                            C0482.m3982047F047F(th);
                            throw new InMobileFailedException("TRANSPORT_ERROR", "Failed to communicate with the server: " + th.getClass() + ": " + th.getMessage());
                        }
                    }
                    throw new InvalidResponseException("Invalid response from the server, response body is null or empty", (String) null, 2, (DefaultConstructorMarker) null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(responseExecute, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.Companion;
                Object objCreateFailure = ResultKt.createFailure(th4);
                int iM39940451045104510452 = m39940451045104510451();
                int iM399204510451045104510452 = (iM39940451045104510452 * (m399204510451045104510451() + iM39940451045104510452)) % m399304510451045104510451();
                obj2 = Result.constructor-impl(objCreateFailure);
            }
        }

        /* JADX INFO: renamed from: Ф0424Ф04240424ФФ, reason: contains not printable characters */
        public final Object m3995042404240424(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            C0485 c0485Create = create(coroutineScope, continuation);
            if (((m39940451045104510451() + m399204510451045104510451()) * m39940451045104510451()) % m399304510451045104510451() != m3991040F()) {
                int iM39940451045104510451 = ((m39940451045104510451() + m399204510451045104510451()) * m39940451045104510451()) % m399304510451045104510451();
                m3991040F();
            }
            return c0485Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        C0484 c0484 = new C0484(null);
        int iM3988045104510451 = (m3988045104510451() + f19750451045104510451) * m3988045104510451();
        int i = f197304510451045104510451;
        if (iM3988045104510451 % i != f19740451045104510451) {
            f1976045104510451 = 56;
            f19740451045104510451 = 88;
        }
        f1972043E043E043E043E = c0484;
        int i2 = f1976045104510451;
        if ((i2 * (f19750451045104510451 + i2)) % i != 0) {
            f1976045104510451 = 77;
            f19740451045104510451 = 31;
        }
    }

    public C0483(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        this.f1979043E043E = coroutineScope;
        this.f1977043E043E043E = new Headers.Builder().add("Content-Disposition", "form-data; filename=\"file.txt\"; name=\"payload\"").build();
        Interceptor interceptor = new Interceptor() { // from class: rrdmyaixwdidvtq.ϕϕϕΰϕΰϕ$$ExternalSyntheticLambda0
            public final Response intercept(Interceptor.Chain chain) {
                return C0483.m3985042404240424(chain);
            }
        };
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.callTimeout(300L, timeUnit).connectTimeout(60L, timeUnit).readTimeout(300L, timeUnit).writeTimeout(300L, timeUnit).addInterceptor(interceptor);
        C0440.f1807043E043E043E.m374404240424(builderAddInterceptor);
        this.f1978043E043E043E = builderAddInterceptor.build();
    }

    /* JADX INFO: renamed from: Ф0424042404240424ФФ, reason: contains not printable characters */
    public static final /* synthetic */ Headers m39840424042404240424(C0483 c0483) {
        int i = f1976045104510451;
        if ((i * (f19750451045104510451 + i)) % f197304510451045104510451 != 0) {
            f1976045104510451 = m3988045104510451();
            f19740451045104510451 = m3988045104510451();
        }
        int i2 = f1976045104510451;
        if ((i2 * (m39870451045104510451() + i2)) % f197304510451045104510451 != 0) {
            f1976045104510451 = 30;
            f19740451045104510451 = 84;
        }
        return c0483.f1977043E043E043E;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ФФ042404240424ФФ, reason: contains not printable characters */
    public static final Response m3985042404240424(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        HttpUrl httpUrlBuild = chain.request().url().newBuilder().build();
        int iM3988045104510451 = m3988045104510451();
        if ((iM3988045104510451 * (m39870451045104510451() + iM3988045104510451)) % f197304510451045104510451 != 0) {
            f1976045104510451 = m3988045104510451();
            f19740451045104510451 = 49;
        }
        int i = f1976045104510451;
        if ((i * (m39870451045104510451() + i)) % f197304510451045104510451 != 0) {
            f1976045104510451 = 45;
            f19740451045104510451 = 77;
        }
        Request.Builder builderUrl = chain.request().newBuilder().url(httpUrlBuild);
        return chain.proceed(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl));
    }

    /* JADX INFO: renamed from: ё04510451ё045104510451, reason: contains not printable characters */
    public static int m398604510451045104510451() {
        return 2;
    }

    /* JADX INFO: renamed from: ёё0451ё045104510451, reason: contains not printable characters */
    public static int m39870451045104510451() {
        return 1;
    }

    /* JADX INFO: renamed from: ёёёё045104510451, reason: contains not printable characters */
    public static int m3988045104510451() {
        return 50;
    }

    /* JADX INFO: renamed from: ФФ0424ФФ0424Ф, reason: contains not printable characters */
    public final Object m398904240424(String str, byte[] bArr, Continuation<? super byte[]> continuation) {
        int i = f1976045104510451;
        if (((f19750451045104510451 + i) * i) % f197304510451045104510451 != f19740451045104510451) {
            if (((m3988045104510451() + f19750451045104510451) * m3988045104510451()) % m398604510451045104510451() != f19740451045104510451) {
                f1976045104510451 = 71;
                f19740451045104510451 = 31;
            }
            f1976045104510451 = 31;
            f19740451045104510451 = m3988045104510451();
        }
        return BuildersKt.withContext(Dispatchers.getIO(), new C0485(bArr, str, null), continuation);
    }

    /* JADX INFO: renamed from: ФФФФФ0424Ф, reason: contains not printable characters */
    public final OkHttpClient m39900424() {
        OkHttpClient okHttpClient = this.f1978043E043E043E;
        int i = f1976045104510451;
        int iM39870451045104510451 = i * (m39870451045104510451() + i);
        int i2 = f197304510451045104510451;
        if (iM39870451045104510451 % i2 != 0) {
            int i3 = f1976045104510451;
            if (((f19750451045104510451 + i3) * i3) % i2 != f19740451045104510451) {
                f1976045104510451 = 79;
                f19740451045104510451 = 90;
            }
            f1976045104510451 = 82;
            f19740451045104510451 = 52;
        }
        return okHttpClient;
    }
}
