package ni0;

import com.salesforce.android.smi.remote.internal.dto.response.ErrorBody;
import com.squareup.moshi.h;
import com.squareup.moshi.v;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qi0.e;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 $2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR8\u0010\u0011\u001a&\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r \u000e*\u0012\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010 \u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0011\u0010#\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\"¨\u0006%"}, d2 = {"Lni0/a;", "", "<init>", "()V", "Lokhttp3/ResponseBody;", "errorBody", "", "a", "(Lokhttp3/ResponseBody;)Ljava/lang/String;", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "httpLogLevel", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/remote/internal/dto/response/ErrorBody;", "kotlin.jvm.PlatformType", "b", "Lcom/squareup/moshi/h;", "errorBodyAdapter", "Lri0/b;", "c", "Lri0/b;", "()Lri0/b;", "loggingInterceptor", "Lokhttp3/OkHttpClient$Builder;", "d", "Lokhttp3/OkHttpClient$Builder;", "()Lokhttp3/OkHttpClient$Builder;", "okHttpClientBuilder", "Lretrofit2/Retrofit$Builder;", "e", "Lretrofit2/Retrofit$Builder;", "()Lretrofit2/Retrofit$Builder;", "retrofitBuilder", "Lcom/squareup/moshi/v;", "()Lcom/squareup/moshi/v;", "moshi", "f", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final HttpLoggingInterceptor.Level httpLogLevel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final h<ErrorBody> errorBodyAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final ri0.b loggingInterceptor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final OkHttpClient.Builder okHttpClientBuilder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Retrofit.Builder retrofitBuilder;

    /* JADX INFO: renamed from: ni0.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lni0/a$a;", "", "<init>", "()V", "Lretrofit2/Retrofit$Builder;", "b", "()Lretrofit2/Retrofit$Builder;", "Lokhttp3/OkHttpClient$Builder;", "a", "()Lokhttp3/OkHttpClient$Builder;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OkHttpClient.Builder a() {
            return new OkHttpClient.Builder();
        }

        @NotNull
        public final Retrofit.Builder b() {
            return new Retrofit.Builder();
        }

        private Companion() {
        }
    }

    public a() {
        Level level = Logger.getLogger("com.salesforce.android.smi").getLevel();
        HttpLoggingInterceptor.Level level2 = Intrinsics.areEqual(level, Level.OFF) ? HttpLoggingInterceptor.Level.NONE : Intrinsics.areEqual(level, Level.INFO) ? HttpLoggingInterceptor.Level.BASIC : Intrinsics.areEqual(level, Level.ALL) ? HttpLoggingInterceptor.Level.BODY : HttpLoggingInterceptor.Level.HEADERS;
        this.httpLogLevel = level2;
        this.errorBodyAdapter = c().c(ErrorBody.class);
        this.loggingInterceptor = new ri0.b(null, 1, null).a(level2);
        Companion companion = INSTANCE;
        OkHttpClient.Builder builderA = companion.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.okHttpClientBuilder = builderA.connectTimeout(20L, timeUnit).readTimeout(20L, timeUnit).writeTimeout(20L, timeUnit);
        this.retrofitBuilder = companion.b();
    }

    @Nullable
    public final String a(@Nullable ResponseBody errorBody) {
        String strString;
        if (errorBody != null && (strString = errorBody.string()) != null) {
            try {
                ErrorBody errorBody2 = (ErrorBody) this.errorBodyAdapter.fromJson(strString);
                if (errorBody2 != null) {
                    return errorBody2.getMessage();
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ri0.b getLoggingInterceptor() {
        return this.loggingInterceptor;
    }

    @NotNull
    public final v c() {
        if ((this instanceof pi0.b) || (this instanceof e) || (this instanceof p001si0.b)) {
            return mi0.a.a.a();
        }
        v vVarE = new v.b().d(new nk0.b()).e();
        Intrinsics.checkNotNullExpressionValue(vVarE, "build(...)");
        return vVarE;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final OkHttpClient.Builder getOkHttpClientBuilder() {
        return this.okHttpClientBuilder;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Retrofit.Builder getRetrofitBuilder() {
        return this.retrofitBuilder;
    }
}
