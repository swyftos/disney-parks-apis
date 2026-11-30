package com.disney.wdpro.mmdp.services;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.services.models.Identifier;
import com.disney.wdpro.mmdp.services.models.PassBody;
import com.disney.wdpro.mmdp.services.models.PassUriResponse;
import com.disney.wdpro.mmdp.services.models.check_for_passes.MmdpEligibilityResponse;
import com.disney.wdpro.mmdp.services.models.get_passes.MmdpPlatform;
import com.disney.wdpro.mmdp.services.models.get_passes.PassCredentialsResponse;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0005H&¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0014\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/services/MmdpApiClient;", "", "", "Lcom/disney/wdpro/mmdp/services/models/PassBody;", "passes", "Lcom/disney/wdpro/httpclient/f0;", "Ljava/lang/Void;", "setPassThemesAndAffiliations", "(Ljava/util/List;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/mmdp/services/models/Identifier;", "identifiers", "Lcom/disney/wdpro/mmdp/services/models/get_passes/MmdpPlatform;", "platform", "Lcom/disney/wdpro/mmdp/services/models/get_passes/PassCredentialsResponse;", "getPassCredentialsForGuest", "(Ljava/util/List;Lcom/disney/wdpro/mmdp/services/models/get_passes/MmdpPlatform;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/mmdp/services/models/check_for_passes/MmdpEligibilityResponse;", "checkGuestForPasses", "()Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/mmdp/services/models/PassUriResponse;", "savePasses", "mmdp-services_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface MmdpApiClient {
    @NotNull
    f0<MmdpEligibilityResponse> checkGuestForPasses() throws j0;

    @NotNull
    f0<PassCredentialsResponse> getPassCredentialsForGuest(@NotNull List<Identifier> identifiers, @NotNull MmdpPlatform platform) throws j0;

    @NotNull
    f0<PassUriResponse> savePasses(@NotNull List<PassBody> passes, @NotNull MmdpPlatform platform) throws j0;

    @NotNull
    f0<Void> setPassThemesAndAffiliations(@NotNull List<PassBody> passes) throws j0;
}
