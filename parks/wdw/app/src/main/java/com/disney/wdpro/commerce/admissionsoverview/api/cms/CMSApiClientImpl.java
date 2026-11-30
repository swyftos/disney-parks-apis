package com.disney.wdpro.commerce.admissionsoverview.api.cms;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import com.google.common.base.s;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/CMSApiClientImpl;", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/CMSApiClient;", "Lcom/disney/wdpro/httpclient/x;", "oAuthApiClient", "Lcom/disney/wdpro/secommerce/service/model/SpecialEventsEnvironment;", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/secommerce/service/model/SpecialEventsEnvironment;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewRequestData;", "requestData", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;", "getAdmissionsOverviewResponse", "(Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewRequestData;)Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/secommerce/service/model/SpecialEventsEnvironment;", "Lcom/disney/wdpro/analytics/o;", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CMSApiClientImpl implements CMSApiClient {

    @NotNull
    public static final String DSCRIBE_DOC_STD_GST_FORMAT = "%1$s.overview";

    @NotNull
    public static final String DSCRIBE_DOC_WITH_AFFILIATION_FORMAT = "%1$s.%2$s.overview";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final SpecialEventsEnvironment environment;

    @NotNull
    private final x oAuthApiClient;

    @Inject
    public CMSApiClientImpl(@NotNull x xVar, @NotNull SpecialEventsEnvironment specialEventsEnvironment, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(xVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(specialEventsEnvironment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        s.s(xVar);
        s.s(specialEventsEnvironment);
        this.oAuthApiClient = xVar;
        this.environment = specialEventsEnvironment;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.api.cms.CMSApiClient
    @Nullable
    public AdmissionsOverviewResponse getAdmissionsOverviewResponse(@NotNull AdmissionsOverviewRequestData requestData) throws Throwable {
        String str;
        Throwable th;
        e0 e0VarI;
        List listA;
        int iD;
        AdmissionsOverviewResponse admissionsOverviewResponse;
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        if (Intrinsics.areEqual(requestData.getAffiliations(), AdmissionOverviewConstants.STD_GST)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(DSCRIBE_DOC_STD_GST_FORMAT, Arrays.copyOf(new Object[]{requestData.getStoreId()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format(DSCRIBE_DOC_WITH_AFFILIATION_FORMAT, Arrays.copyOf(new Object[]{requestData.getStoreId(), requestData.getAffiliations()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        x xVar = this.oAuthApiClient;
        String specialEventsDscribeUrl = this.environment.getSpecialEventsDscribeUrl();
        Intrinsics.checkNotNullExpressionValue(specialEventsDscribeUrl, "getSpecialEventsDscribeUrl(...)");
        String str2 = String.format(specialEventsDscribeUrl, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        l.d dVarC = x.a.g(xVar.c(str2, AdmissionsOverviewResponse.class), (List) null, 1, (Object) null).m().c();
        Intrinsics.checkNotNullExpressionValue(dVarC, "acceptsAll(...)");
        String specialEventsDscribeUrl2 = this.environment.getSpecialEventsDscribeUrl();
        Intrinsics.checkNotNullExpressionValue(specialEventsDscribeUrl2, "getSpecialEventsDscribeUrl(...)");
        String str3 = String.format(specialEventsDscribeUrl2, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        j0 j0VarG = j0.s(str3).a().g();
        HashMap map = new HashMap();
        map.put(AdmissionOverviewConstants.ANALYTICS_FLOW, AdmissionOverviewConstants.ANALYTICS_ADMISSIONS_OVERVIEW);
        map.put(AdmissionOverviewConstants.ANALYTICS_ENDPOINT, j0VarG.toString());
        this.crashHelper.trackTimedActionStart(AdmissionOverviewConstants.ANALYTICS_ADMISSIONS_OVERVIEW, map);
        try {
            e0VarI = dVarC.i();
            th = null;
        } catch (IOException e) {
            th = e;
            e0VarI = null;
        }
        if (e0VarI != null) {
            iD = e0VarI.d();
            listA = e0VarI.a(AdmissionOverviewConstants.X_CONVERSATION_ID);
        } else if (th instanceof i0) {
            i0 i0Var = (i0) th;
            int statusCode = i0Var.getStatusCode();
            Map headers = i0Var.getHeaders();
            listA = headers != null ? (List) headers.get(AdmissionOverviewConstants.X_CONVERSATION_ID) : null;
            iD = statusCode;
        } else {
            listA = null;
            iD = 0;
        }
        map.put(AdmissionOverviewConstants.ANALYTICS_STATUS_CODE, Integer.valueOf(iD));
        if (!d.a(listA)) {
            Intrinsics.checkNotNull(listA);
            map.put(AdmissionOverviewConstants.ANALYTICS_CONVERSATION_ID, listA.get(0));
        }
        this.crashHelper.trackTimedActionUpdate(AdmissionOverviewConstants.ANALYTICS_ADMISSIONS_OVERVIEW, map);
        if (th != null) {
            throw th;
        }
        if (e0VarI != null && (admissionsOverviewResponse = (AdmissionsOverviewResponse) e0VarI.c()) != null) {
            return admissionsOverviewResponse;
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str4 = String.format("HTTP response has status %s but body is empty", Arrays.copyOf(new Object[]{e0VarI != null ? Integer.valueOf(e0VarI.d()) : null}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        throw new IOException(str4);
    }
}
