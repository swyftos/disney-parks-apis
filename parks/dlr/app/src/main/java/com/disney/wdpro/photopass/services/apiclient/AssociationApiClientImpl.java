package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.dto.AssociationRequestDTO;
import com.disney.wdpro.photopass.services.dto.AssociationResponseDTO;
import com.disney.wdpro.photopass.services.model.Association;
import com.disney.wdpro.photopass.services.model.MediaLink;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/AssociationApiClientImpl;", "Lcom/disney/wdpro/photopass/services/apiclient/AssociationApiClient;", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "Lcom/disney/wdpro/httpclient/authentication/f;", "authManager", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "config", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "urlProvider", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;)V", "Lcom/disney/wdpro/photopass/services/dto/AssociationRequestDTO;", "requestDTO", "Lcom/disney/wdpro/photopass/services/model/Association;", "associatePhotoPassId", "(Lcom/disney/wdpro/photopass/services/dto/AssociationRequestDTO;)Lcom/disney/wdpro/photopass/services/model/Association;", "Lcom/disney/wdpro/photopass/services/model/MediaLink;", "generatePhotoPassQRCode", "()Lcom/disney/wdpro/photopass/services/model/MediaLink;", "noCache", "()Lcom/disney/wdpro/photopass/services/apiclient/AssociationApiClient;", "preload", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class AssociationApiClientImpl implements AssociationApiClient {

    @NotNull
    private final f authManager;

    @NotNull
    private final PhotoPassServicesConfig config;

    @NotNull
    private final y httpApiClient;

    @NotNull
    private final PhotoPassURLProvider urlProvider;

    @Inject
    public AssociationApiClientImpl(@NotNull y yVar, @NotNull f fVar, @NotNull PhotoPassServicesConfig photoPassServicesConfig, @NotNull PhotoPassURLProvider photoPassURLProvider) {
        Intrinsics.checkNotNullParameter(yVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(fVar, "authManager");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "config");
        Intrinsics.checkNotNullParameter(photoPassURLProvider, "urlProvider");
        this.httpApiClient = yVar;
        this.authManager = fVar;
        this.config = photoPassServicesConfig;
        this.urlProvider = photoPassURLProvider;
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.AssociationApiClient
    @NotNull
    public Association associatePhotoPassId(@NotNull AssociationRequestDTO requestDTO) throws IOException {
        Intrinsics.checkNotNullParameter(requestDTO, "requestDTO");
        l.d dVarD = y.a.d(this.httpApiClient.d(this.urlProvider.getPhotoPassServiceUrl(), AssociationResponseDTO.class), (List) null, 1, (Object) null);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(PhotoPassConstants.CONVERSATION_ID_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        l.d dVarW = dVarD.t(PhotoPassConstants.CONVERSATION_ID, str).m().p(requestDTO).w(new j.b());
        String str2 = String.format(PhotoPassConstants.ID_REQUEST, Arrays.copyOf(new Object[]{k0.f(this.authManager.getUserSwid())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        dVarW.f(str2).t(PhotoPassConstants.APP_IDENTIFIER, this.config.getParkAffiliation().getAppId());
        Association associationBuild = new Association.Builder((AssociationResponseDTO) dVarD.i().c()).build();
        Intrinsics.checkNotNullExpressionValue(associationBuild, "build(...)");
        return associationBuild;
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.AssociationApiClient
    @NotNull
    public MediaLink generatePhotoPassQRCode() throws IOException {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(PhotoPassConstants.CONVERSATION_ID_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        l.d dVarD = y.a.d(this.httpApiClient.c(this.urlProvider.getPhotoPassServiceUrl(), AssociationResponseDTO.MediaLinkDTO.class), (List) null, 1, (Object) null);
        l.d dVarM = dVarD.t(PhotoPassConstants.CONVERSATION_ID, str).w(new j.b()).m();
        String str2 = String.format(PhotoPassConstants.ID_REQUEST, Arrays.copyOf(new Object[]{k0.f(this.authManager.getUserSwid())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        dVarM.f(str2).t(PhotoPassConstants.APP_IDENTIFIER, this.config.getParkAffiliation().getAppId());
        MediaLink mediaLinkBuild = new MediaLink.Builder((AssociationResponseDTO.MediaLinkDTO) dVarD.i().c()).build();
        Intrinsics.checkNotNullExpressionValue(mediaLinkBuild, "build(...)");
        return mediaLinkBuild;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public AssociationApiClient m11noCache() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public AssociationApiClient m12preload() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
