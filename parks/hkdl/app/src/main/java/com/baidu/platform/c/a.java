package com.baidu.platform.c;

import android.text.TextUtils;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.http.wrapper.AsyncResponse;
import com.baidu.mapapi.http.wrapper.HttpManager;
import com.baidu.mapapi.http.wrapper.SignUtils;
import com.baidu.mapapi.search.route.v2.IRoutePlanSearch;
import com.baidu.mapapi.search.route.v2.RoutePlanResultCallback;
import com.baidu.mapapi.search.route.v2.bus.BusRoutePlanOption;
import com.baidu.mapapi.search.route.v2.bus.bean.BusRoutePlanParam;
import com.baidu.mapapi.search.route.v2.bus.bean.BusRoutePlanResponse;
import com.baidu.mapapi.search.route.v2.bus.bean.BusRoutePlanResult;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.platform.util.b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a implements IRoutePlanSearch {
    private static volatile a a;
    private final Map<Class<?>, Object> b = new HashMap();

    /* JADX INFO: renamed from: com.baidu.platform.c.a$a, reason: collision with other inner class name */
    class C0118a implements AsyncResponse.Callback<BusRoutePlanResponse> {
        final /* synthetic */ RoutePlanResultCallback a;

        C0118a(RoutePlanResultCallback routePlanResultCallback) {
            this.a = routePlanResultCallback;
        }

        @Override // com.baidu.mapapi.http.wrapper.AsyncResponse.Callback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(BusRoutePlanResponse busRoutePlanResponse) {
            if (busRoutePlanResponse == null) {
                this.a.failed(-4, "EMPTY_RESULT");
            } else if (busRoutePlanResponse.getStatus() == 0) {
                this.a.success(busRoutePlanResponse.getResult());
            } else {
                this.a.failed(busRoutePlanResponse.getStatus(), busRoutePlanResponse.getMessage());
            }
        }

        @Override // com.baidu.mapapi.http.wrapper.AsyncResponse.Callback
        public void onFailed(Throwable th2) {
            this.a.failed(-5, th2.getMessage());
        }
    }

    private a() {
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return a;
    }

    @Override // com.baidu.mapapi.search.route.v2.IRoutePlanSearch
    public void masstransitSearch(BusRoutePlanOption busRoutePlanOption, RoutePlanResultCallback<BusRoutePlanResult> routePlanResultCallback) {
        if (routePlanResultCallback == null) {
            return;
        }
        if (busRoutePlanOption == null || busRoutePlanOption.getOrigin() == null || busRoutePlanOption.getDestination() == null) {
            routePlanResultCallback.failed(-3, "MISS_PARAM");
            return;
        }
        BusRoutePlanParam busRoutePlanParam = new BusRoutePlanParam();
        busRoutePlanParam.apply(busRoutePlanOption);
        busRoutePlanParam.setTimestamp(Long.valueOf(System.currentTimeMillis() / 1000));
        String authToken = HttpClient.getAuthToken();
        Map<String, String> phoneInfoRaw = HttpClient.getPhoneInfoRaw();
        if (TextUtils.isEmpty(authToken)) {
            if (PermissionCheck.permissionCheck() != 0) {
                routePlanResultCallback.failed(-2, "EMPTY_TOKEN");
                return;
            }
            authToken = HttpClient.getAuthToken();
        }
        busRoutePlanParam.setToken(authToken);
        try {
            busRoutePlanParam.setSign(SignUtils.signParams(busRoutePlanParam, phoneInfoRaw, true));
            com.baidu.platform.c.b.a aVar = (com.baidu.platform.c.b.a) a(com.baidu.platform.c.b.a.class, 1);
            if (aVar == null) {
                routePlanResultCallback.failed(-6, "HOST_NOT_EXIST");
            } else {
                aVar.a(busRoutePlanParam, phoneInfoRaw).setCallback(new C0118a(routePlanResultCallback));
            }
        } catch (Exception e) {
            routePlanResultCallback.failed(-1, e.getMessage());
        }
    }

    private <T> T a(Class<T> cls, int i) {
        if (cls == null) {
            return null;
        }
        if (this.b.containsKey(cls)) {
            return (T) this.b.get(cls);
        }
        HttpManager httpManagerB = b.a().b(i);
        if (httpManagerB == null) {
            return null;
        }
        T t = (T) httpManagerB.getApiInstance(cls);
        this.b.put((Class<?>) cls, t);
        return t;
    }
}
