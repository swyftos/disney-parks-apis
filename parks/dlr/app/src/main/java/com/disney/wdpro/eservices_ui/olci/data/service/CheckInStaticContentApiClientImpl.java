package com.disney.wdpro.eservices_ui.olci.data.service;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;
import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClientImpl;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContentRes;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B!\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/service/CheckInStaticContentApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/service/CheckInStaticContentApiClient;", "Lcom/disney/wdpro/httpclient/y;", ResortCardsApiClientImpl.PARAM_CLIENT, "Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "environment", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;Lcom/disney/wdpro/commons/i18n/a;)V", "", "facilityId", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContentRes;", "fetchCheckInStaticContent", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "Lcom/disney/wdpro/commons/i18n/a;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInStaticContentApiClientImpl implements CheckInStaticContentApiClient {

    @NotNull
    private static final String API_PATH = "api/v1/resorts/online-checkin-app/static-content";

    @NotNull
    public static final String DISNEY_UI_APP = "App";

    @NotNull
    private static final String FACILITY_ID_PARAM = "facilityId";

    @NotNull
    public static final String HEADER_CONTENT_LANG = "x-disney-content-lang";

    @NotNull
    public static final String HEADER_DISNEY_UI = "x-disney-ui";

    @NotNull
    private final y client;

    @NotNull
    private final a disneyLocale;

    @NotNull
    private final DTREnvironment environment;
    public static final int $stable = 8;

    @Inject
    public CheckInStaticContentApiClientImpl(@NotNull y yVar, @NotNull DTREnvironment dTREnvironment, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(yVar, ResortCardsApiClientImpl.PARAM_CLIENT);
        Intrinsics.checkNotNullParameter(dTREnvironment, "environment");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.client = yVar;
        this.environment = dTREnvironment;
        this.disneyLocale = aVar;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClient
    @Nullable
    public Object fetchCheckInStaticContent(@NotNull String str, @NotNull Continuation<? super w0<CheckInStaticContentRes>> continuation) throws IOException {
        h.a aVar = new h.a();
        l.d dVarU = y.a.d(this.client.c(this.environment.getDTRDetailsApiUrl(), CheckInStaticContentRes.class), (List) null, 1, (Object) null).f(API_PATH).u("facilityId", str);
        String strD = this.disneyLocale.d();
        if (strD == null) {
            strD = "";
        }
        return z.a(dVarU.t("x-disney-content-lang", strD).t("x-disney-ui", "App").m().d().y(aVar).i().c());
    }
}
