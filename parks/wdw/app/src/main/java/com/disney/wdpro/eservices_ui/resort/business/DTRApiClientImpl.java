package com.disney.wdpro.eservices_ui.resort.business;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;
import com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClientImpl;
import com.disney.wdpro.eservices_ui.resort.dto.DTRDetails;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.google.common.base.s;
import java.io.IOException;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/business/DTRApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/resort/business/DTRApiClient;", "Lcom/disney/wdpro/httpclient/x;", "client", "Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "environment", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;Lcom/disney/wdpro/commons/i18n/a;)V", "", "reservationNumber", "jwtToken", "", "shouldFetchOlciEligibility", "", "facilityId", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "fetchDTRDetails", "(Ljava/lang/String;Ljava/lang/String;ZI)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "Lcom/disney/wdpro/commons/i18n/a;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DTRApiClientImpl implements DTRApiClient {

    @NotNull
    private static final String API_PATH = "api/v1/reservations/%s/dtr";

    @NotNull
    private static final String HEADER_CONTENT_LANG = "x-disney-content-lang";

    @NotNull
    private static final String HEADER_JWT = "pep_jwt_token";

    @NotNull
    private static final String HEADER_OLCI_ELIGIBILITY = "olciEligibility";

    @NotNull
    private static final String HEADER_UI = "x-disney-ui";

    @NotNull
    private static final String PARAM_FACILITY = "facilityId";

    @NotNull
    private final x client;

    @NotNull
    private final a disneyLocale;

    @NotNull
    private final DTREnvironment environment;

    @Inject
    public DTRApiClientImpl(@NotNull x xVar, @NotNull DTREnvironment dTREnvironment, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(xVar, "client");
        Intrinsics.checkNotNullParameter(dTREnvironment, "environment");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.client = xVar;
        this.environment = dTREnvironment;
        this.disneyLocale = aVar;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.business.DTRApiClient
    @NotNull
    public w0<DTRDetails> fetchDTRDetails(@NotNull String reservationNumber, @NotNull String jwtToken, boolean shouldFetchOlciEligibility, int facilityId) throws IOException {
        Intrinsics.checkNotNullParameter(reservationNumber, "reservationNumber");
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        s.u(reservationNumber, "The reservation number cannot be null.", new Object[0]);
        h.a aVar = new h.a();
        l.d dVarD = x.a.d(this.client.c(this.environment.getDTRDetailsApiUrl(), DTRDetails.class), null, 1, null);
        String str = String.format(API_PATH, Arrays.copyOf(new Object[]{reservationNumber}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return z.a(dVarD.f(str).t("x-disney-content-lang", this.disneyLocale.d()).t(HEADER_JWT, jwtToken).t(HEADER_OLCI_ELIGIBILITY, String.valueOf(shouldFetchOlciEligibility)).t("x-disney-ui", CheckInStaticContentApiClientImpl.DISNEY_UI_APP).u("facilityId", String.valueOf(facilityId)).m().d().y(aVar).i().c());
    }
}
