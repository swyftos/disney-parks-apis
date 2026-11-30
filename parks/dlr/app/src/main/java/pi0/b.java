package pi0;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfo;
import com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursResponse;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import com.salesforce.android.smi.remote.internal.dto.response.remoteconfig.RemoteConfigurationResponse;
import java.net.URL;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.converter.moshi.MoshiConverterFactory;
import ri0.d;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u00020\u0001:\u0001\"B5\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH\u0086@¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lpi0/b;", "Lni0/a;", "Ljava/net/URL;", "baseUrl", "", "organizationId", "developerName", "", "remoteLocaleMap", "<init>", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;", "f", "Ljava/lang/String;", "h", "i", "Ljava/util/Map;", "Lri0/d;", "j", "Lri0/d;", "retryInterceptor", "Lokhttp3/OkHttpClient;", "k", "Lokhttp3/OkHttpClient;", "httpClient", "Lpi0/a;", "l", "Lpi0/a;", "api", "m", "a", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b extends ni0.a {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final String organizationId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final String developerName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> remoteLocaleMap;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final d retryInterceptor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final OkHttpClient httpClient;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final a api;

    /* JADX INFO: renamed from: pi0.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lpi0/b$a;", "", "<init>", "()V", "Ljava/net/URL;", "baseUrl", "", "organizationId", "developerName", "", "remoteLocaleMap", "Lpi0/b;", "a", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lpi0/b;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a(@NotNull URL baseUrl, @NotNull String organizationId, @NotNull String developerName, @NotNull Map<String, String> remoteLocaleMap) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(organizationId, "organizationId");
            Intrinsics.checkNotNullParameter(developerName, "developerName");
            Intrinsics.checkNotNullParameter(remoteLocaleMap, "remoteLocaleMap");
            return new b(baseUrl, organizationId, developerName, remoteLocaleMap, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: pi0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.config.RemoteConfigService", f = "RemoteConfigService.kt", i = {}, l = {48}, m = "getBusinessHours", n = {}, s = {}, v = 1)
    static final class C0066b extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        C0066b(Continuation<? super C0066b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return b.this.f(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.config.RemoteConfigService", f = "RemoteConfigService.kt", i = {}, l = {36}, m = "getRemoteConfiguration", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return b.this.g(this);
        }
    }

    public /* synthetic */ b(URL url, String str, String str2, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(url, str, str2, map);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object f(@NotNull Continuation<? super Result<BusinessHoursInfo>> continuation) {
        C0066b c0066b;
        if (continuation instanceof C0066b) {
            c0066b = (C0066b) continuation;
            int i = c0066b.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0066b.q = i - Integer.MIN_VALUE;
            } else {
                c0066b = new C0066b(continuation);
            }
        } else {
            c0066b = new C0066b(continuation);
        }
        Object objB = c0066b.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0066b.q;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objB);
                a aVar = this.api;
                String str = this.organizationId;
                String str2 = this.developerName;
                c0066b.q = 1;
                objB = aVar.b(str, str2, c0066b);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
            }
            BusinessHoursResponse businessHoursResponse = (BusinessHoursResponse) objB;
            return new Result.Success(BusinessHoursInfo.copy$default(businessHoursResponse.getBusinessHoursInfo(), null, false, null, businessHoursResponse.getTimestamp(), 7, null));
        } catch (Exception e) {
            return new Result.Error(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object g(@NotNull Continuation<? super Result<RemoteConfiguration>> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.q = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object objA = cVar2.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar2.q;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                a aVar = this.api;
                String str = this.developerName;
                String str2 = this.organizationId;
                String strC = ti0.b.c(ti0.b.a, this.remoteLocaleMap, null, 1, null);
                cVar2.q = 1;
                objA = a.C0065a.a(aVar, str, str2, null, strC, cVar2, 4, null);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            return new Result.Success(((RemoteConfigurationResponse) objA).getEmbeddedServiceConfig());
        } catch (Exception e) {
            return new Result.Error(e);
        }
    }

    private b(URL url, String str, String str2, Map<String, String> map) {
        this.organizationId = str;
        this.developerName = str2;
        this.remoteLocaleMap = map;
        d dVarC = d.Companion.c(d.INSTANCE, 0, 0, 3, null);
        this.retryInterceptor = dVarC;
        OkHttpClient okHttpClientBuild = getOkHttpClientBuilder().addInterceptor(getLoggingInterceptor()).addInterceptor(dVarC).build();
        this.httpClient = okHttpClientBuild;
        Object objCreate = getRetrofitBuilder().baseUrl(url).addConverterFactory(MoshiConverterFactory.create(c())).client(okHttpClientBuild).build().create(a.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.api = (a) objCreate;
    }
}
