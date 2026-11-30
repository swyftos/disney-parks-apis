package dagger.android;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import com.newrelic.agent.android.instrumentation.Instrumented;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public final class AndroidInjection {
    public static void inject(Activity activity) {
        Preconditions.checkNotNull(activity, "activity");
        ComponentCallbacks2 application = activity.getApplication();
        if (!(application instanceof HasAndroidInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), HasAndroidInjector.class.getCanonicalName()));
        }
        inject(activity, (HasAndroidInjector) application);
    }

    private static void inject(Object target, HasAndroidInjector hasAndroidInjector) {
        AndroidInjector<Object> androidInjector = hasAndroidInjector.androidInjector();
        Preconditions.checkNotNull(androidInjector, "%s.androidInjector() returned null", hasAndroidInjector.getClass());
        androidInjector.inject(target);
    }

    private AndroidInjection() {
    }
}
