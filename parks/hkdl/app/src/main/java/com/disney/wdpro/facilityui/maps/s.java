package com.disney.wdpro.facilityui.maps;

import android.location.Location;
import bp.t;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class s implements wt.g {
    protected r mapConfiguration;
    protected wt.h mapProvider;

    public s(r rVar, wt.h hVar) {
        this.mapConfiguration = rVar;
        this.mapProvider = hVar;
    }

    private boolean b(Location location) {
        if (location == null) {
            return false;
        }
        return t.c(this.mapConfiguration.m(), location);
    }

    @Override // wt.g
    public void a(Location location) {
        c(b(location));
    }

    protected void c(boolean z) {
        this.mapProvider.setMyLocationEnabled(z);
    }
}
