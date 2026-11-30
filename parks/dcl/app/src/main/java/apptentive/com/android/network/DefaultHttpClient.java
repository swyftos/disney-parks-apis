package apptentive.com.android.network;

import apptentive.com.android.concurrent.Executor;
import apptentive.com.android.concurrent.ExecutorQueue;
import apptentive.com.android.util.Result;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0018\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u001e\u0010\u0017\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0015\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u00020\u001e\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 JC\u0010!\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u001e\u0010\u0017\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\b!\u0010\u0019J#\u0010\"\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010$\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b$\u0010#J#\u0010%\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b%\u0010#JG\u0010'\u001a\u00020\u0016\"\b\b\u0000\u0010\u0010*\u00020&2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u001e\u0010\u0017\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013H\u0016¢\u0006\u0004\b'\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,¨\u0006-"}, d2 = {"Lapptentive/com/android/network/DefaultHttpClient;", "Lapptentive/com/android/network/HttpClient;", "Lapptentive/com/android/network/HttpNetwork;", "network", "Lapptentive/com/android/concurrent/ExecutorQueue;", "networkQueue", "Lapptentive/com/android/concurrent/Executor;", "callbackExecutor", "Lapptentive/com/android/network/HttpRequestRetryPolicy;", "retryPolicy", "Lapptentive/com/android/network/HttpClientListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lapptentive/com/android/network/HttpLoggingInterceptor;", "loggingInterceptor", "<init>", "(Lapptentive/com/android/network/HttpNetwork;Lapptentive/com/android/concurrent/ExecutorQueue;Lapptentive/com/android/concurrent/Executor;Lapptentive/com/android/network/HttpRequestRetryPolicy;Lapptentive/com/android/network/HttpClientListener;Lapptentive/com/android/network/HttpLoggingInterceptor;)V", "T", "Lapptentive/com/android/network/HttpRequest;", "request", "Lkotlin/Function1;", "Lapptentive/com/android/util/Result;", "Lapptentive/com/android/network/HttpResponse;", "", "callback", "sendSync", "(Lapptentive/com/android/network/HttpRequest;Lkotlin/jvm/functions/Function1;)V", "getResponseSync", "(Lapptentive/com/android/network/HttpRequest;)Lapptentive/com/android/network/HttpResponse;", "", AnalyticsAttribute.STATUS_CODE_ATTRIBUTE, "", "shouldRetry", "(Lapptentive/com/android/network/HttpRequest;Ljava/lang/Integer;)Z", "scheduleRetry", "notifyOnStart", "(Lapptentive/com/android/network/HttpRequest;)V", "notifyOnRetry", "notifyOnComplete", "", "send", "Lapptentive/com/android/network/HttpNetwork;", "Lapptentive/com/android/concurrent/ExecutorQueue;", "Lapptentive/com/android/concurrent/Executor;", "Lapptentive/com/android/network/HttpRequestRetryPolicy;", "Lapptentive/com/android/network/HttpLoggingInterceptor;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultHttpClient implements HttpClient {
    private final Executor callbackExecutor;
    private final HttpLoggingInterceptor loggingInterceptor;
    private final HttpNetwork network;
    private final ExecutorQueue networkQueue;
    private final HttpRequestRetryPolicy retryPolicy;

    private final <T> void notifyOnComplete(HttpRequest<T> request) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void notifyOnRetry(HttpRequest<T> request) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void notifyOnStart(HttpRequest<T> request) {
    }

    public DefaultHttpClient(HttpNetwork network, ExecutorQueue networkQueue, Executor callbackExecutor, HttpRequestRetryPolicy retryPolicy, HttpClientListener httpClientListener, HttpLoggingInterceptor httpLoggingInterceptor) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkQueue, "networkQueue");
        Intrinsics.checkNotNullParameter(callbackExecutor, "callbackExecutor");
        Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
        this.network = network;
        this.networkQueue = networkQueue;
        this.callbackExecutor = callbackExecutor;
        this.retryPolicy = retryPolicy;
        this.loggingInterceptor = httpLoggingInterceptor;
    }

    public /* synthetic */ DefaultHttpClient(HttpNetwork httpNetwork, ExecutorQueue executorQueue, Executor executor, HttpRequestRetryPolicy httpRequestRetryPolicy, HttpClientListener httpClientListener, HttpLoggingInterceptor httpLoggingInterceptor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(httpNetwork, executorQueue, executor, httpRequestRetryPolicy, (i & 16) != 0 ? null : httpClientListener, (i & 32) != 0 ? null : httpLoggingInterceptor);
    }

    @Override // apptentive.com.android.network.HttpClient
    public <T> void send(final HttpRequest<T> request, final Function1<? super Result<HttpResponse<T>>, Unit> callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.networkQueue.execute(new Function0<Unit>() { // from class: apptentive.com.android.network.DefaultHttpClient.send.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                DefaultHttpClient.this.notifyOnStart(request);
                DefaultHttpClient.this.sendSync(request, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void sendSync(final HttpRequest<T> request, final Function1<? super Result<HttpResponse<T>>, Unit> callback) {
        try {
            final HttpResponse<T> responseSync = getResponseSync(request);
            if (responseSync != null) {
                notifyOnComplete(request);
                this.callbackExecutor.execute(new Function0<Unit>() { // from class: apptentive.com.android.network.DefaultHttpClient.sendSync.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference incomplete: some casts might be missing */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        callback.invoke(new Result.Success(responseSync));
                    }
                });
            } else {
                scheduleRetry(request, callback);
            }
        } catch (Exception e) {
            notifyOnComplete(request);
            this.callbackExecutor.execute(new Function0<Unit>() { // from class: apptentive.com.android.network.DefaultHttpClient.sendSync.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    callback.invoke(new Result.Error(request, e));
                }
            });
        }
    }

    private final <T> HttpResponse<T> getResponseSync(HttpRequest<T> request) throws SendErrorException, NetworkUnavailableException, UnexpectedResponseException {
        if (!this.network.isNetworkConnected()) {
            if (shouldRetry$default(this, request, null, 2, null)) {
                return null;
            }
            throw new NetworkUnavailableException();
        }
        HttpLoggingInterceptor httpLoggingInterceptor = this.loggingInterceptor;
        if (httpLoggingInterceptor != null) {
            httpLoggingInterceptor.intercept((HttpRequest<?>) request);
        }
        HttpNetworkResponse httpNetworkResponsePerformRequest = this.network.performRequest(request);
        HttpLoggingInterceptor httpLoggingInterceptor2 = this.loggingInterceptor;
        if (httpLoggingInterceptor2 != null) {
            httpLoggingInterceptor2.intercept(httpNetworkResponsePerformRequest);
        }
        int statusCode = httpNetworkResponsePerformRequest.getStatusCode();
        String statusMessage = httpNetworkResponsePerformRequest.getStatusMessage();
        if (200 <= statusCode && statusCode < 300) {
            return new HttpResponse<>(statusCode, statusMessage, request.readResponseObject$apptentive_core_release(httpNetworkResponsePerformRequest), httpNetworkResponsePerformRequest.getHeaders(), httpNetworkResponsePerformRequest.getDuration());
        }
        if (shouldRetry(request, Integer.valueOf(statusCode))) {
            return null;
        }
        String str = new String(httpNetworkResponsePerformRequest.getData(), Charsets.UTF_8);
        if (400 <= statusCode && statusCode < 500) {
            throw new SendErrorException(statusCode, statusMessage, str, null, 8, null);
        }
        throw new UnexpectedResponseException(statusCode, statusMessage, str);
    }

    static /* synthetic */ boolean shouldRetry$default(DefaultHttpClient defaultHttpClient, HttpRequest httpRequest, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return defaultHttpClient.shouldRetry(httpRequest, num);
    }

    private final <T> boolean shouldRetry(HttpRequest<T> request, Integer statusCode) {
        return this.retryPolicy.shouldRetry(statusCode != null ? statusCode.intValue() : -1, request.getNumRetries());
    }

    private final <T> void scheduleRetry(final HttpRequest<T> request, final Function1<? super Result<HttpResponse<T>>, Unit> callback) {
        double retryDelay = this.retryPolicy.getRetryDelay(request.getNumRetries());
        HttpLoggingInterceptor httpLoggingInterceptor = this.loggingInterceptor;
        if (httpLoggingInterceptor != null) {
            httpLoggingInterceptor.retry(request, retryDelay);
        }
        this.networkQueue.execute(retryDelay, new Function0<Unit>() { // from class: apptentive.com.android.network.DefaultHttpClient.scheduleRetry.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                HttpRequest<T> httpRequest = request;
                httpRequest.setNumRetries$apptentive_core_release(httpRequest.getNumRetries() + 1);
                this.notifyOnRetry(request);
                this.sendSync(request, callback);
            }
        });
    }
}
