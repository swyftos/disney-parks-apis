package dagger.android.support;

import androidx.fragment.app.Fragment;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class DaggerAppCompatDialogFragment_MembersInjector implements MembersInjector<DaggerAppCompatDialogFragment> {
    private final Provider<DispatchingAndroidInjector<Fragment>> childFragmentInjectorProvider;

    public DaggerAppCompatDialogFragment_MembersInjector(Provider<DispatchingAndroidInjector<Fragment>> childFragmentInjectorProvider) {
        this.childFragmentInjectorProvider = childFragmentInjectorProvider;
    }

    public static MembersInjector<DaggerAppCompatDialogFragment> create(Provider<DispatchingAndroidInjector<Fragment>> childFragmentInjectorProvider) {
        return new DaggerAppCompatDialogFragment_MembersInjector(childFragmentInjectorProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DaggerAppCompatDialogFragment instance) {
        injectChildFragmentInjector(instance, (DispatchingAndroidInjector) this.childFragmentInjectorProvider.get());
    }

    public static void injectChildFragmentInjector(DaggerAppCompatDialogFragment instance, DispatchingAndroidInjector<Fragment> childFragmentInjector) {
        instance.childFragmentInjector = childFragmentInjector;
    }
}
