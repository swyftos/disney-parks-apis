package com.baidu.mapapi.search.batch.common;

import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.http.wrapper.AsyncResponse;
import com.baidu.mapapi.http.wrapper.HttpManager;
import com.baidu.mapapi.http.wrapper.ParamsUtils;
import com.baidu.mapapi.search.batch.geocode.ReverseGeoCodeBatchResult;
import com.baidu.mapapi.search.batch.geocode.ReverseGeoCodeResponse;
import com.baidu.mapapi.search.batch.geocode.ReverseGeoParams;
import com.baidu.mapsdkplatform.comapi.util.AlgorithmUtil;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.a.b.a.b;
import com.baidu.platform.comapi.location.CoordinateType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BatchApiManager {
    private static volatile BatchApiManager a;
    private final HttpManager b;
    private final b c;

    class a implements AsyncResponse.Callback<ReverseGeoCodeBatchResult> {
        final /* synthetic */ BatchResultCallback a;

        a(BatchResultCallback batchResultCallback) {
            this.a = batchResultCallback;
        }

        @Override // com.baidu.mapapi.http.wrapper.AsyncResponse.Callback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(ReverseGeoCodeBatchResult reverseGeoCodeBatchResult) {
            if (reverseGeoCodeBatchResult.getStatus() != 0) {
                this.a.onFailed(reverseGeoCodeBatchResult.getStatus(), reverseGeoCodeBatchResult.getMessage());
                return;
            }
            List<String> batchResult = reverseGeoCodeBatchResult.getBatchResult();
            ArrayList arrayList = new ArrayList();
            try {
                Iterator<String> it = batchResult.iterator();
                while (it.hasNext()) {
                    arrayList.add((ReverseGeoCodeResponse) ParamsUtils.toObject(BatchApiManager.this.b(it.next()), ReverseGeoCodeResponse.class));
                }
                this.a.onSuccess(arrayList);
            } catch (Exception e) {
                this.a.onFailed(-1, e.getMessage());
            }
        }

        @Override // com.baidu.mapapi.http.wrapper.AsyncResponse.Callback
        public void onFailed(Throwable th2) {
            this.a.onFailed(-1, th2.getMessage());
        }
    }

    private BatchApiManager() {
        HttpManager httpManager = new HttpManager("https://api.map.baidu.com", "/sdkproxy/v2/lbs_androidsdk");
        this.b = httpManager;
        this.c = (b) httpManager.getApiInstance(b.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        byte[] urlNeedInfo = new byte[0];
        try {
            urlNeedInfo = AlgorithmUtil.getUrlNeedInfo(AppMD5.getUrlNeedInfo(), AppMD5.getUrlNeedInfo(), Base64.decode(str.getBytes(), 0));
        } catch (Exception unused) {
        }
        return new String(urlNeedInfo).trim();
    }

    public static BatchApiManager getInstance() {
        if (a == null) {
            synchronized (BatchApiManager.class) {
                try {
                    if (a == null) {
                        a = new BatchApiManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return a;
    }

    public void reverseGeoCode(List<ReverseGeoParams> list, BatchResultCallback<ReverseGeoCodeResponse> batchResultCallback) {
        if (batchResultCallback == null || list == null || list.isEmpty()) {
            throw new IllegalStateException("BDMapSDKException: batchResultCallback or paramsList is null, please check params first.");
        }
        Iterator<ReverseGeoParams> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getLocation() == null) {
                throw new IllegalArgumentException("BDMapSDKException: Location can not be null");
            }
        }
        HashMap map = new HashMap();
        map.put("coordtype", CoordinateType.BD09LL);
        map.put("pois", "1");
        map.put("extensions_poi", "1");
        map.put("extensions_town", "true");
        map.put("output", "jsonaes");
        map.put("from", "android_map_sdk");
        String authToken = HttpClient.getAuthToken();
        if (TextUtils.isEmpty(authToken)) {
            int iPermissionCheck = PermissionCheck.permissionCheck();
            if (iPermissionCheck != 0) {
                batchResultCallback.onFailed(iPermissionCheck, ErrorMessage.PERMISSION_CHECK_ERROR);
                return;
            }
            authToken = HttpClient.getAuthToken();
        }
        if (TextUtils.isEmpty(authToken)) {
            batchResultCallback.onFailed(-2, "EMPTY_TOKEN");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ReverseGeoParams reverseGeoParams : list) {
            ParamsItem paramsItem = new ParamsItem();
            StringBuilder sb = new StringBuilder();
            try {
                sb.append(a(ParamsUtils.makeQueryString(new Object[]{map, reverseGeoParams}, false)));
                sb.append(HttpClient.getPhoneInfo());
                AppMD5.getSignMD5String(sb.toString());
                paramsItem.setUrl("/reverse_geocoding/v3?" + ((Object) sb));
                paramsItem.setMethod("get");
                arrayList.add(paramsItem);
            } catch (Exception unused) {
                batchResultCallback.onFailed(-3, ErrorMessage.PARAMS_CONVERT_ERROR);
                return;
            }
        }
        BatchParams batchParams = new BatchParams();
        batchParams.setItems(arrayList);
        com.baidu.platform.a.b.a.a aVar = new com.baidu.platform.a.b.a.a();
        aVar.setToken(AppMD5.encodeUrlParamsValue(authToken));
        try {
            aVar.setSign(AppMD5.getSignMD5String("token=" + AppMD5.encodeUrlParamsValue(authToken) + "&body_str=" + AppMD5.encodeUrlParamsValue(ParamsUtils.toJsonString(batchParams, false))));
            this.c.a(batchParams, aVar).setCallback(new a(batchResultCallback));
        } catch (IllegalAccessException unused2) {
            batchResultCallback.onFailed(-4, ErrorMessage.SIGN_CALC_ERROR);
        }
    }

    private String a(String str) throws Exception {
        String strSubstring = str.substring(str.indexOf("location=") + 9, str.indexOf("&", str.indexOf("location=")));
        return TextUtils.isEmpty(strSubstring) ? str : str.replace(strSubstring, Base64.encodeToString(AlgorithmUtil.setUrlNeedInfo(AppMD5.getUrlNeedInfo(), AppMD5.getUrlNeedInfo(), strSubstring.getBytes()), 0).trim());
    }
}
