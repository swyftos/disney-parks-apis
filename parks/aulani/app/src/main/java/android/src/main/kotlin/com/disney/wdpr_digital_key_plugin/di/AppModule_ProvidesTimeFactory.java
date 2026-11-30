package android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di;

import com.disney.wdpro.commons.Time;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class AppModule_ProvidesTimeFactory implements Factory<Time> {
    private final AppModule module;

    /* JADX INFO: renamed from: get, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m2get() {
        return get();
    }

    public AppModule_ProvidesTimeFactory(AppModule r1) {
        this.module = r1;
    }

    public Time get() {
        return provideInstance(this.module);
    }

    public static Time provideInstance(AppModule r0) {
        return proxyProvidesTime(r0);
    }

    public static AppModule_ProvidesTimeFactory create(AppModule r1) {
        return new AppModule_ProvidesTimeFactory(r1);
    }

    public static Time proxyProvidesTime(AppModule r1) {
        return (Time) Preconditions.checkNotNull(r1.providesTime(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
