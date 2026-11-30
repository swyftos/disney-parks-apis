package y60;

import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Singleton
@Instrumented
public class a {
    public static boolean a(Context context) {
        return NotificationManagerCompat.from(context).areNotificationsEnabled();
    }
}
