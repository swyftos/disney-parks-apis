package dagger.android.support;

import androidx.fragment.app.Fragment;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class DaggerDialogFragment_MembersInjector implements MembersInjector<DaggerDialogFragment> {
    private final Provider<DispatchingAndroidInjector<Fragment>> childFragmentInjectorProvider;

    public DaggerDialogFragment_MembersInjector(Provider<DispatchingAndroidInjector<Fragment>> childFragmentInjectorProvider) {
        this.childFragmentInjectorProvider = childFragmentInjectorProvider;
    }

    public static MembersInjector<DaggerDialogFragment> create(Provider<DispatchingAndroidInjector<Fragment>> childFragmentInjectorProvider) {
        return new DaggerDialogFragment_MembersInjector(childFragmentInjectorProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DaggerDialogFragment instance) {
        injectChildFragmentInjector(instance, (DispatchingAndroidInjector) this.childFragmentInjectorProvider.get());
    }

    public static void injectChildFragmentInjector(DaggerDialogFragment instance, DispatchingAndroidInjector<Fragment> childFragmentInjector) {
        instance.childFragmentInjector = childFragmentInjector;
    }
}
