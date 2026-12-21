package com.adobe.marketing.mobile.places;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 com.adobe.marketing.mobile.places.PlacesAuthorizationStatus, still in use, count: 1, list:
  (r0v2 com.adobe.marketing.mobile.places.PlacesAuthorizationStatus) from 0x0042: INVOKE (r0v2 com.adobe.marketing.mobile.places.PlacesAuthorizationStatus) VIRTUAL call: com.adobe.marketing.mobile.places.PlacesAuthorizationStatus.stringValue():java.lang.String A[MD:():java.lang.String (m), WRAPPED] (LINE:38)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class PlacesAuthorizationStatus {
    DENIED("denied"),
    ALWAYS("always"),
    UNKNOWN(AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN),
    RESTRICTED("restricted"),
    WHEN_IN_USE("wheninuse");

    static String DEFAULT_VALUE = new PlacesAuthorizationStatus(AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN).stringValue();
    private final String authStatus;
    private static final Map<String, PlacesAuthorizationStatus> lookup = new HashMap();

    public static PlacesAuthorizationStatus valueOf(String str) {
        return (PlacesAuthorizationStatus) Enum.valueOf(PlacesAuthorizationStatus.class, str);
    }

    public static PlacesAuthorizationStatus[] values() {
        return (PlacesAuthorizationStatus[]) $VALUES.clone();
    }

    static {
        for (PlacesAuthorizationStatus placesAuthorizationStatus : values()) {
            lookup.put(placesAuthorizationStatus.stringValue(), placesAuthorizationStatus);
        }
    }

    private PlacesAuthorizationStatus(String str) {
        super(str, i);
        this.authStatus = str;
    }

    public String stringValue() {
        return this.authStatus;
    }

    static PlacesAuthorizationStatus get(String str) {
        return lookup.get(str);
    }

    static boolean isValidStatus(String str) {
        return lookup.containsKey(str);
    }
}
