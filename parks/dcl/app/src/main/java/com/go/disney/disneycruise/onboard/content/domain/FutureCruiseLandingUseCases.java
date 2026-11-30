package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentViewModelCallback;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseRefreshContentCallback;

/* JADX INFO: loaded from: classes5.dex */
public interface FutureCruiseLandingUseCases {
    void getFutureCruiseData(FutureCruiseContentViewModelCallback callback);

    void refreshFutureCruiseContentData(FutureCruiseRefreshContentCallback callback);
}
