package com.disney.wdpro.opp.dine.data.services.util;

import com.disney.wdpro.httpclient.d0;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/util/OppMooRequestInterceptor;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppDineRequestIDInterceptor;", "", "appVersion", "<init>", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/httpclient/d0;", "request", "", "intercept", "(Lcom/disney/wdpro/httpclient/d0;)V", "Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppMooRequestInterceptor extends OppDineRequestIDInterceptor {
    public static final int $stable = 0;

    @Nullable
    private final String appVersion;

    public OppMooRequestInterceptor(@Nullable String str) {
        this.appVersion = str;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.OppDineRequestIDInterceptor
    public void intercept(@NotNull d0<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        super.intercept(request);
        request.k("X-Disney-Internal-MobileOrder-App-Version", this.appVersion);
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.OppDineRequestIDInterceptor
    public /* bridge */ /* synthetic */ void interceptException(IOException iOException) {
        super/*com.disney.wdpro.httpclient.g0*/.interceptException(iOException);
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.OppDineRequestIDInterceptor
    public /* bridge */ /* synthetic */ void responseBodyEnd() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyEnd();
    }

    @Override // com.disney.wdpro.opp.dine.data.services.util.OppDineRequestIDInterceptor
    public /* bridge */ /* synthetic */ void responseBodyStart() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyStart();
    }
}
