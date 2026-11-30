package com.baidu.mapapi.map.offline;

import com.baidu.mapsdkplatform.comapi.map.e;
import com.baidu.mapsdkplatform.comapi.map.j;
import com.baidu.mapsdkplatform.comapi.map.k;
import com.baidu.mapsdkplatform.comapi.map.l;
import com.baidu.mapsdkplatform.comapi.map.m;
import com.baidu.mapsdkplatform.comapi.map.n;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class MKOfflineMap {
    public static final int TYPE_DOWNLOAD_UPDATE = 0;
    public static final int TYPE_NETWORK_ERROR = 2;
    public static final int TYPE_NEW_OFFLINE = 6;
    public static final int TYPE_VER_UPDATE = 4;
    private k a;
    private MKOfflineMapListener b;

    class a implements n {
        a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.n
        public void a(int i, int i2) {
            if (i == 4) {
                ArrayList<MKOLUpdateElement> allUpdateInfo = MKOfflineMap.this.getAllUpdateInfo();
                if (allUpdateInfo != null) {
                    for (MKOLUpdateElement mKOLUpdateElement : allUpdateInfo) {
                        if (mKOLUpdateElement.update) {
                            MKOfflineMap.this.b.onGetOfflineMapState(4, mKOLUpdateElement.cityID);
                        }
                    }
                    return;
                }
                return;
            }
            if (i == 6) {
                MKOfflineMap.this.b.onGetOfflineMapState(6, i2);
                return;
            }
            if (i == 8) {
                MKOfflineMap.this.b.onGetOfflineMapState(0, i2 >> 8);
            } else if (i == 10) {
                MKOfflineMap.this.b.onGetOfflineMapState(2, i2);
            } else {
                if (i != 12) {
                    return;
                }
                MKOfflineMap.this.a.a(true, false);
            }
        }
    }

    public void destroy() {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "1", null);
        this.a.f(0);
        this.a.b((n) null);
        this.a.b();
        e.a();
    }

    public ArrayList<MKOLUpdateElement> getAllUpdateInfo() {
        ArrayList<m> arrayListD = this.a.d();
        if (arrayListD == null) {
            return null;
        }
        ArrayList<MKOLUpdateElement> arrayList = new ArrayList<>();
        Iterator<m> it = arrayListD.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getUpdatElementFromLocalMapElement(it.next().a()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getHotCityList() {
        ArrayList<j> arrayListE = this.a.e();
        if (arrayListE == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<j> it = arrayListE.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getOfflineCityList() {
        ArrayList<j> arrayListC = this.a.c();
        if (arrayListC == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<j> it = arrayListC.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public MKOLUpdateElement getUpdateInfo(int i) {
        m mVarB = this.a.b(i);
        if (mVarB == null) {
            return null;
        }
        return OfflineMapUtil.getUpdatElementFromLocalMapElement(mVarB.a());
    }

    @Deprecated
    public int importOfflineData() {
        return importOfflineData(false);
    }

    public boolean init(MKOfflineMapListener mKOfflineMapListener) {
        e.c();
        k kVarF = k.f();
        this.a = kVarF;
        if (kVarF == null) {
            return false;
        }
        kVarF.a(new a());
        this.b = mKOfflineMapListener;
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "0", null);
        return true;
    }

    public boolean pause(int i) {
        HashMap map = new HashMap();
        map.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "4", map);
        return this.a.e(i);
    }

    public boolean remove(int i) {
        HashMap map = new HashMap();
        map.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "5", map);
        return this.a.c(i);
    }

    public ArrayList<MKOLSearchRecord> searchCity(String str) {
        ArrayList<j> arrayListA = this.a.a(str);
        if (arrayListA == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<j> it = arrayListA.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public boolean start(int i) {
        int i2;
        HashMap map = new HashMap();
        if (this.a == null) {
            map.put("I", "null");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "2", map);
            return false;
        }
        map.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "2", map);
        if (this.a.d() != null) {
            Iterator<m> it = this.a.d().iterator();
            while (it.hasNext()) {
                l lVar = it.next().a;
                if (lVar.a == i) {
                    if (lVar.j || (i2 = lVar.l) == 2 || i2 == 3 || i2 == 6) {
                        return this.a.d(i);
                    }
                    return false;
                }
            }
        }
        return this.a.a(i);
    }

    public boolean update(int i) {
        HashMap map = new HashMap();
        if (this.a == null) {
            map.put("I", "null");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "3", map);
            return false;
        }
        map.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "3", map);
        if (this.a.d() != null) {
            Iterator<m> it = this.a.d().iterator();
            while (it.hasNext()) {
                l lVar = it.next().a;
                if (lVar.a == i) {
                    if (!lVar.j) {
                        break;
                    }
                    return this.a.g(i);
                }
            }
        }
        return false;
    }

    @Deprecated
    public int importOfflineData(boolean z) {
        ArrayList<m> arrayListD = this.a.d();
        int size = arrayListD != null ? arrayListD.size() : 0;
        int i = size;
        this.a.a(z, true);
        ArrayList<m> arrayListD2 = this.a.d();
        if (arrayListD2 != null) {
            size = arrayListD2.size();
        }
        return size - i;
    }
}
