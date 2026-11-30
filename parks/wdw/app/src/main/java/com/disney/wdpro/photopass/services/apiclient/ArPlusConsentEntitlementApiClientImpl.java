package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.model.DPLConsentEntitlements;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/ArPlusConsentEntitlementApiClientImpl;", "Lcom/disney/wdpro/photopass/services/apiclient/ArPlusConsentEntitlementApiClient;", "Lcom/disney/wdpro/httpclient/x;", "oauthApiClient", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "urlProvider", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "oauthManager", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "servicesConfig", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;)V", "", "appVersion", "Lcom/disney/wdpro/photopass/services/model/DPLConsentEntitlements;", "getDPLConsentAndEntitlement", "(Ljava/lang/String;)Lcom/disney/wdpro/photopass/services/model/DPLConsentEntitlements;", "noCache", "()Lcom/disney/wdpro/photopass/services/apiclient/ArPlusConsentEntitlementApiClient;", "preload", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "photopass-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ArPlusConsentEntitlementApiClientImpl implements ArPlusConsentEntitlementApiClient {

    @NotNull
    private x oauthApiClient;

    @NotNull
    private AuthenticationManager oauthManager;

    @NotNull
    private PhotoPassServicesConfig servicesConfig;

    @NotNull
    private PhotoPassURLProvider urlProvider;

    @Inject
    public ArPlusConsentEntitlementApiClientImpl(@NotNull x xVar, @NotNull PhotoPassURLProvider photoPassURLProvider, @NotNull AuthenticationManager authenticationManager, @NotNull PhotoPassServicesConfig photoPassServicesConfig) {
        Intrinsics.checkNotNullParameter(xVar, "oauthApiClient");
        Intrinsics.checkNotNullParameter(photoPassURLProvider, "urlProvider");
        Intrinsics.checkNotNullParameter(authenticationManager, "oauthManager");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "servicesConfig");
        this.oauthApiClient = xVar;
        this.urlProvider = photoPassURLProvider;
        this.oauthManager = authenticationManager;
        this.servicesConfig = photoPassServicesConfig;
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.ArPlusConsentEntitlementApiClient
    @NotNull
    public DPLConsentEntitlements getDPLConsentAndEntitlement(@NotNull String appVersion) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        l.d dVarD = x.a.d(this.oauthApiClient.c(this.urlProvider.getPhotoPassBaseServiceUrl(), DPLConsentEntitlements.class), (List) null, 1, (Object) null);
        dVarD.d();
        dVarD.t(PhotoPassConstants.APP_IDENTIFIER, this.servicesConfig.getParkAffiliation().getAppId());
        dVarD.f("business-microservice");
        dVarD.f("ar-plus");
        dVarD.f(PhotoPassConstants.LAL_ELIGIBLE_GUEST_PREFIX);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s", Arrays.copyOf(new Object[]{j0.f(this.oauthManager.getUserSwid())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dVarD.f(str);
        dVarD.f(appVersion);
        dVarD.y(new h.a(new i()));
        e0 e0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        if (e0VarI.d() != 200) {
            return new DPLConsentEntitlements(false, false, CollectionsKt.emptyList());
        }
        Object objC = e0VarI.c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (DPLConsentEntitlements) objC;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public ArPlusConsentEntitlementApiClient m163noCache() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public ArPlusConsentEntitlementApiClient m164preload() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
