package com.baidu.platform.comapi.pano;

import android.net.Uri;
import android.text.TextUtils;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    AsyncHttpClient a = new AsyncHttpClient();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.pano.a$a, reason: collision with other inner class name */
    class C0125a extends HttpClient.ProtoResultCallback {
        final /* synthetic */ b a;

        C0125a(b bVar) {
            this.a = bVar;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            this.a.a(httpStateError);
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) {
            this.a.onSuccess(a.this.a(str));
        }
    }

    public interface b<T> {
        void a(HttpClient.HttpStateError httpStateError);

        void onSuccess(T t);
    }

    public void a(String str, b<com.baidu.platform.comapi.pano.b> bVar) {
        Uri.Builder builder = new Uri.Builder();
        if (HttpClient.isHttpsEnable) {
            builder.scheme("https");
        } else {
            builder.scheme("http");
        }
        builder.encodedAuthority("api.map.baidu.com");
        builder.path("/sdkproxy/lbs_androidsdk/pano/v1/");
        a(builder, "qt", "poi");
        a(builder, "uid", str);
        a(builder, "action", "0");
        String authToken = HttpClient.getAuthToken();
        if (authToken == null) {
            bVar.onSuccess(new com.baidu.platform.comapi.pano.b(PanoStateError.PANO_NO_TOKEN));
            return;
        }
        a(builder, "token", authToken);
        this.a.get(a(builder), new C0125a(bVar));
    }

    private void a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    private String a(Uri.Builder builder) {
        Uri.Builder builderBuildUpon = Uri.parse(builder.build().toString() + HttpClient.getPhoneInfo()).buildUpon();
        builderBuildUpon.appendQueryParameter("sign", AppMD5.getSignMD5String(builderBuildUpon.build().getEncodedQuery()));
        return builderBuildUpon.build().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.baidu.platform.comapi.pano.b a(String str) {
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                if (jSONObjectOptJSONObject == null) {
                    return new com.baidu.platform.comapi.pano.b(PanoStateError.PANO_NOT_FOUND);
                }
                if (jSONObjectOptJSONObject.optInt("error") == 0) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content");
                    if (jSONArrayOptJSONArray == null) {
                        return new com.baidu.platform.comapi.pano.b(PanoStateError.PANO_NOT_FOUND);
                    }
                    com.baidu.platform.comapi.pano.b bVar = null;
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i).optJSONObject("poiinfo");
                        if (jSONObjectOptJSONObject2 != null) {
                            bVar = new com.baidu.platform.comapi.pano.b(PanoStateError.PANO_NO_ERROR);
                            bVar.a(jSONObjectOptJSONObject2.optString("PID"));
                            bVar.a(jSONObjectOptJSONObject2.optInt("hasstreet"));
                        }
                    }
                    return bVar;
                }
                return new com.baidu.platform.comapi.pano.b(PanoStateError.PANO_UID_ERROR);
            } catch (JSONException e) {
                e.printStackTrace();
                return new com.baidu.platform.comapi.pano.b(PanoStateError.PANO_NOT_FOUND);
            }
        }
        return new com.baidu.platform.comapi.pano.b(PanoStateError.PANO_NOT_FOUND);
    }
}
