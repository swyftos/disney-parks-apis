package com.go.disney.disneycruise.onboard.settings;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.model.VirtualGuestServicesInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: VirtualGuestServicesManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/settings/OnVirtualGuestServicesListener;", "", "onSuccess", "", "virtualGuestServicesInfo", "Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo;", "onFailed", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface OnVirtualGuestServicesListener {
    void onFailed();

    void onSuccess(VirtualGuestServicesInfo virtualGuestServicesInfo);
}
