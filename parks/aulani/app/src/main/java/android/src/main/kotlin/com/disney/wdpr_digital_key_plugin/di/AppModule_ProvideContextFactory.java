package android.src.main.kotlin.com.disney.wdpr_digital_key_plugin.di;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class AppModule_ProvideContextFactory implements Factory<Context> {
    private final AppModule module;

    /* JADX INFO: renamed from: get, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m0get() {
        return get();
    }

    public AppModule_ProvideContextFactory(AppModule r1) {
        this.module = r1;
    }

    public Context get() {
        return provideInstance(this.module);
    }

    public static Context provideInstance(AppModule r0) {
        return proxyProvideContext(r0);
    }

    public static AppModule_ProvideContextFactory create(AppModule r1) {
        return new AppModule_ProvideContextFactory(r1);
    }

    public static Context proxyProvideContext(AppModule r1) {
        return (Context) Preconditions.checkNotNull(r1.provideContext(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
