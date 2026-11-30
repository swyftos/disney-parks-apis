package com.disney.wdpro.ma.das.services.client.eligibility;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.das.services.models.response.GuestEligibilityResponse;
import com.disney.wdpro.ma.das.services.models.response.UserEligibility;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/eligibility/EligibilityResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/eligibility/EligibilityResource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/das/services/client/eligibility/GetGuestsEligibilityPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/models/response/GuestEligibilityResponse;", "getGuestsEligibility", "(Lcom/disney/wdpro/ma/das/services/client/eligibility/GetGuestsEligibilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/client/eligibility/GetUserEligibilityPayload;", "Lcom/disney/wdpro/ma/das/services/models/response/UserEligibility;", "getUserEligibility", "(Lcom/disney/wdpro/ma/das/services/client/eligibility/GetUserEligibilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/client/eligibility/GetGuestsEligibilityController;", "getGuestsEligibilityController", "Lcom/disney/wdpro/ma/das/services/client/eligibility/GetGuestsEligibilityController;", "Lcom/disney/wdpro/ma/das/services/client/eligibility/GetUserEligibilityController;", "getUserEligibilityController", "Lcom/disney/wdpro/ma/das/services/client/eligibility/GetUserEligibilityController;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class EligibilityResourceImpl implements EligibilityResource {

    @NotNull
    private final GetGuestsEligibilityController getGuestsEligibilityController;

    @NotNull
    private final GetUserEligibilityController getUserEligibilityController;

    public EligibilityResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.getGuestsEligibilityController = new GetGuestsEligibilityController(controllerConfiguration);
        this.getUserEligibilityController = new GetUserEligibilityController(controllerConfiguration);
    }

    @Override // com.disney.wdpro.ma.das.services.client.eligibility.EligibilityResource
    @NotNull
    public f0<GuestEligibilityResponse> getGuestsEligibility(@NotNull GetGuestsEligibilityPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getGuestsEligibilityController.execute(request);
    }

    @Override // com.disney.wdpro.ma.das.services.client.eligibility.EligibilityResource
    @NotNull
    public f0<UserEligibility> getUserEligibility(@NotNull GetUserEligibilityPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getUserEligibilityController.execute(request);
    }
}
