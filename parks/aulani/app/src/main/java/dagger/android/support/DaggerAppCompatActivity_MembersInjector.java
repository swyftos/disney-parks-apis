package dagger.android.support;

import android.app.Fragment;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class DaggerAppCompatActivity_MembersInjector implements MembersInjector<DaggerAppCompatActivity> {
    private final Provider<DispatchingAndroidInjector<Fragment>> frameworkFragmentInjectorProvider;
    private final Provider<DispatchingAndroidInjector<androidx.fragment.app.Fragment>> supportFragmentInjectorProvider;

    public DaggerAppCompatActivity_MembersInjector(Provider<DispatchingAndroidInjector<androidx.fragment.app.Fragment>> supportFragmentInjectorProvider, Provider<DispatchingAndroidInjector<Fragment>> frameworkFragmentInjectorProvider) {
        this.supportFragmentInjectorProvider = supportFragmentInjectorProvider;
        this.frameworkFragmentInjectorProvider = frameworkFragmentInjectorProvider;
    }

    public static MembersInjector<DaggerAppCompatActivity> create(Provider<DispatchingAndroidInjector<androidx.fragment.app.Fragment>> supportFragmentInjectorProvider, Provider<DispatchingAndroidInjector<Fragment>> frameworkFragmentInjectorProvider) {
        return new DaggerAppCompatActivity_MembersInjector(supportFragmentInjectorProvider, frameworkFragmentInjectorProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DaggerAppCompatActivity instance) {
        injectSupportFragmentInjector(instance, (DispatchingAndroidInjector) this.supportFragmentInjectorProvider.get());
        injectFrameworkFragmentInjector(instance, (DispatchingAndroidInjector) this.frameworkFragmentInjectorProvider.get());
    }

    public static void injectSupportFragmentInjector(DaggerAppCompatActivity instance, DispatchingAndroidInjector<androidx.fragment.app.Fragment> supportFragmentInjector) {
        instance.supportFragmentInjector = supportFragmentInjector;
    }

    public static void injectFrameworkFragmentInjector(DaggerAppCompatActivity instance, DispatchingAndroidInjector<Fragment> frameworkFragmentInjector) {
        instance.frameworkFragmentInjector = frameworkFragmentInjector;
    }
}
