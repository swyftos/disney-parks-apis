package com.disney.wdpro.mmdp.services;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.services.models.Identifier;
import com.disney.wdpro.mmdp.services.models.PassBody;
import com.disney.wdpro.mmdp.services.models.PassUriResponse;
import com.disney.wdpro.mmdp.services.models.PassesBody;
import com.disney.wdpro.mmdp.services.models.check_for_passes.MmdpEligibilityResponse;
import com.disney.wdpro.mmdp.services.models.get_passes.GetPassesBody;
import com.disney.wdpro.mmdp.services.models.get_passes.MmdpPlatform;
import com.disney.wdpro.mmdp.services.models.get_passes.PassCredentialsResponse;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/mmdp/services/MmdpApiClientImpl;", "Lcom/disney/wdpro/mmdp/services/MmdpApiClient;", "Lcom/disney/wdpro/httpclient/y;", "apiClient", "Lcom/disney/wdpro/mmdp/services/MmdpEnvironment;", "environment", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/mmdp/services/MmdpEnvironment;)V", "", "Lcom/disney/wdpro/mmdp/services/models/PassBody;", "passes", "Lcom/disney/wdpro/httpclient/f0;", "Ljava/lang/Void;", "setPassThemesAndAffiliations", "(Ljava/util/List;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/mmdp/services/models/Identifier;", "identifiers", "Lcom/disney/wdpro/mmdp/services/models/get_passes/MmdpPlatform;", "platform", "Lcom/disney/wdpro/mmdp/services/models/get_passes/PassCredentialsResponse;", "getPassCredentialsForGuest", "(Ljava/util/List;Lcom/disney/wdpro/mmdp/services/models/get_passes/MmdpPlatform;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/mmdp/services/models/check_for_passes/MmdpEligibilityResponse;", "checkGuestForPasses", "()Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/mmdp/services/models/PassUriResponse;", "savePasses", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/mmdp/services/MmdpEnvironment;", "mmdp-services_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpApiClientImpl implements MmdpApiClient {

    @NotNull
    private final y apiClient;

    @NotNull
    private final MmdpEnvironment environment;

    @Inject
    public MmdpApiClientImpl(@NotNull y yVar, @NotNull MmdpEnvironment mmdpEnvironment) {
        Intrinsics.checkNotNullParameter(yVar, "apiClient");
        Intrinsics.checkNotNullParameter(mmdpEnvironment, "environment");
        this.apiClient = yVar;
        this.environment = mmdpEnvironment;
    }

    @Override // com.disney.wdpro.mmdp.services.MmdpApiClient
    @NotNull
    public f0<MmdpEligibilityResponse> checkGuestForPasses() {
        f0<MmdpEligibilityResponse> f0VarI = y.a.d(this.apiClient.c(this.environment.getMmdpOrchestrationServicesUrl(), MmdpEligibilityResponse.class), (List) null, 1, (Object) null).w(new j.b()).y(new h.a()).f("eligibility/magic-mobile").m().d().i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.mmdp.services.MmdpApiClient
    @NotNull
    public f0<PassCredentialsResponse> getPassCredentialsForGuest(@NotNull List<Identifier> identifiers, @NotNull MmdpPlatform platform) {
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(platform, "platform");
        f0<PassCredentialsResponse> f0VarI = y.a.d(this.apiClient.d(this.environment.getMmdpServiceUrl(), PassCredentialsResponse.class), (List) null, 1, (Object) null).p(new GetPassesBody(identifiers, platform)).w(new j.b()).y(new h.a()).f("passes/guest/credentialInfo").m().d().i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.mmdp.services.MmdpApiClient
    @NotNull
    public f0<PassUriResponse> savePasses(@NotNull List<PassBody> passes, @NotNull MmdpPlatform platform) {
        Intrinsics.checkNotNullParameter(passes, "passes");
        Intrinsics.checkNotNullParameter(platform, "platform");
        f0<PassUriResponse> f0VarI = y.a.d(this.apiClient.d(this.environment.getMmdpServiceUrl(), PassUriResponse.class), (List) null, 1, (Object) null).p(new PassesBody(passes, platform)).w(new j.b()).y(new h.a()).f("passes/jwt").m().d().i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.mmdp.services.MmdpApiClient
    @NotNull
    public f0<Void> setPassThemesAndAffiliations(@NotNull List<PassBody> passes) {
        Intrinsics.checkNotNullParameter(passes, "passes");
        f0<Void> f0VarI = y.a.d(this.apiClient.d(this.environment.getMmdpServiceUrl(), Void.class), (List) null, 1, (Object) null).p(new UpdateThemesBody(passes)).w(new j.b()).f("passes/themes").m().d().i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }
}
