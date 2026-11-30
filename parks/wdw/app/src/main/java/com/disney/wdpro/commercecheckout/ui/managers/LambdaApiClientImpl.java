package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.bookingservices.utils.ResponseUtils;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/managers/LambdaApiClientImpl;", "Lcom/disney/wdpro/commercecheckout/ui/managers/LambdaApiClient;", "Lcom/disney/wdpro/httpclient/x;", "httpApiClient", "Lcom/disney/wdpro/bookingservices/model/CommerceCheckoutEnvironment;", "commerceCheckoutEnvironment", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/bookingservices/model/CommerceCheckoutEnvironment;Lcom/disney/wdpro/analytics/o;)V", "", LambdaApiClientImpl.ZIP_CODE, "sessionId", "Lcom/disney/wdpro/commercecheckout/ui/managers/LambdaApiClient$LambdaResponse;", "validateResidency", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/commercecheckout/ui/managers/LambdaApiClient$LambdaResponse;", "noCache", "()Lcom/disney/wdpro/commercecheckout/ui/managers/LambdaApiClient;", "preload", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/bookingservices/model/CommerceCheckoutEnvironment;", "Lcom/disney/wdpro/analytics/o;", "Companion", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LambdaApiClientImpl implements LambdaApiClient {

    @NotNull
    private static final String ZIP_CODE = "zipCode";

    @NotNull
    private final CommerceCheckoutEnvironment commerceCheckoutEnvironment;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final x httpApiClient;

    @Inject
    public LambdaApiClientImpl(@NotNull x xVar, @NotNull CommerceCheckoutEnvironment commerceCheckoutEnvironment, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(xVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(commerceCheckoutEnvironment, "commerceCheckoutEnvironment");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.httpApiClient = xVar;
        this.commerceCheckoutEnvironment = commerceCheckoutEnvironment;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.LambdaApiClient
    @NotNull
    public LambdaApiClient.LambdaResponse validateResidency(@NotNull String zipCode, @NotNull String sessionId) throws IOException {
        Intrinsics.checkNotNullParameter(zipCode, ZIP_CODE);
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.commerceCheckoutEnvironment.getResidencyValidationUrl(), Arrays.copyOf(new Object[]{zipCode}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        e0 e0VarI = null;
        l.d dVarY = x.a.d(this.httpApiClient.c(str, LambdaApiClient.LambdaResponse.class), (List) null, 1, (Object) null).d().u(ZIP_CODE, zipCode).m().y(new h.a());
        HashMap map = new HashMap();
        map.put(AdmissionOverviewConstants.ANALYTICS_ENDPOINT, str);
        map.put(AdmissionOverviewConstants.ANALYTICS_FLOW, "Checkout");
        this.crashHelper.trackTimedActionStart("ResidencyValidation", map);
        try {
            e0VarI = dVarY.i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
        map.put(AdmissionOverviewConstants.ANALYTICS_STATUS_CODE, Integer.valueOf(statusCode));
        if (conversationIdHeader != null && !conversationIdHeader.isEmpty()) {
            map.put(AdmissionOverviewConstants.ANALYTICS_CONVERSATION_ID, conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate("ResidencyValidation", map);
        if (e != null) {
            throw e;
        }
        Intrinsics.checkNotNull(e0VarI);
        Object objC = e0VarI.c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (LambdaApiClient.LambdaResponse) objC;
    }

    @NotNull
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public LambdaApiClient m73noCache() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }

    @NotNull
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public LambdaApiClient m74preload() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }
}
