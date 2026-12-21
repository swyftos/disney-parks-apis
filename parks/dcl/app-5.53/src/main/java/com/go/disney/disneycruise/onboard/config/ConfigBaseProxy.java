package com.go.disney.disneycruise.onboard.config;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConfigBaseProxyImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;", "", "getAuthenticationBaseUrl", "", "getFavoriteBaseUrl", "getGuestBaseUrl", "getMegalodonV1BaseUrl", "getShipboardSvcBaseUrl", "getAssemblyServiceBaseUrl", "getPlayAssemblyServiceBaseUrl", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface ConfigBaseProxy {
    String getAssemblyServiceBaseUrl();

    String getAuthenticationBaseUrl();

    String getFavoriteBaseUrl();

    String getGuestBaseUrl();

    String getMegalodonV1BaseUrl();

    String getPlayAssemblyServiceBaseUrl();

    String getShipboardSvcBaseUrl();
}
