package ql0;

import android.content.Context;
import android.net.TrafficStats;
import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class o0 {
    private static JSONObject c;
    private static o0 d;
    private final ArrayList<String> a;
    private final JSONObject b;

    @Instrumented
    private static class b extends e {
        private final y b;
        private final int c;

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:26:0x0089  */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public JSONObject doInBackground(Void... voidArr) throws Throwable {
            HttpsURLConnection httpsURLConnection;
            Exception e;
            TrafficStats.setThreadStatsTag(0);
            JSONObject jSONObject = new JSONObject();
            HttpsURLConnection httpsURLConnection2 = null;
            try {
                httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(new URL("%sdk/uriskiplist_v#.json".replace("%", y.p()).replace("#", Integer.toString(o0.c.optInt(Constants.versionKey) + 1))).openConnection());
                try {
                    try {
                        httpsURLConnection.setConnectTimeout(1500);
                        httpsURLConnection.setReadTimeout(1500);
                        if (httpsURLConnection.getResponseCode() == 200 && httpsURLConnection.getInputStream() != null) {
                            jSONObject = new JSONObject(new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream())).readLine());
                        }
                        httpsURLConnection.disconnect();
                        return jSONObject;
                    } catch (Exception e2) {
                        e = e2;
                        j.a(e.getMessage());
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        return jSONObject;
                    }
                } catch (Throwable th) {
                    th = th;
                    httpsURLConnection2 = httpsURLConnection;
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection2.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e3) {
                httpsURLConnection = null;
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(JSONObject jSONObject) {
            super.onPostExecute(jSONObject);
            if (jSONObject.optInt(Constants.versionKey) > o0.c.optInt(Constants.versionKey)) {
                JSONObject unused = o0.c = jSONObject;
                y yVar = this.b;
                JSONObject jSONObject2 = o0.c;
                yVar.R0("skip_url_format_key", jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
            }
        }

        private b(Context context) {
            this.c = 1500;
            this.b = y.D(context);
        }
    }

    private o0(Context context) {
        JSONObject jSONObject = new JSONObject();
        this.b = jSONObject;
        try {
            jSONObject.putOpt(Constants.versionKey, 0);
            JSONArray jSONArray = new JSONArray();
            jSONObject.putOpt("uri_skip_list", jSONArray);
            jSONArray.put("^fb\\d+:((?!campaign_ids).)*$");
            jSONArray.put("^li\\d+:");
            jSONArray.put("^pdk\\d+:");
            jSONArray.put("^twitterkit-.*:");
            jSONArray.put("^com\\.googleusercontent\\.apps\\.\\d+-.*:\\/oauth");
            jSONArray.put("^(?i)(?!(http|https):).*(:|:.*\\b)(password|o?auth|o?auth.?token|access|access.?token)\\b");
            jSONArray.put("^(?i)((http|https):\\/\\/).*[\\/|?|#].*\\b(password|o?auth|o?auth.?token|access|access.?token)\\b");
        } catch (JSONException e) {
            j.a(e.getMessage());
        }
        c = f(context);
        this.a = new ArrayList<>();
    }

    public static o0 d(Context context) {
        if (d == null) {
            d = new o0(context);
        }
        return d;
    }

    private JSONObject f(Context context) {
        y yVarD = y.D(context);
        JSONObject jSONObject = new JSONObject();
        String strX = yVarD.X("skip_url_format_key");
        if (TextUtils.isEmpty(strX) || "bnc_no_value".equals(strX)) {
            return this.b;
        }
        try {
            return new JSONObject(strX);
        } catch (JSONException e) {
            j.a(e.getMessage());
            return jSONObject;
        }
    }

    void c(Context context) {
        try {
            new b(context).a(new Void[0]);
        } catch (Exception e) {
            j.a(e.getMessage());
        }
    }

    String e(String str) {
        String string;
        try {
            JSONArray jSONArrayOptJSONArray = c.optJSONArray("uri_skip_list");
            if (jSONArrayOptJSONArray == null) {
                string = null;
                break;
            }
            int i = 0;
            while (true) {
                if (i >= jSONArrayOptJSONArray.length()) {
                    string = null;
                    break;
                }
                try {
                    string = jSONArrayOptJSONArray.getString(i);
                    if (Pattern.compile(string).matcher(str).find()) {
                        break;
                    }
                    i++;
                } catch (JSONException e) {
                    j.a(e.getMessage());
                }
            }
            if (string == null) {
                if (this.a.size() <= 0) {
                    return str;
                }
                Iterator<String> it = this.a.iterator();
                while (it.hasNext()) {
                    if (str.matches(it.next())) {
                        return str;
                    }
                }
            }
            return string;
        } catch (Exception unused) {
            return str;
        }
    }
}
