package com.baidu.platform.comapi.util;

import android.text.TextUtils;
import com.baidu.mapapi.map.EncodePointType;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.t;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class g {

    private static class a {
        private static g a = new g();
    }

    public static g a() {
        return a.a;
    }

    private ArrayList<LatLng> c(String str) {
        return new t().e(str);
    }

    public ArrayList<LatLng> b(String str) {
        return new t().d(str);
    }

    public ArrayList<LatLng> a(String str, int i) {
        if (!TextUtils.isEmpty(str) && i != EncodePointType.NONE.ordinal()) {
            if (i == EncodePointType.BUILDINGINFO.ordinal()) {
                return b(str);
            }
            if (i == EncodePointType.AOI.ordinal()) {
                return a(str);
            }
            if (i == EncodePointType.RECOGNIZE_AOI.ordinal()) {
                return c(str);
            }
        }
        return null;
    }

    private ArrayList<LatLng> a(String str) {
        return new t().b(str);
    }
}
