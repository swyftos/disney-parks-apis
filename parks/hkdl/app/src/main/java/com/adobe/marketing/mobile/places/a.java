package com.adobe.marketing.mobile.places;

import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 com.adobe.marketing.mobile.places.a, still in use, count: 1, list:
  (r0v2 com.adobe.marketing.mobile.places.a) from 0x0042: INVOKE (r0v2 com.adobe.marketing.mobile.places.a) VIRTUAL call: com.adobe.marketing.mobile.places.a.stringValue():java.lang.String A[MD:():java.lang.String (m), WRAPPED]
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
/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class a {
    DENIED("denied"),
    ALWAYS("always"),
    UNKNOWN("unknown"),
    RESTRICTED("restricted"),
    WHEN_IN_USE("wheninuse");

    static String DEFAULT_VALUE = new a("unknown").stringValue();
    private final String authStatus;
    private static final Map<String, a> lookup = new HashMap();

    static {
        for (a aVar : values()) {
            lookup.put(aVar.stringValue(), aVar);
        }
    }

    private a(String str) {
        super(str, i);
        this.authStatus = str;
    }

    static a get(String str) {
        return lookup.get(str);
    }

    static boolean isValidStatus(String str) {
        return lookup.containsKey(str);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public String stringValue() {
        return this.authStatus;
    }
}
