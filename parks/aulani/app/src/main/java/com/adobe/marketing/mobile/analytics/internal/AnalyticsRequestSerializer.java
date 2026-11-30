package com.adobe.marketing.mobile.analytics.internal;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.util.DataReader;
import com.disney.id.android.Guest;
import com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnalyticsRequestSerializer.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsRequestSerializer;", "", "()V", "Companion", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AnalyticsRequestSerializer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int REQUEST_STRINGBUILDER_CAPACITY = 2048;

    /* JADX INFO: compiled from: AnalyticsRequestSerializer.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JA\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0000¢\u0006\u0002\b\fJ-\u0010\r\u001a\u0004\u0018\u00010\u00062\u001c\u0010\u000e\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010\u0018\u00010\u000fH\u0000¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsRequestSerializer$Companion;", "", "()V", "REQUEST_STRINGBUILDER_CAPACITY", "", "buildRequest", "", "state", "Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsState;", Guest.DATA, "", "vars", "buildRequest$analytics_phoneRelease", "generateAnalyticsCustomerIdString", "visitorIDs", "", "", "generateAnalyticsCustomerIdString$analytics_phoneRelease", "serializeAuthenticationKeyForAnalyticsID", DeepLinkResortHybrid.ID_TYPE, "serializeIdentifierKeyForAnalyticsID", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String buildRequest$analytics_phoneRelease(AnalyticsState state, Map<String, String> data, Map<String, String> vars) {
            Intrinsics.checkNotNullParameter(state, "state");
            HashMap map = vars == null ? new HashMap() : new HashMap(vars);
            if (data != null) {
                Iterator<Map.Entry<String, String>> it = data.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, String> next = it.next();
                    String key = next.getKey();
                    String value = next.getValue();
                    if (key == null) {
                        it.remove();
                    } else if (StringsKt.startsWith$default(key, AnalyticsConstants.VAR_ESCAPE_PREFIX, false, 2, (Object) null)) {
                        String strSubstring = key.substring(2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                        map.put(strSubstring, value);
                        it.remove();
                    }
                }
            }
            ContextData contextDataTranslateContextData = ContextDataUtil.translateContextData(data);
            Intrinsics.checkNotNullExpressionValue(contextDataTranslateContextData, "translateContextData(data)");
            map.put(AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, contextDataTranslateContextData);
            StringBuilder sb = new StringBuilder(AnalyticsRequestSerializer.REQUEST_STRINGBUILDER_CAPACITY);
            sb.append("ndh=1");
            if (state.isVisitorIDServiceEnabled() && state.getSerializedVisitorIDsList() != null) {
                sb.append(state.getSerializedVisitorIDsList());
            }
            ContextDataUtil.serializeToQueryString(map, sb);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "requestString.toString()");
            return string;
        }

        public final String generateAnalyticsCustomerIdString$analytics_phoneRelease(List<? extends Map<String, ? extends Object>> visitorIDs) {
            if (visitorIDs == null) {
                return null;
            }
            HashMap map = new HashMap();
            for (Map<String, ? extends Object> map2 : visitorIDs) {
                String strOptString = DataReader.optString(map2, AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID_TYPE, null);
                if (strOptString != null) {
                    HashMap map3 = map;
                    String strSerializeIdentifierKeyForAnalyticsID = serializeIdentifierKeyForAnalyticsID(strOptString);
                    String strOptString2 = DataReader.optString(map2, AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID, null);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(visitorID, Ana…ntity.VisitorID.ID, null)");
                    map3.put(strSerializeIdentifierKeyForAnalyticsID, strOptString2);
                    map3.put(serializeAuthenticationKeyForAnalyticsID(strOptString), String.valueOf(DataReader.optInt(map2, AnalyticsConstants.EventDataKeys.Identity.VisitorID.STATE, 0)));
                }
            }
            HashMap map4 = new HashMap();
            ContextData contextDataTranslateContextData = ContextDataUtil.translateContextData(map);
            Intrinsics.checkNotNullExpressionValue(contextDataTranslateContextData, "translateContextData(visitorIdMap)");
            map4.put("cid", contextDataTranslateContextData);
            StringBuilder sb = new StringBuilder(AnalyticsRequestSerializer.REQUEST_STRINGBUILDER_CAPACITY);
            ContextDataUtil.serializeToQueryString(map4, sb);
            return sb.toString();
        }

        private final String serializeIdentifierKeyForAnalyticsID(String idType) {
            return idType + ".id";
        }

        private final String serializeAuthenticationKeyForAnalyticsID(String idType) {
            return idType + ".as";
        }
    }
}
