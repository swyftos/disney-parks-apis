package com.disney.wdpro.eservices_ui.dine_plans.data.service;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.dine_plans.business.DinePlansEnvironment;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansDetails;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.x;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/data/service/DinePlansApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/service/DinePlansApiClient;", "Lcom/disney/wdpro/httpclient/x;", "client", "Lcom/disney/wdpro/eservices_ui/dine_plans/business/DinePlansEnvironment;", "environment", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/eservices_ui/dine_plans/business/DinePlansEnvironment;Lcom/disney/wdpro/commons/i18n/a;)V", "", "travelPlanId", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "fetchDinePlansDetails", "(Ljava/lang/String;)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/eservices_ui/dine_plans/business/DinePlansEnvironment;", "Lcom/disney/wdpro/commons/i18n/a;", "Companion", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDinePlansApiClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePlansApiClientImpl.kt\ncom/disney/wdpro/eservices_ui/dine_plans/data/service/DinePlansApiClientImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1#2:53\n*E\n"})
public final class DinePlansApiClientImpl implements DinePlansApiClient {

    @NotNull
    public static final String API_PATH = "api/v1/dine-entitlements";

    @NotNull
    private static final String HEADER_CONTENT_LANG = "x-disney-content-lang";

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
    private final DinePlansEnvironment environment;

    @Inject
    public DinePlansApiClientImpl(@NotNull x xVar, @NotNull DinePlansEnvironment dinePlansEnvironment, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(xVar, "client");
        Intrinsics.checkNotNullParameter(dinePlansEnvironment, "environment");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.client = xVar;
        this.environment = dinePlansEnvironment;
        this.disneyLocale = aVar;
    }

    @Override // com.disney.wdpro.eservices_ui.dine_plans.data.service.DinePlansApiClient
    @NotNull
    public w0<DinePlansDetails> fetchDinePlansDetails(@Nullable String travelPlanId) throws IOException {
        if (travelPlanId == null) {
            throw new IllegalStateException("The travel plan id cannot be null.");
        }
        return z.a(x.a.d(this.client.c(this.environment.getDinePlansApiUrl(), DinePlansDetails.class), (List) null, 1, (Object) null).f(API_PATH).u(REFERENCE_TYPE_KEY, REFERENCE_TYPE_VALUE).u(REFERENCE_VALUE_KEY, travelPlanId).t(HEADER_CONTENT_LANG, this.disneyLocale.d()).m().d().y(new h.a()).i().c());
    }
}
