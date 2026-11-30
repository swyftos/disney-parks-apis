package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class BookingConfirmActivityBindingModule_ContributeBookingConfirmActivity {

    public interface BookingConfirmActivitySubcomponent extends b<BookingConfirmActivity> {

        public interface Factory extends b.a<BookingConfirmActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private BookingConfirmActivityBindingModule_ContributeBookingConfirmActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BookingConfirmActivitySubcomponent.Factory factory);
}
