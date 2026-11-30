package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;

/* JADX INFO: loaded from: classes30.dex */
public interface DateSelector<S> extends Parcelable {
    int E(Context context);

    View d0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, n<S> nVar);

    String g1(Context context);

    boolean m0();

    Collection<Long> q0();

    S u0();

    String u1(Context context);

    Collection<x4.e<Long, Long>> v1();

    void z0(long j);
}
