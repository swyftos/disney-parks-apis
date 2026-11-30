package com.baidu.location.a;

import android.content.Context;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import java.util.Hashtable;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a implements LBSAuthManagerListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f11063a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f11064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11065c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f11066d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f11067e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f11068f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11069g = 0;

    public static a a() {
        a aVar;
        synchronized (f11063a) {
            try {
                if (f11064b == null) {
                    f11064b = new a();
                }
                aVar = f11064b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public static String c(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getMCode();
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public String b() {
        return this.f11068f;
    }

    public void onAuthResult(int i6, String str) {
        this.f11065c = i6;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token") && jSONObject.getString("token") != null) {
                    this.f11068f = jSONObject.getString("token");
                }
                if (!jSONObject.has("ak_permission") || jSONObject.getInt("ak_permission") == 0) {
                    return;
                }
                this.f11069g = jSONObject.getInt("ak_permission");
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
    }

    public static String b(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getPublicKey(context);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public void a(Context context) {
        this.f11066d = context;
        LBSAuthManager.getInstance(context).authenticate(true, "lbs_locsdk", (Hashtable) null, this);
        this.f11067e = System.currentTimeMillis();
    }

    public boolean c() {
        int i6 = this.f11065c;
        boolean z6 = i6 == 0 || i6 == 602 || i6 == 601 || i6 == -10 || i6 == -11;
        if (this.f11066d != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f11067e;
            if (!z6 ? jCurrentTimeMillis < 0 || jCurrentTimeMillis > 10000 : jCurrentTimeMillis > 86400000) {
                LBSAuthManager.getInstance(this.f11066d).authenticate(false, "lbs_locsdk", (Hashtable) null, this);
                this.f11067e = System.currentTimeMillis();
            }
        }
        return z6;
    }

    public void a(Context context, String str) {
        LBSAuthManager.getInstance(context).setKey(str);
    }
}
