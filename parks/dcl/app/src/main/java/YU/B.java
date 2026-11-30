package YU;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Pair;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class B implements Application.ActivityLifecycleCallbacks {
    static String eftqi;
    static String vNrghw;
    static String zhUFO;
    private ArrayList nfmRTd = new ArrayList();

    static {
        AQF(false);
    }

    public static /* synthetic */ void AQF(boolean z) {
        if (z) {
            AQF(false);
        }
        eftqi = CircleProgressBar.zw("Xfkf[@XR\u0002SElsIGG\u0010\u0019");
        zhUFO = CircleProgressBar.zw("[d|dJ[C^LEeicJVnKWYPKO");
        vNrghw = CircleProgressBar.zw("Xfkf[@XR\u0002QAjuAF\u0019\n");
    }

    public String getEventString() {
        try {
            String str = "";
            for (Pair pair : this.nfmRTd) {
                str = str + ((String) pair.first) + AnalyticsConstants.ANALYTICS_DELIMITER + pair.second + Constants.SEMICOLON;
            }
            this.nfmRTd.clear();
            return str;
        } catch (Exception e) {
            UB.logException(e);
            return "";
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (this.nfmRTd.size() < 10) {
            this.nfmRTd.add(new Pair("2", Long.valueOf(System.currentTimeMillis())));
        }
        O.i(zhUFO, vNrghw + activity.getLocalClassName(), new Throwable[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.nfmRTd.size() < 10) {
            this.nfmRTd.add(new Pair("3", Long.valueOf(System.currentTimeMillis())));
        }
        O.i(zhUFO, eftqi + activity.getLocalClassName(), new Throwable[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
