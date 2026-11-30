package dagger.android.support;

import android.app.Activity;
import android.app.Fragment;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class DaggerApplication_MembersInjector implements MembersInjector<DaggerApplication> {
    private final Provider<DispatchingAndroidInjector<Activity>> activityInjectorProvider;
    private final Provider<DispatchingAndroidInjector<BroadcastReceiver>> broadcastReceiverInjectorProvider;
    private final Provider<DispatchingAndroidInjector<ContentProvider>> contentProviderInjectorProvider;
    private final Provider<DispatchingAndroidInjector<Fragment>> fragmentInjectorProvider;
    private final Provider<DispatchingAndroidInjector<Service>> serviceInjectorProvider;
    private final Provider<DispatchingAndroidInjector<androidx.fragment.app.Fragment>> supportFragmentInjectorProvider;

    public DaggerApplication_MembersInjector(Provider<DispatchingAndroidInjector<Activity>> activityInjectorProvider, Provider<DispatchingAndroidInjector<BroadcastReceiver>> broadcastReceiverInjectorProvider, Provider<DispatchingAndroidInjector<Fragment>> fragmentInjectorProvider, Provider<DispatchingAndroidInjector<Service>> serviceInjectorProvider, Provider<DispatchingAndroidInjector<ContentProvider>> contentProviderInjectorProvider, Provider<DispatchingAndroidInjector<androidx.fragment.app.Fragment>> supportFragmentInjectorProvider) {
        this.activityInjectorProvider = activityInjectorProvider;
        this.broadcastReceiverInjectorProvider = broadcastReceiverInjectorProvider;
        this.fragmentInjectorProvider = fragmentInjectorProvider;
        this.serviceInjectorProvider = serviceInjectorProvider;
        this.contentProviderInjectorProvider = contentProviderInjectorProvider;
        this.supportFragmentInjectorProvider = supportFragmentInjectorProvider;
    }

    public static MembersInjector<DaggerApplication> create(Provider<DispatchingAndroidInjector<Activity>> activityInjectorProvider, Provider<DispatchingAndroidInjector<BroadcastReceiver>> broadcastReceiverInjectorProvider, Provider<DispatchingAndroidInjector<Fragment>> fragmentInjectorProvider, Provider<DispatchingAndroidInjector<Service>> serviceInjectorProvider, Provider<DispatchingAndroidInjector<ContentProvider>> contentProviderInjectorProvider, Provider<DispatchingAndroidInjector<androidx.fragment.app.Fragment>> supportFragmentInjectorProvider) {
        return new DaggerApplication_MembersInjector(activityInjectorProvider, broadcastReceiverInjectorProvider, fragmentInjectorProvider, serviceInjectorProvider, contentProviderInjectorProvider, supportFragmentInjectorProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DaggerApplication instance) {
        dagger.android.DaggerApplication_MembersInjector.injectActivityInjector(instance, (DispatchingAndroidInjector) this.activityInjectorProvider.get());
        dagger.android.DaggerApplication_MembersInjector.injectBroadcastReceiverInjector(instance, (DispatchingAndroidInjector) this.broadcastReceiverInjectorProvider.get());
        dagger.android.DaggerApplication_MembersInjector.injectFragmentInjector(instance, (DispatchingAndroidInjector) this.fragmentInjectorProvider.get());
        dagger.android.DaggerApplication_MembersInjector.injectServiceInjector(instance, (DispatchingAndroidInjector) this.serviceInjectorProvider.get());
        dagger.android.DaggerApplication_MembersInjector.injectContentProviderInjector(instance, (DispatchingAndroidInjector) this.contentProviderInjectorProvider.get());
        dagger.android.DaggerApplication_MembersInjector.injectSetInjected(instance);
        injectSupportFragmentInjector(instance, (DispatchingAndroidInjector) this.supportFragmentInjectorProvider.get());
    }

    public static void injectSupportFragmentInjector(DaggerApplication instance, DispatchingAndroidInjector<androidx.fragment.app.Fragment> supportFragmentInjector) {
        instance.supportFragmentInjector = supportFragmentInjector;
    }
}
