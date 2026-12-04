package com.braze.requests;

import com.disney.id.android.Guest;
import java.util.LinkedHashMap;
import kotlin.collections.M;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.braze.requests.n[], still in use, count: 1, list:
  (r0v1 com.braze.requests.n[]) from 0x009a: INVOKE (r0v2 Ea.a) = (r0v1 com.braze.requests.n[]) STATIC call: Ea.b.a(java.lang.Enum[]):Ea.a (LINE:155)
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n {
    CONTENT_CARD_SYNC("content_cards/sync"),
    FEATURE_FLAG_SYNC("feature_flags/sync"),
    V3_DATA(Guest.DATA),
    TEMPLATE_REQUEST("template"),
    PUSH_DELIVERY_EVENTS("push/delivery_events"),
    GEOFENCE_REFRESH("geofence/request"),
    GEOFENCE_REPORT("geofence/report"),
    PUSH_REDELIVER("push/redeliver"),
    BANNERS_SYNC("banners/sync"),
    SDK_DEBUGGER_INIT("debugger/init"),
    SDK_DEBUGGER_LOG("debugger/log"),
    DUST_CONFIG("dust/config");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f15041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f15042c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15056a;

    static {
        Ea.a aVarA = Ea.b.a(nVarArr);
        f15041b = new m();
        LinkedHashMap linkedHashMap = new LinkedHashMap(Pa.f.c(M.d(kotlin.collections.q.v(aVarA, 10)), 16));
        for (Object obj : aVarA) {
            linkedHashMap.put(((n) obj).f15056a, obj);
        }
        f15042c = linkedHashMap;
    }

    public n(String str) {
        super(str, i);
        this.f15056a = str;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f15055p.clone();
    }
}
