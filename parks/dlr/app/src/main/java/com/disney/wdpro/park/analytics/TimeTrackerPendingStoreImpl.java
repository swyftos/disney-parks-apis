package com.disney.wdpro.park.analytics;

import android.content.Context;
import com.disney.wdpro.commons.utils.y;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00170\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/park/analytics/TimeTrackerPendingStoreImpl;", "Lcom/disney/wdpro/analytics/v;", "Landroid/content/Context;", "appContext", "Lcom/disney/wdpro/commons/utils/y;", "sharedPreferenceUtility", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/y;)V", "", "", "Lcom/disney/wdpro/analytics/r;", "c", "()Ljava/util/Map;", "map", "", "d", "(Ljava/util/Map;)V", "entry", "a", "(Lcom/disney/wdpro/analytics/r;)V", "tag", "remove", "(Ljava/lang/String;)V", "", "additionalAttributes", "b", "(Ljava/lang/String;Ljava/util/Map;)V", "", "readAll", "()Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/utils/y;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TimeTrackerPendingStoreImpl implements com.disney.wdpro.analytics.v {

    @NotNull
    private static final Type MAP_TYPE;

    @NotNull
    public static final String PREF_KEY = "time_tracker_pending_spinners";

    @NotNull
    private final Context appContext;

    @NotNull
    private final y sharedPreferenceUtility;
    public static final int $stable = 8;

    static {
        Type type = new TypeToken<Map<String, ? extends com.disney.wdpro.analytics.r>>() { // from class: com.disney.wdpro.park.analytics.TimeTrackerPendingStoreImpl$Companion$MAP_TYPE$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        MAP_TYPE = type;
    }

    @Inject
    public TimeTrackerPendingStoreImpl(@NotNull Context context, @NotNull y yVar) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(yVar, "sharedPreferenceUtility");
        this.appContext = context;
        this.sharedPreferenceUtility = yVar;
    }

    private final Map<String, com.disney.wdpro.analytics.r> c() {
        Map<String, com.disney.wdpro.analytics.r> map = (Map) this.sharedPreferenceUtility.b(this.appContext, PREF_KEY, (String) null, MAP_TYPE);
        return map == null ? MapsKt.emptyMap() : map;
    }

    private final void d(Map<String, com.disney.wdpro.analytics.r> map) {
        this.sharedPreferenceUtility.d(this.appContext, PREF_KEY, map, MAP_TYPE);
    }

    public void a(@NotNull com.disney.wdpro.analytics.r entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Map<String, com.disney.wdpro.analytics.r> mutableMap = MapsKt.toMutableMap(c());
        mutableMap.put(entry.f(), entry);
        d(mutableMap);
    }

    public void b(@NotNull String tag, @NotNull Map<String, ? extends Object> additionalAttributes) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(additionalAttributes, "additionalAttributes");
        Map<String, com.disney.wdpro.analytics.r> mutableMap = MapsKt.toMutableMap(c());
        com.disney.wdpro.analytics.r rVar = mutableMap.get(tag);
        if (rVar == null) {
            return;
        }
        mutableMap.put(tag, com.disney.wdpro.analytics.r.b(rVar, (String) null, (String) null, (String) null, (String) null, 0L, MapsKt.plus(rVar.c(), additionalAttributes), false, (Integer) null, 223, (Object) null));
        d(mutableMap);
    }

    @NotNull
    public List<com.disney.wdpro.analytics.r> readAll() {
        return CollectionsKt.toList(c().values());
    }

    public void remove(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Map<String, com.disney.wdpro.analytics.r> mutableMap = MapsKt.toMutableMap(c());
        if (mutableMap.remove(tag) == null) {
            return;
        }
        if (mutableMap.isEmpty()) {
            this.sharedPreferenceUtility.e(this.appContext, PREF_KEY);
        } else {
            d(mutableMap);
        }
    }
}
