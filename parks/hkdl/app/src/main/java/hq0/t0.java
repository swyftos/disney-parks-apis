package hq0;

import JHY.JJr.QNI.QZl;
import Qsr.EPH.KtB;
import android.app.Application;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public class t0 {
    private static final t0 a = new t0();

    class a implements Runnable {
        final /* synthetic */ KtB a;
        final /* synthetic */ QZl b;

        a(String str, b bVar) {
            this.a = str;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String str = this.a;
                if (str != null) {
                    this.b.onFailure(str);
                } else {
                    this.b.a();
                }
            } catch (Exception e) {
                f0.b(e);
            }
        }
    }

    public interface b {
        void a();

        void b(JSONObject jSONObject);

        void onFailure(String str);
    }

    private t0() {
    }

    private void a(String str, b bVar) {
        try {
            new Handler(Looper.getMainLooper()).post(new a(str, bVar));
        } catch (Exception e) {
            f0.b(e);
        }
    }

    private String b(int i) {
        if (i == 1) {
            return "sdk-cca";
        }
        if (i == 2) {
            return "sdk-dci";
        }
        if (i != 3) {
            return i != 4 ? "sdk-pow" : "sdk-cca,sdk-dci";
        }
        return "sdk-pow,sdk-dci";
    }

    private String c(Application application, String str, String str2) {
        if (str == null) {
            return "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        try {
            builderBuildUpon.appendPath("_bm").appendPath("get_info").appendQueryParameter("deviceId", new x0(application, null).androidId());
            if (str2 != null && str2 != "") {
                builderBuildUpon.appendQueryParameter("jsVersion", str2);
            }
            if (com.cyberfend.cyfsecurity.c.r()) {
                builderBuildUpon.appendQueryParameter("mode", "1");
            }
        } catch (Exception e) {
            f0.b(e);
        }
        return builderBuildUpon.toString();
    }

    private String d(Application application, String str, int i) {
        if (str == null) {
            return "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        try {
            u0 u0Var = new u0(application, null);
            builderBuildUpon.appendPath("_bm").appendPath("get_params").encodedQuery("type=" + b(i)).appendQueryParameter("starttime", u0Var.startTime()).appendQueryParameter("systemVersion", u0Var.systemVersion()).appendQueryParameter("model", u0Var.model()).appendQueryParameter("deviceHardwareType", u0Var.hardWareType()).appendQueryParameter("appIdentifier", u0Var.appIdentifier()).appendQueryParameter("deviceId", u0Var.androidId());
        } catch (Exception e) {
            f0.b(e);
        }
        return builderBuildUpon.toString();
    }

    public static t0 f() {
        return a;
    }

    public void e(Application application, String str, String str2, b bVar) {
        try {
            if (!t.f()) {
                a(null, bVar);
            } else {
                new r(bVar).d(new URL(c(application, str, str2)));
            }
        } catch (Exception unused) {
            a("Invalid Request", bVar);
        }
    }

    public void g(Application application, String str, int i, b bVar) {
        if (bVar == null) {
            a.a.d("CYFAPIManager", "Callback is null, aborting getParams.", new Throwable[0]);
            return;
        }
        try {
            if (!t.f()) {
                a(null, bVar);
            } else {
                new r(bVar).d(new URL(d(application, str, i)));
            }
        } catch (Exception unused) {
            a("Invalid Request", bVar);
        }
    }
}
