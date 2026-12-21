package com.disney.cruise.disneycruise.di.photopass;

import android.content.Context;
import android.content.Intent;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.activities.photopass.PhotoPassDownloadsHostActivity;
import com.disney.wdpro.photopassdownloads.config.DpiMediaDownloadEnvironment;
import com.disney.wdpro.photopassdownloads.interfaces.CastAwayIdProvider;
import com.disney.wdpro.photopassdownloads.interfaces.NavigationProvider;
import com.disney.wdpro.photopassdownloads.network.TokenProvider;
import com.disney.wdpro.photopassdownloads.utils.Logger;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclPhotoPassDownloadsModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/di/photopass/DclPhotoPassDownloadsModule;", "", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "<init>", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "providesDpiMediaDownloadConfigProvider", "Lcom/disney/wdpro/photopassdownloads/config/DpiMediaDownloadEnvironment;", "providesCastAwayIdProvider", "Lcom/disney/wdpro/photopassdownloads/interfaces/CastAwayIdProvider;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "providesTokenProvider", "Lcom/disney/wdpro/photopassdownloads/network/TokenProvider;", "providesLogger", "Lcom/disney/wdpro/photopassdownloads/utils/Logger;", "context", "Landroid/content/Context;", "providesNavigator", "Lcom/disney/wdpro/photopassdownloads/interfaces/NavigationProvider;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class DclPhotoPassDownloadsModule {
    private final RemoteConfig remoteConfig;

    public DclPhotoPassDownloadsModule(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        this.remoteConfig = remoteConfig;
    }

    @Provides
    @Singleton
    public final DpiMediaDownloadEnvironment providesDpiMediaDownloadConfigProvider() {
        return new DpiMediaDownloadEnvironment() { // from class: com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule.providesDpiMediaDownloadConfigProvider.1
            public String getDpiBulkDownloadsBaseUrl() {
                String photoPassMediaDownloadBaseUrl = DclPhotoPassDownloadsModule.this.remoteConfig.getPhotoPassMediaDownloadBaseUrl();
                Intrinsics.checkNotNullExpressionValue(photoPassMediaDownloadBaseUrl, "getPhotoPassMediaDownloadBaseUrl(...)");
                return photoPassMediaDownloadBaseUrl;
            }

            public String getBulkMediaDownloadsPath() {
                String photoPassMediaDownloadPath = DclPhotoPassDownloadsModule.this.remoteConfig.getPhotoPassMediaDownloadPath();
                Intrinsics.checkNotNullExpressionValue(photoPassMediaDownloadPath, "getPhotoPassMediaDownloadPath(...)");
                return photoPassMediaDownloadPath;
            }

            public int getDpiBulkParallelDownloadsCount() {
                return DclPhotoPassDownloadsModule.this.remoteConfig.getPhotoPassMediaParallelDownloads();
            }
        };
    }

    @Provides
    @Singleton
    public final CastAwayIdProvider providesCastAwayIdProvider(final GuestData guestData) {
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        return new CastAwayIdProvider() { // from class: com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule.providesCastAwayIdProvider.1
            public String getCastAwayId() {
                String castawayId = guestData.getCastawayId();
                Intrinsics.checkNotNullExpressionValue(castawayId, "getCastawayId(...)");
                return castawayId;
            }
        };
    }

    @Provides
    @Singleton
    public final TokenProvider providesTokenProvider(final GuestData guestData) {
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        return new TokenProvider() { // from class: com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule.providesTokenProvider.1
            public String getAuthToken() {
                String token = guestData.getToken();
                Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
                return token;
            }
        };
    }

    @Provides
    @Singleton
    public final Logger providesLogger(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PhotoPassLoggerImpl(context);
    }

    @Provides
    @Singleton
    public final NavigationProvider providesNavigator() {
        return new NavigationProvider() { // from class: com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule.providesNavigator.1
            public void navigateToGallery(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                Utils.openInBrowserDialog(DclPhotoPassDownloadsModule.this.remoteConfig.getPhotopassMediaDownloadGalleryUrl(), context);
            }

            public Intent getHomeIntent(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new Intent(context, (Class<?>) DclFoundationParentActivity.class);
            }

            public Intent getDownloadScreenIntent(Context context, boolean startDownload) {
                Intrinsics.checkNotNullParameter(context, "context");
                return PhotoPassDownloadsHostActivity.INSTANCE.newInstance(context, startDownload);
            }
        };
    }
}
