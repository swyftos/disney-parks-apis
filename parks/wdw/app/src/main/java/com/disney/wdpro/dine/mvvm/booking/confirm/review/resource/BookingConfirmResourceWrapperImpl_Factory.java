package com.disney.wdpro.dine.mvvm.booking.confirm.review.resource;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class BookingConfirmResourceWrapperImpl_Factory implements e<BookingConfirmResourceWrapperImpl> {
    private final j<Context> contextProvider;

    private BookingConfirmResourceWrapperImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static BookingConfirmResourceWrapperImpl_Factory create(j<Context> jVar) {
        return new BookingConfirmResourceWrapperImpl_Factory(jVar);
    }

    public static BookingConfirmResourceWrapperImpl newInstance(Context context) {
        return new BookingConfirmResourceWrapperImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingConfirmResourceWrapperImpl m218get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
