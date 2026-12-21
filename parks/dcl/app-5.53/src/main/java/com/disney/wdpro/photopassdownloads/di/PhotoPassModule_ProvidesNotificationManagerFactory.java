package com.disney.wdpro.photopassdownloads.di;

import android.content.Context;
import com.disney.wdpro.photopassdownloads.interfaces.NavigationProvider;
import com.disney.wdpro.photopassdownloads.notifications.NotificationManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PhotoPassModule_ProvidesNotificationManagerFactory implements Factory<NotificationManager> {
    private final Provider<Context> contextProvider;
    private final PhotoPassModule module;
    private final Provider<NavigationProvider> navigationProvider;

    public PhotoPassModule_ProvidesNotificationManagerFactory(PhotoPassModule module, Provider<Context> contextProvider, Provider<NavigationProvider> navigationProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
        this.navigationProvider = navigationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NotificationManager m9954get() {
        return providesNotificationManager(this.module, (Context) this.contextProvider.get(), (NavigationProvider) this.navigationProvider.get());
    }

    public static PhotoPassModule_ProvidesNotificationManagerFactory create(PhotoPassModule module, Provider<Context> contextProvider, Provider<NavigationProvider> navigationProvider) {
        return new PhotoPassModule_ProvidesNotificationManagerFactory(module, contextProvider, navigationProvider);
    }

    public static NotificationManager providesNotificationManager(PhotoPassModule instance, Context context, NavigationProvider navigationProvider) {
        return (NotificationManager) Preconditions.checkNotNullFromProvides(instance.providesNotificationManager(context, navigationProvider));
    }
}
