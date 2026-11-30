package com.disney.wdpro.dine.mvvm.common.binder;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.view.TimeSliderAdapter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class TimePickerViewBinder_Factory implements e<TimePickerViewBinder> {
    private final j<Context> contextProvider;
    private final j<TimeSliderAdapter.OnTimeClickedListener> listenerProvider;
    private final j<x> timeProvider;

    private TimePickerViewBinder_Factory(j<Context> jVar, j<x> jVar2, j<TimeSliderAdapter.OnTimeClickedListener> jVar3) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.listenerProvider = jVar3;
    }

    public static TimePickerViewBinder_Factory create(j<Context> jVar, j<x> jVar2, j<TimeSliderAdapter.OnTimeClickedListener> jVar3) {
        return new TimePickerViewBinder_Factory(jVar, jVar2, jVar3);
    }

    public static TimePickerViewBinder newInstance(Context context, x xVar, TimeSliderAdapter.OnTimeClickedListener onTimeClickedListener) {
        return new TimePickerViewBinder(context, xVar, onTimeClickedListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TimePickerViewBinder m252get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get(), (TimeSliderAdapter.OnTimeClickedListener) this.listenerProvider.get());
    }
}
