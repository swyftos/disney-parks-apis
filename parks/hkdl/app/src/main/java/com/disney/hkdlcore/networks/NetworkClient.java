package com.disney.hkdlcore.networks;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.disney.hkdlcore.data.DeferredJsonAdapterFactory;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.ForbiddenError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NotFoundError;
import com.disney.hkdlcore.data.datasource.entity.NotModifiedError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.data.datasource.entity.UnauthorizedError;
import com.disney.hkdlcore.data.datasource.interceptor.UserAgentHeaderInterceptor;
import com.disney.hkdlcore.extensions.HTTPMethodXKt;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.disney.hkdlcore.networks.decoder.NullableJSONObjectDecoder;
import com.disney.hkdlcore.networks.decoder.PlainTextDecoder;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.l;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.adapters.Rfc3339DateJsonAdapter;
import com.squareup.moshi.q;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ±\u0001\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e\"\u0004\b\u0000\u0010\n2\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00028\u00000\u000bR\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0018\b\u0002\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0019\b\u0002\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0082@¢\u0006\u0004\b\u001f\u0010 Jh\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e\"\u0004\b\u0000\u0010\n2\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00028\u00000\u000bR\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0018\b\u0002\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000f2\b\b\u0002\u0010!\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\"\u0010#J\u0091\u0001\u0010$\u001a\f\u0012\u0004\u0012\u00028\u00000\u000bR\u00020\u0002\"\u0004\b\u0000\u0010\n2\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00028\u00000\u000bR\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0018\b\u0002\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%Jj\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e\"\u0004\b\u0000\u0010\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2\u0006\u0010\u0013\u001a\u00020\u00122\u001c\b\u0002\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0(\u0018\u00010\u000f2\u0019\b\u0002\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0002¢\u0006\u0004\b*\u0010+J#\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e\"\u0004\b\u0000\u0010\n2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J½\u0001\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e\"\u0004\b\u0000\u0010\n2\u0006\u00100\u001a\u00020\r2\u0006\u00102\u001a\u0002012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00012\f\u00104\u001a\b\u0012\u0004\u0012\u00028\u0000032\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0018\b\u0002\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0019\b\u0002\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0086@¢\u0006\u0004\b5\u00106Jt\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e\"\u0004\b\u0000\u0010\n2\u0006\u00100\u001a\u00020\r2\u0006\u00102\u001a\u0002012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u00104\u001a\b\u0012\u0004\u0012\u00028\u0000032\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0018\b\u0002\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000f2\b\b\u0002\u0010!\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0014\u0010<\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/disney/hkdlcore/networks/NetworkClient;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/hkdlcore/data/datasource/interceptor/UserAgentHeaderInterceptor;", "userAgentHeaderInterceptor", "Lcom/disney/hkdlcore/networks/ErrorMessageHelper;", "errorMessageHelper", "<init>", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/hkdlcore/data/datasource/interceptor/UserAgentHeaderInterceptor;Lcom/disney/hkdlcore/networks/ErrorMessageHelper;)V", "T", "Lcom/disney/wdpro/httpclient/l$d;", "builder", C4Constants.LogDomain.DEFAULT, "profileA2SAccessToken", C4Constants.LogDomain.DEFAULT, "requestParams", "requestBody", "Ljava/lang/reflect/Type;", "subTypes", C4Constants.LogDomain.DEFAULT, "withAkamaiHeader", "withCustomHeader", "Lcom/disney/hkdlcore/networks/decoder/DecoderType;", "decoderType", "Lkotlin/Function1;", "Lcom/squareup/moshi/q$b;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ExtensionFunctionType;", "modifyMoshiBuilder", "Lcom/disney/hkdlcore/data/datasource/entity/HttpResult;", "request", "(Lcom/disney/wdpro/httpclient/l$d;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Object;Ljava/lang/reflect/Type;ZLjava/util/Map;Lcom/disney/hkdlcore/networks/decoder/DecoderType;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isJsonFileDownload", "requestFile", "(Lcom/disney/wdpro/httpclient/l$d;Ljava/lang/String;ZLjava/util/Map;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createRequest", "(Lcom/disney/wdpro/httpclient/l$d;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Object;ZLjava/util/Map;Lcom/disney/hkdlcore/networks/decoder/DecoderType;)Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/f0;", "response", C4Constants.LogDomain.DEFAULT, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS, "handleSuccessResult", "(Lcom/disney/wdpro/httpclient/f0;Ljava/lang/reflect/Type;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Lcom/disney/hkdlcore/data/datasource/entity/HttpResult;", C4Constants.LogDomain.DEFAULT, "throwable", "handleException", "(Ljava/lang/Throwable;)Lcom/disney/hkdlcore/data/datasource/entity/HttpResult;", "url", "Lcom/disney/hkdlcore/data/datasource/entity/HTTPMethod;", "httpMethod", "Ljava/lang/Class;", "responseType", "requestWithHttpMethod", "(Ljava/lang/String;Lcom/disney/hkdlcore/data/datasource/entity/HTTPMethod;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;ZLjava/util/Map;Lcom/disney/hkdlcore/networks/decoder/DecoderType;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestFileWithHttpMethod", "(Ljava/lang/String;Lcom/disney/hkdlcore/data/datasource/entity/HTTPMethod;Ljava/lang/String;Ljava/lang/Class;ZLjava/util/Map;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/l;", "Lcom/disney/hkdlcore/data/datasource/interceptor/UserAgentHeaderInterceptor;", "Lcom/disney/hkdlcore/networks/ErrorMessageHelper;", "headerProfileA2SAccessToken", "Ljava/lang/String;", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nNetworkClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkClient.kt\ncom/disney/hkdlcore/networks/NetworkClient\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,399:1\n536#2:400\n521#2,6:401\n536#2:409\n521#2,6:410\n216#3,2:407\n216#3,2:416\n*S KotlinDebug\n*F\n+ 1 NetworkClient.kt\ncom/disney/hkdlcore/networks/NetworkClient\n*L\n240#1:400\n240#1:401,6\n250#1:409\n250#1:410,6\n241#1:407,2\n251#1:416,2\n*E\n"})
public final class NetworkClient {
    public static final String KEY_BEARER = "Bearer";
    private final ErrorMessageHelper errorMessageHelper;
    private final String headerProfileA2SAccessToken;
    private final l httpApiClient;
    private final UserAgentHeaderInterceptor userAgentHeaderInterceptor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static int apiTimeoutSeconds = 30;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/hkdlcore/networks/NetworkClient$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "KEY_BEARER", C4Constants.LogDomain.DEFAULT, "apiTimeoutSeconds", C4Constants.LogDomain.DEFAULT, "getApiTimeoutSeconds", "()I", "setApiTimeoutSeconds", "(I)V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getApiTimeoutSeconds() {
            return NetworkClient.apiTimeoutSeconds;
        }

        public final void setApiTimeoutSeconds(int i) {
            NetworkClient.apiTimeoutSeconds = i;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DecoderType.values().length];
            try {
                iArr[DecoderType.JSONObject.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DecoderType.NullableJSONObject.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DecoderType.PlainText.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public NetworkClient(l lVar, UserAgentHeaderInterceptor userAgentHeaderInterceptor, ErrorMessageHelper errorMessageHelper) {
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(userAgentHeaderInterceptor, "userAgentHeaderInterceptor");
        Intrinsics.checkNotNullParameter(errorMessageHelper, "errorMessageHelper");
        this.httpApiClient = lVar;
        this.userAgentHeaderInterceptor = userAgentHeaderInterceptor;
        this.errorMessageHelper = errorMessageHelper;
        this.headerProfileA2SAccessToken = "x-disney-hkdl-a2sAccessToken";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final <T> l.d<T> createRequest(l.d<T> builder, String profileA2SAccessToken, Map<String, String> requestParams, Object requestBody, boolean withAkamaiHeader, Map<String, String> withCustomHeader, DecoderType decoderType) throws NoWhenBranchMatchedException {
        l.d<T> dVarM = builder.t(NetworkConstant.HEADER_CONVERSATION_ID, UUID.randomUUID().toString()).t("Cache-Control", "no-cache").q(apiTimeoutSeconds * 1000).w(this.userAgentHeaderInterceptor).r(AkamaiUDSErrorResponse.class).m();
        if (withAkamaiHeader) {
            dVarM = dVarM.o();
        }
        if (withCustomHeader != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : withCustomHeader.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                dVarM = dVarM.t((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        if (profileA2SAccessToken != null) {
            dVarM = dVarM.t(this.headerProfileA2SAccessToken, "Bearer " + profileA2SAccessToken);
        }
        if (requestParams != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry3 : requestParams.entrySet()) {
                if (entry3.getValue() != null) {
                    linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                }
            }
            for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                dVarM = dVarM.u((String) entry4.getKey(), (String) entry4.getValue());
            }
        }
        if (requestBody != null) {
            dVarM = dVarM.p(GsonInstrumentation.toJson(new Gson(), requestBody));
        }
        int i = WhenMappings.$EnumSwitchMapping$0[decoderType.ordinal()];
        if (i == 1) {
            dVarM.d().x(new h.b());
        } else if (i == 2) {
            dVarM.d().x(new NullableJSONObjectDecoder());
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dVarM.x(new PlainTextDecoder());
        }
        Intrinsics.checkNotNullExpressionValue(dVarM, "element");
        return dVarM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ l.d createRequest$default(NetworkClient networkClient, l.d dVar, String str, Map map, Object obj, boolean z, Map map2, DecoderType decoderType, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            obj = null;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        if ((i & 32) != 0) {
            map2 = null;
        }
        if ((i & 64) != 0) {
            decoderType = DecoderType.JSONObject;
        }
        return networkClient.createRequest(dVar, str, map, obj, z, map2, decoderType);
    }

    private final <T> HttpResult<T> handleException(Throwable throwable) {
        AkamaiUDSErrorResponse akamaiUDSErrorResponse;
        if (!(throwable instanceof i0)) {
            if (!(throwable instanceof IOException)) {
                return new HttpResult.Failure(new GenericError(throwable, null, "Unexpected exception", null, 10, null));
            }
            String localizedMessage = ((IOException) throwable).getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = throwable.getMessage();
            }
            return new HttpResult.Failure(new GenericError(throwable, null, localizedMessage, null, 10, null));
        }
        i0 i0Var = (i0) throwable;
        AkamaiUDSErrorResponse akamaiUDSErrorResponse2 = (AkamaiUDSErrorResponse) i0Var.b();
        if (akamaiUDSErrorResponse2 != null) {
            akamaiUDSErrorResponse2.setHttpCode(Integer.valueOf(i0Var.c()));
            akamaiUDSErrorResponse = akamaiUDSErrorResponse2;
        } else {
            akamaiUDSErrorResponse = null;
        }
        int iC = i0Var.c();
        if (iC == 401) {
            return Intrinsics.areEqual(akamaiUDSErrorResponse != null ? akamaiUDSErrorResponse.getErrorCode() : null, NetworkConstant.ERROR_DOWNSTREAM_AUTHENTICATION_FAILED) ? new HttpResult.Failure(new SessionExpiredError(i0Var, akamaiUDSErrorResponse, this.errorMessageHelper.localizeErrorMessage(i0Var.c()), null, 8, null)) : new HttpResult.Failure(new UnauthorizedError(i0Var, akamaiUDSErrorResponse, this.errorMessageHelper.localizeErrorMessage(i0Var.c()), null, 8, null));
        }
        if (iC != 403) {
            return iC != 404 ? new HttpResult.Failure(new GenericError(i0Var, akamaiUDSErrorResponse, this.errorMessageHelper.localizeErrorMessage(i0Var.c()), null, 8, null)) : new HttpResult.Failure(new NotFoundError(i0Var, akamaiUDSErrorResponse, this.errorMessageHelper.localizeErrorMessage(i0Var.c()), null, 8, null));
        }
        return new HttpResult.Failure(new ForbiddenError(i0Var, akamaiUDSErrorResponse, this.errorMessageHelper.localizeErrorMessage(i0Var.c()), null, 8, null));
    }

    private final <T> HttpResult<T> handleSuccessResult(f0<T> response, Type subTypes, Map<String, ? extends List<String>> headers, Function1<? super q.b, Unit> modifyMoshiBuilder) throws GenericError {
        if (response.c() instanceof String) {
            return new HttpResult.Success(response.c(), headers);
        }
        Object objC = response.c();
        Intrinsics.checkNotNull(objC, "null cannot be cast to non-null type org.json.JSONObject");
        JSONObject jSONObject = (JSONObject) objC;
        q.b bVar = new q.b();
        bVar.a(new com.squareup.moshi.kotlin.reflect.a());
        bVar.a(new DeferredJsonAdapterFactory());
        bVar.c(Date.class, new Rfc3339DateJsonAdapter());
        modifyMoshiBuilder.invoke(bVar);
        JsonAdapter jsonAdapterD = bVar.e().d(subTypes);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterD, "adapter(...)");
        Object objFromJson = jsonAdapterD.fromJson(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        if (objFromJson != null) {
            return new HttpResult.Success(objFromJson, headers);
        }
        throw new GenericError(null, null, "Json parsing exception", null, 11, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ HttpResult handleSuccessResult$default(NetworkClient networkClient, f0 f0Var, Type type, Map map, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.disney.hkdlcore.networks.b
                public final Object invoke(Object obj2) {
                    return NetworkClient.handleSuccessResult$lambda$0((q.b) obj2);
                }
            };
        }
        return networkClient.handleSuccessResult(f0Var, type, map, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSuccessResult$lambda$0(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object request(l.d<T> dVar, String str, Map<String, String> map, Object obj, Type type, boolean z, Map<String, String> map2, DecoderType decoderType, Function1<? super q.b, Unit> function1, Continuation<? super HttpResult<? extends T>> continuation) {
        try {
            Result.Companion companion = Result.Companion;
            f0<T> f0VarI = createRequest(dVar, str, map, obj, z, map2, decoderType).i();
            if (f0VarI.d() != 304) {
                if (f0VarI.d() != 200) {
                    return new HttpResult.Failure(new GenericError(null, null, this.errorMessageHelper.localizeErrorMessage(f0VarI.d()), null, 11, null));
                }
                Intrinsics.checkNotNull(f0VarI);
                return handleSuccessResult(f0VarI, type, f0VarI.b(), function1);
            }
            return new HttpResult.Failure(new NotModifiedError(null, null, "Unexpected status code: " + f0VarI.d(), 3, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable th2 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.createFailure(th)));
            return th2 != null ? handleException(th2) : new HttpResult.Failure(new GenericError(null, null, "Unexpected exception", null, 11, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object request$default(NetworkClient networkClient, l.d dVar, String str, Map map, Object obj, Type type, boolean z, Map map2, DecoderType decoderType, Function1 function1, Continuation continuation, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            obj = null;
        }
        if ((i & 32) != 0) {
            z = true;
        }
        if ((i & 64) != 0) {
            map2 = null;
        }
        if ((i & 128) != 0) {
            decoderType = DecoderType.JSONObject;
        }
        if ((i & 256) != 0) {
            function1 = new Function1() { // from class: com.disney.hkdlcore.networks.a
                public final Object invoke(Object obj3) {
                    return NetworkClient.request$lambda$0((q.b) obj3);
                }
            };
        }
        return networkClient.request(dVar, str, map, obj, type, z, map2, decoderType, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$0(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object requestFile(l.d<T> dVar, String str, boolean z, Map<String, String> map, boolean z2, Continuation<? super HttpResult<? extends T>> continuation) {
        try {
            Result.Companion companion = Result.Companion;
            f0 f0VarI = createRequest$default(this, dVar, str, null, null, z, map, z2 ? DecoderType.NullableJSONObject : DecoderType.PlainText, 12, null).i();
            if (f0VarI.d() != 304) {
                return f0VarI.d() == 200 ? new HttpResult.Success(f0VarI.c(), f0VarI.b()) : new HttpResult.Failure(new GenericError(null, null, this.errorMessageHelper.localizeErrorMessage(f0VarI.d()), null, 11, null));
            }
            return new HttpResult.Failure(new NotModifiedError(null, null, "Unexpected status code: " + f0VarI.d(), 3, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable th2 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.createFailure(th)));
            return th2 != null ? handleException(th2) : new HttpResult.Failure(new GenericError(null, null, "Unexpected exception", null, 11, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object requestFile$default(NetworkClient networkClient, l.d dVar, String str, boolean z, Map map, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            z2 = true;
        }
        return networkClient.requestFile(dVar, str, z, map, z2, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object requestFileWithHttpMethod$default(NetworkClient networkClient, String str, HTTPMethod hTTPMethod, String str2, Class cls, boolean z, Map map, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        if ((i & 32) != 0) {
            map = null;
        }
        if ((i & 64) != 0) {
            z2 = true;
        }
        return networkClient.requestFileWithHttpMethod(str, hTTPMethod, str2, cls, z, map, z2, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object requestWithHttpMethod$default(NetworkClient networkClient, String str, HTTPMethod hTTPMethod, String str2, Map map, Object obj, Class cls, Type type, boolean z, Map map2, DecoderType decoderType, Function1 function1, Continuation continuation, int i, Object obj2) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            obj = null;
        }
        if ((i & 128) != 0) {
            z = true;
        }
        if ((i & 256) != 0) {
            map2 = null;
        }
        if ((i & 512) != 0) {
            decoderType = DecoderType.JSONObject;
        }
        if ((i & 1024) != 0) {
            function1 = new Function1() { // from class: com.disney.hkdlcore.networks.c
                public final Object invoke(Object obj3) {
                    return NetworkClient.requestWithHttpMethod$lambda$0((q.b) obj3);
                }
            };
        }
        return networkClient.requestWithHttpMethod(str, hTTPMethod, str2, map, obj, cls, type, z, map2, decoderType, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestWithHttpMethod$lambda$0(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return Unit.INSTANCE;
    }

    public final <T> Object requestFileWithHttpMethod(String str, HTTPMethod hTTPMethod, String str2, Class<T> cls, boolean z, Map<String, String> map, boolean z2, Continuation<? super HttpResult<? extends T>> continuation) {
        return requestFile(HTTPMethodXKt.builderForHttpMethod(hTTPMethod, this.httpApiClient, str, cls), str2, z, map, z2, continuation);
    }

    public final <T> Object requestWithHttpMethod(String str, HTTPMethod hTTPMethod, String str2, Map<String, String> map, Object obj, Class<T> cls, Type type, boolean z, Map<String, String> map2, DecoderType decoderType, Function1<? super q.b, Unit> function1, Continuation<? super HttpResult<? extends T>> continuation) {
        return request(HTTPMethodXKt.builderForHttpMethod(hTTPMethod, this.httpApiClient, str, cls), str2, map, obj, type, z, map2, decoderType, function1, continuation);
    }
}
