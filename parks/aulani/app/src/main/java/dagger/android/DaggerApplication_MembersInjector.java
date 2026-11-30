package dagger.android;

import android.app.Activity;
import android.app.Fragment;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class DaggerApplication_MembersInjector implements MembersInjector<DaggerApplication> {
    private final Provider<DispatchingAndroidInjector<Activity>> activityInjectorProvider;
    private final Provider<DispatchingAndroidInjector<BroadcastReceiver>> broadcastReceiverInjectorProvider;
    private final Provider<DispatchingAndroidInjector<ContentProvider>> contentProviderInjectorProvider;
    private final Provider<DispatchingAndroidInjector<Fragment>> fragmentInjectorProvider;
    private final Provider<DispatchingAndroidInjector<Service>> serviceInjectorProvider;

    public DaggerApplication_MembersInjector(Provider<DispatchingAndroidInjector<Activity>> activityInjectorProvider, Provider<DispatchingAndroidInjector<BroadcastReceiver>> broadcastReceiverInjectorProvider, Provider<DispatchingAndroidInjector<Fragment>> fragmentInjectorProvider, Provider<DispatchingAndroidInjector<Service>> serviceInjectorProvider, Provider<DispatchingAndroidInjector<ContentProvider>> contentProviderInjectorProvider) {
        this.activityInjectorProvider = activityInjectorProvider;
        this.broadcastReceiverInjectorProvider = broadcastReceiverInjectorProvider;
        this.fragmentInjectorProvider = fragmentInjectorProvider;
        this.serviceInjectorProvider = serviceInjectorProvider;
        this.contentProviderInjectorProvider = contentProviderInjectorProvider;
    }

    public static MembersInjector<DaggerApplication> create(Provider<DispatchingAndroidInjector<Activity>> activityInjectorProvider, Provider<DispatchingAndroidInjector<BroadcastReceiver>> broadcastReceiverInjectorProvider, Provider<DispatchingAndroidInjector<Fragment>> fragmentInjectorProvider, Provider<DispatchingAndroidInjector<Service>> serviceInjectorProvider, Provider<DispatchingAndroidInjector<ContentProvider>> contentProviderInjectorProvider) {
        return new DaggerApplication_MembersInjector(activityInjectorProvider, broadcastReceiverInjectorProvider, fragmentInjectorProvider, serviceInjectorProvider, contentProviderInjectorProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DaggerApplication instance) {
        injectActivityInjector(instance, (DispatchingAndroidInjector) this.activityInjectorProvider.get());
        injectBroadcastReceiverInjector(instance, (DispatchingAndroidInjector) this.broadcastReceiverInjectorProvider.get());
        injectFragmentInjector(instance, (DispatchingAndroidInjector) this.fragmentInjectorProvider.get());
        injectServiceInjector(instance, (DispatchingAndroidInjector) this.serviceInjectorProvider.get());
        injectContentProviderInjector(instance, (DispatchingAndroidInjector) this.contentProviderInjectorProvider.get());
        injectSetInjected(instance);
    }

    public static void injectActivityInjector(DaggerApplication instance, DispatchingAndroidInjector<Activity> activityInjector) {
        instance.activityInjector = activityInjector;
    }

    public static void injectBroadcastReceiverInjector(DaggerApplication instance, DispatchingAndroidInjector<BroadcastReceiver> broadcastReceiverInjector) {
        instance.broadcastReceiverInjector = broadcastReceiverInjector;
    }

    public static void injectFragmentInjector(DaggerApplication instance, DispatchingAndroidInjector<Fragment> fragmentInjector) {
        instance.fragmentInjector = fragmentInjector;
    }

    public static void injectServiceInjector(DaggerApplication instance, DispatchingAndroidInjector<Service> serviceInjector) {
        instance.serviceInjector = serviceInjector;
    }

    public static void injectContentProviderInjector(DaggerApplication instance, DispatchingAndroidInjector<ContentProvider> contentProviderInjector) {
        instance.contentProviderInjector = contentProviderInjector;
    }

    public static void injectSetInjected(DaggerApplication instance) {
        instance.setInjected();
    }
}
