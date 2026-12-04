package p012e7;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import p009d7.b;
import p015f7.g;

/* JADX INFO: compiled from: AndroidSupportInjection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class a {
    private static b a(Fragment fragment) {
        Fragment parentFragment = fragment;
        do {
            parentFragment = parentFragment.getParentFragment();
            if (parentFragment == null) {
                u activity = fragment.getActivity();
                if (activity instanceof b) {
                    return (b) activity;
                }
                if (activity.getApplication() instanceof b) {
                    return (b) activity.getApplication();
                }
                throw new IllegalArgumentException(String.format("No injector was found for %s", fragment.getClass().getCanonicalName()));
            }
        } while (!(parentFragment instanceof b));
        return (b) parentFragment;
    }

    public static void b(Fragment fragment) {
        g.c(fragment, "fragment");
        b bVarA = a(fragment);
        if (Log.isLoggable("dagger.android.support", 3)) {
            Log.d("dagger.android.support", String.format("An injector for %s was found in %s", fragment.getClass().getCanonicalName(), bVarA.getClass().getCanonicalName()));
        }
        c(fragment, bVarA);
    }

    private static void c(Object obj, b bVar) {
        dagger.android.a<Object> aVarF = bVar.f();
        g.d(aVarF, "%s.androidInjector() returned null", bVar.getClass());
        aVarF.a(obj);
    }
}
