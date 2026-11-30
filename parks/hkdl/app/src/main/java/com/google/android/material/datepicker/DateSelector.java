package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public interface DateSelector<S> extends Parcelable {
    int A(Context context);

    void A0(long j);

    String B1(Context context);

    Collection<t4.e<Long, Long>> D1();

    View a0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, n<S> nVar);

    boolean j0();

    String j1(Context context);

    Collection<Long> o0();

    S t0();
}
