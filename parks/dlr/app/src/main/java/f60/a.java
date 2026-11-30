package f60;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationManagerCompat;
import com.disney.wdpro.ref_unify_messaging.model.b;
import com.google.common.base.y;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes25.dex */
@Singleton
@Instrumented
public class a {
    private static final String EMPTY_STRING = "";

    public static boolean a(Context context) {
        return NotificationManagerCompat.from(context).areNotificationsEnabled();
    }

    public static <T> T b(Intent intent, Class<T> cls) {
        if (intent.getBooleanExtra("is_deep_link_flag", false)) {
            return (T) c((b) intent.getSerializableExtra("push_notification_data"), cls);
        }
        return null;
    }

    public static <T> T c(b bVar, Class<T> cls) {
        if (bVar == null || y.b(bVar.d())) {
            return null;
        }
        try {
            return (T) GsonInstrumentation.fromJson(new Gson(), bVar.d(), cls);
        } catch (JsonSyntaxException e) {
            e.getMessage();
            return null;
        }
    }
}
