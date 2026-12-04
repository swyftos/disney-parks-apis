package a4;

import com.google.gson.reflect.TypeToken;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import qb.E;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: GCErrorHandlingAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u0017*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0010B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"La4/d;", "T", "La4/c;", "Lretrofit2/Call;", "call", "Ljava/util/concurrent/Executor;", "callbackExecutor", "LY3/a;", "logger", "<init>", "(Lretrofit2/Call;Ljava/util/concurrent/Executor;LY3/a;)V", "Lcom/google/gson/reflect/TypeToken;", "typeToken", "La4/e;", "callback", "Lza/G;", "a", "(Lcom/google/gson/reflect/TypeToken;La4/e;)V", "Lretrofit2/Call;", "b", "Ljava/util/concurrent/Executor;", "c", "LY3/a;", "d", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class d<T> implements c<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5639e;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Call<T> call;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Executor callbackExecutor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Y3.a logger;

    /* JADX INFO: compiled from: GCErrorHandlingAdapter.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"a4/d$b", "Lretrofit2/Callback;", "Lretrofit2/Call;", "call", "Lretrofit2/Response;", "response", "Lza/G;", "onResponse", "(Lretrofit2/Call;Lretrofit2/Response;)V", "", "t", "onFailure", "(Lretrofit2/Call;Ljava/lang/Throwable;)V", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class b implements Callback<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e<T> f5643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TypeToken<T> f5644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d<T> f5645c;

        b(e<T> eVar, TypeToken<T> typeToken, d<T> dVar) {
            this.f5643a = eVar;
            this.f5644b = typeToken;
            this.f5645c = dVar;
        }

        public void onFailure(Call<T> call, Throwable t5) {
            t.f(call, "call");
            t.f(t5, "t");
            ((d) this.f5645c).logger.c(d.f5639e, "Unexpected failure on GC call", t5);
            this.f5643a.onError(t5);
        }

        public void onResponse(Call<T> call, Response<T> response) {
            t.f(call, "call");
            t.f(response, "response");
            int iCode = response.code();
            if (200 <= iCode && iCode < 300) {
                this.f5643a.a(response, response);
                return;
            }
            if (400 <= iCode && iCode < 500) {
                q6.e eVarB = c4.b.Companion.b(c4.b.INSTANCE, false, false, 3, null);
                E eErrorBody = response.errorBody();
                Response<T> responseSuccess = Response.success(eVarB.i(eErrorBody != null ? eErrorBody.string() : null, this.f5644b.getType()));
                e<T> eVar = this.f5643a;
                t.e(responseSuccess, "errorResponse");
                eVar.a(responseSuccess, response);
                return;
            }
            Y3.a.C0062a.b(((d) this.f5645c).logger, d.f5639e, "unknown HTTP response: " + response.code(), null, 4, null);
            this.f5643a.b(response);
        }
    }

    static {
        String simpleName = d.class.getSimpleName();
        t.e(simpleName, "GCCallAdapter::class.java.simpleName");
        f5639e = simpleName;
    }

    public d(Call<T> call, Executor executor, Y3.a aVar) {
        t.f(call, "call");
        t.f(aVar, "logger");
        this.call = call;
        this.callbackExecutor = executor;
        this.logger = aVar;
    }

    @Override // a4.c
    public void a(TypeToken<T> typeToken, e<T> callback) {
        t.f(typeToken, "typeToken");
        t.f(callback, "callback");
        this.call.enqueue(new b(callback, typeToken, this));
    }
}
