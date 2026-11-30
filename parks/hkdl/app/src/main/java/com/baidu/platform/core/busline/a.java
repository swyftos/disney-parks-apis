package com.baidu.platform.core.busline;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.busline.BusLineResult;
import com.baidu.mapapi.search.busline.OnGetBusLineSearchResultListener;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a extends com.baidu.platform.base.b {
    @Override // com.baidu.platform.base.b
    public SearchResult a(String str) {
        BusLineResult busLineResult = new BusLineResult();
        if (str == null || str.equals("")) {
            busLineResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return busLineResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("SDK_InnerError")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                    busLineResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                    return busLineResult;
                }
                if (jSONObjectOptJSONObject.has("httpStateError")) {
                    String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                    if (strOptString.equals("NETWORK_ERROR")) {
                        busLineResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                        return busLineResult;
                    }
                    if (strOptString.equals("REQUEST_ERROR")) {
                        busLineResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                        return busLineResult;
                    }
                    busLineResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                    return busLineResult;
                }
            }
            if (!a(str, busLineResult, true) && !a(str, busLineResult)) {
                busLineResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            }
            return busLineResult;
        } catch (Exception unused) {
            busLineResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return busLineResult;
        }
    }

    public boolean a(String str, BusLineResult busLineResult) {
        JSONObject jSONObjectOptJSONObject;
        int i;
        int i2 = 0;
        if (str == null || "".equals(str)) {
            return false;
        }
        try {
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(str).optJSONObject("result");
            if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("line_detail")) == null) {
                return false;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
            try {
                busLineResult.setStartTime(simpleDateFormat.parse(jSONObjectOptJSONObject.optString("start_time")));
                busLineResult.setEndTime(simpleDateFormat.parse(jSONObjectOptJSONObject.optString("end_time")));
            } catch (ParseException e) {
                e.printStackTrace();
            }
            busLineResult.setBusLineName(jSONObjectOptJSONObject.optString(MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME));
            busLineResult.setMonthTicket(jSONObjectOptJSONObject.optInt("is_mon_ticket") == 1);
            busLineResult.setUid(jSONObjectOptJSONObject.optString("uid"));
            busLineResult.setBusCompany(jSONObjectOptJSONObject.optString("company"));
            busLineResult.setRawName(jSONObjectOptJSONObject.optString("raw_name"));
            busLineResult.setBasePrice(jSONObjectOptJSONObject.optInt("ticket_price") / 100.0f);
            busLineResult.setLineDirection(jSONObjectOptJSONObject.optString("line_direction"));
            busLineResult.setMaxPrice(jSONObjectOptJSONObject.optInt("max_price") / 100.0f);
            busLineResult.setLineType(jSONObjectOptJSONObject.optInt("line_type"));
            busLineResult.setTimeTable(jSONObjectOptJSONObject.optString("time_table"));
            busLineResult.setCityId(jSONObjectOptJSONObject.optInt("city_id"));
            busLineResult.setKindType(jSONObjectOptJSONObject.optInt("kind_type"));
            ArrayList arrayList = new ArrayList();
            List<List<LatLng>> listDecodeLocationList2D = CoordUtil.decodeLocationList2D(jSONObjectOptJSONObject.optString(MapBundleKey.MapObjKey.OBJ_GEO));
            if (listDecodeLocationList2D != null) {
                for (List<LatLng> list : listDecodeLocationList2D) {
                    BusLineResult.BusStep busStep = new BusLineResult.BusStep();
                    busStep.setWayPoints(list);
                    arrayList.add(busStep);
                }
            }
            if (arrayList.size() > 0) {
                busLineResult.setSteps(arrayList);
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("stations");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList2 = new ArrayList();
                int i3 = 0;
                while (i3 < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject3 == null) {
                        i = i2;
                    } else {
                        BusLineResult.BusStation busStation = new BusLineResult.BusStation();
                        busStation.setTitle(jSONObjectOptJSONObject3.optString(MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME));
                        busStation.setLocation(CoordUtil.decodeLocation(jSONObjectOptJSONObject3.optString(MapBundleKey.MapObjKey.OBJ_GEO)));
                        busStation.setUid(jSONObjectOptJSONObject3.optString("uid"));
                        arrayList2.add(busStation);
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("subways");
                        if (jSONArrayOptJSONArray2 != null) {
                            ArrayList arrayList3 = new ArrayList();
                            int i4 = i2;
                            while (i4 < jSONArrayOptJSONArray2.length()) {
                                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i4);
                                if (jSONObjectOptJSONObject4 != null) {
                                    BusLineResult.BusStation.BusSubway busSubway = new BusLineResult.BusStation.BusSubway();
                                    busSubway.setName(jSONObjectOptJSONObject4.optString(MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME));
                                    busSubway.setBackgroundColor(jSONObjectOptJSONObject4.optString("background_color"));
                                    arrayList3.add(busSubway);
                                }
                                i4++;
                                i2 = i2;
                            }
                            i = i2;
                            busStation.setSubways(arrayList3);
                        } else {
                            i = i2;
                        }
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray("transfer");
                        if (jSONArrayOptJSONArray3 != null) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i5 = i; i5 < jSONArrayOptJSONArray3.length(); i5++) {
                                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray3.optJSONObject(i5);
                                if (jSONObjectOptJSONObject5 != null) {
                                    BusLineResult.BusStation.BusTransfer busTransfer = new BusLineResult.BusStation.BusTransfer();
                                    busTransfer.setUid(jSONObjectOptJSONObject5.optString("uid"));
                                    busTransfer.setName(jSONObjectOptJSONObject5.optString(MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME));
                                    arrayList4.add(busTransfer);
                                }
                            }
                            busStation.setTransfers(arrayList4);
                        }
                    }
                    i3++;
                    i2 = i;
                }
                if (arrayList2.size() > 0) {
                    busLineResult.setStations(arrayList2);
                }
            }
            busLineResult.error = SearchResult.ERRORNO.NO_ERROR;
            return true;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.baidu.platform.base.b
    public void a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetBusLineSearchResultListener)) {
            return;
        }
        ((OnGetBusLineSearchResultListener) obj).onGetBusLineResult((BusLineResult) searchResult);
    }
}
