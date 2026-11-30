package com.go.disney.disneycruise.onboard.content.data.local;

import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseBooking;

/* JADX INFO: loaded from: classes5.dex */
public interface BookingViewModelCallback {
    void onError();

    void onSuccess(FutureCruiseBooking sections);
}
