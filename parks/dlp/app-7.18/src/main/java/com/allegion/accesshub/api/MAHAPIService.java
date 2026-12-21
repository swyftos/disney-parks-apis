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
import org.jetbrains.annotations.Nullable;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b/\u00100J$\u0010\b\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J+\u0010\b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010$\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001cH\u0000¢\u0006\u0004\b\"\u0010#J!\u0010'\u001a\u00020!2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010*\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b(\u0010)J\u0019\u0010.\u001a\u0004\u0018\u00010+2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/allegion/accesshub/api/MAHAPIService;", "", "Lcom/allegion/accesshub/interfaces/IAlMAHEnvironment;", "environment", "Ljava/lang/Class;", "service", "Lcom/allegion/accesshub/interfaces/HubConfiguration;", "config", "getServiceInstance", "", "baseUrl", "getServiceInstance$AccessHub_prodRelease", "(Ljava/lang/String;Ljava/lang/Class;Lcom/allegion/accesshub/interfaces/HubConfiguration;)Ljava/lang/Object;", "Lokhttp3/Request;", "request", "", "Lcom/allegion/accesshub/enums/Header;", "determineHeaders$AccessHub_prodRelease", "(Lokhttp3/Request;)[Lcom/allegion/accesshub/enums/Header;", "determineHeaders", "", "getOriginKeys$AccessHub_prodRelease", "(Lcom/allegion/accesshub/interfaces/IAlMAHEnvironment;Lcom/allegion/accesshub/interfaces/HubConfiguration;)V", "getOriginKeys", "Lcom/allegion/alsecurity/AlEcc;", "eccTool", "Ljava/security/interfaces/ECPublicKey;", "pub0", "", "responseBody", "sig0", "pub1", "sig1", "", "verifySignatures$AccessHub_prodRelease", "(Lcom/allegion/alsecurity/AlEcc;Ljava/security/interfaces/ECPublicKey;[B[BLjava/security/interfaces/ECPublicKey;[B)Z", "verifySignatures", "getPublicKeysFromRawResponse$AccessHub_prodRelease", "([BLcom/allegion/accesshub/interfaces/HubConfiguration;)Z", "getPublicKeysFromRawResponse", "clearOriginKeys$AccessHub_prodRelease", "(Lcom/allegion/accesshub/interfaces/HubConfiguration;)V", "clearOriginKeys", "Lokhttp3/CertificatePinner;", "buildCertificatePinner$AccessHub_prodRelease", "(Lcom/allegion/accesshub/interfaces/HubConfiguration;)Lokhttp3/CertificatePinner;", "buildCertificatePinner", "<init>", "()V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
@SourceDebugExtension({"SMAP\nMAHAPIService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHAPIService.kt\ncom/allegion/accesshub/api/MAHAPIService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,255:1\n1#2:256\n37#3,2:257\n*E\n*S KotlinDebug\n*F\n+ 1 MAHAPIService.kt\ncom/allegion/accesshub/api/MAHAPIService\n*L\n136#1,2:257\n*E\n"})
public final class MAHAPIService {

    @NotNull
    public static final MAHAPIService INSTANCE = new MAHAPIService();
    private static String a = "originKey0";
    private static String b = "originKey1";

    private MAHAPIService() {
    }

    private final Retrofit a(String str, HubConfiguration hubConfiguration) {
        Retrofit.Builder builderBaseUrl = new Retrofit.Builder().baseUrl(str);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long j = 30;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(j, timeUnit);
        builder.readTimeout(j, timeUnit);
        builder.writeTimeout(j, timeUnit);
        CertificatePinner certificatePinnerBuildCertificatePinner$AccessHub_prodRelease = buildCertificatePinner$AccessHub_prodRelease(hubConfiguration);
        if (certificatePinnerBuildCertificatePinner$AccessHub_prodRelease != null) {
            builder.certificatePinner(certificatePinnerBuildCertificatePinner$AccessHub_prodRelease);
        }
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        builder.addInterceptor(httpLoggingInterceptor).addInterceptor(new b(hubConfiguration));
        OkHttpClient okHttpClientBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "httpClientBuilder.build()");
        Retrofit retrofitBuild = builderBaseUrl.client(okHttpClientBuild).addConverterFactory(GsonConverterFactory.create(new Gson())).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "Retrofit.Builder()\n     …()))\n            .build()");
        return retrofitBuild;
    }

    public static final void access$validateResponseHeaders(MAHAPIService mAHAPIService, Response response, HubConfiguration hubConfiguration) throws AlMAHException {
        mAHAPIService.getClass();
        Response responseNetworkResponse = response.networkResponse();
        String strHeader = responseNetworkResponse != null ? responseNetworkResponse.header("alle-signatures") : null;
        byte[] bArrBytes = response.peekBody(Long.MAX_VALUE).bytes();
        mAHAPIService.getPublicKeysFromRawResponse$AccessHub_prodRelease(bArrBytes, hubConfiguration);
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
            if (mAHAPIService.verifySignatures$AccessHub_prodRelease(alEcc, eCPublicKeyEncodeEccPublicKey, bArrBytes, bArrDecode, alEcc.encodeEccPublicKey(bArrDecode4), bArrDecode2)) {
                return;
            }
            mAHAPIService.clearOriginKeys$AccessHub_prodRelease(hubConfiguration);
            throw new AlMAHException("Response header signature validation failed");
        } catch (Exception e) {
            mAHAPIService.clearOriginKeys$AccessHub_prodRelease(hubConfiguration);
            throw new AlMAHException("Setup for header signature validation failing", e);
        }
    }

    @JvmStatic
    @NotNull
    public static final Object getServiceInstance(@NotNull IAlMAHEnvironment environment, @NotNull Class<?> service, @NotNull HubConfiguration config) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.getStorage().contains(a) && !config.getStorage().contains(b)) {
            INSTANCE.getOriginKeys$AccessHub_prodRelease(environment, config);
        }
        Object objCreate = INSTANCE.a(environment.getBaseAccessHubUrl(), config).create(service);
        Intrinsics.checkNotNullExpressionValue(objCreate, "getRetrofitInstance(envi…, config).create(service)");
        return objCreate;
    }

    @Nullable
    public final CertificatePinner buildCertificatePinner$AccessHub_prodRelease(@NotNull HubConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.getPinSet().isEmpty()) {
            return null;
        }
        CertificatePinner.Builder builder = new CertificatePinner.Builder();
        for (Map.Entry<String, String> entry : config.getPinSet().entrySet()) {
            builder.add(entry.getKey(), new String[]{entry.getValue()});
        }
        return builder.build();
    }

    public final void clearOriginKeys$AccessHub_prodRelease(@NotNull HubConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.getStorage().remove(a);
        config.getStorage().remove(b);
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

    public final boolean getPublicKeysFromRawResponse$AccessHub_prodRelease(@Nullable byte[] responseBody, @NotNull HubConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (responseBody == null) {
            return false;
        }
        Charset charset = Charsets.UTF_8;
        if (!StringsKt.contains$default(new String(responseBody, charset), "publicKey", false, 2, (Object) null)) {
            return false;
        }
        try {
            APIManagementPublicKeyMAHResponse aPIManagementPublicKeyMAHResponse = (APIManagementPublicKeyMAHResponse) new Gson().fromJson(new String(responseBody, charset), APIManagementPublicKeyMAHResponse.class);
            if (aPIManagementPublicKeyMAHResponse != null) {
                config.getStorage().store(a, aPIManagementPublicKeyMAHResponse.getPublicKey0());
                config.getStorage().store(b, aPIManagementPublicKeyMAHResponse.getPublicKey1());
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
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

    public final boolean verifySignatures$AccessHub_prodRelease(@NotNull AlEcc eccTool, @NotNull ECPublicKey pub0, @NotNull byte[] responseBody, @NotNull byte[] sig0, @NotNull ECPublicKey pub1, @NotNull byte[] sig1) {
        Intrinsics.checkNotNullParameter(eccTool, "eccTool");
        Intrinsics.checkNotNullParameter(pub0, "pub0");
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        Intrinsics.checkNotNullParameter(sig0, "sig0");
        Intrinsics.checkNotNullParameter(pub1, "pub1");
        Intrinsics.checkNotNullParameter(sig1, "sig1");
        return eccTool.verify(pub0, responseBody, sig0) || eccTool.verify(pub1, responseBody, sig1);
    }
}
