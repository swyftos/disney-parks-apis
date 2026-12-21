package com.allegion.accesshub.api;

import ch.qos.logback.core.CoreConstants;
import com.allegion.accesshub.enums.Header;
import com.allegion.accesshub.exceptions.AlMAHException;
import com.allegion.accesshub.interfaces.HubConfiguration;
import com.allegion.accesshub.interfaces.IAlMAHEnvironment;
import com.allegion.accesshub.models.APIManagementPublicKeyMAHResponse;
import com.allegion.accesshub.services.ApiManagementService;
import com.allegion.alsecurity.AlEcc;
import com.allegion.logging.AlLog;
import com.google.gson.Gson;
import java.nio.charset.Charset;
import java.security.interfaces.ECPublicKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.CertificatePinner;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\t\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/allegion/accesshub/api/AlMAHAPIService;", "", "T", "Lcom/allegion/accesshub/interfaces/IAlMAHEnvironment;", "environment", "Ljava/lang/Class;", "service", "Lcom/allegion/accesshub/interfaces/HubConfiguration;", "config", "getServiceInstance", "(Lcom/allegion/accesshub/interfaces/IAlMAHEnvironment;Ljava/lang/Class;Lcom/allegion/accesshub/interfaces/HubConfiguration;)Ljava/lang/Object;", "", "baseUrl", "getServiceInstance$AccessHub_prodRelease", "(Ljava/lang/String;Ljava/lang/Class;Lcom/allegion/accesshub/interfaces/HubConfiguration;)Ljava/lang/Object;", "Lokhttp3/Request;", "request", "", "Lcom/allegion/accesshub/enums/Header;", "determineHeaders$AccessHub_prodRelease", "(Lokhttp3/Request;)[Lcom/allegion/accesshub/enums/Header;", "determineHeaders", "", "getOriginKeys$AccessHub_prodRelease", "(Lcom/allegion/accesshub/interfaces/IAlMAHEnvironment;Lcom/allegion/accesshub/interfaces/HubConfiguration;)V", "getOriginKeys", "<init>", "()V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
@SourceDebugExtension({"SMAP\nAlMAHAPIService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlMAHAPIService.kt\ncom/allegion/accesshub/api/AlMAHAPIService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,256:1\n1#2:257\n37#3,2:258\n*E\n*S KotlinDebug\n*F\n+ 1 AlMAHAPIService.kt\ncom/allegion/accesshub/api/AlMAHAPIService\n*L\n137#1,2:258\n*E\n"})
public final class AlMAHAPIService {

    @NotNull
    public static final AlMAHAPIService INSTANCE = new AlMAHAPIService();
    private static String a = "originKey0";
    private static String b = "originKey1";

    private AlMAHAPIService() {
    }

    private static Retrofit a(String str, HubConfiguration hubConfiguration) {
        CertificatePinner certificatePinnerBuild;
        Retrofit.Builder builderBaseUrl = new Retrofit.Builder().baseUrl(str);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long j = 30;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(j, timeUnit);
        builder.readTimeout(j, timeUnit);
        builder.writeTimeout(j, timeUnit);
        HashMap<String, String> pinSet = hubConfiguration.getPinSet();
        if (pinSet == null || pinSet.isEmpty()) {
            certificatePinnerBuild = null;
        } else {
            CertificatePinner.Builder builder2 = new CertificatePinner.Builder();
            for (Map.Entry<String, String> entry : hubConfiguration.getPinSet().entrySet()) {
                builder2.add(entry.getKey(), new String[]{entry.getValue()});
            }
            certificatePinnerBuild = builder2.build();
        }
        if (certificatePinnerBuild != null) {
            builder.certificatePinner(certificatePinnerBuild);
        }
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        builder.addInterceptor(httpLoggingInterceptor).addInterceptor(new a(hubConfiguration));
        OkHttpClient okHttpClientBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "httpClientBuilder.build()");
        Retrofit retrofitBuild = builderBaseUrl.client(okHttpClientBuild).addConverterFactory(GsonConverterFactory.create(new Gson())).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "retrofit2.Retrofit.Build…e())\n            .build()");
        return retrofitBuild;
    }

    public static final void access$validateResponseHeaders(AlMAHAPIService alMAHAPIService, Response response, HubConfiguration hubConfiguration) throws AlMAHException {
        alMAHAPIService.getClass();
        Response responseNetworkResponse = response.networkResponse();
        String strHeader = responseNetworkResponse != null ? responseNetworkResponse.header("alle-signatures") : null;
        byte[] bArrBytes = response.peekBody(Long.MAX_VALUE).bytes();
        a(bArrBytes, hubConfiguration);
        if (strHeader == null || bArrBytes == null) {
            throw new AlMAHException("Response body or header null");
        }
        AlEcc alEcc = new AlEcc();
        try {
            byte[] bArrDecode = Hex.decode(StringsKt.substringBefore$default(strHeader, CoreConstants.COMMA_CHAR, (String) null, 2, (Object) null));
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "Hex.decode(signatureHeader.substringBefore(','))");
            byte[] bArrDecode2 = Hex.decode(StringsKt.substringAfter$default(strHeader, CoreConstants.COMMA_CHAR, (String) null, 2, (Object) null));
            Intrinsics.checkNotNullExpressionValue(bArrDecode2, "Hex.decode(signatureHeader.substringAfter(','))");
            byte[] bArrDecode3 = Hex.decode(hubConfiguration.getStorage().retrieve(a));
            Intrinsics.checkNotNullExpressionValue(bArrDecode3, "Hex.decode(config.storage.retrieve(ORIGIN_KEY_0))");
            ECPublicKey eCPublicKeyEncodeEccPublicKey = alEcc.encodeEccPublicKey(bArrDecode3);
            byte[] bArrDecode4 = Hex.decode(hubConfiguration.getStorage().retrieve(b));
            Intrinsics.checkNotNullExpressionValue(bArrDecode4, "Hex.decode(config.storage.retrieve(ORIGIN_KEY_1))");
            ECPublicKey eCPublicKeyEncodeEccPublicKey2 = alEcc.encodeEccPublicKey(bArrDecode4);
            if (alEcc.verify(eCPublicKeyEncodeEccPublicKey, bArrBytes, bArrDecode) || alEcc.verify(eCPublicKeyEncodeEccPublicKey2, bArrBytes, bArrDecode2)) {
                return;
            }
            hubConfiguration.getStorage().remove(a);
            hubConfiguration.getStorage().remove(b);
            throw new AlMAHException("Response header signature validation failed");
        } catch (Exception e) {
            hubConfiguration.getStorage().remove(a);
            hubConfiguration.getStorage().remove(b);
            throw new AlMAHException("Setup for header signature validation failing", e);
        }
    }

    @JvmStatic
    public static final <T> T getServiceInstance(@NotNull IAlMAHEnvironment environment, @NotNull Class<T> service, @NotNull HubConfiguration config) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.getStorage().contains(a) && !config.getStorage().contains(b)) {
            INSTANCE.getOriginKeys$AccessHub_prodRelease(environment, config);
        }
        AlMAHAPIService alMAHAPIService = INSTANCE;
        String baseAccessHubUrl = environment.getBaseAccessHubUrl();
        alMAHAPIService.getClass();
        return (T) a(baseAccessHubUrl, config).create(service);
    }

    @NotNull
    public final Header[] determineHeaders$AccessHub_prodRelease(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        List<String> listValues = request.headers().values("AlHeader");
        ArrayList arrayList = new ArrayList();
        for (String str : listValues) {
            try {
                Intrinsics.checkNotNullExpressionValue(str, "header");
                arrayList.add(Header.valueOf(str));
            } catch (IllegalArgumentException e) {
                AlLog.w(e, "Invalid header during API service creation: " + str, new Object[0]);
            }
        }
        return (Header[]) arrayList.toArray(new Header[0]);
    }

    public final void getOriginKeys$AccessHub_prodRelease(@NotNull IAlMAHEnvironment environment, @NotNull HubConfiguration config) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(config, "config");
        ((ApiManagementService) a(environment.getBaseApiManagementUrl(), config).create(ApiManagementService.class)).publicKeys().execute();
    }

    @NotNull
    public final Object getServiceInstance$AccessHub_prodRelease(@NotNull String baseUrl, @NotNull Class<?> service, @NotNull HubConfiguration config) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(config, "config");
        Object objCreate = a(baseUrl, config).create(service);
        Intrinsics.checkNotNullExpressionValue(objCreate, "getRetrofitInstance(base…, config).create(service)");
        return objCreate;
    }

    private static void a(byte[] bArr, HubConfiguration hubConfiguration) {
        if (bArr != null) {
            Charset charset = Charsets.UTF_8;
            if (StringsKt.contains$default(new String(bArr, charset), "publicKey", false, 2, (Object) null)) {
                try {
                    APIManagementPublicKeyMAHResponse aPIManagementPublicKeyMAHResponse = (APIManagementPublicKeyMAHResponse) new Gson().fromJson(new String(bArr, charset), APIManagementPublicKeyMAHResponse.class);
                    if (aPIManagementPublicKeyMAHResponse != null) {
                        hubConfiguration.getStorage().store(a, aPIManagementPublicKeyMAHResponse.getPublicKey0());
                        hubConfiguration.getStorage().store(b, aPIManagementPublicKeyMAHResponse.getPublicKey1());
                    }
                } catch (Exception unused) {
                }
            }
        }
    }
}
