package rrdmyaixwdidvtq;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.InMobileNetworkException;
import com.inmobile.InvalidResponseException;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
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
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/inmobile/sse/networking/NetworkRequestService;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "", "serverUrl", "", "data", "sendBytes", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/OkHttpClient;", AssuranceConstants.AssuranceEventType.CLIENT, "Lokhttp3/OkHttpClient;", "getClient$sse_stNormalRelease", "()Lokhttp3/OkHttpClient;", "setClient$sse_stNormalRelease", "(Lokhttp3/OkHttpClient;)V", "Lokhttp3/Headers;", "headers", "Lokhttp3/Headers;", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class C0716 {

    /* JADX INFO: renamed from: о043E043E043Eоо043E, reason: contains not printable characters */
    public static final C0717 f4635043E043E043E043E;

    /* JADX INFO: renamed from: ё045104510451ё04510451, reason: contains not printable characters */
    public static int f463604510451045104510451 = 2;

    /* JADX INFO: renamed from: ё0451ё0451ё04510451, reason: contains not printable characters */
    public static int f46370451045104510451 = 0;

    /* JADX INFO: renamed from: ёё04510451ё04510451, reason: contains not printable characters */
    public static int f46380451045104510451 = 1;

    /* JADX INFO: renamed from: ёёё0451ё04510451, reason: contains not printable characters */
    public static int f4639045104510451 = 94;

    /* JADX INFO: renamed from: о043Eоо043Eо043E, reason: contains not printable characters */
    private final Headers f4640043E043E043E;

    /* JADX INFO: renamed from: оо043Eо043Eо043E, reason: contains not printable characters */
    private OkHttpClient f4641043E043E043E;

    /* JADX INFO: renamed from: оооо043Eо043E, reason: contains not printable characters */
    private final CoroutineScope f4642043E043E;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕΰϕΰϕ$ϕΰϕΰϕΰϕ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/networking/NetworkRequestService$Companion;", "", "()V", "REST_DEFAULT_CALL_TIMEOUT_SECONDS", "", "REST_DEFAULT_CONNECT_TIMEOUT_SECONDS", "REST_DEFAULT_READ_TIMEOUT_SECONDS", "REST_DEFAULT_WRITE_TIMEOUT_SECONDS", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0717 {
        private C0717() {
        }

        public /* synthetic */ C0717(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕΰϕΰϕ$ϕϕΰΰϕΰϕ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.networking.NetworkRequestService$sendBytes$2", f = "NetworkRequestService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @Instrumented
    @SourceDebugExtension({"SMAP\nNetworkRequestService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkRequestService.kt\ncom/inmobile/sse/networking/NetworkRequestService$sendBytes$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
    public static final class C0718 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: о043E043E043E043Eо043E, reason: contains not printable characters */
        public int f4643043E043E043E043E043E;

        /* JADX INFO: renamed from: о043E043Eоо043E043E, reason: contains not printable characters */
        public final /* synthetic */ String f4644043E043E043E043E;

        /* JADX INFO: renamed from: оо043Eоо043E043E, reason: contains not printable characters */
        public final /* synthetic */ byte[] f4646043E043E043E;

        /* JADX INFO: renamed from: ооооо043E043E, reason: contains not printable characters */
        private /* synthetic */ Object f4647043E043E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0718(byte[] bArr, String str, Continuation<? super C0718> continuation) {
            super(2, continuation);
            this.f4646043E043E043E = bArr;
            this.f4644043E043E043E043E = str;
        }

        /* JADX INFO: renamed from: Џ040FЏЏЏЏЏ, reason: contains not printable characters */
        public static int m11321040F() {
            return 0;
        }

        /* JADX INFO: renamed from: ё0451ё0451045104510451, reason: contains not printable characters */
        public static int m1132204510451045104510451() {
            return 1;
        }

        /* JADX INFO: renamed from: ёё04510451045104510451, reason: contains not printable characters */
        public static int m1132304510451045104510451() {
            return 2;
        }

        /* JADX INFO: renamed from: ёёё0451045104510451, reason: contains not printable characters */
        public static int m113240451045104510451() {
            return 58;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0718 c0718 = C0716.this.new C0718(this.f4646043E043E043E, this.f4644043E043E043E043E, continuation);
            int iM113240451045104510451 = m113240451045104510451();
            int iM1132204510451045104510451 = (iM113240451045104510451 * (m1132204510451045104510451() + iM113240451045104510451)) % m1132304510451045104510451();
            int iM113240451045104510452 = m113240451045104510451();
            int iM1132204510451045104510452 = (iM113240451045104510452 * (m1132204510451045104510451() + iM113240451045104510452)) % m1132304510451045104510451();
            c0718.f4647043E043E = obj;
            return c0718;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            Object objM11325042404240424 = m11325042404240424(coroutineScope, continuation);
            int iM113240451045104510451 = ((m113240451045104510451() + m1132204510451045104510451()) * m113240451045104510451()) % m1132304510451045104510451();
            m11321040F();
            return objM11325042404240424;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM7411constructorimpl;
            byte[] bArrBytes;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f4643043E043E043E043E043E != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0716 c0716 = C0716.this;
            byte[] bArr = this.f4646043E043E043E;
            String str = this.f4644043E043E043E043E;
            try {
                Result.Companion companion = Result.INSTANCE;
                MultipartBody.Builder builder = new MultipartBody.Builder(null, 1, null);
                builder.addPart(C0716.m113140424042404240424(c0716), RequestBody.INSTANCE.create(bArr, MediaType.INSTANCE.parse(Constants.Network.ContentType.OCTET_STREAM), 0, bArr.length));
                builder.setType(MultipartBody.FORM);
                MultipartBody multipartBodyBuild = builder.build();
                Request.Builder builder2 = new Request.Builder();
                builder2.url(str);
                builder2.post(multipartBodyBuild);
                Request requestBuild = OkHttp3Instrumentation.build(builder2);
                OkHttpClient okHttpClientM113200424 = c0716.m113200424();
                Response responseExecute = (okHttpClientM113200424 == null ? okHttpClientM113200424.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClientM113200424, requestBuild)).execute();
                try {
                    if (!responseExecute.isSuccessful()) {
                        int iCode = responseExecute.code();
                        ResponseBody responseBodyBody = responseExecute.body();
                        throw new InMobileNetworkException(MMEConstants.SERVER_ERROR, "Invalid response from the server: Code " + iCode + ": " + (responseBodyBody != null ? responseBodyBody.string() : null));
                    }
                    ResponseBody responseBodyBody2 = responseExecute.body();
                    if (responseBodyBody2 != null && (bArrBytes = responseBodyBody2.bytes()) != null) {
                        if (bArrBytes.length == 0) {
                            bArrBytes = null;
                        }
                        if (bArrBytes != null) {
                            CloseableKt.closeFinally(responseExecute, null);
                            objM7411constructorimpl = Result.m7411constructorimpl(bArrBytes);
                            Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
                            if (thM7414exceptionOrNullimpl == null) {
                                int iM113240451045104510451 = m113240451045104510451();
                                int iM1132204510451045104510451 = (iM113240451045104510451 * (m1132204510451045104510451() + iM113240451045104510451)) % m1132304510451045104510451();
                                return objM7411constructorimpl;
                            }
                            if (thM7414exceptionOrNullimpl instanceof InMobileException) {
                                throw thM7414exceptionOrNullimpl;
                            }
                            C0715.m11312047F047F(thM7414exceptionOrNullimpl);
                            throw new InMobileFailedException(MMEConstants.TRANSPORT_ERROR, "Failed to communicate with the server: " + thM7414exceptionOrNullimpl.getClass() + ": " + thM7414exceptionOrNullimpl.getMessage());
                        }
                    }
                    throw new InvalidResponseException("Invalid response from the server, response body is null or empty", null, 2, null);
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
                int iM113240451045104510452 = m113240451045104510451();
                int iM1132204510451045104510452 = (iM113240451045104510452 * (m1132204510451045104510451() + iM113240451045104510452)) % m1132304510451045104510451();
                objM7411constructorimpl = Result.m7411constructorimpl(objCreateFailure);
            }
        }

        /* JADX INFO: renamed from: Ф0424Ф04240424ФФ, reason: contains not printable characters */
        public final Object m11325042404240424(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            C0718 c0718 = (C0718) create(coroutineScope, continuation);
            if (((m113240451045104510451() + m1132204510451045104510451()) * m113240451045104510451()) % m1132304510451045104510451() != m11321040F()) {
                int iM113240451045104510451 = ((m113240451045104510451() + m1132204510451045104510451()) * m113240451045104510451()) % m1132304510451045104510451();
                m11321040F();
            }
            return c0718.invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        C0717 c0717 = new C0717(null);
        int iM11318045104510451 = (m11318045104510451() + f46380451045104510451) * m11318045104510451();
        int i = f463604510451045104510451;
        if (iM11318045104510451 % i != f46370451045104510451) {
            f4639045104510451 = 56;
            f46370451045104510451 = 88;
        }
        f4635043E043E043E043E = c0717;
        int i2 = f4639045104510451;
        if ((i2 * (f46380451045104510451 + i2)) % i != 0) {
            f4639045104510451 = 77;
            f46370451045104510451 = 31;
        }
    }

    public C0716(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f4642043E043E = scope;
        this.f4640043E043E043E = new Headers.Builder().add("Content-Disposition", "form-data; filename=\"file.txt\"; name=\"payload\"").build();
        Interceptor interceptor = new Interceptor() { // from class: rrdmyaixwdidvtq.ϕϕϕΰϕΰϕ$$ExternalSyntheticLambda0
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return C0716.m11315042404240424(chain);
            }
        };
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.callTimeout(300L, timeUnit).connectTimeout(60L, timeUnit).readTimeout(300L, timeUnit).writeTimeout(300L, timeUnit).addInterceptor(interceptor);
        C0673.f4470043E043E043E.m1107404240424(builderAddInterceptor);
        this.f4641043E043E043E = builderAddInterceptor.build();
    }

    /* JADX INFO: renamed from: Ф0424042404240424ФФ, reason: contains not printable characters */
    public static final /* synthetic */ Headers m113140424042404240424(C0716 c0716) {
        int i = f4639045104510451;
        if ((i * (f46380451045104510451 + i)) % f463604510451045104510451 != 0) {
            f4639045104510451 = m11318045104510451();
            f46370451045104510451 = m11318045104510451();
        }
        int i2 = f4639045104510451;
        if ((i2 * (m113170451045104510451() + i2)) % f463604510451045104510451 != 0) {
            f4639045104510451 = 30;
            f46370451045104510451 = 84;
        }
        return c0716.f4640043E043E043E;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ФФ042404240424ФФ, reason: contains not printable characters */
    public static final Response m11315042404240424(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        HttpUrl httpUrlBuild = chain.request().url().newBuilder().build();
        int iM11318045104510451 = m11318045104510451();
        if ((iM11318045104510451 * (m113170451045104510451() + iM11318045104510451)) % f463604510451045104510451 != 0) {
            f4639045104510451 = m11318045104510451();
            f46370451045104510451 = 49;
        }
        int i = f4639045104510451;
        if ((i * (m113170451045104510451() + i)) % f463604510451045104510451 != 0) {
            f4639045104510451 = 45;
            f46370451045104510451 = 77;
        }
        Request.Builder builderUrl = chain.request().newBuilder().url(httpUrlBuild);
        return chain.proceed(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl));
    }

    /* JADX INFO: renamed from: ё04510451ё045104510451, reason: contains not printable characters */
    public static int m1131604510451045104510451() {
        return 2;
    }

    /* JADX INFO: renamed from: ёё0451ё045104510451, reason: contains not printable characters */
    public static int m113170451045104510451() {
        return 1;
    }

    /* JADX INFO: renamed from: ёёёё045104510451, reason: contains not printable characters */
    public static int m11318045104510451() {
        return 50;
    }

    /* JADX INFO: renamed from: ФФ0424ФФ0424Ф, reason: contains not printable characters */
    public final Object m1131904240424(String str, byte[] bArr, Continuation<? super byte[]> continuation) {
        int i = f4639045104510451;
        if (((f46380451045104510451 + i) * i) % f463604510451045104510451 != f46370451045104510451) {
            if (((m11318045104510451() + f46380451045104510451) * m11318045104510451()) % m1131604510451045104510451() != f46370451045104510451) {
                f4639045104510451 = 71;
                f46370451045104510451 = 31;
            }
            f4639045104510451 = 31;
            f46370451045104510451 = m11318045104510451();
        }
        return BuildersKt.withContext(Dispatchers.getIO(), new C0718(bArr, str, null), continuation);
    }

    /* JADX INFO: renamed from: ФФФФФ0424Ф, reason: contains not printable characters */
    public final OkHttpClient m113200424() {
        OkHttpClient okHttpClient = this.f4641043E043E043E;
        int i = f4639045104510451;
        int iM113170451045104510451 = i * (m113170451045104510451() + i);
        int i2 = f463604510451045104510451;
        if (iM113170451045104510451 % i2 != 0) {
            int i3 = f4639045104510451;
            if (((f46380451045104510451 + i3) * i3) % i2 != f46370451045104510451) {
                f4639045104510451 = 79;
                f46370451045104510451 = 90;
            }
            f4639045104510451 = 82;
            f46370451045104510451 = 52;
        }
        return okHttpClient;
    }
}
