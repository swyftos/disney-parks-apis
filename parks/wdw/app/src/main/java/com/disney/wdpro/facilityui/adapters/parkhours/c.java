package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import com.disney.wdpro.facilityui.m2;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class c extends h {
    @Inject
    public c(Context context, com.disney.wdpro.analytics.k kVar) {
        super(context, kVar);
    }

    @Override // com.disney.wdpro.facilityui.adapters.parkhours.h
    public int c() {
        return m2.item_park_closed;
    }
}
