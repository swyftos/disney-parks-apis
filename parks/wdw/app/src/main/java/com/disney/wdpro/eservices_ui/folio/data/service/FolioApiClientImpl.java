package com.disney.wdpro.eservices_ui.folio.data.service;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.folio.business.FolioEnvironment;
import com.disney.wdpro.eservices_ui.folio.data.dto.FolioDetails;
import com.disney.wdpro.eservices_ui.folio.data.dto.FolioDetailsDateDeserializer;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.x;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B!\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/data/service/FolioApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/folio/data/service/FolioApiClient;", "Lcom/disney/wdpro/httpclient/x;", "client", "Lcom/disney/wdpro/eservices_ui/folio/business/FolioEnvironment;", "environment", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/eservices_ui/folio/business/FolioEnvironment;Lcom/disney/wdpro/commons/i18n/a;)V", "", "travelPlanId", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails;", "fetchFolioDetails", "(Ljava/lang/String;)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/eservices_ui/folio/business/FolioEnvironment;", "Lcom/disney/wdpro/commons/i18n/a;", "Companion", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FolioApiClientImpl implements FolioApiClient {

    @NotNull
    private static final String API_PATH = "api/v1/folio-information";

    @NotNull
    private static final String REFERENCE_TYPE_KEY = "referenceType";

    @NotNull
    private static final String REFERENCE_TYPE_VALUE = "DREAMS_TP";

    @NotNull
    private static final String REFERENCE_VALUE_KEY = "referenceValue";

    @NotNull
    private final x client;

    @NotNull
    private final a disneyLocale;

    @NotNull
    private final FolioEnvironment environment;

    @Inject
    public FolioApiClientImpl(@NotNull x xVar, @NotNull FolioEnvironment folioEnvironment, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(xVar, "client");
        Intrinsics.checkNotNullParameter(folioEnvironment, "environment");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.client = xVar;
        this.environment = folioEnvironment;
        this.disneyLocale = aVar;
    }

    @Override // com.disney.wdpro.eservices_ui.folio.data.service.FolioApiClient
    @NotNull
    public w0<FolioDetails> fetchFolioDetails(@NotNull String travelPlanId) throws IOException {
        Intrinsics.checkNotNullParameter(travelPlanId, "travelPlanId");
        h.a aVar = new h.a();
        aVar.a().registerTypeAdapter(Date.class, new FolioDetailsDateDeserializer());
        return z.a(x.a.d(this.client.c(this.environment.getFolioApiUrl(), FolioDetails.class), (List) null, 1, (Object) null).f(API_PATH).u(REFERENCE_TYPE_KEY, REFERENCE_TYPE_VALUE).u(REFERENCE_VALUE_KEY, travelPlanId).t("x-disney-content-lang", this.disneyLocale.d()).m().d().y(aVar).i().c());
    }
}
