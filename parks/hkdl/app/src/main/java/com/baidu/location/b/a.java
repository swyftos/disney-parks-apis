package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f11070a = "BDLocConfigManager";
    public int A;
    public int B;
    public int C;
    private String D;
    private b E;
    private boolean F;
    private String G;
    private String H;
    private String I;
    private Context J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences f11071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f11074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f11075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f11078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11082m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11083n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11084o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double[] f11085p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11086q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11087r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11088s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11089t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11090u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f11091v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f11092w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f11093x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int[] f11094y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f11095z;

    class b extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f11096o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f11097p = false;

        public b() {
            ((com.baidu.location.e.g) this).g = new HashMap();
        }

        public void a() {
            ((com.baidu.location.e.g) this).d = 2;
            String strEncode = Jni.encode(this.f11096o);
            this.f11096o = null;
            ((com.baidu.location.e.g) this).g.put("qt", "conf");
            ((com.baidu.location.e.g) this).g.put("req", strEncode);
        }

        public void a(String str) {
            if (this.f11097p) {
                return;
            }
            this.f11097p = true;
            this.f11096o = str;
            b(com.baidu.location.e.e.c);
        }

        public void a(boolean z6) {
            if (z6 && ((com.baidu.location.e.g) this).e != null) {
                try {
                    new JSONObject(((com.baidu.location.e.g) this).e);
                    if (a.this.f11071b != null) {
                        SharedPreferences.Editor editorEdit = a.this.f11071b.edit();
                        editorEdit.putString(a.f11070a + "_newConfig", Base64.encodeToString(com.baidu.location.e.i.a(((com.baidu.location.e.g) this).e.getBytes()), 0));
                        editorEdit.apply();
                    }
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
            Map map = ((com.baidu.location.e.g) this).g;
            if (map != null) {
                map.clear();
            }
            this.f11097p = false;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11099a = new a();
    }

    private a() {
        this.f11071b = null;
        this.f11072c = false;
        this.f11073d = 16;
        this.f11074e = 300L;
        this.f11075f = 0.75d;
        this.f11076g = 0;
        this.f11077h = 1;
        this.f11078i = -0.10000000149011612d;
        this.f11079j = 0;
        this.f11080k = 1;
        this.f11081l = 1;
        this.f11082m = 10;
        this.f11083n = 3;
        this.f11084o = 40;
        this.f11086q = 1;
        this.f11087r = 0;
        this.f11088s = 1;
        this.f11089t = 1;
        this.f11090u = 0;
        this.f11091v = 0.2f;
        this.f11092w = 0.8f;
        this.f11093x = 0;
        this.f11094y = null;
        this.f11095z = 8;
        this.A = 4000;
        this.B = 1;
        this.C = 1;
        this.D = null;
        this.E = null;
        this.F = false;
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
    }

    private String c() {
        StringBuilder sb = new StringBuilder();
        sb.append("v9.663|");
        sb.append(this.H);
        sb.append("|");
        String str = Build.MODEL;
        sb.append(str);
        sb.append("&cu=");
        sb.append(this.H);
        sb.append("&mb=");
        sb.append(str);
        return sb.toString();
    }

    public static a a() {
        return c.f11099a;
    }

    public synchronized void a(double d7, double d8, String str) {
        SharedPreferences sharedPreferences;
        try {
            if (this.I == null && str != null) {
                try {
                    if (str.equals("bd09") || str.equals("wgs84mc")) {
                        double[] dArrCoorEncrypt = Jni.coorEncrypt(d8, d7, BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        double d9 = dArrCoorEncrypt[1];
                        double d10 = dArrCoorEncrypt[0];
                        d7 = d9;
                        d8 = d10;
                    }
                    String str2 = String.format(Locale.US, "%.5f|%.5f", Double.valueOf(d8), Double.valueOf(d7));
                    this.I = str2;
                    String strEncodeToString = Base64.encodeToString(str2.getBytes("UTF-8"), 0);
                    if (strEncodeToString != null && (sharedPreferences = this.f11071b) != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(f11070a + "_loc", strEncodeToString);
                        editorEdit.apply();
                    }
                } catch (Exception unused) {
                    this.I = null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(Context context, LocationClientOption locationClientOption, String str) {
        try {
            if (!this.F && context != null) {
                this.F = true;
                this.J = context;
                if (locationClientOption == null) {
                    locationClientOption = new LocationClientOption();
                }
                this.G = context.getPackageName();
                n.a().a(this.J);
                try {
                    this.H = LBSAuthManager.getInstance(context).getCUID();
                } catch (Throwable unused) {
                    this.H = null;
                }
                if (this.f11071b == null) {
                    this.f11071b = context.getSharedPreferences(f11070a + "BDLocConfig", 0);
                }
                SharedPreferences sharedPreferences = this.f11071b;
                if (sharedPreferences != null) {
                    long j6 = sharedPreferences.getLong(f11070a + "_lastCheckTime", 0L);
                    String string = this.f11071b.getString(f11070a + "_config", "");
                    String string2 = this.f11071b.getString(f11070a + "_newConfig", "");
                    if (!TextUtils.isEmpty(string2)) {
                        a(new String(com.baidu.location.e.i.b(Base64.decode(string2, 0))));
                    } else if (!TextUtils.isEmpty(string)) {
                        a(string);
                        SharedPreferences.Editor editorEdit = this.f11071b.edit();
                        editorEdit.remove(f11070a + "_config");
                        editorEdit.apply();
                    }
                    if (Math.abs((System.currentTimeMillis() / 1000) - j6) > this.f11074e) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences.Editor editorEdit2 = this.f11071b.edit();
                        editorEdit2.putLong(f11070a + "_lastCheckTime", jCurrentTimeMillis);
                        editorEdit2.apply();
                        a(locationClientOption);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(LocationClientOption locationClientOption) {
        String str = "&ver=" + com.baidu.location.e.i.o + "&usr=" + c() + "&app=" + this.G + "&prod=" + locationClientOption.prodName + "&newwf=1";
        String strSubstring = Build.VERSION.RELEASE;
        if (strSubstring != null && strSubstring.length() > 6) {
            strSubstring = strSubstring.substring(0, 6);
        }
        String str2 = str + "&sv=" + strSubstring;
        String strB = com.baidu.location.e.i.b("ro.miui.ui.version.name");
        if (!TextUtils.isEmpty(strB)) {
            str2 = str2 + "&miui=" + strB;
        }
        String strJ = com.baidu.location.e.i.j();
        if (!TextUtils.isEmpty(strJ)) {
            str2 = str2 + "&mtk=" + strJ;
        }
        SharedPreferences sharedPreferencesA = u.a(this.J);
        String string = sharedPreferencesA != null ? sharedPreferencesA.getString("mapcity", null) : null;
        if (!TextUtils.isEmpty(string)) {
            str2 = str2 + "&city=" + string;
        }
        String str3 = (str2 + "&sdk=9.663") + "&stp=1";
        String string2 = this.f11071b.getString(f11070a + "_loc", null);
        if (!TextUtils.isEmpty(string2)) {
            try {
                str3 = str3 + "&loc=" + new String(Base64.decode(string2, 0), "UTF-8");
            } catch (Exception unused) {
            }
        }
        String str4 = str3 + "&cnloc=" + n.a().b();
        if (this.E == null) {
            this.E = new b();
        }
        this.E.a(str4);
    }

    private void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("is_check_Per") && jSONObject.getInt("is_check_Per") > 0) {
                this.f11072c = true;
            }
            if (jSONObject.has("wfnum")) {
                this.f11073d = jSONObject.getInt("wfnum");
            }
            if (jSONObject.has("freq")) {
                this.f11074e = jSONObject.getLong("freq");
            }
            if (jSONObject.has("wfsm")) {
                this.f11075f = jSONObject.getDouble("wfsm");
            }
            if (jSONObject.has("idmoc")) {
                this.f11076g = jSONObject.getInt("idmoc");
            }
            if (jSONObject.has("gnmcrm")) {
                this.f11078i = jSONObject.getDouble("gnmcrm");
            }
            if (jSONObject.has("gnmcon")) {
                this.f11079j = jSONObject.getInt("gnmcon");
            }
            if (jSONObject.has("lpcs")) {
                this.f11077h = jSONObject.getInt("lpcs");
            }
            if (jSONObject.has("iupl")) {
                this.f11080k = jSONObject.getInt("iupl");
            }
            if (jSONObject.has("opetco")) {
                this.f11081l = jSONObject.getInt("opetco");
            }
            if (jSONObject.has("ct")) {
                this.f11082m = jSONObject.getInt("ct");
            }
            if (jSONObject.has("suci")) {
                this.f11083n = jSONObject.getInt("suci");
            }
            if (jSONObject.has("smn")) {
                this.f11084o = jSONObject.getInt("smn");
            }
            if (jSONObject.has("bcar")) {
                a(jSONObject);
            }
            if (jSONObject.has("ums")) {
                this.f11086q = jSONObject.getInt("ums");
            }
            if (jSONObject.has("hpdts")) {
                this.f11087r = jSONObject.getInt("hpdts");
            }
            if (jSONObject.has("oldts")) {
                this.f11088s = jSONObject.getInt("oldts");
            }
            if (jSONObject.has("nlp_loc_coarse")) {
                this.f11089t = jSONObject.optInt("nlp_loc_coarse");
            }
            if (jSONObject.has("new_loc_cache_switch")) {
                this.f11090u = jSONObject.optInt("new_loc_cache_switch");
            }
            if (jSONObject.has("nc_same_rate")) {
                this.f11091v = (float) jSONObject.optDouble("nc_same_rate", 0.8d);
            }
            if (jSONObject.has("cl_str_change_rate")) {
                this.f11092w = (float) jSONObject.optDouble("cl_str_change_rate", 0.2d);
            }
            if (jSONObject.has("cl_list_switch")) {
                this.f11093x = jSONObject.optInt("cl_list_switch", 0);
            }
            if (jSONObject.has("cl_str_switch")) {
                String[] strArrSplit = jSONObject.optString("cl_str_switch", "").split(",");
                this.f11094y = new int[strArrSplit.length];
                int i6 = 0;
                for (String str2 : strArrSplit) {
                    this.f11094y[i6] = 0;
                    if (str2.length() > 0) {
                        try {
                            this.f11094y[i6] = Integer.parseInt(str2);
                        } catch (Throwable unused) {
                        }
                    }
                    i6++;
                }
            }
            if (jSONObject.has("cell_number")) {
                this.f11095z = jSONObject.optInt("cell_number", 10);
            }
            if (jSONObject.has("loc_str_length")) {
                this.A = jSONObject.optInt("loc_str_length", 4000);
            }
            if (jSONObject.has("loc_to_foreground")) {
                this.B = jSONObject.optInt("loc_to_foreground", 1);
            }
            if (jSONObject.has("hils")) {
                this.C = jSONObject.optInt("hils", 1);
            }
            this.D = str;
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public void a(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            double[] dArr = this.f11085p;
            if (dArr != null && dArr.length > 0) {
                this.f11085p = null;
            }
            try {
                if (!jSONObject.has("bcar") || (jSONArray = jSONObject.getJSONArray("bcar")) == null || jSONArray.length() <= 0) {
                    return;
                }
                if (this.f11085p == null) {
                    this.f11085p = new double[jSONArray.length() * 4];
                }
                int i6 = 0;
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    this.f11085p[i6] = jSONArray.getJSONObject(i7).getDouble("x1");
                    this.f11085p[i6 + 1] = jSONArray.getJSONObject(i7).getDouble("y1");
                    int i8 = i6 + 3;
                    this.f11085p[i6 + 2] = jSONArray.getJSONObject(i7).getDouble("x2");
                    i6 += 4;
                    this.f11085p[i8] = jSONArray.getJSONObject(i7).getDouble("y2");
                }
            } catch (Exception unused) {
            }
        }
    }
}
