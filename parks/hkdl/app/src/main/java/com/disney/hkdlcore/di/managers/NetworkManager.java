package com.disney.hkdlcore.di.managers;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.di.interfaces.HKDLCoreEnvironmentProvider;
import com.disney.hkdlcore.networks.NetworkClient;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.squareup.moshi.q;
import java.lang.reflect.Type;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JÕ\u0001\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"\"\u0004\b\u0000\u0010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0018\b\u0002\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0019\b\u0002\u0010!\u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d¢\u0006\u0002\b H\u0086@¢\u0006\u0004\b#\u0010$J\u008c\u0001\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\"\"\u0004\b\u0000\u0010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0018\b\u0002\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00112\b\b\u0002\u0010%\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+¨\u0006,"}, d2 = {"Lcom/disney/hkdlcore/di/managers/NetworkManager;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/networks/NetworkClient;", "networkClient", "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;", "envProvider", "<init>", "(Lcom/disney/hkdlcore/networks/NetworkClient;Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;)V", "T", "Lcom/disney/hkdlcore/data/datasource/entity/NetworkDomain;", "domain", C4Constants.LogDomain.DEFAULT, "pathPrefix", "endPoint", "Lcom/disney/hkdlcore/data/datasource/entity/HTTPMethod;", "httpMethod", "profileA2SAccessToken", C4Constants.LogDomain.DEFAULT, "requestParams", "requestBody", "Ljava/lang/Class;", "responseType", "Ljava/lang/reflect/Type;", "subTypes", C4Constants.LogDomain.DEFAULT, "withAkamaiHeader", "withCustomHeader", "Lcom/disney/hkdlcore/networks/decoder/DecoderType;", "decoderType", "Lkotlin/Function1;", "Lcom/squareup/moshi/q$b;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ExtensionFunctionType;", "modifyMoshiBuilder", "Lcom/disney/hkdlcore/data/datasource/entity/HttpResult;", "request", "(Lcom/disney/hkdlcore/data/datasource/entity/NetworkDomain;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlcore/data/datasource/entity/HTTPMethod;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;ZLjava/util/Map;Lcom/disney/hkdlcore/networks/decoder/DecoderType;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isJsonFileDownload", "requestFile", "(Lcom/disney/hkdlcore/data/datasource/entity/NetworkDomain;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlcore/data/datasource/entity/HTTPMethod;Ljava/lang/String;Ljava/lang/Class;ZLjava/util/Map;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBaseUrl", "(Lcom/disney/hkdlcore/data/datasource/entity/NetworkDomain;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/hkdlcore/networks/NetworkClient;", "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NetworkManager {
    public static final int $stable = 8;
    private final HKDLCoreEnvironmentProvider envProvider;
    private final NetworkClient networkClient;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkDomain.values().length];
            try {
                iArr[NetworkDomain.UDS_SVC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkDomain.A2S_SVC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkDomain.WEBC_STORE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkDomain.PROFILE_IDP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NetworkDomain.PROFILE_SVC_V3.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NetworkDomain.EMPTY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public NetworkManager(NetworkClient networkClient, HKDLCoreEnvironmentProvider hKDLCoreEnvironmentProvider) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        Intrinsics.checkNotNullParameter(hKDLCoreEnvironmentProvider, "envProvider");
        this.networkClient = networkClient;
        this.envProvider = hKDLCoreEnvironmentProvider;
    }

    public static /* synthetic */ String getBaseUrl$default(NetworkManager networkManager, NetworkDomain networkDomain, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return networkManager.getBaseUrl(networkDomain, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$0(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object requestFile$default(NetworkManager networkManager, NetworkDomain networkDomain, String str, String str2, HTTPMethod hTTPMethod, String str3, Class cls, boolean z, Map map, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            networkDomain = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 64) != 0) {
            z = true;
        }
        if ((i & 128) != 0) {
            map = null;
        }
        if ((i & 256) != 0) {
            z2 = true;
        }
        return networkManager.requestFile(networkDomain, str, str2, hTTPMethod, str3, cls, z, map, z2, continuation);
    }

    public final String getBaseUrl(NetworkDomain domain, String pathPrefix) {
        if (pathPrefix == null) {
            pathPrefix = C4Constants.LogDomain.DEFAULT;
        }
        switch (domain == null ? -1 : WhenMappings.$EnumSwitchMapping$0[domain.ordinal()]) {
            case 1:
                return this.envProvider.getHKDLBaseUrl() + pathPrefix + NetworkDomain.UDS_SVC.getPath();
            case 2:
                return this.envProvider.getHKDLBaseUrl() + pathPrefix + NetworkDomain.A2S_SVC.getPath();
            case 3:
                return this.envProvider.getHKDLBaseUrl() + pathPrefix + NetworkDomain.WEBC_STORE.getPath();
            case 4:
                return this.envProvider.getHKDLBaseUrl() + pathPrefix + NetworkDomain.PROFILE_IDP.getPath();
            case 5:
                return this.envProvider.getHKDLBaseUrl() + pathPrefix + NetworkDomain.PROFILE_SVC_V3.getPath();
            case 6:
                return pathPrefix;
            default:
                return this.envProvider.getHKDLBaseUrl() + pathPrefix;
        }
    }

    public final <T> Object request(NetworkDomain networkDomain, String str, String str2, HTTPMethod hTTPMethod, String str3, Map<String, String> map, Object obj, Class<T> cls, Type type, boolean z, Map<String, String> map2, DecoderType decoderType, Function1<? super q.b, Unit> function1, Continuation<? super HttpResult<? extends T>> continuation) {
        return this.networkClient.requestWithHttpMethod(getBaseUrl(networkDomain, str) + str2, hTTPMethod, str3, map, obj, cls, type, z, map2, decoderType, function1, continuation);
    }

    public final <T> Object requestFile(NetworkDomain networkDomain, String str, String str2, HTTPMethod hTTPMethod, String str3, Class<T> cls, boolean z, Map<String, String> map, boolean z2, Continuation<? super HttpResult<? extends T>> continuation) {
        return this.networkClient.requestFileWithHttpMethod(getBaseUrl(networkDomain, str) + str2, hTTPMethod, str3, cls, z, map, z2, continuation);
    }
}
