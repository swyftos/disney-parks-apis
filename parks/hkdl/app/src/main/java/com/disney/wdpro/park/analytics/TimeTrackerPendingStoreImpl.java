package com.disney.wdpro.park.analytics;

import android.content.Context;
import bp.y;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00170\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/park/analytics/TimeTrackerPendingStoreImpl;", "Lqm/t;", "Landroid/content/Context;", "appContext", "Lbp/y;", "sharedPreferenceUtility", "<init>", "(Landroid/content/Context;Lbp/y;)V", "", "", "Lqm/p;", "d", "()Ljava/util/Map;", "map", "", "e", "(Ljava/util/Map;)V", "entry", "c", "(Lqm/p;)V", "tag", "remove", "(Ljava/lang/String;)V", "", "additionalAttributes", "a", "(Ljava/lang/String;Ljava/util/Map;)V", "", "b", "()Ljava/util/List;", "Landroid/content/Context;", "Lbp/y;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class TimeTrackerPendingStoreImpl implements qm.t {
    private static final Type MAP_TYPE;
    private final Context appContext;
    private final y sharedPreferenceUtility;
    public static final int $stable = 8;

    static {
        Type type = new TypeToken<Map<String, ? extends qm.p>>() { // from class: com.disney.wdpro.park.analytics.TimeTrackerPendingStoreImpl$Companion$MAP_TYPE$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        MAP_TYPE = type;
    }

    @Inject
    public TimeTrackerPendingStoreImpl(Context context, y yVar) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(yVar, "sharedPreferenceUtility");
        this.appContext = context;
        this.sharedPreferenceUtility = yVar;
    }

    private final Map<String, qm.p> d() {
        Map<String, qm.p> map = (Map) this.sharedPreferenceUtility.b(this.appContext, "time_tracker_pending_spinners", (String) null, MAP_TYPE);
        return map == null ? MapsKt.emptyMap() : map;
    }

    private final void e(Map<String, qm.p> map) {
        this.sharedPreferenceUtility.d(this.appContext, "time_tracker_pending_spinners", map, MAP_TYPE);
    }

    public void a(String tag, Map<String, ? extends Object> additionalAttributes) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(additionalAttributes, "additionalAttributes");
        Map<String, qm.p> mutableMap = MapsKt.toMutableMap(d());
        qm.p pVar = mutableMap.get(tag);
        if (pVar == null) {
            return;
        }
        mutableMap.put(tag, qm.p.b(pVar, (String) null, (String) null, (String) null, (String) null, 0L, MapsKt.plus(pVar.c(), additionalAttributes), false, (Integer) null, 223, (Object) null));
        e(mutableMap);
    }

    public List<qm.p> b() {
        return CollectionsKt.toList(d().values());
    }

    public void c(qm.p entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Map<String, qm.p> mutableMap = MapsKt.toMutableMap(d());
        mutableMap.put(entry.f(), entry);
        e(mutableMap);
    }

    public void remove(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Map<String, qm.p> mutableMap = MapsKt.toMutableMap(d());
        if (mutableMap.remove(tag) == null) {
            return;
        }
        if (mutableMap.isEmpty()) {
            this.sharedPreferenceUtility.e(this.appContext, "time_tracker_pending_spinners");
        } else {
            e(mutableMap);
        }
    }
}
