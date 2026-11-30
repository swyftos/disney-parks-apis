package dagger.android;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.ContentProvider;
import android.content.Context;
import android.util.Log;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class AndroidInjection {
    private static final String TAG = "dagger.android";

    public static void inject(Activity activity) {
        Preconditions.checkNotNull(activity, "activity");
        ComponentCallbacks2 application = activity.getApplication();
        if (!(application instanceof HasActivityInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), HasActivityInjector.class.getCanonicalName()));
        }
        AndroidInjector<Activity> androidInjectorActivityInjector = ((HasActivityInjector) application).activityInjector();
        Preconditions.checkNotNull(androidInjectorActivityInjector, "%s.activityInjector() returned null", application.getClass());
        androidInjectorActivityInjector.inject(activity);
    }

    public static void inject(Fragment fragment) {
        Preconditions.checkNotNull(fragment, "fragment");
        HasFragmentInjector hasFragmentInjectorFindHasFragmentInjector = findHasFragmentInjector(fragment);
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, String.format("An injector for %s was found in %s", fragment.getClass().getCanonicalName(), hasFragmentInjectorFindHasFragmentInjector.getClass().getCanonicalName()));
        }
        AndroidInjector<Fragment> androidInjectorFragmentInjector = hasFragmentInjectorFindHasFragmentInjector.fragmentInjector();
        Preconditions.checkNotNull(androidInjectorFragmentInjector, "%s.fragmentInjector() returned null", hasFragmentInjectorFindHasFragmentInjector.getClass());
        androidInjectorFragmentInjector.inject(fragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static HasFragmentInjector findHasFragmentInjector(Fragment fragment) {
        Fragment parentFragment = fragment;
        do {
            parentFragment = parentFragment.getParentFragment();
            if (parentFragment == 0) {
                Activity activity = fragment.getActivity();
                if (activity instanceof HasFragmentInjector) {
                    return (HasFragmentInjector) activity;
                }
                if (activity.getApplication() instanceof HasFragmentInjector) {
                    return (HasFragmentInjector) activity.getApplication();
                }
                throw new IllegalArgumentException(String.format("No injector was found for %s", fragment.getClass().getCanonicalName()));
            }
        } while (!(parentFragment instanceof HasFragmentInjector));
        return (HasFragmentInjector) parentFragment;
    }

    public static void inject(Service service) {
        Preconditions.checkNotNull(service, "service");
        ComponentCallbacks2 application = service.getApplication();
        if (!(application instanceof HasServiceInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), HasServiceInjector.class.getCanonicalName()));
        }
        AndroidInjector<Service> androidInjectorServiceInjector = ((HasServiceInjector) application).serviceInjector();
        Preconditions.checkNotNull(androidInjectorServiceInjector, "%s.serviceInjector() returned null", application.getClass());
        androidInjectorServiceInjector.inject(service);
    }

    public static void inject(BroadcastReceiver broadcastReceiver, Context context) {
        Preconditions.checkNotNull(broadcastReceiver, "broadcastReceiver");
        Preconditions.checkNotNull(context, "context");
        ComponentCallbacks2 componentCallbacks2 = (Application) context.getApplicationContext();
        if (!(componentCallbacks2 instanceof HasBroadcastReceiverInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), HasBroadcastReceiverInjector.class.getCanonicalName()));
        }
        AndroidInjector<BroadcastReceiver> androidInjectorBroadcastReceiverInjector = ((HasBroadcastReceiverInjector) componentCallbacks2).broadcastReceiverInjector();
        Preconditions.checkNotNull(androidInjectorBroadcastReceiverInjector, "%s.broadcastReceiverInjector() returned null", componentCallbacks2.getClass());
        androidInjectorBroadcastReceiverInjector.inject(broadcastReceiver);
    }

    public static void inject(ContentProvider contentProvider) {
        Preconditions.checkNotNull(contentProvider, "contentProvider");
        ComponentCallbacks2 componentCallbacks2 = (Application) contentProvider.getContext().getApplicationContext();
        if (!(componentCallbacks2 instanceof HasContentProviderInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), HasContentProviderInjector.class.getCanonicalName()));
        }
        AndroidInjector<ContentProvider> androidInjectorContentProviderInjector = ((HasContentProviderInjector) componentCallbacks2).contentProviderInjector();
        Preconditions.checkNotNull(androidInjectorContentProviderInjector, "%s.contentProviderInjector() returned null", componentCallbacks2.getClass());
        androidInjectorContentProviderInjector.inject(contentProvider);
    }

    private AndroidInjection() {
    }
}
