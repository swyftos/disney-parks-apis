package com.disney.wdpro.eservices_ui.commons.business;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.commons.dto.ResortCards;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B!\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/business/ResortCardsApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/commons/business/ResortCardsApiClient;", "Lcom/disney/wdpro/httpclient/y;", ResortCardsApiClientImpl.PARAM_CLIENT, "Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "environment", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;Lcom/disney/wdpro/commons/i18n/a;)V", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCards;", "fetchResortCards", "()Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "Lcom/disney/wdpro/commons/i18n/a;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortCardsApiClientImpl implements ResortCardsApiClient {

    @NotNull
    public static final String API_PATH = "api/v1/resorts/resort-card/static-content";

    @NotNull
    public static final String DISNEY_APP_CLIENT = "WDWApp";

    @NotNull
    public static final String DISNEY_UI_APP = "App";

    @NotNull
    public static final String HEADER_CONTENT_LANG = "x-disney-content-lang";

    @NotNull
    public static final String HEADER_DISNEY_UI = "x-disney-ui";

    @NotNull
    public static final String PARAM_CLIENT = "client";

    @NotNull
    private final y client;

    @NotNull
    private final a disneyLocale;

    @NotNull
    private final DTREnvironment environment;

    @Inject
    public ResortCardsApiClientImpl(@NotNull y yVar, @NotNull DTREnvironment dTREnvironment, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(yVar, PARAM_CLIENT);
        Intrinsics.checkNotNullParameter(dTREnvironment, "environment");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.client = yVar;
        this.environment = dTREnvironment;
        this.disneyLocale = aVar;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClient
    @NotNull
    public w0<ResortCards> fetchResortCards() {
        h.a aVar = new h.a();
        l.d dVarF = y.a.d(this.client.c(this.environment.getDTRDetailsApiUrl(), ResortCards.class), (List) null, 1, (Object) null).f(API_PATH);
        String strD = this.disneyLocale.d();
        if (strD == null) {
            strD = "";
        }
        return z.a(dVarF.t("x-disney-content-lang", strD).t("x-disney-ui", "App").u(PARAM_CLIENT, DISNEY_APP_CLIENT).m().d().y(aVar).i().c());
    }
}
