package android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di;

import com.disney.wdpro.digital_key_core.domain.DigitalKeyConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class AppModule_ProvideDigitalKeyConfigurationFactory implements Factory<DigitalKeyConfiguration> {
    private final AppModule module;

    /* JADX INFO: renamed from: get, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1get() {
        return get();
    }

    public AppModule_ProvideDigitalKeyConfigurationFactory(AppModule r1) {
        this.module = r1;
    }

    public DigitalKeyConfiguration get() {
        return provideInstance(this.module);
    }

    public static DigitalKeyConfiguration provideInstance(AppModule r0) {
        return proxyProvideDigitalKeyConfiguration(r0);
    }

    public static AppModule_ProvideDigitalKeyConfigurationFactory create(AppModule r1) {
        return new AppModule_ProvideDigitalKeyConfigurationFactory(r1);
    }

    public static DigitalKeyConfiguration proxyProvideDigitalKeyConfiguration(AppModule r1) {
        return (DigitalKeyConfiguration) Preconditions.checkNotNull(r1.provideDigitalKeyConfiguration(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
