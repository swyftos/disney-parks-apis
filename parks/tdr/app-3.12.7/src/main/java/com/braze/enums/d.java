package com.braze.enums;

import com.braze.models.IPutIntoJson;
import java.util.LinkedHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.M;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v24 com.braze.enums.d[], still in use, count: 1, list:
  (r1v24 com.braze.enums.d[]) from 0x021c: INVOKE (r1v25 Ea.a) = (r1v24 com.braze.enums.d[]) STATIC call: Ea.b.a(java.lang.Enum[]):Ea.a A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):Ea.a<E extends java.lang.Enum<E>> (m)] (LINE:541)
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d implements IPutIntoJson {
    LOCATION_RECORDED("lr"),
    CUSTOM_EVENT("ce"),
    PURCHASE("p"),
    PUSH_STORY_PAGE_CLICK("cic"),
    PUSH_CLICKED("pc"),
    PUSH_ACTION_BUTTON_CLICKED("ca"),
    /* JADX INFO: Fake field, exist only in values array */
    INTERNAL("i"),
    INTERNAL_ERROR("ie"),
    GEOFENCE("g"),
    CONTENT_CARDS_CLICK("ccc"),
    CONTENT_CARDS_IMPRESSION("cci"),
    CONTENT_CARDS_CONTROL_IMPRESSION("ccic"),
    CONTENT_CARDS_DISMISS("ccd"),
    INCREMENT("inc"),
    ADD_TO_CUSTOM_ATTRIBUTE_ARRAY("add"),
    REMOVE_FROM_CUSTOM_ATTRIBUTE_ARRAY("rem"),
    SET_CUSTOM_ATTRIBUTE_ARRAY("set"),
    INAPP_MESSAGE_IMPRESSION("si"),
    INAPP_MESSAGE_CONTROL_IMPRESSION("iec"),
    INAPP_MESSAGE_CLICK("sc"),
    INAPP_MESSAGE_BUTTON_CLICK("sbc"),
    /* JADX INFO: Fake field, exist only in values array */
    TEST_TYPE("message_extras"),
    USER_ALIAS("uae"),
    SESSION_START("ss"),
    SESSION_END("se"),
    /* JADX INFO: Fake field, exist only in values array */
    TEST_TYPE("tt"),
    LOCATION_CUSTOM_ATTRIBUTE_ADD("lcaa"),
    LOCATION_CUSTOM_ATTRIBUTE_REMOVE("lcar"),
    NESTED_CUSTOM_ATTRIBUTE_MERGE("ncam"),
    SUBSCRIPTION_GROUP_UPDATE("sgu"),
    FEATURE_FLAG_IMPRESSION_EVENT("ffi"),
    BANNER_IMPRESSION_EVENT("bi"),
    BANNER_CLICK_EVENT("bc"),
    PUSH_DELIVERY_EVENT("pde"),
    UNKNOWN("");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f23845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f23846c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23870a;

    static {
        Ea.a aVarA = Ea.b.a(dVarArr);
        f23845b = new c();
        LinkedHashMap linkedHashMap = new LinkedHashMap(Pa.f.c(M.d(C4423q.v(aVarA, 10)), 16));
        for (Object obj : aVarA) {
            linkedHashMap.put(((d) obj).f23870a, obj);
        }
        f23846c = linkedHashMap;
    }

    public d(String str) {
        super(str, i);
        this.f23870a = str;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f23844J.clone();
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getPropertiesJSONObject() {
        return this.f23870a;
    }
}
