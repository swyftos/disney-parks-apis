package com.disney.wdpro.opp.dine.data.services.util;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.w;
import java.io.IOException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\t\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0016¢\u0006\u0004\b\t\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/util/OppDineRequestIDInterceptor;", "Lcom/disney/wdpro/httpclient/w;", "<init>", "()V", "Lcom/disney/wdpro/httpclient/d0;", "request", "", "addUniqueRequestIdHeadersToRequest", "(Lcom/disney/wdpro/httpclient/d0;)V", "intercept", "Lcom/disney/wdpro/httpclient/f0;", "response", "(Lcom/disney/wdpro/httpclient/f0;)V", "", "statusCode", "", "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class OppDineRequestIDInterceptor implements w {
    public static final int $stable = 0;

    private final void addUniqueRequestIdHeadersToRequest(d0<?> request) {
        request.k("X-Correlation-ID", UUID.randomUUID().toString());
        request.k("X-Conversation-Id", UUID.randomUUID().toString());
    }

    public void intercept(@Nullable f0<?> response) {
    }

    public /* bridge */ /* synthetic */ void interceptException(IOException iOException) {
        super/*com.disney.wdpro.httpclient.g0*/.interceptException(iOException);
    }

    public boolean interceptResponse(int statusCode) {
        return false;
    }

    public /* bridge */ /* synthetic */ void responseBodyEnd() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyEnd();
    }

    public /* bridge */ /* synthetic */ void responseBodyStart() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyStart();
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    public void intercept(@NotNull d0<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        addUniqueRequestIdHeadersToRequest(request);
    }
}
