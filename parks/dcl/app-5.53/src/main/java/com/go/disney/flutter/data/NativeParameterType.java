package com.go.disney.flutter.data;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NativeParameterType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\"\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006$"}, d2 = {"Lcom/go/disney/flutter/data/NativeParameterType;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "AUTH_TOKEN", "VALIDATE_TOKEN", "RESERVATION_ID", "AT_HOME_CONFIG", "CORRELATION_ID", "STATEROOMS", "CONVERSATION_ID", "SHIP_NAME", "PROXY_SERVER", "PROXY_PORT", "DCL_CONFIG_PATH", "DCL_BASE_URL", "DELAY_TIME", "MAX_AMOUNT", "CONNECT_MAX_TIME", "SYSTEM_DATE_OVERRIDE", "APP_VERSION", "VOYAGE_NUMBER", "VOYAGE_STATUS", "AT_HOME_STATE_ENGINE", "GENERIC_SDUI_ENDPOINT", WebConstants.SWID, "CONTENT_BASE_URL", "CONTENT_PATH_URL", "SEARCH_LANDING_URL", "SEARCH_RESULTS_URL", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nNativeParameterType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeParameterType.kt\ncom/go/disney/flutter/data/NativeParameterType\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,41:1\n8634#2,2:42\n8894#2,4:44\n*S KotlinDebug\n*F\n+ 1 NativeParameterType.kt\ncom/go/disney/flutter/data/NativeParameterType\n*L\n37#1:42,2\n37#1:44,4\n*E\n"})
public enum NativeParameterType {
    AUTH_TOKEN("authToken"),
    VALIDATE_TOKEN("validateToken"),
    RESERVATION_ID("reservationId"),
    AT_HOME_CONFIG("atHomeConfigValue"),
    CORRELATION_ID("correlationId"),
    STATEROOMS("staterooms"),
    CONVERSATION_ID("conversationId"),
    SHIP_NAME("shipName"),
    PROXY_SERVER("proxyServer"),
    PROXY_PORT("proxyPort"),
    DCL_CONFIG_PATH("dclConfigPath"),
    DCL_BASE_URL("baseUrl"),
    DELAY_TIME("delayTime"),
    MAX_AMOUNT("maxAmount"),
    CONNECT_MAX_TIME("connectMaxTime"),
    SYSTEM_DATE_OVERRIDE("systemDateOverride"),
    APP_VERSION("appVersion"),
    VOYAGE_NUMBER("voyageNumber"),
    VOYAGE_STATUS("voyageStatus"),
    AT_HOME_STATE_ENGINE("atHomeStateEngine"),
    GENERIC_SDUI_ENDPOINT("genericSDUIEndpoint"),
    SWID(AnalyticsConstants.KEY_SWID),
    CONTENT_BASE_URL("contentBaseUrl"),
    CONTENT_PATH_URL("contentPathUrl"),
    SEARCH_LANDING_URL("searchLandingUrl"),
    SEARCH_RESULTS_URL("searchResultsUrl");

    private static final Map<String, NativeParameterType> typeMap;
    private final String type;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    NativeParameterType(String str) {
        this.type = str;
    }

    static {
        NativeParameterType[] nativeParameterTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(nativeParameterTypeArrValues.length), 16));
        for (NativeParameterType nativeParameterType : nativeParameterTypeArrValues) {
            linkedHashMap.put(nativeParameterType.type, nativeParameterType);
        }
        typeMap = linkedHashMap;
    }

    /* JADX INFO: compiled from: NativeParameterType.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/flutter/data/NativeParameterType$Companion;", "", "<init>", "()V", "typeMap", "", "", "Lcom/go/disney/flutter/data/NativeParameterType;", "fromType", "parameterType", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NativeParameterType fromType(String parameterType) {
            Intrinsics.checkNotNullParameter(parameterType, "parameterType");
            return (NativeParameterType) NativeParameterType.typeMap.get(parameterType);
        }
    }
}
