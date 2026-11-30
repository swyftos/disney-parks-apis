package com.baidu.platform.base;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.district.DistrictResult;
import com.baidu.mapsdkplatform.comapi.util.AlgorithmUtil;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.a.e.e;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public abstract class a {
    private AsyncHttpClient a = new AsyncHttpClient();
    private Handler b = new Handler(Looper.getMainLooper());
    protected final Lock c = new ReentrantLock();
    private boolean d = true;
    private DistrictResult e = null;
    private SearchType f;

    /* JADX INFO: renamed from: com.baidu.platform.base.a$a, reason: collision with other inner class name */
    class C0117a extends HttpClient.ProtoResultCallback {
        final /* synthetic */ com.baidu.platform.base.b a;
        final /* synthetic */ c b;
        final /* synthetic */ Object c;

        C0117a(com.baidu.platform.base.b bVar, c cVar, Object obj) {
            this.a = bVar;
            this.b = cVar;
            this.c = obj;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            a.this.a(httpStateError, this.b.a(), this.a, this.c);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x001f  */
        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) {
            String str2;
            if (a.this.b(str)) {
                str2 = str;
            } else {
                String strC = this.a instanceof e ? a.this.c(str) : "";
                if (TextUtils.isEmpty(strC)) {
                    str2 = str;
                } else {
                    str2 = strC;
                }
            }
            a.this.a(str2, this.b.a(), this.a, this.c, a.this.a, this);
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.baidu.platform.base.b a;
        final /* synthetic */ SearchResult b;
        final /* synthetic */ Object c;

        b(com.baidu.platform.base.b bVar, SearchResult searchResult, Object obj) {
            this.a = bVar;
            this.b = searchResult;
            this.c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) {
                a.this.c.lock();
                try {
                    this.a.a(this.b, this.c);
                } finally {
                    a.this.c.unlock();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(String str) {
        byte[] urlNeedInfo = {102, 97, 105, 108, 100};
        try {
            urlNeedInfo = AlgorithmUtil.getUrlNeedInfo(AppMD5.getUrlNeedInfo(), AppMD5.getUrlNeedInfo(), Base64.decode(str.getBytes(), 0));
        } catch (Exception unused) {
            LogInstrumentation.e("BaseSearch", "transform result failed");
        }
        return new String(urlNeedInfo).trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        int iPermissionCheck;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") && !jSONObject.has("status_sp")) {
                return true;
            }
            int i = jSONObject.has("status") ? jSONObject.getInt("status") : jSONObject.getInt("status_sp");
            if ((i != 105 && i != 106) || (iPermissionCheck = PermissionCheck.permissionCheck()) == 0) {
                return true;
            }
            LogInstrumentation.e("BaseSearch", "permissionCheck result is: " + iPermissionCheck);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    protected boolean a(c cVar, Object obj, com.baidu.platform.base.b bVar) {
        if (bVar == null) {
            LogInstrumentation.e(a.class.getSimpleName(), "The SearchParser is null, must be applied.");
            return false;
        }
        SearchType searchTypeA = bVar.a();
        this.f = searchTypeA;
        String strB = cVar.b(searchTypeA);
        if (strB == null) {
            LogInstrumentation.e("BaseSearch", "The sendurl is: " + strB);
            a(bVar.a("{SDK_InnerError:{PermissionCheckError:Error}}"), obj, bVar);
            return false;
        }
        if (this.f == SearchType.INTEGRAL_ROUTE && !PermissionUtils.getInstance().isIntegralRoutePlanAuthorized()) {
            LogInstrumentation.e("BaseSearch", "isIntegralRoutePlanAuthorized is false");
            a(bVar.a("{SDK_InnerError:{NO_ADVANCED_PERMISSION:IntegralRoutePlanAuthorized}}"), obj, bVar);
            return false;
        }
        this.a.get(strB, new C0117a(bVar, cVar, obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, com.baidu.platform.base.b bVar, Object obj, AsyncHttpClient asyncHttpClient, HttpClient.ProtoResultCallback protoResultCallback) {
        SearchResult searchResultA = bVar.a(str);
        if (searchResultA != null) {
            searchResultA.setCustomExtra(str2);
        }
        searchResultA.status = a(str);
        if (a(bVar, searchResultA)) {
            a(asyncHttpClient, protoResultCallback, searchResultA);
            return;
        }
        if (bVar instanceof com.baidu.platform.a.d.b) {
            DistrictResult districtResult = this.e;
            if (districtResult != null) {
                DistrictResult districtResult2 = (DistrictResult) searchResultA;
                districtResult2.setCityCode(districtResult.getCityCode());
                districtResult2.setCenterPt(this.e.getCenterPt());
            }
            a(searchResultA, obj, bVar);
            this.d = true;
            this.e = null;
            ((com.baidu.platform.a.d.b) bVar).a(false);
            return;
        }
        a(searchResultA, obj, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(HttpClient.HttpStateError httpStateError, String str, com.baidu.platform.base.b bVar, Object obj) {
        SearchResult searchResultA = bVar.a("{SDK_InnerError:{httpStateError:" + httpStateError + "}}");
        if (searchResultA != null) {
            searchResultA.setCustomExtra(str);
        }
        a(searchResultA, obj, bVar);
    }

    private void a(SearchResult searchResult, Object obj, com.baidu.platform.base.b bVar) {
        this.b.post(new b(bVar, searchResult, obj));
    }

    private boolean a(com.baidu.platform.base.b bVar, SearchResult searchResult) {
        if (!(bVar instanceof com.baidu.platform.a.d.b)) {
            return false;
        }
        DistrictResult districtResult = (DistrictResult) searchResult;
        if (SearchResult.ERRORNO.RESULT_NOT_FOUND != districtResult.error || districtResult.getCityName() == null || !this.d) {
            return false;
        }
        this.d = false;
        this.e = districtResult;
        ((com.baidu.platform.a.d.b) bVar).a(true);
        return true;
    }

    private void a(AsyncHttpClient asyncHttpClient, HttpClient.ProtoResultCallback protoResultCallback, SearchResult searchResult) {
        asyncHttpClient.get(new com.baidu.platform.a.d.c(((DistrictResult) searchResult).getCityName()).b(this.f), protoResultCallback);
    }

    private int a(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("status")) {
                    return jSONObject.getInt("status");
                }
                if (jSONObject.has("status_sp")) {
                    return jSONObject.getInt("status_sp");
                }
                if (!jSONObject.has("result") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("result")) == null) {
                    return 10204;
                }
                return jSONObjectOptJSONObject.optInt("error");
            } catch (JSONException unused) {
                LogInstrumentation.e("BaseSearch", "Create JSONObject failed when get response result status");
            }
        }
        return 10204;
    }
}
