package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface DateSelector<S> extends Parcelable {
    void A0(long j);

    String A1(Context context);

    Collection<x4.e<Long, Long>> B1();

    View c0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, n<S> nVar);

    String l1(Context context);

    boolean n0();

    int q(Context context);

    Collection<Long> r0();

    S v0();
}
