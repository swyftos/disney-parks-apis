package dagger.android;

import android.app.Fragment;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class DaggerFragment_MembersInjector implements MembersInjector<DaggerFragment> {
    private final Provider<DispatchingAndroidInjector<Fragment>> childFragmentInjectorProvider;

    public DaggerFragment_MembersInjector(Provider<DispatchingAndroidInjector<Fragment>> childFragmentInjectorProvider) {
        this.childFragmentInjectorProvider = childFragmentInjectorProvider;
    }

    public static MembersInjector<DaggerFragment> create(Provider<DispatchingAndroidInjector<Fragment>> childFragmentInjectorProvider) {
        return new DaggerFragment_MembersInjector(childFragmentInjectorProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DaggerFragment instance) {
        injectChildFragmentInjector(instance, (DispatchingAndroidInjector) this.childFragmentInjectorProvider.get());
    }

    public static void injectChildFragmentInjector(DaggerFragment instance, DispatchingAndroidInjector<Fragment> childFragmentInjector) {
        instance.childFragmentInjector = childFragmentInjector;
    }
}
