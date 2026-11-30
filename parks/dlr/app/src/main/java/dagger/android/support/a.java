package dagger.android.support;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import dagger.android.h;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class a {
    private static h a(Fragment fragment) {
        Fragment parentFragment = fragment;
        do {
            parentFragment = parentFragment.getParentFragment();
            if (parentFragment == null) {
                r activity = fragment.getActivity();
                if (activity instanceof h) {
                    return (h) activity;
                }
                if (activity.getApplication() instanceof h) {
                    return (h) activity.getApplication();
                }
                throw new IllegalArgumentException(String.format("No injector was found for %s", fragment.getClass().getCanonicalName()));
            }
        } while (!(parentFragment instanceof h));
        return (h) parentFragment;
    }

    public static void b(Fragment fragment) {
        i.c(fragment, "fragment");
        h hVarA = a(fragment);
        if (Log.isLoggable("dagger.android.support", 3)) {
            LogInstrumentation.d("dagger.android.support", String.format("An injector for %s was found in %s", fragment.getClass().getCanonicalName(), hVarA.getClass().getCanonicalName()));
        }
        c(fragment, hVarA);
    }

    private static void c(Object obj, h hVar) {
        dagger.android.b<Object> bVarAndroidInjector = hVar.androidInjector();
        i.d(bVarAndroidInjector, "%s.androidInjector() returned null", hVar.getClass());
        bVarAndroidInjector.inject(obj);
    }
}
