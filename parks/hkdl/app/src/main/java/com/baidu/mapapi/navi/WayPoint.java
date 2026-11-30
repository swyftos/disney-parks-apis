package com.baidu.mapapi.navi;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class WayPoint {
    private List<WayPointInfo> a;

    public WayPoint(List<WayPointInfo> list) {
        if (list == null) {
            return;
        }
        this.a = list;
    }

    public List<WayPointInfo> getViaPoints() {
        return this.a;
    }
}
