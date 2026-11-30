package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/EZPrintsUrlApiClientImpl;", "Lcom/disney/wdpro/photopass/services/apiclient/EZPrintsUrlApiClient;", "Lcom/disney/wdpro/httpclient/y;", "oauthApiClient", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "urlProvider", "Lcom/disney/wdpro/httpclient/authentication/f;", "oauthManager", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;Lcom/disney/wdpro/httpclient/authentication/f;)V", "", "fetchEID", "()Ljava/lang/String;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "Lcom/disney/wdpro/httpclient/authentication/f;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class EZPrintsUrlApiClientImpl implements EZPrintsUrlApiClient {

    @NotNull
    private y oauthApiClient;

    @NotNull
    private f oauthManager;

    @NotNull
    private PhotoPassURLProvider urlProvider;

    @Inject
    public EZPrintsUrlApiClientImpl(@NotNull y yVar, @NotNull PhotoPassURLProvider photoPassURLProvider, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(yVar, "oauthApiClient");
        Intrinsics.checkNotNullParameter(photoPassURLProvider, "urlProvider");
        Intrinsics.checkNotNullParameter(fVar, "oauthManager");
        this.oauthApiClient = yVar;
        this.urlProvider = photoPassURLProvider;
        this.oauthManager = fVar;
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.EZPrintsUrlApiClient
    @NotNull
    public String fetchEID() {
        l.d dVarD = y.a.d(this.oauthApiClient.d(this.urlProvider.getPhotoPassEzPrintsUrl(), String.class), (List) null, 1, (Object) null);
        dVarD.q(Integer.parseInt(PhotoPassConstants.EZPRINTS_TIMEOUT));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(PhotoPassConstants.EZPRINTS_DCUSTOMER, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dVarD.f(str);
        String str2 = String.format(PhotoPassConstants.EZPRINTS_SERVICES, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        dVarD.f(str2);
        String str3 = String.format(PhotoPassConstants.EZPRINTS_SAVE + this.oauthManager.getUserSwid(), Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        dVarD.f(str3);
        dVarD.toString();
        f0 f0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        if (f0VarI.d() != 200) {
            return "";
        }
        Object objC = f0VarI.c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (String) objC;
    }
}
