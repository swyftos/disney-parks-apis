package com.baidu.platform.comapi.map.c0.f;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class a {
    protected MapController a;

    public a(MapController mapController) {
        this.a = mapController;
    }

    public void a(com.baidu.platform.comapi.map.c0.e.b bVar) {
    }

    public abstract void a(com.baidu.platform.comapi.map.c0.e.b bVar, Pair<com.baidu.platform.comapi.map.c0.a.d, com.baidu.platform.comapi.map.c0.a.d> pair);

    public abstract void a(com.baidu.platform.comapi.map.c0.e.b bVar, MotionEvent motionEvent);
}
