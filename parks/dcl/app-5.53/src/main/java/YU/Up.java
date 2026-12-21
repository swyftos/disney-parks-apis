package YU;

import android.app.Application;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Up {
    private static final Up ASkEYG = new Up();

    class As implements Runnable {
        final /* synthetic */ String iKwTCh;

        /* JADX INFO: Incorrect field signature: Llong; */
        final /* synthetic */ Ud ncYPVn;

        As(String str, Ud ud) {
            this.iKwTCh = str;
            this.ncYPVn = ud;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.iKwTCh;
            Ud ud = this.ncYPVn;
            if (str != null) {
                ud.onFailure(str);
            } else {
                ud.onNoInternet();
            }
        }
    }

    public interface Ud {
        void onFailure(String str);

        void onNoInternet();

        void onSuccess(JSONObject jSONObject);
    }

    private String UUPvVM(Application application, String str, int i) {
        X x = new X(application, null);
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendPath(CircleProgressBar.zw("Fgr"));
        builderBuildUpon.appendPath(CircleProgressBar.zw("~`kP]H^JOR"));
        builderBuildUpon.encodedQuery(CircleProgressBar.zw("m|oj\u0010") + nTKBSJ(i));
        builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("jq~}Y]EFG"), x.startTime());
        builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("j|l{HDzNPRIph"), x.systemVersion());
        builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("tj{jA"), x.model());
        builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("}`ifNLdJPEW~tAvZZ\\"), x.hardWareType());
        builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("xuoFILB_KGIzt"), x.appIdentifier());
        builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("}`ifNLeO"), x.androidId());
        return builderBuildUpon.toString();
    }

    public static Up getInstance() {
        return ASkEYG;
    }

    private void hIKZbV(String str, Ud ud) {
        new Handler(Looper.getMainLooper()).post(new As(str, ud));
    }

    private String nTKBSJ(int i) {
        String str;
        if (i == 0) {
            return CircleProgressBar.zw("jat\"]F[");
        }
        if (i == 1) {
            str = "jat\"NJM";
        } else if (i == 2) {
            str = "jat\"IJE";
        } else if (i == 3) {
            str = "jat\"]F[\u0007QEK2bGK";
        } else {
            if (i != 4) {
                return CircleProgressBar.zw("jat\"]F[");
            }
            str = "jat\"NJM\u0007QEK2bGK";
        }
        return CircleProgressBar.zw(str);
    }

    public void getParams(Application application, String str, int i, Ud ud) {
        try {
            if (!N.isConnectedToInternet().booleanValue()) {
                hIKZbV(null, ud);
            } else {
                new W(ud).performAsyncGetCall(new URL(UUPvVM(application, str, i)));
            }
        } catch (Exception unused) {
            hIKZbV(CircleProgressBar.zw("PkinA@H\u000bpDQjcWV"), ud);
        }
    }
}
