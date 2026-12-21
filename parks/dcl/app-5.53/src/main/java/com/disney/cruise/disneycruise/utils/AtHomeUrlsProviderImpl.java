package com.disney.cruise.disneycruise.utils;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.util.AtHomeUrlsProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeUrlsProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/AtHomeUrlsProviderImpl;", "Lcom/go/disney/disneycruise/util/AtHomeUrlsProvider;", "<init>", "()V", "", "environment", "getOLCIUrl", "(Ljava/lang/String;)Ljava/lang/String;", "Urls", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AtHomeUrlsProviderImpl implements AtHomeUrlsProvider {
    private static final String productionAuthzServiceUrl = "https://authorization.go.com";
    private static final String productionBaseDisneyCruiseUrl = "https://disneycruise.disney.go.com";
    private static final String productionBaseUrl = "https://https://api.wdprapps.disney.com";
    private static final String productionOLCIUrl = "onlinecheckin.disneycruise.disney.go.com";

    public String getOLCIUrl(String environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return productionOLCIUrl;
    }
}
