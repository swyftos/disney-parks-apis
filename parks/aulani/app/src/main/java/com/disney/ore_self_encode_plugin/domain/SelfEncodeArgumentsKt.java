package com.disney.ore_self_encode_plugin.domain;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.self_encode_core.encode.EncodingDetails;
import com.disney.wdpro.self_encode_core.encode.MediaDetails;
import com.disney.wdpro.self_encode_core.encode.MediaIdentifier;
import com.disney.wdpro.self_encode_core.encode.TrackError;
import com.disney.wdpro.self_encode_core.encode.TrackResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: SelfEncodeArguments.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u0003\u0018\u00010\u0003\u001a\u001a\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u0007"}, d2 = {"getTrackResponseFromMap", "Lcom/disney/wdpro/self_encode_core/encode/TrackResponse;", "arguments", "", "", "getTrackErrorFromMap", "Lcom/disney/wdpro/self_encode_core/encode/TrackError;", "ore_self_encode_plugin_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class SelfEncodeArgumentsKt {
    public static final TrackResponse getTrackResponseFromMap(Map<String, ?> map) {
        ArrayList arrayListEmptyList;
        Object obj = map != null ? map.get("mediaDetails") : null;
        Map map2 = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map2 != null ? map2.get("mediaIdentifiers") : null;
        List list = obj2 instanceof List ? (List) obj2 : null;
        Map map3 = (Map) (map != null ? map.get("encodingDetails") : null);
        Object obj3 = map != null ? map.get("associated") : null;
        Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        Object obj4 = map != null ? map.get("diversifiedKey") : null;
        String str = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = map != null ? map.get("rfidData") : null;
        String str2 = obj5 instanceof String ? (String) obj5 : null;
        Object obj6 = map3 != null ? map3.get("encodingMessage") : null;
        String str3 = obj6 instanceof String ? (String) obj6 : null;
        if (str3 == null) {
            str3 = "";
        }
        Object obj7 = map3 != null ? map3.get("encodingStatus") : null;
        String str4 = obj7 instanceof String ? (String) obj7 : null;
        if (str4 == null) {
            str4 = "";
        }
        EncodingDetails encodingDetails = new EncodingDetails(str3, str4);
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (Object obj8 : list2) {
                Map map4 = obj8 instanceof Map ? (Map) obj8 : null;
                Object obj9 = map4 != null ? map4.get("type") : null;
                String str5 = obj9 instanceof String ? (String) obj9 : null;
                if (str5 == null) {
                    str5 = "";
                }
                Object obj10 = map4 != null ? map4.get("value") : null;
                String str6 = obj10 instanceof String ? (String) obj10 : null;
                if (str6 == null) {
                    str6 = "";
                }
                arrayList.add(new MediaIdentifier(str6, str5));
            }
            arrayListEmptyList = arrayList;
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        Object obj11 = map2 != null ? map2.get(SelfEncodeEventsKt.MEDIA_PRODUCT_ID_ATTRIBUTE) : null;
        String str7 = obj11 instanceof String ? (String) obj11 : null;
        return new TrackResponse(bool, str, str2, encodingDetails, new MediaDetails(arrayListEmptyList, str7 != null ? str7 : ""));
    }

    public static final TrackError getTrackErrorFromMap(Map<String, ?> map) {
        Object obj = map != null ? map.get(NewRelicUtils.CODE_KEY) : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 0;
        Object obj2 = map != null ? map.get("errMessage") : null;
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            str = "";
        }
        return new TrackError(str, iIntValue);
    }
}
