package com.disney.hkdlcore.couchbase;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.OnePlatformActivity;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\bJ\"\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\bR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoHelper;", C4Constants.LogDomain.DEFAULT, "configInfo", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;", "<init>", "(Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;)V", "config", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "getConfig", "()Ljava/util/Map;", "setConfig", "(Ljava/util/Map;)V", "getHKDLConfig", "feature", OnePlatformActivity.KEY_SUB_FEATURE, MethodChannelParams.FACILITY_ID, "getHkdlConfigNavigation", "Lcom/disney/hkdlcore/couchbase/Navigation;", "parameterValue", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class HKDLConfigInfoHelper {
    public static final String KEY_DEEPLINK = "deeplink";
    private Map<String, ? extends Object> config;
    public static final int $stable = 8;

    public HKDLConfigInfoHelper(HKDLConfigInfo hKDLConfigInfo) {
        Intrinsics.checkNotNullParameter(hKDLConfigInfo, "configInfo");
        this.config = hKDLConfigInfo.getData();
    }

    public static /* synthetic */ String getHKDLConfig$default(HKDLConfigInfoHelper hKDLConfigInfoHelper, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHKDLConfig");
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return hKDLConfigInfoHelper.getHKDLConfig(str, str2, str3);
    }

    public final Map<String, Object> getConfig() {
        return this.config;
    }

    public final String getHKDLConfig(String feature, String subFeature, String facilityId) {
        Object orDefault;
        Object obj;
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(subFeature, OnePlatformActivity.KEY_SUB_FEATURE);
        Object obj2 = this.config.get(KEY_DEEPLINK);
        Map map = obj2 instanceof Map ? (Map) obj2 : null;
        if (map != null && (orDefault = map.getOrDefault(feature, null)) != null) {
            orDefault.toString();
            if ((orDefault instanceof Map) && (obj = ((Map) orDefault).get(subFeature)) != null) {
                if (obj instanceof Map) {
                    Map map2 = (Map) obj;
                    if (map2.containsKey(facilityId)) {
                        Object obj3 = map2.get(facilityId);
                        if (obj3 instanceof String) {
                            return (String) obj3;
                        }
                        return null;
                    }
                    Object obj4 = map2.get("default");
                    if (obj4 instanceof String) {
                        return (String) obj4;
                    }
                    return null;
                }
                if (obj instanceof String) {
                    return (String) obj;
                }
            }
            if (orDefault instanceof String) {
                return (String) orDefault;
            }
        }
        return null;
    }

    public final Navigation getHkdlConfigNavigation(String feature, String subFeature, String parameterValue) {
        Object orDefault;
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(subFeature, OnePlatformActivity.KEY_SUB_FEATURE);
        Object obj2 = this.config.get(KEY_DEEPLINK);
        Map map = obj2 instanceof Map ? (Map) obj2 : null;
        if (map != null && (orDefault = map.getOrDefault(feature, null)) != null) {
            orDefault.toString();
            if (!(orDefault instanceof Map) || (obj = ((Map) orDefault).get(subFeature)) == null || !(obj instanceof Map)) {
                return null;
            }
            int size = StringsKt.split$default(subFeature, new String[]{"."}, false, 0, 6, (Object) null).size();
            if (size == 1) {
                Map map2 = (Map) obj;
                Object obj3 = map2.get("type");
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj3;
                Object obj4 = map2.get("key");
                str = obj4 instanceof String ? (String) obj4 : null;
                Object obj5 = map2.get("value");
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                return new Navigation(str2, str, (String) obj5);
            }
            if (size == 2 && parameterValue != null) {
                Map map3 = (Map) obj;
                Object obj6 = map3.get(parameterValue);
                Map map4 = obj6 instanceof Map ? (Map) obj6 : null;
                if (map4 != null) {
                    Object obj7 = map4.get("type");
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                    String str3 = (String) obj7;
                    Object obj8 = map4.get("key");
                    str = obj8 instanceof String ? (String) obj8 : null;
                    Object obj9 = map4.get("value");
                    Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.String");
                    return new Navigation(str3, str, (String) obj9);
                }
                Object obj10 = map3.get("default");
                Map map5 = obj10 instanceof Map ? (Map) obj10 : null;
                if (map5 != null) {
                    Object obj11 = map5.get("type");
                    Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.String");
                    String str4 = (String) obj11;
                    Object obj12 = map5.get("key");
                    str = obj12 instanceof String ? (String) obj12 : null;
                    Object obj13 = map5.get("value");
                    Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.String");
                    return new Navigation(str4, str, (String) obj13);
                }
            }
            return null;
        }
        return null;
    }

    public final void setConfig(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.config = map;
    }
}
