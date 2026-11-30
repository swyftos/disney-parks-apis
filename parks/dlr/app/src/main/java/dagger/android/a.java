package dagger.android;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class a {
    public static void a(Activity activity) {
        i.c(activity, "activity");
        ComponentCallbacks2 application = activity.getApplication();
        if (!(application instanceof h)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), h.class.getCanonicalName()));
        }
        d(activity, (h) application);
    }

    public static void b(Service service) {
        i.c(service, "service");
        ComponentCallbacks2 application = service.getApplication();
        if (!(application instanceof h)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), h.class.getCanonicalName()));
        }
        d(service, (h) application);
    }

    public static void c(BroadcastReceiver broadcastReceiver, Context context) {
        i.c(broadcastReceiver, "broadcastReceiver");
        i.c(context, "context");
        ComponentCallbacks2 componentCallbacks2 = (Application) context.getApplicationContext();
        if (!(componentCallbacks2 instanceof h)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), h.class.getCanonicalName()));
        }
        d(broadcastReceiver, (h) componentCallbacks2);
    }

    private static void d(Object obj, h hVar) {
        b<Object> bVarAndroidInjector = hVar.androidInjector();
        i.d(bVarAndroidInjector, "%s.androidInjector() returned null", hVar.getClass());
        bVarAndroidInjector.inject(obj);
    }
}
