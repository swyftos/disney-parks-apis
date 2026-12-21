package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.local.BookingViewModelCallback;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseBookingMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseBookingRepository;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import javax.inject.Inject;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class FutureCruiseBookingUseCasesImpl implements FutureCruiseBookingUseCases {
    private FutureCruiseBookingRepository bookingRepository;
    private FutureCruiseBookingMapper futureCruiseBookingMapper;

    @Inject
    public FutureCruiseBookingUseCasesImpl(FutureCruiseBookingRepository bookingRepository, FutureCruiseBookingMapper futureCruiseBookingMapper) {
        this.bookingRepository = bookingRepository;
        this.futureCruiseBookingMapper = futureCruiseBookingMapper;
    }

    @Override // com.go.disney.disneycruise.onboard.content.domain.FutureCruiseBookingUseCases
    public void getBookingData(final BookingViewModelCallback callback) {
        this.bookingRepository.getBooking(new FutureCruiseContentCallback() { // from class: com.go.disney.disneycruise.onboard.content.domain.FutureCruiseBookingUseCasesImpl.1
            @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback
            public void onSuccess(Template template) {
                try {
                    callback.onSuccess(FutureCruiseBookingUseCasesImpl.this.futureCruiseBookingMapper.arrayToFutureCruiseBooking(new JSONArray(template.getPages().toString())));
                } catch (Exception unused) {
                    callback.onError();
                }
            }

            @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentCallback
            public void onError() {
                callback.onError();
            }
        });
    }
}
