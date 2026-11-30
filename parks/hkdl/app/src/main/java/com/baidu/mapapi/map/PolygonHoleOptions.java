package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class PolygonHoleOptions extends HoleOptions {
    private List<LatLng> a;

    public PolygonHoleOptions() {
        this.mHoleType = "polygon";
    }

    public PolygonHoleOptions addPoints(List<LatLng> list) {
        if (list == null || list.size() < 3) {
            LogInstrumentation.e("baidumapsdk", "PolygonHole's points can not be null or points's size can not be less than three");
            return this;
        }
        this.a = list;
        return this;
    }

    public List<LatLng> getHolePoints() {
        return this.a;
    }
}
