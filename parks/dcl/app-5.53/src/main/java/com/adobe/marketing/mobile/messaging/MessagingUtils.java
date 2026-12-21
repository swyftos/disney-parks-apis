package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.Message;
import com.adobe.marketing.mobile.services.ui.InAppMessage;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MessagingUtils {
    static boolean isNullOrEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    static <T> List<T> createMutableList(T t) {
        return new ArrayList<T>(t) { // from class: com.adobe.marketing.mobile.messaging.MessagingUtils.1
            final /* synthetic */ Object val$element;

            {
                this.val$element = t;
                add(t);
            }
        };
    }

    static <T> List<T> createMutableList(List<T> list) {
        return new ArrayList(list);
    }

    public static Map<Surface, List<Proposition>> updatePropositionMapForSurface(Surface surface, List<Proposition> list, Map<Surface, List<Proposition>> map) {
        if (isNullOrEmpty(list) || map == null) {
            return map;
        }
        HashMap map2 = new HashMap(map);
        List list2 = (List) map2.get(surface);
        List listCreateMutableList = list2 != null ? list2 : createMutableList((List) list);
        if (list2 != null) {
            for (Proposition proposition : list) {
                if (listCreateMutableList.contains(proposition)) {
                    listCreateMutableList.set(listCreateMutableList.indexOf(proposition), proposition);
                } else {
                    listCreateMutableList.add(proposition);
                }
            }
        }
        map2.put(surface, listCreateMutableList);
        return map2;
    }

    public static Map<Surface, List<Proposition>> updatePropositionMapForSurface(Surface surface, Proposition proposition, Map<Surface, List<Proposition>> map) {
        if (proposition == null || map == null) {
            return map;
        }
        HashMap map2 = new HashMap(map);
        List list = (List) map2.get(surface);
        List listCreateMutableList = list != null ? list : createMutableList(proposition);
        if (list != null) {
            listCreateMutableList.add(proposition);
        }
        map2.put(surface, listCreateMutableList);
        return map2;
    }

    public static Surface scopeToSurface(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return null;
        }
        return Surface.fromUriString(str);
    }

    public static Message getMessageForPresentable(Presentable<InAppMessage> presentable) {
        if (presentable == null) {
            return null;
        }
        return PresentableMessageMapper.getInstance().getMessageFromPresentableId(((InAppMessage) presentable.getPresentation()).getId());
    }
}
