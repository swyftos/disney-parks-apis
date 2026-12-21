package com.disney.wdpro.photopassdownloads.di;

import com.disney.wdpro.photopassdownloads.config.DpiMediaDownloadEnvironment;
import com.disney.wdpro.photopassdownloads.interfaces.CastAwayIdProvider;
import com.disney.wdpro.photopassdownloads.interfaces.MediaListSource;
import com.disney.wdpro.photopassdownloads.network.DpiMediaService;
import com.disney.wdpro.photopassdownloads.network.models.MediaDetail;
import dagger.BindsOptionalOf;
import dagger.Module;
import dagger.Provides;
import java.util.List;
import java.util.Optional;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/di/ServiceModule;", "", "<init>", "()V", "bindsMediaListSource", "Lcom/disney/wdpro/photopassdownloads/interfaces/MediaListSource;", "Companion", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
public abstract class ServiceModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @BindsOptionalOf
    public abstract MediaListSource bindsMediaListSource();

    /* JADX INFO: compiled from: ServiceModule.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/di/ServiceModule$Companion;", "", "<init>", "()V", "providesMediaListSource", "Lcom/disney/wdpro/photopassdownloads/interfaces/MediaListSource;", "mediaListSource", "Ljava/util/Optional;", "dpiMediaService", "Lcom/disney/wdpro/photopassdownloads/network/DpiMediaService;", "dpiMediaDownloadEnvironment", "Lcom/disney/wdpro/photopassdownloads/config/DpiMediaDownloadEnvironment;", "castAwayIdProvider", "Lcom/disney/wdpro/photopassdownloads/interfaces/CastAwayIdProvider;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Provides
        @Singleton
        public final MediaListSource providesMediaListSource(Optional<MediaListSource> mediaListSource, final DpiMediaService dpiMediaService, final DpiMediaDownloadEnvironment dpiMediaDownloadEnvironment, final CastAwayIdProvider castAwayIdProvider) {
            Intrinsics.checkNotNullParameter(mediaListSource, "mediaListSource");
            Intrinsics.checkNotNullParameter(dpiMediaService, "dpiMediaService");
            Intrinsics.checkNotNullParameter(dpiMediaDownloadEnvironment, "dpiMediaDownloadEnvironment");
            Intrinsics.checkNotNullParameter(castAwayIdProvider, "castAwayIdProvider");
            if (mediaListSource.isPresent()) {
                MediaListSource mediaListSource2 = mediaListSource.get();
                Intrinsics.checkNotNull(mediaListSource2);
                return mediaListSource2;
            }
            return new MediaListSource() { // from class: com.disney.wdpro.photopassdownloads.di.ServiceModule$Companion$providesMediaListSource$1
                @Override // com.disney.wdpro.photopassdownloads.interfaces.MediaListSource
                public Object getMediaDownloadInfoList(Continuation<? super List<? extends MediaDetail>> continuation) {
                    String dpiBulkDownloadsBaseUrl = dpiMediaDownloadEnvironment.getDpiBulkDownloadsBaseUrl();
                    String bulkMediaDownloadsPath = dpiMediaDownloadEnvironment.getBulkMediaDownloadsPath();
                    String castAwayId = castAwayIdProvider.getCastAwayId();
                    return dpiMediaService.getMediaList(dpiBulkDownloadsBaseUrl + bulkMediaDownloadsPath + castAwayId, continuation);
                }
            };
        }
    }
}
