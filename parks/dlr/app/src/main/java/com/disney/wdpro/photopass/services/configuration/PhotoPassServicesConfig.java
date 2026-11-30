package com.disney.wdpro.photopass.services.configuration;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "", "builder", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig$PhotoPassBuilder;", "<init>", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig$PhotoPassBuilder;)V", "parkAffiliation", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "getParkAffiliation", "()Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "PhotoPassBuilder", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class PhotoPassServicesConfig {

    @NotNull
    private final PhotoPassPark parkAffiliation;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig$PhotoPassBuilder;", "", "parkAffiliation", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "<init>", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;)V", "getParkAffiliation$photopass_services_release", "()Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "build", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class PhotoPassBuilder {

        @NotNull
        private final PhotoPassPark parkAffiliation;

        public PhotoPassBuilder(@NotNull PhotoPassPark photoPassPark) {
            Intrinsics.checkNotNullParameter(photoPassPark, "parkAffiliation");
            this.parkAffiliation = photoPassPark;
        }

        @NotNull
        public final PhotoPassServicesConfig build() {
            return new PhotoPassServicesConfig(this, null);
        }

        @NotNull
        /* JADX INFO: renamed from: getParkAffiliation$photopass_services_release, reason: from getter */
        public final PhotoPassPark getParkAffiliation() {
            return this.parkAffiliation;
        }
    }

    public /* synthetic */ PhotoPassServicesConfig(PhotoPassBuilder photoPassBuilder, DefaultConstructorMarker defaultConstructorMarker) {
        this(photoPassBuilder);
    }

    @NotNull
    public final PhotoPassPark getParkAffiliation() {
        return this.parkAffiliation;
    }

    private PhotoPassServicesConfig(PhotoPassBuilder photoPassBuilder) {
        this.parkAffiliation = photoPassBuilder.getParkAffiliation();
    }
}
