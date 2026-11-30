package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class BookingConfirmFragmentBindingModule_ContributeBookingConfirmFragment {

    public interface BookingConfirmFragmentSubcomponent extends b<BookingConfirmFragment> {

        public interface Factory extends b.a<BookingConfirmFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private BookingConfirmFragmentBindingModule_ContributeBookingConfirmFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BookingConfirmFragmentSubcomponent.Factory factory);
}
