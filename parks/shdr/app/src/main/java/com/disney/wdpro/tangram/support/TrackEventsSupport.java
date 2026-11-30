package com.disney.wdpro.tangram.support;

import android.util.LruCache;
import android.view.View;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.TrackingData;
import com.disney.wdpro.tangram.util.TangramUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\b&\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ \u0010\u0010\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00112\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ \u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00112\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0014\u001a\u00020\u0005¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/tangram/support/TrackEventsSupport;", "Lcom/disney/wdpro/tangram/support/CellTrackHandle;", "<init>", "()V", "onTracking", "", "targetView", "Landroid/view/View;", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "eventType", "Lcom/disney/wdpro/tangram/support/TrackEventsSupport$TrackType;", "getActionKey", "", "trackData", "Lcom/disney/wdpro/tangram/config/model/TrackingData;", "getActionData", "", "getStateKey", "getStateData", "destroy", "Companion", "TrackType", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TrackEventsSupport implements CellTrackHandle {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/tangram/support/TrackEventsSupport$TrackType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "ACTION", "STATE", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum TrackType {
        ACTION("click"),
        STATE("view");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String type;

        TrackType(String str) {
            this.type = str;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }
    }

    public final void destroy() {
    }

    public final Map<String, String> getActionData(BaseData baseData) {
        Map<String, String> trackClickDataMap;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (baseData != null && (trackClickDataMap = baseData.getTrackClickDataMap()) != null) {
            concurrentHashMap.putAll(trackClickDataMap);
        }
        return concurrentHashMap;
    }

    public final String getActionKey(TrackingData trackData) {
        if (trackData != null) {
            return trackData.getClickEvent();
        }
        return null;
    }

    public final Map<String, String> getStateData(BaseData baseData) {
        Map<String, String> trackViewDataMap;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (baseData != null && (trackViewDataMap = baseData.getTrackViewDataMap()) != null) {
            concurrentHashMap.putAll(trackViewDataMap);
        }
        return concurrentHashMap;
    }

    public final String getStateKey(TrackingData trackData) {
        if (trackData != null) {
            return trackData.getViewEvent();
        }
        return null;
    }

    public final void onTracking(View targetView, BaseData baseData, TrackType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String str = "onTracking" + (targetView != null ? targetView.hashCode() : 0);
        LruCache<String, Long> lruCache = TangramUtils.clickLruCache;
        Long l = lruCache.get(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        lruCache.put(str, Long.valueOf(jCurrentTimeMillis));
        TrackingData andFillTrackData = baseData != null ? baseData.getAndFillTrackData() : null;
        if (eventType != TrackType.ACTION || !Intrinsics.areEqual(andFillTrackData, TangramUtils.INSTANCE.getPreviousTrackData()) || l == null || jCurrentTimeMillis - l.longValue() >= 100) {
            TangramUtils.INSTANCE.setPreviousTrackData(andFillTrackData);
            onTrackHandle(targetView, baseData, eventType);
        }
    }
}
