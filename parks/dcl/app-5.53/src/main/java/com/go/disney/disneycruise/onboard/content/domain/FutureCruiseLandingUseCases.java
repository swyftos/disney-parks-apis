package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentViewModelCallback;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseRefreshContentCallback;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface FutureCruiseLandingUseCases {
    void getFutureCruiseData(FutureCruiseContentViewModelCallback callback);

    void refreshFutureCruiseContentData(FutureCruiseRefreshContentCallback callback);
}
