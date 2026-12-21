package Z3;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import retrofit2.Call;
import retrofit2.CallAdapter;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: GCErrorHandlingAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u000e\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LZ3/f;", "Lretrofit2/CallAdapter$Factory;", "LX3/a;", "logger", "<init>", "(LX3/a;)V", "Ljava/lang/reflect/Type;", "returnType", "", "", "annotations", "Lretrofit2/Retrofit;", "retrofit", "Lretrofit2/CallAdapter;", "get", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/CallAdapter;", "a", "LX3/a;", "getLogger", "()LX3/a;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class f extends CallAdapter.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final X3.a logger;

    /* JADX INFO: compiled from: GCErrorHandlingAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B#\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\fJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"LZ3/f$a;", "R", "Lretrofit2/CallAdapter;", "LZ3/c;", "Ljava/lang/reflect/Type;", "responseType", "Ljava/util/concurrent/Executor;", "callbackExecutor", "LX3/a;", "logger", "<init>", "(Ljava/lang/reflect/Type;Ljava/util/concurrent/Executor;LX3/a;)V", "()Ljava/lang/reflect/Type;", "Lretrofit2/Call;", "call", "a", "(Lretrofit2/Call;)LZ3/c;", "Ljava/lang/reflect/Type;", "b", "Ljava/util/concurrent/Executor;", "c", "LX3/a;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    private static final class a<R> implements CallAdapter<R, c<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Type responseType;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Executor callbackExecutor;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final X3.a logger;

        public a(Type responseType, Executor executor, X3.a logger) {
            C4448t.f(responseType, "responseType");
            C4448t.f(logger, "logger");
            this.responseType = responseType;
            this.callbackExecutor = executor;
            this.logger = logger;
        }

        @Override // retrofit2.CallAdapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c<R> adapt(Call<R> call) {
            C4448t.f(call, "call");
            return new d(call, this.callbackExecutor, this.logger);
        }

        @Override // retrofit2.CallAdapter
        /* JADX INFO: renamed from: responseType, reason: from getter */
        public Type getResponseType() {
            return this.responseType;
        }
    }

    public f(X3.a logger) {
        C4448t.f(logger, "logger");
        this.logger = logger;
    }

    @Override // retrofit2.CallAdapter.Factory
    public CallAdapter<?, ?> get(Type returnType, Annotation[] annotations, Retrofit retrofit) {
        C4448t.f(returnType, "returnType");
        C4448t.f(annotations, "annotations");
        C4448t.f(retrofit, "retrofit");
        if (!C4448t.a(CallAdapter.Factory.getRawType(returnType), c.class)) {
            return null;
        }
        if (!(returnType instanceof ParameterizedType)) {
            throw new IllegalStateException("GCCall must have generic type (e.g., GCCall<ResponseBody>)");
        }
        Type responseType = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) returnType);
        Executor executorCallbackExecutor = retrofit.callbackExecutor();
        C4448t.e(responseType, "responseType");
        return new a(responseType, executorCallbackExecutor, this.logger);
    }
}
