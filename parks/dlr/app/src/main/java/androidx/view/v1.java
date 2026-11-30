package androidx.view;

import android.app.Activity;
import android.app.Application;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class v1 {
    private static Activity a(Fragment fragment) {
        ActivityCompat.OnRequestPermissionsResultCallback activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Can't create ViewModelProvider for detached fragment");
    }

    private static Application b(Activity activity) {
        Application application = activity.getApplication();
        if (application != null) {
            return application;
        }
        throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }

    public static u1 c(Fragment fragment) {
        return d(fragment, null);
    }

    public static u1 d(Fragment fragment, u1.c cVar) {
        Application applicationB = b(a(fragment));
        if (cVar == null) {
            cVar = u1.a.d(applicationB);
        }
        return new u1(fragment.getViewModelStore(), cVar);
    }

    public static u1 e(r rVar) {
        return f(rVar, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static u1 f(r rVar, u1.c cVar) {
        Application applicationB = b(rVar);
        if (cVar == null) {
            cVar = u1.a.d(applicationB);
        }
        return new u1(rVar.getViewModelStore(), cVar);
    }
}
