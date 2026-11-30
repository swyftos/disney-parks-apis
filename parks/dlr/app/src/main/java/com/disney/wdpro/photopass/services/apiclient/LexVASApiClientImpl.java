package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.model.LexVASTicket;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/LexVASApiClientImpl;", "Lcom/disney/wdpro/photopass/services/apiclient/LexVASApiClient;", "Lcom/disney/wdpro/httpclient/y;", "oauthApiClient", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "urlProvider", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "servicesConfig", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;)V", "Lcom/disney/wdpro/photopass/services/model/LexVASTicket;", "fetchLexVASTickets", "()Lcom/disney/wdpro/photopass/services/model/LexVASTicket;", "noCache", "()Lcom/disney/wdpro/photopass/services/apiclient/LexVASApiClient;", "preload", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class LexVASApiClientImpl implements LexVASApiClient {

    @NotNull
    private y oauthApiClient;

    @NotNull
    private PhotoPassServicesConfig servicesConfig;

    @NotNull
    private PhotoPassURLProvider urlProvider;

    @Inject
    public LexVASApiClientImpl(@NotNull y yVar, @NotNull PhotoPassURLProvider photoPassURLProvider, @NotNull PhotoPassServicesConfig photoPassServicesConfig) {
        Intrinsics.checkNotNullParameter(yVar, "oauthApiClient");
        Intrinsics.checkNotNullParameter(photoPassURLProvider, "urlProvider");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "servicesConfig");
        this.oauthApiClient = yVar;
        this.urlProvider = photoPassURLProvider;
        this.servicesConfig = photoPassServicesConfig;
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.LexVASApiClient
    @Nullable
    public LexVASTicket fetchLexVASTickets() {
        l.d dVarD = y.a.d(this.oauthApiClient.c(this.urlProvider.getLexVASBaseServiceUrl(), LexVASTicket.class), (List) null, 1, (Object) null);
        dVarD.d();
        dVarD.t(PhotoPassConstants.APP_IDENTIFIER, this.servicesConfig.getParkAffiliation().getAppId());
        dVarD.t(PhotoPassConstants.PLATFORM_IDENTIFIER, "ANDROID");
        dVarD.u(PhotoPassConstants.STORE_ID_KEY, PhotoPassConstants.STORE_ID_VALUE);
        dVarD.u(PhotoPassConstants.AFFILIATIONS_KEY, PhotoPassConstants.AFFILIATIONS_VALUE);
        dVarD.u(PhotoPassConstants.REQUESTOR_ID_KEY, PhotoPassConstants.REQUESTOR_ID_VALUE);
        dVarD.u(PhotoPassConstants.DESTINATION_ID_KEY, PhotoPassConstants.DESTINATION_ID_VALUE);
        dVarD.u(PhotoPassConstants.PRICE_GRID_TYPE_KEY, PhotoPassConstants.PRICE_GRID_TYPE_VALUE);
        dVarD.u(PhotoPassConstants.CATEGORY_KEY, PhotoPassConstants.CATEGORY_VALUE);
        dVarD.y(new h.a(new i()));
        f0 f0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        if (f0VarI.d() == 200 || f0VarI.d() == 204) {
            return (LexVASTicket) f0VarI.c();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public LexVASApiClient m24noCache() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public LexVASApiClient m25preload() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
