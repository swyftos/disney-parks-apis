package dagger.android;

import android.app.Fragment;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class DaggerActivity_MembersInjector implements MembersInjector<DaggerActivity> {
    private final Provider<DispatchingAndroidInjector<Fragment>> fragmentInjectorProvider;

    public DaggerActivity_MembersInjector(Provider<DispatchingAndroidInjector<Fragment>> fragmentInjectorProvider) {
        this.fragmentInjectorProvider = fragmentInjectorProvider;
    }

    public static MembersInjector<DaggerActivity> create(Provider<DispatchingAndroidInjector<Fragment>> fragmentInjectorProvider) {
        return new DaggerActivity_MembersInjector(fragmentInjectorProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DaggerActivity instance) {
        injectFragmentInjector(instance, (DispatchingAndroidInjector) this.fragmentInjectorProvider.get());
    }

    public static void injectFragmentInjector(DaggerActivity instance, DispatchingAndroidInjector<Fragment> fragmentInjector) {
        instance.fragmentInjector = fragmentInjector;
    }
}
