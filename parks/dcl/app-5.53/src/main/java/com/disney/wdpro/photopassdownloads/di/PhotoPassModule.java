package com.disney.wdpro.photopassdownloads.di;

import android.content.Context;
import androidx.room.Room;
import com.disney.wdpro.photopassdownloads.config.DpiMediaDownloadEnvironment;
import com.disney.wdpro.photopassdownloads.data.db.DownloadDao;
import com.disney.wdpro.photopassdownloads.data.db.DownloadDatabase;
import com.disney.wdpro.photopassdownloads.interfaces.NavigationProvider;
import com.disney.wdpro.photopassdownloads.network.AuthInterceptor;
import com.disney.wdpro.photopassdownloads.network.DpiMediaService;
import com.disney.wdpro.photopassdownloads.network.DpiMediaServiceClient;
import com.disney.wdpro.photopassdownloads.notifications.NotificationManager;
import dagger.Module;
import dagger.Provides;
import java.util.concurrent.TimeUnit;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: PhotoPassModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0011H\u0007J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0007¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/di/PhotoPassModule;", "", "<init>", "()V", "providesCoroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "providesOkHttpClient", "Lokhttp3/OkHttpClient;", "authInterceptor", "Lcom/disney/wdpro/photopassdownloads/network/AuthInterceptor;", "providesMediaDownloadClient", "okHttpClient", "providesDpiMediaServiceClient", "Lcom/disney/wdpro/photopassdownloads/network/DpiMediaService;", "dpiMediaDownloadEnvironment", "Lcom/disney/wdpro/photopassdownloads/config/DpiMediaDownloadEnvironment;", "providesDownloadDatabase", "Lcom/disney/wdpro/photopassdownloads/data/db/DownloadDatabase;", "context", "Landroid/content/Context;", "providesDownloadDao", "Lcom/disney/wdpro/photopassdownloads/data/db/DownloadDao;", "downloadDatabase", "providesNotificationManager", "Lcom/disney/wdpro/photopassdownloads/notifications/NotificationManager;", "navigationProvider", "Lcom/disney/wdpro/photopassdownloads/interfaces/NavigationProvider;", "Companion", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module(includes = {PhotoPassViewModelModule.class, ServiceModule.class})
public final class PhotoPassModule {
    @Provides
    public final CoroutineDispatcher providesCoroutineDispatcher() {
        return Dispatchers.getIO();
    }

    @Provides
    @Singleton
    public final OkHttpClient providesOkHttpClient(AuthInterceptor authInterceptor) {
        Intrinsics.checkNotNullParameter(authInterceptor, "authInterceptor");
        return new OkHttpClient.Builder().addInterceptor(authInterceptor).build();
    }

    @Provides
    @Singleton
    public final OkHttpClient providesMediaDownloadClient(OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        OkHttpClient.Builder builderCallTimeout = okHttpClient.newBuilder().callTimeout(0L, TimeUnit.MILLISECONDS);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builderCallTimeout.connectTimeout(30L, timeUnit).readTimeout(60L, timeUnit).build();
    }

    @Provides
    @Singleton
    public final DpiMediaService providesDpiMediaServiceClient(DpiMediaDownloadEnvironment dpiMediaDownloadEnvironment, OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(dpiMediaDownloadEnvironment, "dpiMediaDownloadEnvironment");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        return new DpiMediaServiceClient(dpiMediaDownloadEnvironment.getDpiBulkDownloadsBaseUrl(), okHttpClient).getService();
    }

    @Provides
    @Singleton
    public final DownloadDatabase providesDownloadDatabase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (DownloadDatabase) Room.databaseBuilder(context, DownloadDatabase.class, "download_database").fallbackToDestructiveMigration().build();
    }

    @Provides
    @Singleton
    public final DownloadDao providesDownloadDao(DownloadDatabase downloadDatabase) {
        Intrinsics.checkNotNullParameter(downloadDatabase, "downloadDatabase");
        return downloadDatabase.downloadDao();
    }

    @Provides
    @Singleton
    public final NotificationManager providesNotificationManager(Context context, NavigationProvider navigationProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        return new NotificationManager(context, navigationProvider);
    }
}
