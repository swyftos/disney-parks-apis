package com.disney.dpep_networking.util;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.ToNumberPolicy;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\r\u001a\n\u0012\u0002\b\u00030\u000bR\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0012\u001a\n\u0012\u0002\b\u00030\u000bR\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u0014\u001a\n\u0012\u0002\b\u00030\u000bR\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J5\u0010\u0015\u001a\n\u0012\u0002\b\u00030\u000bR\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J5\u0010\u0016\u001a\n\u0012\u0002\b\u00030\u000bR\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J!\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001f\u0010 J-\u0010\"\u001a\f\u0012\u0002\b\u0003\u0018\u00010\u000bR\u00020\f2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\"\u0010#R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%¨\u0006&"}, d2 = {"Lcom/disney/dpep_networking/util/NetworkingUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "requestUrl", "httpMethod", C4Constants.LogDomain.DEFAULT, "useGuestAuth", C4Constants.LogDomain.DEFAULT, "requestParams", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "getRequestBuilder", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;)Lcom/disney/wdpro/httpclient/l$d;", "url", "Ljava/lang/Class;", "payloadClass", "get", "(Ljava/lang/String;Ljava/lang/Class;Z)Lcom/disney/wdpro/httpclient/l$d;", "post", "put", "delete", "Lcom/disney/wdpro/httpclient/x;", "oAuthApiClient", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", C4Constants.LogDomain.DEFAULT, "init", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/commons/i18n/a;)V", "response", "transformResponse", "(Ljava/lang/String;)Ljava/util/Map;", "data", "createRequestBuilder", "(Ljava/util/Map;)Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/commons/i18n/a;", "dpep_networking_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nNetworkingUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkingUtils.kt\ncom/disney/dpep_networking/util/NetworkingUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,154:1\n1#2:155\n216#3,2:156\n216#3,2:158\n*S KotlinDebug\n*F\n+ 1 NetworkingUtils.kt\ncom/disney/dpep_networking/util/NetworkingUtils\n*L\n82#1:156,2\n106#1:158,2\n*E\n"})
public final class NetworkingUtils {

    @NotNull
    public static final NetworkingUtils INSTANCE = new NetworkingUtils();

    @Nullable
    private static a disneyLocale;
    private static x oAuthApiClient;

    private NetworkingUtils() {
    }

    private final l.d<?> delete(String url, Class<?> payloadClass, boolean useGuestAuth) {
        if (useGuestAuth) {
            x xVar = oAuthApiClient;
            if (xVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oAuthApiClient");
                xVar = null;
            }
            return x.a.d(xVar.b(url, payloadClass), (List) null, 1, (Object) null);
        }
        x xVar2 = oAuthApiClient;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oAuthApiClient");
            xVar2 = null;
        }
        return x.a.g(xVar2.b(url, payloadClass), (List) null, 1, (Object) null);
    }

    private final l.d<?> get(String url, Class<?> payloadClass, boolean useGuestAuth) {
        if (useGuestAuth) {
            x xVar = oAuthApiClient;
            if (xVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oAuthApiClient");
                xVar = null;
            }
            return x.a.d(xVar.c(url, payloadClass), (List) null, 1, (Object) null);
        }
        x xVar2 = oAuthApiClient;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oAuthApiClient");
            xVar2 = null;
        }
        return x.a.g(xVar2.c(url, payloadClass), (List) null, 1, (Object) null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final l.d<?> getRequestBuilder(String requestUrl, String httpMethod, boolean useGuestAuth, Map<String, ? extends Object> requestParams) throws Throwable {
        switch (httpMethod.hashCode()) {
            case 70454:
                if (httpMethod.equals("GET")) {
                    l.d<?> dVar = get(requestUrl, JsonElement.class, useGuestAuth);
                    if (requestParams != null) {
                        for (Map.Entry<String, ? extends Object> entry : requestParams.entrySet()) {
                            dVar.u(entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    }
                    return dVar;
                }
                break;
            case 79599:
                if (httpMethod.equals("PUT")) {
                    l.d<?> dVarPut = put(requestUrl, JsonElement.class, useGuestAuth);
                    if (requestParams != null) {
                        dVarPut.p(requestParams);
                    }
                    return dVarPut;
                }
                break;
            case 2461856:
                if (httpMethod.equals("POST")) {
                    l.d<?> dVarPost = post(requestUrl, JsonElement.class, useGuestAuth);
                    if (requestParams != null) {
                        dVarPost.p(requestParams);
                    }
                    return dVarPost;
                }
                break;
            case 2012838315:
                if (httpMethod.equals("DELETE")) {
                    l.d<?> dVarDelete = delete(requestUrl, JsonElement.class, useGuestAuth);
                    if (requestParams != null) {
                        for (Map.Entry<String, ? extends Object> entry2 : requestParams.entrySet()) {
                            dVarDelete.u(entry2.getKey(), String.valueOf(entry2.getValue()));
                        }
                    }
                    return dVarDelete;
                }
                break;
        }
        throw new Throwable("httpMethod has to be GET, POST, PUT or DELETE");
    }

    public static /* synthetic */ void init$default(NetworkingUtils networkingUtils, x xVar, a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = null;
        }
        networkingUtils.init(xVar, aVar);
    }

    private final l.d<?> post(String url, Class<?> payloadClass, boolean useGuestAuth) {
        if (useGuestAuth) {
            x xVar = oAuthApiClient;
            if (xVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oAuthApiClient");
                xVar = null;
            }
            return x.a.d(xVar.d(url, payloadClass), (List) null, 1, (Object) null);
        }
        x xVar2 = oAuthApiClient;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oAuthApiClient");
            xVar2 = null;
        }
        return x.a.g(xVar2.d(url, payloadClass), (List) null, 1, (Object) null);
    }

    private final l.d<?> put(String url, Class<?> payloadClass, boolean useGuestAuth) {
        if (useGuestAuth) {
            x xVar = oAuthApiClient;
            if (xVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oAuthApiClient");
                xVar = null;
            }
            return x.a.d(xVar.e(url, payloadClass), (List) null, 1, (Object) null);
        }
        x xVar2 = oAuthApiClient;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oAuthApiClient");
            xVar2 = null;
        }
        return x.a.g(xVar2.e(url, payloadClass), (List) null, 1, (Object) null);
    }

    @Nullable
    public final l.d<?> createRequestBuilder(@NotNull Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String str = (String) data.get("url");
        String str2 = (String) data.get("httpMethod");
        Map<String, ? extends Object> map = (Map) data.get("requestParameters");
        Map map2 = (Map) data.get("overrideHeaders");
        Object obj = data.get("useGuestAuth");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Object obj2 = data.get("enableTrafficProtection");
        Boolean bool2 = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        l.d<?> dVarS = getRequestBuilder(str, str2, zBooleanValue, map).s();
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                dVarS.t((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (zBooleanValue2) {
            dVarS.o();
        }
        a aVar = disneyLocale;
        if (aVar != null) {
            dVarS.t("Accept-Language", aVar.d());
        }
        if ((Intrinsics.areEqual(str2, "POST") || Intrinsics.areEqual(str2, "PUT")) && map != null) {
            dVarS.m();
        }
        return dVarS;
    }

    public final void init(@NotNull x oAuthApiClient2, @Nullable a disneyLocale2) {
        Intrinsics.checkNotNullParameter(oAuthApiClient2, "oAuthApiClient");
        oAuthApiClient = oAuthApiClient2;
        disneyLocale = disneyLocale2;
    }

    @NotNull
    public final Map<String, Object> transformResponse(@Nullable String response) {
        Gson gsonCreate = new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create();
        Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: com.disney.dpep_networking.util.NetworkingUtils$transformResponse$type$1
        }.getType();
        if (response != null) {
            Map<String, Object> map = (Map) (gsonCreate == null ? gsonCreate.fromJson(response, type) : GsonInstrumentation.fromJson(gsonCreate, response, type));
            if (map != null) {
                return map;
            }
        }
        return MapsKt.emptyMap();
    }
}
